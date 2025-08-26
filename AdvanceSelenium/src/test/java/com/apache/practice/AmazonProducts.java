package com.apache.practice;
 

import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.time.Duration;
import java.util.List;

import org.apache.poi.openxml4j.exceptions.InvalidFormatException;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class AmazonProducts 
{

	public static void main(String[] args) throws Throwable, IOException 
	{
		// TODO Auto-generated method stub
		
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(25));

		driver.get("https://www.amazon.in/");
		
		 // Search for iPhone 15
        driver.findElement(By.id("twotabsearchtextbox")).sendKeys("iPhone 15");
        driver.findElement(By.id("nav-search-submit-button")).click();
        
        List<WebElement> productName = driver.findElements(By.xpath("//h2[@class='a-size-medium a-spacing-none a-color-base a-text-normal']|//span[@class=\"a-price-whole\"]"));
        
        
        for(int i=0;i<productName.size();i++)
        {
        	String name_price = productName.get(i).getText();
        	System.out.println(name_price);
        }
        
        //driver.quit();
        
        FileInputStream fis = new FileInputStream("C:\\Users\\user\\Desktop\\data\\testscriptdata.xlsx");
        
        Workbook wb = WorkbookFactory.create(fis);
        
     
        Sheet sheet = wb.createSheet("iPhone 15 Products");
        Row row = sheet.createRow(1);
        row.createCell(0).setCellValue("Products_price");
      //  row.createCell(1).setCellValue("price");
        
        for(int i=0;i<productName.size();i++)
        {
        	Row row1 = sheet.createRow(i);
        	row1.createCell(0).setCellValue(productName.get(i).getText());
        	
        	
        }
        
        FileOutputStream fos = new FileOutputStream("C:\\Users\\user\\Desktop\\data\\testscriptdata.xlsx");
        wb.write(fos);
        fos.close();
       
        driver.close();
        
        

	}

}
