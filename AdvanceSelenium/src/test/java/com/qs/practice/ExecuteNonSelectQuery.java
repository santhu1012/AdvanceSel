package com.qs.practice;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;

import com.mysql.jdbc.Driver;

public class ExecuteNonSelectQuery 
{

	public static void main(String[] args) throws SQLException 
	{
		// TODO Auto-generated method stub
		
		Driver driverRef = new Driver();
		DriverManager.registerDriver(driverRef);
		
		
		Connection conn = DriverManager.getConnection("jdbc:mysql://49.249.28.218:3333/ninza_hrm", "root", "root");
		System.out.println("====Done=====");
		
		Statement stat = conn.createStatement();
		
		int result = stat.executeUpdate("insert into project values()");
		System.out.println(result);
		
		conn.close();
		

	}

}
