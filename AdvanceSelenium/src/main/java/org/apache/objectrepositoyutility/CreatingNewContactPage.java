package org.apache.objectrepositoyutility;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class CreatingNewContactPage 
{
	@FindBy(name="lastname")
	private WebElement lastName;
	
	public WebElement getLastName() {
		return lastName;
	}

	public WebElement getActOrgName() {
		return actOrgName;
	}

	public WebElement getSaveButton() {
		return saveButton;
	}

	@FindBy(xpath="//img[@title='Create Contact...']")
	private WebElement actOrgName;
	
	public CreatingNewContactPage(WebDriver driver) {
		PageFactory.initElements(driver, this);
		// TODO Auto-generated constructor stub
	}

	@FindBy(xpath="//input[@title=\\\"Save [Alt+S]\\\"]")
	private WebElement saveButton;

}
