package PageObjects;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.testng.Assert;

import AbstractComponents.AbstractComponent;

public class MyOrder extends AbstractComponent{
	
	WebDriver driver;
	
	public MyOrder(WebDriver driver) 
	{
		//initialization
		super(driver);
		this.driver=driver;
		PageFactory.initElements(driver, this);
	}
	//driver.findElement(By.xpath("//button[@routerlink='/dashboard/cart']")).click();
	//List<WebElement> cartItems = driver.findElements(By.xpath("//div[@class='cartSection']/h3"));
	//driver.findElement(By.xpath("//button[text()='Checkout']")).click();
	
	@FindBy(xpath="//tr//td[2]")
	List<WebElement> orderItems;
	
	@FindBy(xpath="//button[text()='Checkout']")
	WebElement checkOut;
	
	public Boolean verifyOrderList(String productName) {
		Boolean match = orderItems.stream().anyMatch(item->item.getText().equalsIgnoreCase(productName));
		return match;	
	}
	
}
