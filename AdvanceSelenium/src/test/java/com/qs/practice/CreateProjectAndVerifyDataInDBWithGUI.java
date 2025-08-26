package com.qs.practice;


import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

import com.mysql.jdbc.Driver;

public class CreateProjectAndVerifyDataInDBWithGUI 
{

	public static void main(String[] args) throws SQLException 
	{
		// TODO Auto-generated method stub
		
		String projectName = "Instagram_04";
		
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));

		driver.get("http://49.249.28.218:8091/");
		driver.findElement(By.id("username")).sendKeys("rmgyantra");
		driver.findElement(By.id("inputPassword")).sendKeys("rmgy@9999");
		driver.findElement(By.xpath("//div//button[@class='btn btn-primary btn-lg btn-block' and @type='submit']")).click();
		driver.findElement(By.xpath("//div//ul/li//a[text()='Projects']")).click();
		driver.findElement(By.xpath("//div//button//span[contains(text(),'Create Project')]")).click();
		
		driver.findElement(By.name("projectName")).sendKeys(projectName);
		driver.findElement(By.name("created/by")).sendKeys("santhosh1  ");
		
		Select osel = new Select(driver.findElement(By.name("status")));
		osel.selectByIndex(0);
		driver.findElement(By.xpath("//input[@value='Add Project']")).click();
		
		
		//Verify the Project in backend using jdbc
		boolean flag = false;
		Driver driverRef = new Driver();
		DriverManager.registerDriver(driverRef);
		
		
		Connection conn = DriverManager.getConnection("jdbc:mysql://49.249.28.218:3333/ninza_hrm", "root", "root");
		System.out.println("====Done=====");
		
		Statement stat = conn.createStatement();
		
		ResultSet resultset = stat.executeQuery("select * from project");
		
		while(resultset.next())
		{
			String actProjectName = resultset.getString(4);
			if(projectName.equals(actProjectName))
			{
				flag = true;
				System.out.println(projectName + "is available==PASS");
				
			}
		}
		
		if(flag==false)
		{
			System.out.println(projectName + " is not available==FAIL");
		}
		conn.close();

	}

}
