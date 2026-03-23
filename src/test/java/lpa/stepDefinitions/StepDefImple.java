package lpa.stepDefinitions;

import java.io.IOException;
import java.util.List;

import org.openqa.selenium.WebElement;
import org.testng.Assert;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import lpa.pageobjects.CartPage;
import lpa.pageobjects.CheckoutPage;
import lpa.pageobjects.ConfirmationPage;
import lpa.pageobjects.LandingPage;
import lpa.pageobjects.ProductCatalogue;
import lpa.testcomponents.BaseTest;

public class StepDefImple extends BaseTest{
	public LandingPage landingPage;
	public ProductCatalogue productCatalogue;
	public ConfirmationPage confirmationPage;
	
	
	
	@Given("I landed on Ecommerce Page")
	public void I_landed_on_Ecommerce_Page() throws IOException {
		landingPage = launchApplication();
		
	}
	
	//regular expression or regex to pass the args
	@Given("^Logged in with username (.+) and password (.+)$")  
	public void logged_in_with_username_and_password(String username, String password) {
		productCatalogue = landingPage.LoginApplication(username, password);
		
	}
	
	@When("^I added product (.+) to the cart$") 
	public void i_added_product_to_cart(String productName) throws InterruptedException {
		List<WebElement> products = productCatalogue.getProductList();
		productCatalogue.addProductToCart(productName);
		
	}
	
	@When("^Checkout (.+) and submit the order$")
	public void checkout_and_submit_the_order(String productName) {
		
		CartPage cartPage = productCatalogue.goToCartPage();
//		Boolean match = cartPage.verifyProductDisplay(productName);
//		Assert.assertTrue(match);
		CheckoutPage checkoutPage = cartPage.goToCheckOut();
		checkoutPage.selectCountry("india");
		confirmationPage = checkoutPage.submitOrder();
	}
	
	@Then ("{string} message is displayed on the confirmation page")
	public void message_is_displayed_on_the_confirmation_page(String string) {
		String confirmMessage = confirmationPage.getConfirmationMessage();
		Assert.assertTrue(confirmMessage.equalsIgnoreCase(string));
		driver.close();
	
	}
	
	@Then ("{string} message is displayed")
	public void message_is_displayed(String string1) {
		Assert.assertEquals(string1, landingPage.getErrorMessage());
		driver.close();
	}
	
	

}
