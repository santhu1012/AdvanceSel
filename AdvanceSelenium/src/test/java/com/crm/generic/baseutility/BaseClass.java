package com.crm.generic.baseutility;

import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeSuite;

public class BaseClass 
{
	
	
	@BeforeSuite
	public void configBS()
	{
		System.out.println("====Connec to DB,Reportconfig===");
	}
	
	@BeforeClass
	public void configBC()
	{
		System.out.println("====Launch the BROWSER====");
	}
	
	@BeforeMethod
	public void configBM()
	{
		System.out.println("====Login to App=====");
	}
	@AfterMethod
	public void configAM()
	{
		System.out.println("==== Logout of App====");
	}

	@AfterClass
	public void configAC()
	{
		System.out.println("=====close the browser======");
	}
	
	@AfterSuite
	public void configAS()
	{
		System.out.println("===Close DB ,Report BAck up===");
	}
	
}
