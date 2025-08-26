package practice.contactTest;

import java.io.IOException;

import org.apache.listenerutility.ListImpClass;
import org.apache.maven.webdriverutility.UtilityClassObject;
import org.apache.objectrepositoyutility.ContactPage;
import org.apache.objectrepositoyutility.HomePage;
import org.openqa.selenium.By;
import org.testng.annotations.Test;

import com.aventstack.extentreports.Status;

import  practice.basetest.BaseClass;

public class CreateContactTest extends BaseClass {

	@Test(groups = "smokeTest")
	public void createContact() throws IOException, Throwable 
	{

		UtilityClassObject.getTest().log(Status.INFO, "read daa from Excel");
		// Read testscript data from excel file
		String lastName = eLib.getDataFromExcel("contact", 1, 2) + jLib.getRandomNumber();

		/*
		 * FileInputStream fis1 = new
		 * FileInputStream("C:\\Users\\user\\Desktop\\data\\testscriptdata.xlsx");
		 * Workbook wb = WorkbookFactory.create(fis1); Sheet sh =
		 * wb.getSheet("contact"); Row row = sh.getRow(1); String lastName =
		 * row.getCell(2).toString() + randomInt;
		 */

		

		
		// Step 2: navigate to Contact module
		UtilityClassObject.getTest().log(Status.INFO, "navigate to contact page");
		HomePage hp = new HomePage(driver);
		hp.getContactlnk().click();

		// Step 3: click on "Create Contact" Button

		//ContactPage cp = new ContactPage(driver);
	//	cp.getCreateNewOrgBtn(lastName);
		
		// step 2:navigate to contacts module
		driver.findElement(By.linkText("Contacts")).click();

		// step 3: click on "create organizaton" button
		driver.findElement(By.xpath("//img[@title='Create Contact...']")).click();

		// step 4:enter all the details & create new Organization
		driver.findElement(By.name("lastname")).sendKeys(lastName);
		driver.findElement(By.xpath("//input[@title=\"Save [Alt+S]\"]")).click();

		// verify Header orgName info Expected Result
		String actLastName = driver.findElement(By.id("dtlview_Last Name")).getText();
		if (actLastName.equals(lastName)) {
			System.out.println(lastName + "information is created==PASS");
		} else {
			System.out.println(lastName + "information is not created==FAIL");
		}

	}

	@Test(groups="regressionTest")
	public void createContactWithSupportDateTest() throws Throwable 
	{

		// Read testscript data from excel file
		String lastName = eLib.getDataFromExcel("contact", 4, 2) + jLib.getRandomNumber();
		/*
		 * FileInputStream fis1 = new
		 * FileInputStream("C:\\Users\\user\\Desktop\\data\\testscriptdata.xlsx");
		 * Workbook wb = WorkbookFactory.create(fis1); Sheet sh =
		 * wb.getSheet("contact"); Row row = sh.getRow(4); String lastName =
		 * row.getCell(2).toString() + randomInt;
		 * 
		 */

		

		wLib.waitForPageToLoad(driver);
		// driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));

		
		// step 2:navigate to contacts module
		driver.findElement(By.linkText("Contacts")).click();

		// step 3: click on "create organizaton" button
		driver.findElement(By.xpath("//img[@title='Create Contact...']")).click();

		// step 4 : enter all the details & create new organization
		String startDate = jLib.getSystemDateYYYYDDMM();
		String endDate = jLib.getRequiredDateYYYYDDMM(30);
		// System.out.println(dateRequires);
		driver.findElement(By.name("lastname")).sendKeys(lastName);

		driver.findElement(By.name("support_start_date")).clear();
		driver.findElement(By.name("support_start_date")).sendKeys(startDate);

		driver.findElement(By.name("support_end_date")).clear();
		driver.findElement(By.name("support_end_date")).sendKeys(endDate);

		driver.findElement(By.xpath("//input[@title=\"Save [Alt+S]\"]")).click();

		

		// verify Header orgName info Expected Result
		String actStartDate = driver.findElement(By.id("dtlview_Support Start Date")).getText();
		if (actStartDate.equals(startDate)) {
			System.out.println(startDate + "information is created==PASS");
		} else {
			System.out.println(startDate + "information is not created==FAIL");
		}

		String actendDate = driver.findElement(By.id("dtlview_Support End Date")).getText();
		if (actendDate.equals(endDate)) {
			System.out.println(endDate + "information is created==PASS");
		} else {
			System.out.println(endDate + "information is not created==FAIL");
		}

	}

	@Test
	public void createContactWithOrgTest() throws Throwable {
		// Read testscript data from excel file
		String orgName = eLib.getDataFromExcel("contact", 7, 2) + jLib.getRandomNumber();
		String contactLastName = eLib.getDataFromExcel("contact", 7, 3) + jLib.getRandomNumber();

		/*
		 * FileInputStream fis1 = new
		 * FileInputStream("C:\\Users\\user\\Desktop\\data\\testscriptdata.xlsx");
		 * Workbook wb = WorkbookFactory.create(fis1); Sheet sh =
		 * wb.getSheet("contact"); Row row = sh.getRow(7); String orgName =
		 * row.getCell(2).toString() + randomInt; String contactLastName =
		 * row.getCell(3).getStringCellValue();
		 * 
		 */

		

		wLib.waitForPageToLoad(driver);

		

		

		// step 2:navigate to organization module
		driver.findElement(By.linkText("Organizations")).click();

		// step 3: click on "create organizaton" button
		driver.findElement(By.xpath("//img[@title=\"Create Organization...\"]")).click();

		// step 4:enter all the details & create new Organization
		driver.findElement(By.name("accountname")).sendKeys(orgName);
		driver.findElement(By.xpath("//input[@title=\"Save [Alt+S]\"]")).click();

		// Verify Header msg Expeted Result
		String headerInfo = driver.findElement(By.xpath("//span[@class='dvHeaderText']")).getText();
		if (headerInfo.contains(orgName)) {
			System.out.println(orgName + "is created==PASS");
		} else {
			System.out.println(orgName + "is not created==FAIL");
		}

		// step 5:navigate to contacts module
		driver.findElement(By.linkText("Contacts")).click();

		// step 6: click on "create organizaton" button
		driver.findElement(By.xpath("//img[@title='Create Contact...']")).click();

		// step 7:enter all the details & create new Organization
		driver.findElement(By.name("lastname")).sendKeys(contactLastName);

		driver.findElement(By.xpath("//input[@name='account_name']/following-sibling::img")).click();

		// switch to Child window
		wLib.switchToTabOnURL(driver, "module=Accounts");

		driver.findElement(By.name("search_text")).sendKeys(orgName);
		driver.findElement(By.name("search")).click();
		driver.findElement(By.xpath("//a[text()='" + orgName + "']")).click();

		// switch to parent window
		wLib.switchToTabOnURL(driver, "Contacts&action");

		driver.findElement(By.xpath("//input[@title='Save [Alt+S]']")).click();

		// Verify Header msg Expeted Result
		headerInfo = driver.findElement(By.xpath("//span[@class='dvHeaderText']")).getText();
		if (headerInfo.contains(contactLastName)) {
			System.out.println(contactLastName + "is created==PASS");
		} else {
			System.out.println(contactLastName + "is not created==FAIL");
		}

		// verify header orgName info Expected Result

		String actOrgName = driver.findElement(By.id("mouseArea_Organization Name")).getText();
		if (actOrgName.trim().equals(orgName)) {
			System.out.println(orgName + "information is created==PASS");
		} else {
			System.out.println(orgName + " information is not created==FAIL");
		}

	}

}
