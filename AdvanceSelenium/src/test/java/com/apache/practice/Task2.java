package com.apache.practice;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Task2 
{

	public static void main(String[] args) throws Throwable 
	{
		// TODO Auto-generated method stub
		
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(25));

        driver.get("https://www.google.com");
        
        
        driver.findElement(By.xpath("//a[@aria-label='Google apps']")).click();
        Thread.sleep(3000);
        
        
        driver.close();
        

	}

}
