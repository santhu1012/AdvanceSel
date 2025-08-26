package practice.ProductsTest;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.time.Duration;
import java.util.HashMap;
import java.util.Map;
import java.util.Properties;
import java.util.Random;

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

public class CreateLeadsTest {

	@Test
	void createLeads() throws Throwable 
	{
		// TODO Auto-generated method stub
		
		final Map<String,Object> chromePrefs = new HashMap<String,Object>();
		chromePrefs.put("credentials_enable_service", false);
		chromePrefs.put("profile.password_manager_enabled", false);
		chromePrefs.put("profile.password_manager_leak_detection", false);
		
		ChromeOptions chromeOptions = new ChromeOptions();
		chromeOptions.setExperimentalOption("prefs", chromePrefs);
		
		//read common data from properties file
		FileInputStream fis = new FileInputStream("C:\\Users\\user\\Desktop\\data\\commondata.properties");
		Properties prop = new Properties();
		prop.load(fis);
		
		String BROWSER = prop.getProperty("browser");
		String URL = prop.getProperty("url");
		String USERNAME = prop.getProperty("username");
		String PASSWORD = prop.getProperty("password");
		
		//generate random, Number
		Random random = new Random();
		int randomInt = random.nextInt(1000);
		
		//Read testscript data from excel file
		
		FileInputStream fis1 = new FileInputStream("C:\\Users\\user\\Desktop\\data\\testscriptdata.xlsx");
		Workbook wb = WorkbookFactory.create(fis1);
		Sheet sh = wb.getSheet("contact");
		Row row = sh.getRow(18);
		//String orgName = row.getCell(2).toString() + randomInt;
		//String contactLastName = row.getCell(3).getStringCellValue();
		String lastname = row.getCell(3).toString() + randomInt;
		String company = row.getCell(4).toString() + randomInt;
		
		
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
		
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
		
		//step 1:Login to app
		driver.get(URL);
		
		
		driver.findElement(By.name("user_name")).sendKeys(USERNAME);
		driver.findElement(By.name("user_password")).sendKeys(PASSWORD);
		driver.findElement(By.id("submitButton")).click();
		
		driver.findElement(By.linkText("Leads")).click();
		
		driver.findElement(By.xpath("//img[@title='Create Lead...']")).click();
		
		driver.findElement(By.name("lastname")).sendKeys(lastname);
		driver.findElement(By.name("company")).sendKeys(company);
		
		driver.findElement(By.xpath("//input[@title='Save [Alt+S]']")).click();
		String actTitle = driver.findElement(By.xpath("//span[@class='dvHeaderText']")).getText();
		if(actTitle.contains(lastname))
		{
			System.out.println(actTitle + " is PASS");
		}
		else
		{
			System.out.println(actTitle + " is FAIL");
		}
		driver.quit();
		

	}

}
