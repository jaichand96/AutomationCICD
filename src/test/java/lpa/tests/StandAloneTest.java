package lpa.tests;

import io.github.bonigarcia.wdm.WebDriverManager;
import lpa.pageobjects.LandingPage;

import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

public class StandAloneTest {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		
		String productName = "ADIDAS ORIGINAL";
		WebDriverManager.chromedriver().setup();
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.get("https://rahulshettyacademy.com/client/");
		driver.findElement(By.id("userEmail")).sendKeys("lpa@gmail.com");
		driver.findElement(By.id("userPassword")).sendKeys("Lpa@09876");
		driver.findElement(By.id("login")).click();
		LandingPage landingPage = new LandingPage(driver);
		
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(5));
		wait.until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector(".mb-3")));

		
		List<WebElement> products = driver.findElements(By.cssSelector(".mb-3"));	
		
		WebElement prod = products.stream().filter(product -> 
		product.findElement(By.cssSelector("b")).getText().equals(productName)).findFirst().orElse(null);
		prod.findElement(By.cssSelector(".card-body button:last-of-type")).click();
		
		
		wait.until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector("#toast-container")));
		//ng-animating
		wait.until(ExpectedConditions.invisibilityOf(driver.findElement(By.cssSelector(".ng-animating"))));
		driver.findElement(By.cssSelector("button[routerlink*='cart']")).click();
		
		wait.until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector(".cartSection h3")));
		List <WebElement> cartProducts = driver.findElements(By.cssSelector(".cartSection h3"));
		cartProducts.stream().anyMatch(cartProduct -> cartProduct.getText().equalsIgnoreCase(productName));
		
		
		driver.findElement(By.cssSelector(".totalRow button")).click();
		
//		driver.findElement(By.cssSelector(".form-group input")).sendKeys("IND");
//		wait.until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector("span[class='ng-star-inserted']")));
//		List<WebElement> options = driver.findElements(By.cssSelector("span[class='ng-star-inserted']"));
//		for(WebElement option :options) {
//			if(option.getText().equalsIgnoreCase("India")) {
//				option.click();
//				break;
//			}
//		}
		
		Actions a = new Actions(driver);
		a.sendKeys(driver.findElement(By.cssSelector(".form-group input")), "india").build().perform();
		wait.until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector("span[class='ng-star-inserted']")));
		driver.findElement(By.cssSelector(".ta-item:nth-of-type(2)")).click();	
		driver.findElement(By.cssSelector(".actions a")).click();	
		
		String confirmMessage = driver.findElement(By.cssSelector(".hero-primary")).getText();
		Assert.assertTrue(confirmMessage.equalsIgnoreCase("THANKYOU FOR THE ORDER."));
		driver.close();
		
		
	
		
		
		

	}

}
