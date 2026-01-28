package com.veenarecordsinc.pageobjects;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;

import com.veenarecordsinc.AbstractComponents.AbstractComponents;

public class ProductCatalogue extends AbstractComponents {
	
	WebDriver driver;
	
	public ProductCatalogue(WebDriver driver)
	{
		super(driver);
		// initialization
		this.driver = driver;
		PageFactory.initElements(driver, this);
	}
	
	
	// Creatig pageFactory element for the WebDriverWait
	//List<WebElement> products = driver.findElements(By.cssSelector(".mb-3"));
	@FindBy(css= ".mb-3")
	List<WebElement> products;
	
	@FindBy(css= ".ng-animating")
	WebElement spinner;
	
	By productsBy = By.cssSelector(".mb-3");
	By addToCart = By.cssSelector("div[class='card-body'] button:last-of-type");
	By toastMessage = By.cssSelector("#toast-container");
	
	// Action Method for explicit wait and to get the product List inside a variable
	public List<WebElement> getProductList()
	{
		waitForTheElementToAppear(productsBy);
		return products;
	}
	
	// Action method 
	public WebElement getProductByName(String productName)
	{
		WebElement prod = getProductList().stream().filter(product -> product.findElement(By.cssSelector("b")).getText().equals(productName)).findFirst().orElse(null);
		return prod;
	}
	
	// Action methd to add the product to the cart
	public void addProductToCart(String productName)     
	{
		WebElement prod = getProductByName(productName);
		WebElement addToCartButton = prod.findElement(addToCart);
		org.openqa.selenium.JavascriptExecutor js = (org.openqa.selenium.JavascriptExecutor) driver;
	    js.executeScript("arguments[0].click();", addToCartButton);
		waitForTheElementToAppear(toastMessage);
		waitForTheElementToDisappear(spinner);
				
	}
	
}
