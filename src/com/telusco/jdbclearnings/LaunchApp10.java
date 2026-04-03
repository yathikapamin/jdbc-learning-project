package com.telusco.jdbclearnings;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.Scanner;

public class LaunchApp10 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Connection con=null;
		PreparedStatement pstmt=null;
		try
		{
			con=DBUtil.getConnection(); 
			String sql="UPDATE studentinfo SET sage=? WHERE id=?";
			pstmt=con.prepareStatement(sql);
			pstmt.setInt(1,20);
			pstmt.setInt(2,1);
			pstmt.addBatch();
			
			pstmt.setInt(1,30);
			pstmt.setInt(2,2);
			pstmt.addBatch();

            pstmt.executeBatch();
            System.out.println("check db");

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
