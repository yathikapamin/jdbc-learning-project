package com.telusco.jdbclearnings;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.Statement;

public class LaunchApp3 {

	public static void main(String[] args) throws Exception {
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
				String sql="SELECT * FROM studentinfo";
				ResultSet rs=statement.executeQuery(sql);
				//process the result
				while(rs.next())
				{
					//int id=rs.getInt(1);
					//System.out.println(rs.getInt(1)+" "+ rs.getString(2)+" "+rs.getInt(3));
					System.out.println(rs.getInt("id")+" "+ rs.getString("sname")+" "+rs.getInt("sage"));

				}
				
				
				//close the resources
				rs.close(); 
				statement.close();
				connect.close();

	}

}
