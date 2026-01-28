package com.veenarecordsinc.pageobjects;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import com.veenarecordsinc.AbstractComponents.AbstractComponents;

public class LandingPage extends AbstractComponents {
	WebDriver driver;
	
	public LandingPage(WebDriver driver)
	{
		super(driver);
		this.driver = driver;
		PageFactory.initElements(driver, this);
	}
	
	//WebElement userEmails = driver.findElement(By.id("userEmail"));
	@FindBy(id="userEmail")
	WebElement useremail ;
	
	//WebElement password = driver.findElement(By.id("userPassword"));
	@FindBy(id="userPassword")
	WebElement passwordEle ;
	
	//WebElement btnClick = driver.findElement(By.id("login"));
	@FindBy(id="login")
	WebElement submit ;
	
	//div[@class='ng-tns-c4-6 ng-star-inserted ng-trigger ng-trigger-flyInOut ngx-toastr toast-error']
	//@FindBy(css = "[class*='flyInOut']")
	//WebElement errorMessage;
	
	//By errorMessage = By.cssSelector("[class* ='flyInOut']");
	By errorMessage = By.cssSelector("[class*='flyInOut']");
	
	// Creating Action method for PageFactory web Element to implement Logic to send the data
	public ProductCatalogue loginApplication(String email, String password)
	{
		useremail.sendKeys(email);
		passwordEle.sendKeys(password);
		submit.click();
		ProductCatalogue productCatalogue = new ProductCatalogue(driver);
		return productCatalogue;
		
	}
	
	
	public String getErrorMessage()
	{
		waitForWebElementToAppear(errorMessage);
		return driver.findElement(errorMessage).getText();
		
	}
	
	// defining the method for hitting th url
	public void goTO()
	{
		driver.get("https://rahulshettyacademy.com/client");
	}
	
}


