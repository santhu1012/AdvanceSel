package practice.orgtest;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.time.Duration;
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
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.support.ui.Select;
import org.testng.annotations.Test;

public class CreateORganizationWithIndistriesTest 
{

	@Test
	void createOrganizationWithIndustries() throws Throwable 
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
				
			String orgName = eLib.getDataFromExcel("org", 4, 2) + jLib.getRandomNumber();
			String industry = eLib.getDataFromExcel("org", 4, 3);
			String type = eLib.getDataFromExcel("org", 4, 4);
		
	/*
			FileInputStream fis1 = new FileInputStream("C:\\Users\\user\\Desktop\\data\\testscriptdata.xlsx");
		Workbook wb = WorkbookFactory.create(fis1);
		Sheet sh = wb.getSheet("org");
		Row row = sh.getRow(4);
	//	String orgName = row.getCell(2).toString() + randomInt;
	//	String industry = row.getCell(3).toString();
	//	String type = row.getCell(4).toString();
		//System.out.println(industry +" "+ type);
		 * 
		*/
		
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
		
		
		driver.findElement(By.name("user_name")).sendKeys(USERNAME);
		driver.findElement(By.name("user_password")).sendKeys(PASSWORD);
		driver.findElement(By.id("submitButton")).click();
		
		//step 2:navigate to organization module
		driver.findElement(By.linkText("Organizations")).click();
		
		//step 3: click on "create organizaton" button
		driver.findElement(By.xpath("//img[@title=\"Create Organization...\"]")).click();
		
		//step 4:enter all the details & create new Organization
		driver.findElement(By.name("accountname")).sendKeys(orgName);
		
		
		
		
		WebElement wbsel1 = driver.findElement(By.name("industry"));
		Select sel1 = new Select(wbsel1);
		sel1.selectByVisibleText(industry);
		
		//Thread.sleep(3000);
		
		WebElement wbsel2 = driver.findElement(By.name("accounttype"));
		Select sel2 = new Select(wbsel2);
		sel2.selectByVisibleText(type);
		
		
		driver.findElement(By.xpath("//input[@title=\"Save [Alt+S]\"]")).click();
		
		
		
		//verify the industries and type info
				String actIndustries = driver.findElement(By.id("dtlview_Industry")).getText();
				if(actIndustries.equals(industry))
				{
					System.out.println(industry + "information is verified==PASS");
				}
				else
				{
					System.out.println(industry + "information is not verified==FAIL");
				}
				
				//verify the industries and type info
				String actType = driver.findElement(By.id("dtlview_Type")).getText();
				if(actType.equals(type))
				{
					System.out.println(type + "information is verified==PASS");
				}
				else
				{
					System.out.println(type + "information is not verified==FAIL");
				}
				
				
		
		driver.quit();
		

	}

}
