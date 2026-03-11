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

public class MyCart extends AbstractComponent{
	
	WebDriver driver;
	
	public MyCart(WebDriver driver) 
	{
		//initialization
		super(driver);
		this.driver=driver;
		PageFactory.initElements(driver, this);
	}
	//driver.findElement(By.xpath("//button[@routerlink='/dashboard/cart']")).click();
	//List<WebElement> cartItems = driver.findElements(By.xpath("//div[@class='cartSection']/h3"));
	//driver.findElement(By.xpath("//button[text()='Checkout']")).click();
	
	@FindBy(xpath="//div[@class='cartSection']/h3")
	List<WebElement> cartItems;
	
	@FindBy(xpath="//button[text()='Checkout']")
	WebElement checkOut;
	
	public Boolean verifyItemList(String productName) {
		Boolean match = cartItems.stream().anyMatch(item->item.getText().equalsIgnoreCase(productName));
		return match;	
	}
	public CustomerInfo checkOutPaget() {
		checkOut.click();
		CustomerInfo placeOrder = new CustomerInfo(driver);
		return placeOrder;
	}
}
