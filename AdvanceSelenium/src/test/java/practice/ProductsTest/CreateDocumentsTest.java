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
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.annotations.Test;

public class CreateDocumentsTest {

	@Test
	void createDocuments() throws Throwable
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
		Row row = sh.getRow(15);
		//String orgName = row.getCell(2).toString() + randomInt;
		//String contactLastName = row.getCell(3).getStringCellValue();
		String titlename = row.getCell(3).toString() + randomInt;
		
		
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
		
		//click on documents link
		driver.findElement(By.linkText("Documents")).click();
		
		//click on + button
		driver.findElement(By.xpath("//img[@title='Create Document...']")).click();
		
		driver.findElement(By.name("notes_title")).sendKeys(titlename);
		
		driver.findElement(By.xpath("//input[@title='Save [Alt+S]']")).click();
		
		String headerTitle = driver.findElement(By.xpath("//span[@class='dvHeaderText']")).getText();
		System.out.println(headerTitle);
		if(headerTitle.contains(titlename))
		{
			System.out.println(headerTitle + " is PASS");
		}
		else
		{
			System.out.println(headerTitle + " is FAIL");
		}
		
		driver.quit();
		
		/*
		WebElement radio_button = driver.findElement(By.xpath("(//input[@type='radio'])[2]"));
		boolean status = radio_button.isDisplayed();
		
		if(status==false)
		{
			radio_button.click();
		}
		
		//WebElement ele = driver.findElement(By.name("assigned_user_id"));
		
		*/

	}

}
