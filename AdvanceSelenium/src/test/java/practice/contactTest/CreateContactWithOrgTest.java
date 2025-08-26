package practice.contactTest;

import java.io.FileInputStream;

import java.io.IOException;
import java.time.Duration;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Properties;
import java.util.Random;
import java.util.Set;

import org.apache.maven.genericfileutility.ExcelUtility;
import org.apache.maven.genericfileutility.FileUtility;
import org.apache.maven.webdriverutility.JavaUtility;
import org.apache.maven.webdriverutility.WebDriverUtility;
import org.apache.poi.openxml4j.exceptions.InvalidFormatException;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.annotations.Test;
import practice.basetest.BaseClass;

public class CreateContactWithOrgTest extends BaseClass
{

	@Test
	void createContactWithOrgTest() throws IOException, Throwable
	{
		
		
				
		
		
		
		//Read testscript data from excel file
		String orgName = eLib.getDataFromExcel("contact", 7, 2) + jLib.getRandomNumber();
		String contactLastName = eLib.getDataFromExcel("contact", 7, 3) + jLib.getRandomNumber();
		
	/*
		FileInputStream fis1 = new FileInputStream("C:\\Users\\user\\Desktop\\data\\testscriptdata.xlsx");
		Workbook wb = WorkbookFactory.create(fis1);
		Sheet sh = wb.getSheet("contact");
		Row row = sh.getRow(7);
		String orgName = row.getCell(2).toString() + randomInt;
		String contactLastName = row.getCell(3).getStringCellValue();
		
		*/
		
		
		
		driver.manage().window().maximize();
		
		wLib.waitForPageToLoad(driver);
		
		
		
		//step 2:navigate to organization module
		driver.findElement(By.linkText("Organizations")).click();
		
		//step 3: click on "create organizaton" button
		driver.findElement(By.xpath("//img[@title=\"Create Organization...\"]")).click();
		
		//step 4:enter all the details & create new Organization
		driver.findElement(By.name("accountname")).sendKeys(orgName);     
		driver.findElement(By.xpath("//input[@title=\"Save [Alt+S]\"]")).click();
		
		//Verify Header msg Expeted Result
		String headerInfo = driver.findElement(By.xpath("//span[@class='dvHeaderText']")).getText();
		if(headerInfo.contains(orgName))
		{
			System.out.println(orgName + "is created==PASS");
		}else
		{
			System.out.println(orgName + "is not created==FAIL");
		}
		
		//step 5:navigate to contacts module
				driver.findElement(By.linkText("Contacts")).click();
				
				//step 6: click on "create organizaton" button
				driver.findElement(By.xpath("//img[@title='Create Contact...']")).click();
				
				//step 7:enter all the details & create new Organization
				driver.findElement(By.name("lastname")).sendKeys(contactLastName);
				
				driver.findElement(By.xpath("//input[@name='account_name']/following-sibling::img")).click();
				
				//switch to Child window
				wLib.switchToTabOnURL(driver, "module=Accounts");
				
				driver.findElement(By.name("search_text")).sendKeys(orgName);
				driver.findElement(By.name("search")).click();
				driver.findElement(By.xpath("//a[text()='"+orgName+"']")).click();
				
				//switch to parent window
				wLib.switchToTabOnURL(driver, "Contacts&action");
				
					
				
				driver.findElement(By.xpath("//input[@title='Save [Alt+S]']")).click();
				
				
				//Verify Header msg Expeted Result
				 headerInfo = driver.findElement(By.xpath("//span[@class='dvHeaderText']")).getText();
				if(headerInfo.contains(contactLastName))
				{
					System.out.println(contactLastName + "is created==PASS");
				}else
				{
					System.out.println(contactLastName + "is not created==FAIL");
				}
				
				//verify header orgName info Expected Result
				
			String actOrgName = 	driver.findElement(By.id("mouseArea_Organization Name")).getText();
			if(actOrgName.trim().equals(orgName))
			{
				System.out.println(orgName+ "information is created==PASS");
			}
			else
			{
				System.out.println(orgName+ " information is not created==FAIL");
			}
				
		
				
				
}}
