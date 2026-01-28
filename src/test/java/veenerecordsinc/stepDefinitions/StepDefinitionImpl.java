package veenerecordsinc.stepDefinitions;

import java.io.IOException;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.testng.Assert;

import com.veenarecordsinc.TestComponents.BaseTest;
import com.veenarecordsinc.pageobjects.CartPage;
import com.veenarecordsinc.pageobjects.CheckoutPage;
import com.veenarecordsinc.pageobjects.ConfirmationPage;
import com.veenarecordsinc.pageobjects.LandingPage;
import com.veenarecordsinc.pageobjects.ProductCatalogue;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class StepDefinitionImpl extends BaseTest{
	
	public LandingPage landingPage;
	public ProductCatalogue productCatalogue;
	public ConfirmationPage confirmationPage;
	
	@Given("I landed on ECommerce page")
	public void I_landed_on_ECommerce_page() throws IOException
	{
		landingPage = launchApplication();
	}
	
	@Given("^Logged in with username (.+) and password (.+)$")
	public void Logged_in_with_username_and_password(String username, String password)
	{
		productCatalogue= landingPage.loginApplication(username,password);
	}
	

	@When("^I add a product (.+) from the cart$")
	public void I_add_a_product_from_the_cart(String productName)
	{
		List<WebElement>products = productCatalogue.getProductList();
		productCatalogue.addProductToCart(productName);
	}
	
	@When("^Checkout (.+) and submit the order$")
	public void Checkout_and_submit_the_order(String order)
	{
		CartPage cartPage = productCatalogue.goTocartPage(); 		
		Boolean match = cartPage.VerifyProductDisplay(order);
		Assert.assertTrue(match);	
		
		CheckoutPage checkoutPage = cartPage.goToCheckout();
		checkoutPage.selectcountry("india");
		confirmationPage = checkoutPage.submitOrder();
	}
	
	@Then("{string} message is displayed on ConfirmationPage")
	public void message_displayed_confirmationPage(String string)
	{
		String captureMessage = getDriver().findElement(By.cssSelector(".hero-primary")).getText();
		Assert.assertTrue(captureMessage.equalsIgnoreCase(string));
		
	}
	
	@Then("{string} message is displayed")
	public void something_message_is_displayed(String  strArg1)
	{
		Assert.assertEquals("Incorrect email or password.", landingPage.getErrorMessage());
	}
	
}
