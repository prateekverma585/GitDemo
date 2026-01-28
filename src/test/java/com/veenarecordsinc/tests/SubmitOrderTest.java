package com.veenarecordsinc.tests;

import java.time.Duration;
import java.util.List;
import java.util.stream.Stream;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;

import com.veenarecordsinc.pageobjects.CartPage;
import com.veenarecordsinc.pageobjects.CheckoutPage;
import com.veenarecordsinc.pageobjects.ConfirmationPage;
import com.veenarecordsinc.pageobjects.LandingPage;
import com.veenarecordsinc.pageobjects.ProductCatalogue;

import io.github.bonigarcia.wdm.WebDriverManager;

public class SubmitOrderTest {

	public static void main(String[] args) {
		
		ChromeOptions options = new ChromeOptions();
		options.addArguments("--start-maximized","--disable-notifications","--incognito");
		options.setAcceptInsecureCerts(true);
		
		String productName = "ZARA COAT 3";
		WebDriverManager.chromedriver().setup();
		WebDriver driver = new ChromeDriver(options);
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		
		// made a method and this we have already defined in LandingPage
		//driver.get("https://rahulshettyacademy.com/client");
		
		//Defining an object to catch the "driver" in the LandingPage.java
		LandingPage landingPage = new LandingPage(driver);
		
		// Login to the Website
		landingPage.goTO();
		
		//Accceccing the "loginApplication" method created in LandingPage.java
		ProductCatalogue productCatalogue= landingPage.loginApplication("veenarecordsinc@gmail.com", "SitaramHanuman@123");
		
		// Landing page Details
		/*// made a method and this we have already defined in LandingPage
		driver.findElement(By.id("userEmail")).sendKeys("veenarecordsinc@gmail.com");
		driver.findElement(By.id("userPassword")).sendKeys("SitaramHanuman@123");
		driver.findElement(By.id("login")).click();
		*/
		
		// Defining explicit wait globally 
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(8));
		
		//Below commented step is listed under Product Catalogue : Action method getProductList() under ProductCatalogue.java
		//wait.until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector(".mb-3")));
		//List<WebElement> products = driver.findElements(By.cssSelector(".mb-3"));
		
		
		// See public ProductCatalogue loginApplication(String email, String password):: to get rid of object creation
		//ProductCatalogue productCatalogue = new ProductCatalogue(driver);
		List<WebElement>products = productCatalogue.getProductList();
		
		
		// Action method : getProductByName()  under ProductCatalogue.java
		//WebElement prod = products.stream().filter(product -> product.findElement(By.cssSelector("b")).getText().equals(productName)).findFirst().orElse(null);
		
		productCatalogue.addProductToCart(productName);
		// Action method : addProductToCart()  under ProductCatalogue.java
		//prod.findElement(By.cssSelector("div[class='card-body'] button:last-of-type")).click();
		
		
		
		//this is added in Action method : addProductToCart()  under ProductCatalogue.java // waitForTheElementToAppear(toastMessage);
		
		// Applying expilit wait before checking the cart
		//wait.until(ExpectedConditions.visibilityOfAllElementsLocatedBy(By.cssSelector("#toast-container"))); 
		// this is the locator to wait until, which will be 
		//visible on the screen once user click "add to cart" : A message : "Product Added to cart" will be displayed we have to wait till then.
		
		
		//this is added in Action method : addProductToCart()  under ProductCatalogue.java //public void addProductToCart(String productName)
		//ng-animating [locator for the page loading], we need to wait until this page loading gets over before clicking add to cart
		//wait.until(ExpectedConditions.invisibilityOf(driver.findElement(By.cssSelector(".ng-animating"))));
		
		
		// For clicking on the cart button one method :: goTocartPage() is created in the AbstractComponents
		CartPage cartPage = productCatalogue.goTocartPage(); ///See public CartPage goTocartPage():: to get rid of object creation from the main test it's done in the utility only
		// Click on card button
		//driver.findElement(By.cssSelector("[routerlink*='cart']")).click();		
		 
		
		// For clicking on the cart button one method :: VerifyProductDisplay(String productName)
		//See VerifyProductDisplay(String productName):: to get rid of object creation
		//**CartPage cartPage = new CartPage(driver);
		
		
		Boolean match = cartPage.VerifyProductDisplay(productName);
		Assert.assertTrue(match);
		// Verrifying the item in the cart with streams and checkout
		//List<WebElement> cartProducts = driver.findElements(By.cssSelector(".cartSection h3"));
		// match = cartProducts.stream().anyMatch(cartProduct-> cartProduct.getText().equalsIgnoreCase(productName));
		//Assert.assertTrue(match);
	
		
		wait.until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector(".heading.cf h1")));
		
		
		// For Checkout one method has been created in CartPage :: goToCheckout()
		CheckoutPage checkoutPage = cartPage.goToCheckout();
		checkoutPage.selectcountry("india");
		ConfirmationPage confirmationPage = checkoutPage.submitOrder();
		
		//driver.findElement(By.cssSelector(".totalRow button")).click();
		
		
		
		
		// Below code is covered in the Chackoutpage ::public void selectCountry(String countryName)
		/*	
		Actions act = new Actions(driver);
		act.sendKeys(driver.findElement(By.cssSelector("[placeholder='Select Country']")), "india").build().perform();
		wait.until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector(".ta-results")));
		driver.findElement(By.xpath("(//button[contains(@class,'ta-item')])[2]")).click();
		*/
		
		// this code is covered in :: public ConfirmationPage submitOrder()
		
	
		
		// Confirmation Page:: 
		String captureMessage = driver.findElement(By.cssSelector(".hero-primary")).getText();
		Assert.assertTrue(captureMessage.equalsIgnoreCase("Thankyou for the order."));
		
		driver.close();
	}

}
