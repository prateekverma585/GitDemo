package com.veenarecordsinc.tests;

import java.io.File;
import java.io.IOException;

import java.time.Duration;
import java.util.HashMap;
import java.util.List;
import java.util.stream.Stream;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import com.veenarecordsinc.TestComponents.BaseTest;
import com.veenarecordsinc.pageobjects.CartPage;
import com.veenarecordsinc.pageobjects.CheckoutPage;
import com.veenarecordsinc.pageobjects.ConfirmationPage;
import com.veenarecordsinc.pageobjects.LandingPage;
import com.veenarecordsinc.pageobjects.OrderPage;
import com.veenarecordsinc.pageobjects.ProductCatalogue;

import io.github.bonigarcia.wdm.WebDriverManager;

public class SubmitOrderTest_Final extends BaseTest{
	String productName = "ZARA COAT 3";
		
		@Test(dataProvider= "getData", groups= {"Purchase"})
		public void submitOrder(HashMap<String,String> input) throws IOException
		{
		
		//LandingPage landingPage = launchApplication();
		ProductCatalogue productCatalogue= landingPage.loginApplication(input.get("email"), input.get("password"));
		WebDriverWait wait = new WebDriverWait(getDriver(), Duration.ofSeconds(8));
		
		List<WebElement>products = productCatalogue.getProductList();
		productCatalogue.addProductToCart(input.get("product"));
		
		CartPage cartPage = productCatalogue.goTocartPage(); 		
		Boolean match = cartPage.VerifyProductDisplay(input.get("product"));
		Assert.assertTrue(match);	
		
		CheckoutPage checkoutPage = cartPage.goToCheckout();
		checkoutPage.selectcountry("india");
		ConfirmationPage confirmationPage = checkoutPage.submitOrder();
		
		String captureMessage = getDriver().findElement(By.cssSelector(".hero-primary")).getText();
		Assert.assertTrue(captureMessage.equalsIgnoreCase("Thankyou for the order."));
		
		
	}
		
		@Test(dependsOnMethods={"submitOrder"})
		public void OrderHistoryTest()
		{
			ProductCatalogue productCatalogue= landingPage.loginApplication("veenarecordsinc@gmail.com", "SitaramHanuman@123");
			OrderPage orderPage = productCatalogue.goToOrderPage();
			Assert.assertTrue(orderPage.VerifyOrderDisplay(productName));
		}
		
		/*@DataProvider
		//public Object[][] getData()
		{
			return new Object[][] {{"veenarecordsinc@gmail.com","SitaramHanuman@123","ZARA COAT 3"},{"prateekverma@gmail.com","IamKing@123","ADIDAS ORIGINAL"}};
		}
		*/
		
	
		
		
		@DataProvider
		public Object[][] getData() throws IOException
		{
			/*HashMap<String,String> map = new HashMap<String, String>();
			map.put("email", "veenarecordsinc@gmail.com");
			map.put("password", "SitaramHanuman@123");
			map.put("product", "ZARA COAT 3");
			
			HashMap<String,String> map1 = new HashMap<String, String>();
			map1.put("email", "prateekverma@gmail.com");
			map1.put("password", "IamKing@123");
			map1.put("product", "ADIDAS ORIGINAL");
			*/
			List<HashMap<String,String>> data = getJsonDataToMap(System.getProperty("user.dir")+ "\\src\\test\\java\\com\\veenarecordsinc\\Data\\PurchaseOrder.json");
			return new Object[][] { 
		        new Object[] { data.get(0) }, 
		        new Object[] { data.get(1) } 
		    };
		    
		    
		}
		
}
