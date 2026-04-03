package com.telusco.jdbclearnings;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.Scanner;

public class LaunchApp6 {

	public static void main(String[] args) {
		Connection con=null;
		Statement stmt=null;
		PreparedStatement pstmt=null;
		// TODO Auto-generated method stub
		try {
			con=DBUtil.getConnection();
			//creating statement
			//stmt=con.createStatement();
			
			//execute
			
			String sql="INSERT INTO studentinfo(id,sname,sage) VALUES(?,?,?)";
			pstmt = con.prepareStatement(sql);
			System.out.println("enter details to store in db");
			Scanner sc=new Scanner(System.in);
			System.out.println("eneter id");
			Integer id=sc.nextInt();
			sc.nextLine();
			
			System.out.println("enter name");
			String sname=sc.nextLine();
			
			System.out.println("eneter age");
			Integer sage=sc.nextInt();
			
			pstmt.setInt(1, id);
			pstmt.setString(2,sname);
			pstmt.setInt(3, sage);

			
			int rowsaffected=pstmt.executeUpdate();
			//process result
			if(rowsaffected==0) {
				System.out.println("unable to insert ");
			}
			else
			{
				System.out.println("data inserted successfully");
			}
		}
		catch (SQLException e)
		{
			e.printStackTrace();
		}
		finally
		{
			DBUtil.close(con,stmt);
		}

	}

}
