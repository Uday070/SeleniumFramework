package main;

import java.io.File;
import java.io.IOException;
import java.time.Duration;
import java.util.HashMap;
import java.util.List;
import java.util.stream.Stream;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import PageObjects.CustomerInfo;
import PageObjects.LandingPage;
import PageObjects.MyCart;
import PageObjects.MyOrder;
import PageObjects.OrderConfirmation;
import PageObjects.ProductCatalogue;
import TestComponents.BaseTest;
import io.github.bonigarcia.wdm.WebDriverManager;

public class SubmitOrderTest extends BaseTest {
	String productName = "ZARA COAT 3";
	@Test(dataProvider="getData",groups={"Purchase"})
	public void SubmitOrder(HashMap<String,String> input) throws IOException, InterruptedException {
		// TODO Auto-generated method stub
		LandingPage landingPage = launchApplication();
		String countryName = "ind";
		ProductCatalogue productCatalogue = landingPage.loginApplication(input.get("email"), input.get("password"));
		Thread.sleep(5000);
		//List<WebElement> products = productCatalogue.getProductList();
		productCatalogue.addProductToCart(input.get("product"));
		MyCart myCart = productCatalogue.goToCartPage();
		Boolean match = myCart.verifyItemList(input.get("product"));
		Assert.assertTrue(match);
		CustomerInfo placeOrder = myCart.checkOutPaget();
		OrderConfirmation confirmation = placeOrder.orderPlacement(countryName);
		confirmation.orderConfirmation();
	}
	
	@Test(dependsOnMethods= {"SubmitOrder"})
	public void OrderHistoryTest() {
		//To verify order is having the correct item
		ProductCatalogue productCatalogue = landingPage.loginApplication("udaymehrotra42@gmail.com", "Uday@123");
		MyOrder ordersPage = productCatalogue.goToOrderPage();
		Assert.assertTrue(ordersPage.verifyOrderList(productName));
		
	}
	
	
	@DataProvider
	public Object[][] getData() throws IOException {
		List<HashMap<String,String>> data = getJsonDataToMap("C:\\Users\\user\\eclipse-workspace\\Introduction\\src\\TestData\\PurchaseOrder.json");
		return new Object[][]  {{data.get(0)}, {data.get(1)}};
		
	}
}
//HashMap<String,String> map = new HashMap<String,String>();
//map.put("email", "udaymehrotra42@gmail.com");
//map.put("password", "Uday@123");
//map.put("product", "ZARA COAT 3");
//HashMap<String,String> map1 = new HashMap<String,String>();
//map1.put("email", "udaymehrotra42@gmail.com");
//map1.put("password", "Uday@123");
//map1.put("product", "ADIDAS ORIGINAL");
