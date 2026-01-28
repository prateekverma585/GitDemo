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

import com.veenarecordsinc.pageobjects.LandingPage;

import io.github.bonigarcia.wdm.WebDriverManager;

public class StandAloneTest {

	public static void main(String[] args) {
		
		ChromeOptions options = new ChromeOptions();
		options.addArguments("--start-maximized","-disable-notifications","--incognito");
		options.setAcceptInsecureCerts(true);
		
		String productName = "ZARA COAT 3";
		WebDriverManager.chromedriver().setup();
		WebDriver driver = new ChromeDriver(options);
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.get("https://rahulshettyacademy.com/client");
		
		//Defining an object to catch the "driver" in the LandingPage.java
		LandingPage landingPage = new LandingPage(driver);
		
		// Landing page Details
		driver.findElement(By.id("userEmail")).sendKeys("veenarecordsinc@gmail.com");
		driver.findElement(By.id("userPassword")).sendKeys("SitaramHanuman@123");
		driver.findElement(By.id("login")).click();
		
		// Defining explicit wait globally 
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(8));
		
		wait.until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector(".mb-3")));
		List<WebElement> products = driver.findElements(By.cssSelector(".mb-3"));
		WebElement prod = products.stream().filter(product -> product.findElement(By.cssSelector("b")).getText().equals(productName)).findFirst().orElse(null);
		prod.findElement(By.cssSelector("div[class='card-body'] button:last-of-type")).click();
		
		
		// Applying expilit wait before checking the cart
		wait.until(ExpectedConditions.visibilityOfAllElementsLocatedBy(By.cssSelector("#toast-container"))); // this is the locator to wait until, which will be 
		//visible on the screen once user click "add to cart" : A message : "Product Added to cart" will be displayed we have to wait till then.
		
		//ng-animating [locator for the page loading], we need to wait until this page loading gets over before clicking add to cart
		wait.until(ExpectedConditions.invisibilityOf(driver.findElement(By.cssSelector(".ng-animating"))));
		
		// Click on card button
		driver.findElement(By.cssSelector("[routerlink*='cart']")).click();		
		
		// Verrifying the item in the cart with streams and checkout
		List<WebElement> cartProducts = driver.findElements(By.cssSelector(".cartSection h3"));
		Boolean match = cartProducts.stream().anyMatch(cartProduct-> cartProduct.getText().equalsIgnoreCase(productName));
		Assert.assertTrue(match);
	
		
		wait.until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector(".heading.cf h1")));
		
		driver.findElement(By.cssSelector(".totalRow button")).click();
		driver.findElement(By.cssSelector(".form-group ")).click();
		
		Actions act = new Actions(driver);
		act.sendKeys(driver.findElement(By.cssSelector("[placeholder='Select Country']")), "india").build().perform();
		
		wait.until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector(".ta-results")));
		driver.findElement(By.xpath("(//button[contains(@class,'ta-item')])[2]")).click();
		driver.findElement(By.cssSelector(".action__submit")).click();
		
		String captureMessage = driver.findElement(By.cssSelector(".hero-primary")).getText();
		Assert.assertTrue(captureMessage.equalsIgnoreCase("Thankyou for the order."));
		
		driver.close();
	}

}
