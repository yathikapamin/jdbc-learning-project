package com.telusco.jdbclearnings;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;

public class LaunchApp2 {

	public static void main(String[] args) throws ClassNotFoundException, SQLException {
		// TODO Auto-generated method stub
		//load and reg the driver
				Class.forName("com.mysql.cj.jdbc.Driver");
				// establish the connectioon
				String url="jdbc:mysql://localhost:3306/jdbclearning";
				String user="root";
				String password="MySQL@123";
				Connection connect = DriverManager.getConnection(url,user,password);
				//create staement
				Statement statement = connect.createStatement();
				//execute query 
				String sql="UPDATE studentinfo set sage=24 where id=2";
				int rowAffected=statement.executeUpdate(sql);
				//process the result
				if(rowAffected==0)
				{
					System.out.print("update failed");
				}
				else
				{
					System.out.print("update successfylly");
				}
				//close the resources
				statement.close();
				connect.close();

	}

}
