package lpa.tests;

import org.testng.annotations.Test;
import org.testng.AssertJUnit;

import lpa.pageobjects.CartPage;
import lpa.pageobjects.CheckoutPage;
import lpa.pageobjects.ConfirmationPage;
import lpa.pageobjects.LandingPage;
import lpa.pageobjects.ProductCatalogue;
import lpa.testcomponents.BaseTest;
import lpa.testcomponents.Retry;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.Test;

import java.io.IOException;
import java.util.List;

public class ErrorValidationTest extends BaseTest {

	
	//the below annotation will exclude all the methods and will run only the method following this annotations
	@Test(groups = {"ErrorHandling"}, retryAnalyzer=Retry.class)
	public void LoginErrorValidation() throws IOException, InterruptedException {

		String productName = "ADIDAS ORIGINAL";
		landingPage.LoginApplication("lpa@gmail.com", "Lpa@0987");
		Assert.assertEquals("Incorrect email or password.", landingPage.getErrorMessage());

	}

	@Test
    public void ProductValidation() throws IOException, InterruptedException {
		
		String productName = "ADIDAS ORIGINAL";
		ProductCatalogue productCatalogue = landingPage.LoginApplication("lpa@gmail.com", "Lpa@09876");
		List<WebElement> products = productCatalogue.getProductList();
		productCatalogue.addProductToCart(productName);
		CartPage cartPage = productCatalogue.goToCartPage();
		Boolean match = cartPage.verifyProductDisplay("ADIDAS ORIGINAL");
		Assert.assertTrue(match);
}
}
