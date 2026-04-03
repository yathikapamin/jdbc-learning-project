package com.telusco.jdbclearnings;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.Scanner;

public class Launchapp7 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Connection con=null;
		PreparedStatement pstmt=null;
		try
		{
			con=DBUtil.getConnection(); 
			String sql="UPDATE studentinfo SET sage=? WHERE id=?";
			
			pstmt=con.prepareStatement(sql);
			System.out.println("enter details to store in db");
			Scanner sc=new Scanner(System.in);
			System.out.println("eneter id");
			Integer id=sc.nextInt();
			sc.nextLine();
			
			System.out.println("enter name");
			String sname=sc.nextLine();
			
			System.out.println("eneter age");
			Integer sage=sc.nextInt();
			
			pstmt.setInt(1,sage);
			pstmt.setInt(2,id);

			int rowsaffected= pstmt.executeUpdate();
			//process result
			if(rowsaffected==0) {
				System.out.println("unable to uodate");
			}
			else
			{
				System.out.println("data updated successfully");
			}
		}
			catch (SQLException e)
			{
				e.printStackTrace();
			}
			finally
			{
				DBUtil.close(con,pstmt);
			}
			
		}

	}


