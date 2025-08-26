package practice.orgtest;

import java.io.FileInputStream;

import java.io.FileNotFoundException;
import java.io.IOException;
import java.time.Duration;
import java.util.HashMap;
import java.util.Map;
import java.util.Properties;
import java.util.Random;

import org.apache.maven.genericfileutility.ExcelUtility;
import org.apache.maven.genericfileutility.FileUtility;
import org.apache.maven.webdriverutility.JavaUtility;
import org.apache.maven.webdriverutility.WebDriverUtility;
import org.apache.objectrepositoyutility.CreateNewOrganizationPage;
import org.apache.objectrepositoyutility.HomePage;
import org.apache.objectrepositoyutility.LoginPage;
import org.apache.objectrepositoyutility.OrganizationInfoPage;
import org.apache.objectrepositoyutility.OrganizationPage;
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
import org.openqa.selenium.support.PageFactory;
import org.testng.annotations.Test;


public class CreateOrganizationTest 
{

	@Test
	void createOrganizationTest() throws Throwable 
	{
		// TODO Auto-generated method stub
		
		final Map<String,Object> chromePrefs = new HashMap<String,Object>();
		chromePrefs.put("credentials_enable_service", false);
		chromePrefs.put("profile.password_manager_enabled", false);
		chromePrefs.put("profile.password_manager_leak_detection", false);
		
		ChromeOptions chromeOptions = new ChromeOptions();
		chromeOptions.setExperimentalOption("prefs", chromePrefs);
		
		FileUtility fLib = new FileUtility();
		ExcelUtility eLib = new ExcelUtility();
		JavaUtility jLib = new JavaUtility();
		WebDriverUtility wLib = new WebDriverUtility();
		
		//read common data from json file
				String BROWSER = fLib.getDataFromPropertiesFile("browser");
			    String URL = 	fLib.getDataFromPropertiesFile("url");
				String USERNAME = fLib.getDataFromPropertiesFile("username");
				String PASSWORD = fLib.getDataFromPropertiesFile("password");
				
				
				
				//Read testscript data from excel file
				
				String orgName = eLib.getDataFromExcel("org", 1, 2) + jLib.getRandomNumber();
				
				
				WebDriver driver = null;
				if(BROWSER.equals("chrome"))
				{
					driver = new ChromeDriver(chromeOptions);
				}else if(BROWSER.equals("firefox"))
				{
					driver = new FirefoxDriver();
				}else if(BROWSER.equals("edge"))
				{
					driver = new EdgeDriver();
				}
				else
				{
					driver = new ChromeDriver();
				}
				driver.manage().window().maximize();
				
				wLib.waitForPageToLoad(driver);
				//driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
				
				//step 1:Login to app
				driver.get(URL);
				
				LoginPage lp = new LoginPage(driver);
			    lp.loginToapp(URL, USERNAME, PASSWORD);
				
			
				/*
				driver.findElement(By.name("user_name")).sendKeys(USERNAME);
				driver.findElement(By.name("user_password")).sendKeys(PASSWORD);
				driver.findElement(By.id("submitButton")).click();
				*/
				
				//step 2:navigate to organization module
			    HomePage op = new HomePage(driver);
			    op.getOrgLink().click();
			    
			    
			//	driver.findElement(By.linkText("Organizations")).click();
				
				//step 3: click on "create organizaton" button
			    OrganizationPage cnp = new OrganizationPage(driver);
			    cnp.getCreateNewOrgBtn().click();
				driver.findElement(By.xpath("//img[@title=\"Create Organization...\"]")).click();
				
				//step 4:enter all the details & create new Organization
				CreateNewOrganizationPage cnop = new CreateNewOrganizationPage(driver);
				cnop.createOrg(orgName);
				
			//	driver.findElement(By.name("accountname")).sendKeys(orgName);
			//	driver.findElement(By.xpath("//input[@title=\"Save [Alt+S]\"]")).click();
				
				//Verify Header msg Expeted Result
				OrganizationInfoPage oip = new OrganizationInfoPage(driver);
				String actOrgName = oip.getHeaderMsg().getText();
				if(actOrgName.contains(orgName))
				{
					System.out.println(orgName + " name is verified == PASS");
				}
				else
				{
					System.out.println(orgName + " name is not verified == FAIL");
				}
				
				/*
				String headerInfo = driver.findElement(By.xpath("//span[@class='dvHeaderText']")).getText();
				if(headerInfo.contains(orgName))
				{
					System.out.println(orgName + "is created==PASS");
				}else
				{
					System.out.println(orgName + "is not created==FAIL");
				}
				
				//verify Header orgName info Expected Result
				String actOrgName = driver.findElement(By.xpath("//span[@class='dvHeaderText']")).getText();
				if(actOrgName.equals(orgName))
				{
					System.out.println(orgName + "information is created==PASS");
				}
				else
				{
					System.out.println(orgName + "information is not created==FAIL");
				}
				*/
				
				//logout
				op.logout();
				driver.quit();
	}

}
