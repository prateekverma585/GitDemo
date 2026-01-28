package com.veenarecordsinc.tests;

import java.io.IOException;
import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.Test;
import com.veenarecordsinc.TestComponents.Retry;
import com.veenarecordsinc.TestComponents.BaseTest;
import com.veenarecordsinc.pageobjects.CartPage;
import com.veenarecordsinc.pageobjects.CheckoutPage;
import com.veenarecordsinc.pageobjects.ConfirmationPage;
import com.veenarecordsinc.pageobjects.ProductCatalogue;

public class ErrorValidations extends BaseTest{

		
		@Test(groups= {"ErrorHandeling"}, retryAnalyzer = Retry.class)
		public void LoginErrorValidation() throws IOException
		{
		String productName = "ZARA COAT 3";
		//LandingPage landingPage = launchApplication();
		landingPage.loginApplication("veenarecordsinc@gmail.co", "SitaramHanuman@12");
		Assert.assertEquals("Incorrect email or password.", landingPage.getErrorMessage());
		
		//div[@class='ng-tns-c4-6 ng-star-inserted ng-trigger ng-trigger-flyInOut ngx-toastr toast-error']
		
	}
		
		

			
			@Test
			public void LoginProductValidation() throws IOException
			{
			String productName = "ZARA COAT 3";
			//LandingPage landingPage = launchApplication();
			ProductCatalogue productCatalogue= landingPage.loginApplication("prateekverma@gmail.com", "IamKing@123");
			WebDriverWait wait = new WebDriverWait(getDriver(), Duration.ofSeconds(8));
			
			List<WebElement>products = productCatalogue.getProductList();
			productCatalogue.addProductToCart(productName);
			
			CartPage cartPage = productCatalogue.goTocartPage(); 		
			Boolean match = cartPage.VerifyProductDisplay("ZARA COAT 33");
			Assert.assertFalse(match);	
			
		}

}
