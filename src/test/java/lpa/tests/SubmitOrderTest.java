package lpa.tests;

import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import org.testng.AssertJUnit;

import lpa.pageobjects.CartPage;
import lpa.pageobjects.CheckoutPage;
import lpa.pageobjects.ConfirmationPage;
import lpa.pageobjects.LandingPage;
import lpa.pageobjects.OrderPage;
import lpa.pageobjects.ProductCatalogue;
import lpa.testcomponents.BaseTest;

import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.Test;

import java.io.File;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.time.Duration;
import java.util.HashMap;
import java.util.List;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

public class SubmitOrderTest extends BaseTest {
	String productName = "ADIDAS ORIGINAL";

	@Test(dataProvider = "getData",groups = {"purchase"})
	public void submitOrder(HashMap<String,String> input) throws IOException, InterruptedException {

		ProductCatalogue productCatalogue = landingPage.LoginApplication(input.get("email"), input.get("password"));

		List<WebElement> products = productCatalogue.getProductList();
		productCatalogue.addProductToCart(input.get("product"));
		
		CartPage cartPage = productCatalogue.goToCartPage();
		Boolean match = cartPage.verifyProductDisplay(input.get("product"));
		Assert.assertTrue(match);
		CheckoutPage checkoutPage = cartPage.goToCheckOut();
		checkoutPage.selectCountry("india");
		ConfirmationPage confirmationPage = checkoutPage.submitOrder();
		
		String confirmMessage = confirmationPage.getConfirmationMessage();
		Assert.assertTrue(confirmMessage.equalsIgnoreCase("THANKYOU FOR THE ORDER."));

//		driver.findElement(By.cssSelector(".form-group input")).sendKeys("IND");
//		wait.until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector("span[class='ng-star-inserted']")));
//		List<WebElement> options = driver.findElements(By.cssSelector("span[class='ng-star-inserted']"));
//		for(WebElement option :options) {
//			if(option.getText().equalsIgnoreCase("India")) {
//				option.click();
//				break;
//			}
//		}		
	}
	
	@Test(dependsOnMethods = "submitOrder")
	public void OrderHistory() {
		//ADIDAS ORIGINAL
		ProductCatalogue productCatalogue = landingPage.LoginApplication("lpa@gmail.com", "Lpa@09876");
		OrderPage orderPage = productCatalogue.goToOrderPage();
		Assert.assertTrue(orderPage.verifyOrderDisplay(productName));
		
	}
	
	
	
	@DataProvider
	public Object[][] getData() throws IOException {
		
		List<HashMap<String,String>> data = getJasonDataToMap(System.getProperty("user.dir") + 
				"\\src\\test\\java\\lpa\\data\\PurchaseOrder.json");
		return new Object[][] {{data.get(0)},{data.get(1)}};
	}

	
	
//	HashMap<String, String> map = new HashMap<String, String>();
//	map.put("email", "lpa@gmail.com");
//	map.put("password", "Lpa@09876");
//	map.put("product", "ADIDAS ORIGINAL");
//	
//	HashMap<String, String> map1 = new HashMap<String, String>();
//	map1.put("email", "jackhugh@gmail.com");
//	map1.put("password", "Jack@0987");
//	map1.put("product", "ZARA COAT 3");
//	return new Object[][] {{map},{map1}};
	
//		@DataProvider
//		public Object[][] getData() {
//		return new Object[][] {{"lpa@gmail.com","Lpa@09876","ADIDAS ORIGINAL"},{"jackhugh@gmail.com","Jack@0987","ZARA COAT 3"}};
//
//	}
	
}
