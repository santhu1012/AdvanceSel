package org.apache.maven.basics;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class Flipkart {

	public static void main(String[] args) throws InterruptedException 
	{
		// TODO Auto-generated method stub
		
		
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.flipkart.com/");
		WebElement fashion = driver.findElement(By.xpath("//span[text()='Fashion']/../.."));
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
		Actions act = new Actions(driver);
		
		act.moveToElement(fashion).build().perform();
		
		List<WebElement> elements =  driver.findElements(By.xpath("(//div[@id='toast-ctn')/following-sibling::div)[1]/dviv[1]//a"));
		
		for(WebElement ele :elements)
		{
			System.out.println("---"+ele.getText()+"----");
			
			act.moveToElement(ele);
			Thread.sleep(3000);
			
			List<WebElement> elements2 = driver.findElements(By.xpath("(//div[@id='toast-ctn']/following-sibling::div)[1]/div[2]//a"));
			for(WebElement ele2:elements2)
			{
				System.out.println(ele2.getText());
			}
			
			
		}
		

	}

}
