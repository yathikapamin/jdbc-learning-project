package com.telusco.jdbclearnings;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.Scanner;

public class LaunchAPP9 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Connection con=null;
		PreparedStatement pstmt=null;
		ResultSet rs=null;
		try
		{
			con=DBUtil.getConnection(); 
			String sql="SELECT id,sname,sage FROM studentinfo WHERE ID=?";
			
			pstmt=con.prepareStatement(sql);
			Scanner sc=new Scanner(System.in);
			System.out.println("eneter id");
			Integer id=sc.nextInt();
			sc.nextLine();
			
			
			pstmt.setInt(1,id);

			rs=pstmt.executeQuery();
			if(rs.next())
			{
				Integer id1=rs.getInt(1);
				String sname=rs.getString(2);
				Integer sage=rs.getInt(3);
				System.out.println(id1+" "+sname+" "+sage);
			}
			else
			{
				System.out.println("there is no record with id"+id);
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
