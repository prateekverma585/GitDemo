package com.veenarecordsinc.pageobjects;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import com.veenarecordsinc.AbstractComponents.AbstractComponents;

public class ConfirmationPage extends AbstractComponents{
	
	WebDriver driver;
	
	@FindBy(css = ".hero-primary")
	WebElement captureMessage; 

	public ConfirmationPage(WebDriver driver)
	{
		super(driver);
		// initialization
		this.driver = driver;
		PageFactory.initElements(driver, this);
	}

	
	public String getConfirmationMessage()
	{
		return captureMessage.getText();
	}
	
}
