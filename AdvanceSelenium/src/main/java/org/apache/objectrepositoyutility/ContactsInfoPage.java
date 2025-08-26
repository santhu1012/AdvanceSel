package org.apache.objectrepositoyutility;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class ContactsInfoPage 
{
	@FindBy(id="dtlview_Last Name")
	private WebElement actLastName;
	
	public ContactsInfoPage(WebDriver driver) 
	{
		// TODO Auto-generated constructor stub
		
		PageFactory.initElements(driver, this);
	}

	public WebElement getActLastName() {
		return actLastName;
	}
	
	

}
