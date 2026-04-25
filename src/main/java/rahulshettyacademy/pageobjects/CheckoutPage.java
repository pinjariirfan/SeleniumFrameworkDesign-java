package rahulshettyacademy.pageobjects;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import org.openqa.selenium.support.ui.WebDriverWait;
import org.openqa.selenium.support.ui.ExpectedConditions;
import java.time.Duration;

import rahulshettyacademy.AbstractComponents.AbstractComponent;

public class CheckoutPage extends AbstractComponent {
	WebDriver driver;

	public CheckoutPage(WebDriver driver) {
		super(driver);
		this.driver = driver;
		PageFactory.initElements(driver, this);
	}
	@FindBy(css=".action__submit")
	WebElement submit;
	
	@FindBy(css="[placeholder='Select Country']")
	WebElement Country;
	
	@FindBy(css=".ta-results button:nth-of-type(2)")
	WebElement selectCountry;
	
	By results = By.cssSelector(".ta-results");
	
	
	public void selectCountry(String countryName) {
	    scrollIntoView(Country);
	    for (int i = 0; i < 3; i++) {
	        Country.clear();
	        Country.sendKeys(countryName);
	        try {
	            WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(5));
	            wait.until(ExpectedConditions.visibilityOfElementLocated(results));
	            break;
	        } catch (Exception e) {
	            System.out.println("Retry " + (i+1) + ": .ta-results not visible yet");
	        }
	    }
	    ((JavascriptExecutor) driver).executeScript("arguments[0].click();", selectCountry);
	}

	public ConfirmationPage submitOrder() {
	    ((JavascriptExecutor) driver).executeScript("arguments[0].click();", submit);
	    return new ConfirmationPage(driver);
	}
}
