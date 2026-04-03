package com.telusco.jdbclearnings;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;

public class LaunchApp4 {

    public static void main(String[] args) {

        Connection connect = null;
        Statement statement = null;

        try {
            // load driver
            Class.forName("com.mysql.cj.jdbc.Driver");

            // establish connection
            String url = "jdbc:mysql://localhost:3306/jdbclearning";
            String user = "root";
            String password = "MySQL@123";

            connect = DriverManager.getConnection(url, user, password);

            // create statement
            statement = connect.createStatement();

            // execute query
            String sql = "DELETE FROM student_info WHERE id=1";
            int rowsaffected = statement.executeUpdate(sql);

            if (rowsaffected == 0) {
                System.out.println("failed to delete");
            } else {
                System.out.println("success to delete");
            }

        } catch (ClassNotFoundException e) {
            e.printStackTrace();
        } catch (SQLException e) {
            e.printStackTrace();
        } catch (Exception e) {
            e.printStackTrace();
        } finally {

           
                    try {
						statement.close();
					} catch (SQLException e) {
						// TODO Auto-generated catch block
						e.printStackTrace();
					}

               
                    try {
						connect.close();
					} catch (SQLException e) {
						// TODO Auto-generated catch block
						e.printStackTrace();
					}
            } 
            }
        }
    

