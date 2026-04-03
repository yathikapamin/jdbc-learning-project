package com.telusco.jdbclearnings;
import java.sql.*;
public class LanuchApp1 {

	public static void main(String[] args) throws ClassNotFoundException, SQLException {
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
		String sql="insert into studentinfo(id,sname,sage) VALUES(2,'rohit',18)";
		int rowAffected=statement.executeUpdate(sql);
		//process the result
		if(rowAffected==0)
		{
			System.out.print("unable to insert data");
		}
		else
		{
			System.out.print("data inserted successfylly");
		}
		//close the resources
		statement.close();
		connect.close();

	}

}
