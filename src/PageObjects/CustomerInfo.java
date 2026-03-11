package PageObjects;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;

import AbstractComponents.AbstractComponent;

public class CustomerInfo extends AbstractComponent{
	
	WebDriver driver;
	
	public CustomerInfo(WebDriver driver) 
	{
		//initialization
		super(driver);
		this.driver=driver;
		PageFactory.initElements(driver, this);
	}
	//a.sendKeys(driver.findElement(By.xpath("//input[@placeholder='Select Country']")), "india").build().perform();
	//wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//section[contains(@class,'ta-results')]")));
	//driver.findElement(By.xpath("//span[text()=' India']")).click();
	//wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//a[contains(text(),'Place Order')]")));
	//wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//a[contains(text(),'Place Order')]")));
	//driver.findElement(By.cssSelector(".action__submit")).click();
	
	@FindBy(xpath="//input[@placeholder='Select Country']")
	WebElement country;
	
	@FindBy(xpath="//span[text()=' India']")
	WebElement countryName;
	
	@FindBy(css=".action__submit")
	WebElement submitButton;
	
	By listOfCountries = By.xpath("//section[contains(@class,'ta-results')]");
	By PlaceOrder = By.xpath("//a[contains(text(),'Place Order')]");
	
	public OrderConfirmation orderPlacement(String countryInitials) {
		Actions a = new Actions(driver);
		a.sendKeys(country, countryInitials).build().perform();
		waitForElementToBeVisible(listOfCountries);
		countryName.click();
		scrollElementIntoView(submitButton);
		waitForElementToBeVisible(PlaceOrder);
		waitForElementToBeClickable(PlaceOrder);
		submitButton.click();
		OrderConfirmation confirmation = new OrderConfirmation(driver);
		return confirmation;
	}
}
