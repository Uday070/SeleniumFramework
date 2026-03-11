package PageObjects;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.testng.Assert;

import AbstractComponents.AbstractComponent;

public class OrderConfirmation extends AbstractComponent{
	
	WebDriver driver;
	
	public OrderConfirmation(WebDriver driver) 
	{
		//initialization
		super(driver);
		this.driver=driver;
		PageFactory.initElements(driver, this);
	}
	//String confirmMessage = driver.findElement(By.xpath("//h1")).getText();
	//Assert.assertTrue(confirmMessage.equalsIgnoreCase("Thankyou for the order."));
	
	@FindBy(xpath="//h1")
	WebElement confirmMessage;
	
	public void orderConfirmation() {
		String text = confirmMessage.getText();
		Assert.assertTrue(text.equalsIgnoreCase("Thankyou for the order."));
	}
}
