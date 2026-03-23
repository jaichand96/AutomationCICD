package lpa.pageobjects;

import java.util.List;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import lpa.abstractcomponents.AbstractComponents;

public class OrderPage extends AbstractComponents {
	WebDriver driver;
	
	@FindBy(css = ".totalRow button")
	WebElement checkoutElem;
	
	@FindBy(xpath = "//tr/td[2]")
	private List<WebElement> productNames;

	public OrderPage(WebDriver driver) {
		super(driver);
		this.driver = driver;
		PageFactory.initElements(driver, this);
	}

	
	public Boolean verifyOrderDisplay(String productName) {
		Boolean match = productNames.stream().anyMatch(cartProduct -> cartProduct.getText().equalsIgnoreCase(productName));
		return match;
	}
	

}
