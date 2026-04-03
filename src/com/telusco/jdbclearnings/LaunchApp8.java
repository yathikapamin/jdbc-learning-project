package com.telusco.jdbclearnings;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.Scanner;

public class LaunchApp8 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Connection con=null;
		PreparedStatement pstmt=null;
		try
		{
			con=DBUtil.getConnection(); 
			String sql="DELETE FROM studentinfo  WHERE id=?";
			
			pstmt=con.prepareStatement(sql);
			System.out.println("enter details to store in db");
			Scanner sc=new Scanner(System.in);
			System.out.println("eneter id");
			Integer id=sc.nextInt();
			sc.nextLine();
			
			
			pstmt.setInt(1,id);

			int rowsaffected= pstmt.executeUpdate();
			//process result
			if(rowsaffected==0) {
				System.out.println("unable to delete");
			}
			else
			{
				System.out.println("data deleted successfully");
			}
			
			
			
		}
		catch(SQLException e)
		{
			e.printStackTrace();
		}
		finally
		{
			DBUtil.close(con,pstmt);
		}
		

	}

}
