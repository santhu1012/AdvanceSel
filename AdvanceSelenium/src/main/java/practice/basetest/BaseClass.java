package practice.basetest;

import java.sql.SQLException;
import java.util.HashMap;
import java.util.Map;

import org.apache.maven.genericfileutility.ExcelUtility;
import org.apache.maven.genericfileutility.FileUtility;
import org.apache.maven.webdriverutility.JavaUtility;
import org.apache.maven.webdriverutility.UtilityClassObject;
import org.apache.maven.webdriverutility.WebDriverUtility;
import org.apache.mavendatabaseutility.DataBaseUtility;
import org.apache.objectrepositoyutility.HomePage;
import org.apache.objectrepositoyutility.LoginPage;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeSuite;
import org.testng.annotations.Parameters;

import com.aventstack.extentreports.reporter.ExtentSparkReporter;

public class BaseClass 
{
	
	
	public ExcelUtility eLib = new ExcelUtility();
	public JavaUtility jLib = new JavaUtility();
	public WebDriverUtility wLib = new WebDriverUtility();
	public FileUtility fLib = new FileUtility();
	public DataBaseUtility dbLib = new DataBaseUtility();
	public WebDriver driver = null;
	public static  WebDriver sdriver = null;
	//public ExtentSparkReporter spark;

	@BeforeSuite(groups= {"smokeTest","regressionTest"})
	public void configBS() throws SQLException
	{
		System.out.println("====Connec to DB,Reportconfig===");
		dbLib.getDbconnection();
	}

//	@Parameters("BROWSER")
	@BeforeClass(groups= {"smokeTest","regressionTest"})
	public void configBC() throws Throwable {
		System.out.println("====Launch the BROWSER====");
		String BROWSER = fLib.getDataFromPropertiesFile("browser");
		final Map<String, Object> chromePrefs = new HashMap<String, Object>();
		chromePrefs.put("credentials_enable_service",false);
		chromePrefs.put("profile.password_manager_enabled",false);
		chromePrefs.put("profile.password_manager_leak_detection",false);
		ChromeOptions chromeOptions = new ChromeOptions();
		chromeOptions.setExperimentalOption("prefs",chromePrefs);

		
		if (BROWSER.equals("chrome")) {
			driver = new ChromeDriver(chromeOptions);
		} else if (BROWSER.equals("firefox")) {
			driver = new FirefoxDriver();
		} else if (BROWSER.equals("edge")) {
			driver = new EdgeDriver();
		} else {
			driver = new ChromeDriver();
		}
		sdriver = driver;
		UtilityClassObject.setDriver(driver);
		
		driver.manage().window().maximize();
	}

	@BeforeMethod(groups= {"smokeTest","regressionTest"})
	public void configBM() throws Throwable 
	{
		System.out.println("====Login to App=====");
		LoginPage lp = new LoginPage(driver);
		String URL = fLib.getDataFromPropertiesFile("url");
		String USERNAME = fLib.getDataFromPropertiesFile("username");
		String PASSWORD = fLib.getDataFromPropertiesFile("password");
		lp.loginToapp(URL, USERNAME, PASSWORD);
		
	}

	@AfterMethod(groups= {"smokeTest","regressionTest"})
	public void configAM() 
	{
		System.out.println("==== Logout of App====");
		HomePage hp = new HomePage(driver);
		hp.logout();
	}

	@AfterClass(groups= {"smokeTest","regressionTest"})
	public void configAC() 
	{
		System.out.println("=====close the browser======");
		driver.quit();
		
	}

	@AfterSuite(groups= {"smokeTest","regressionTest"})
	public void configAS()
	{
		System.out.println("===Close DB ,Report BAck up===");
		dbLib.closeDBconnection();
	}

}
