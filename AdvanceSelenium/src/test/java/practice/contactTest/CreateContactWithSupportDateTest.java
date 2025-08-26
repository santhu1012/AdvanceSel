package practice.contactTest;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.time.Duration;
import java.util.Calendar;
import java.util.Date;
import java.util.HashMap;
import java.util.Map;
import java.util.Properties;
import java.util.Random;

import org.apache.maven.genericfileutility.ExcelUtility;
import org.apache.maven.genericfileutility.FileUtility;
import org.apache.maven.webdriverutility.JavaUtility;
import org.apache.maven.webdriverutility.WebDriverUtility;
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

public class CreateContactWithSupportDateTest extends BaseClass
{

	@Test
	void createContactWithSupportDate() throws Throwable
	{
		
		
		
		
		
		
				
				
				//Read testscript data from excel file
				String lastName	=	eLib.getDataFromExcel("contact", 4, 2) + jLib.getRandomNumber();
			/*	
				FileInputStream fis1 = new FileInputStream("C:\\Users\\user\\Desktop\\data\\testscriptdata.xlsx");
				Workbook wb = WorkbookFactory.create(fis1);
				Sheet sh = wb.getSheet("contact");
				Row row = sh.getRow(4);
				String lastName = row.getCell(2).toString() + randomInt;
				
				*/
				
				driver.manage().window().maximize();
				
				wLib.waitForPageToLoad(driver);
				//driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
				
			
				
				//step 2:navigate to contacts module
				driver.findElement(By.linkText("Contacts")).click();
				
				//step 3: click on "create organizaton" button
				driver.findElement(By.xpath("//img[@title='Create Contact...']")).click();
				
				//step 4 : enter all the details & create new organization
				String startDate = jLib.getSystemDateYYYYDDMM();
				String endDate = jLib.getRequiredDateYYYYDDMM(30);
				//System.out.println(dateRequires);
				driver.findElement(By.name("lastname")).sendKeys(lastName);
				
				driver.findElement(By.name("support_start_date")).clear();
				driver.findElement(By.name("support_start_date")).sendKeys(startDate);
				
				driver.findElement(By.name("support_end_date")).clear();
				driver.findElement(By.name("support_end_date")).sendKeys(endDate);
				
				driver.findElement(By.xpath("//input[@title=\"Save [Alt+S]\"]")).click();
				
				Thread.sleep(4000);
				
				//verify Header orgName info Expected Result
				String actStartDate = driver.findElement(By.id("dtlview_Support Start Date")).getText();
				if(actStartDate.equals(startDate))
				{
					System.out.println(startDate+ "information is created==PASS");
				}
				else
				{
					System.out.println(startDate + "information is not created==FAIL");
				}
				
				String actendDate = driver.findElement(By.id("dtlview_Support End Date")).getText();
				if(actendDate.equals(endDate))
				{
					System.out.println(endDate+ "information is created==PASS");
				}
				else
				{
					System.out.println(endDate + "information is not created==FAIL");
				}
				
				driver.quit();


	}

}
