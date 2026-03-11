package AbstractComponents;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import PageObjects.MyCart;
import PageObjects.MyOrder;

public class AbstractComponent {
	
	WebDriver driver;
	public AbstractComponent(WebDriver driver) {
		this.driver = driver;
		
	}
	@FindBy(xpath="//button[@routerlink='/dashboard/cart']")
	WebElement cartButton;
	@FindBy(xpath="//button[@routerlink='/dashboard/myorders']")
	WebElement orderButton;
	
	public MyCart goToCartPage() {
		cartButton.click();
		MyCart myCart = new	MyCart(driver);
		return myCart;
	}
	public MyOrder goToOrderPage() {
		orderButton.click();
		MyOrder orderPage = new	MyOrder(driver);
		return orderPage;
	}

	public void waitForElementToBeVisible(By findBy) {
		WebDriverWait wait = new WebDriverWait(driver,Duration.ofSeconds(5));
		wait.until(ExpectedConditions.visibilityOfElementLocated(findBy));
	}
	public void waitForWebElementToBeVisible(WebElement findBy) {
		WebDriverWait wait = new WebDriverWait(driver,Duration.ofSeconds(5));
		wait.until(ExpectedConditions.visibilityOf(findBy));
	}
	public void waitForElementToBeClickable(By findBy) {
		WebDriverWait wait = new WebDriverWait(driver,Duration.ofSeconds(5));
		wait.until(ExpectedConditions.visibilityOfElementLocated(findBy));
	}
	public void waitForElementToBeInvisible(WebElement ele) {
		WebDriverWait wait = new WebDriverWait(driver,Duration.ofSeconds(5));	
		wait.until(ExpectedConditions.invisibilityOf(ele));
	}
	public void scrollElementIntoView(WebElement ele) {
		((JavascriptExecutor) driver)
        .executeScript("arguments[0].scrollIntoView(true);", ele);
	}
}
