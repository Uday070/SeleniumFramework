package PageObjects;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;

import AbstractComponents.AbstractComponent;

public class ProductCatalogue extends AbstractComponent{
	
	WebDriver driver;
	
	public ProductCatalogue(WebDriver driver) 
	{
		//initialization
		super(driver);
		this.driver=driver;
		PageFactory.initElements(driver, this);
	}
	//List<WebElement> products = driver.findElements(By.xpath("//div[@class='card']"));
	
	@FindBy(xpath="//div[@class='card']")
	List<WebElement> products;
	
	@FindBy(css=".ng-animating")
	WebElement animating;
	
	By productBy = By.xpath("//div[@class='card']");
	By addToCart = By.xpath(".//button[@class='btn w-10 rounded']");
	By toastMessage = By.xpath("//div[@id='toast-container']");
	public List<WebElement> getProductList() {
		waitForElementToBeVisible(productBy);
		return products;
	}
	public WebElement getProductByName(String productName) {
		WebElement prod = products.stream().filter(product->product.findElement(By.xpath(".//b")).getText().equals(productName)).findFirst().orElse(null);
		return prod;
	}
	public MyCart addProductToCart(String productName) {
		WebElement prod = getProductByName(productName);
		prod.findElement(addToCart).click();
		waitForElementToBeVisible(toastMessage);
		waitForElementToBeInvisible(animating);
		MyCart myCart = new	MyCart(driver);
		return myCart;
	}
}
