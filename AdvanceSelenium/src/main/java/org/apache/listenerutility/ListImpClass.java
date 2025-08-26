package org.apache.listenerutility;

import java.io.File;
import java.io.IOException;
import java.util.Date;

import org.apache.commons.io.FileUtils;
import org.apache.maven.webdriverutility.UtilityClassObject;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.support.events.EventFiringWebDriver;
import org.testng.ISuite;
import org.testng.ISuiteListener;
import org.testng.ITestListener;
import org.testng.ITestResult;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
import com.aventstack.extentreports.reporter.configuration.Theme;

import practice.basetest.BaseClass;

public class ListImpClass implements ITestListener,ISuiteListener
{
	public ExtentReports report;
	public static ExtentTest test;
	
	public  void onStart(ISuite suite) 
	{
	  System.out.println("Report configuration");
	  String time = new Date().toString().replace(" ","_").replace(":","_");
	  ExtentSparkReporter spark = new ExtentSparkReporter("./AdvanceReport/report_"+time+".html");
	  spark.config().setDocumentTitle("CRM Test Suite Results");
	  spark.config().setReportName("CRM Report");
	  spark.config().setTheme(Theme.DARK);
	  //add Env information & create test
	  
	  report = new ExtentReports();
	  report.attachReporter(spark);
	  report.setSystemInfo("OS", "Windows-10");
	  report.setSystemInfo("BROWSER", "CHROME-100");
	  }
	
	public void onFinish(ISuite suite)
	{
	    System.out.println("Report BackUp");
	    report.flush();
	  }

	public void onTestStart(ITestResult result) 
	{
	    System.out.println("==========>"+result.getMethod().getMethodName()+">=======StART=====");
	    test = report.createTest(result.getMethod().getMethodName());
	    UtilityClassObject.setTest(test);
	    test.log(Status.INFO, result.getMethod().getMethodName()+"==> STARTED <===");
	  }
	
	public  void onTestSuccess(ITestResult result) 
	{
		System.out.println("==========>"+result.getMethod().getMethodName()+">======END======");
		test.log(Status.PASS,result.getMethod().getMethodName()+"==> COMPLETED<==");
	 	
	}
	
	public void onTestFailure(ITestResult result) 
	{
	  String testName = result.getMethod().getMethodName();
	  
	 TakesScreenshot eDriver = (TakesScreenshot) BaseClass.sdriver;
	 String filePath = eDriver.getScreenshotAs(OutputType.BASE64);
	 
	  String time = new Date().toString().replace(" ","_").replace(":","_");
	  test.addScreenCaptureFromBase64String(filePath,testName+"_"+time);
	  test.log(Status.FAIL,result.getMethod().getMethodName()+"==>FAILED<==");
	

	  
	  }
	
	public void onTestSkipped(ITestResult result) 
	{
	    // not implemented
		
		
	  }

	
}
