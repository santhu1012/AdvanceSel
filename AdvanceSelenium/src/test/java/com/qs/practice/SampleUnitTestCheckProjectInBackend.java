package com.qs.practice;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

import org.testng.annotations.Test;

import com.mysql.jdbc.Driver;

public class SampleUnitTestCheckProjectInBackend {

	@Test
	public void projectCheckTest() throws SQLException {
		// TODO Auto-generated method stub

		String expectedProjectName = "fb_01";
		
		boolean flag = false;
		Driver driverRef = new Driver();
		DriverManager.registerDriver(driverRef);
		
		
		Connection conn = DriverManager.getConnection("", "root", "root");
		System.out.println("====Done=====");
		
		Statement stat = conn.createStatement();
		
		ResultSet resultset = stat.executeQuery("select * from project");
		
		while(resultset.next())
		{
			String actProjectName = resultset.getString(4);
			if(expectedProjectName.equals(actProjectName))
			{
				flag = true;
				System.out.println(expectedProjectName + "is available==PASS");
				
			}
		}
		
		if(flag==false)
		{
			System.out.println(expectedProjectName + " is not available==FAIL");
		}
		conn.close();
	}

}
