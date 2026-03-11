package main;

import java.io.IOException;
import java.time.Duration;
import java.util.List;
import java.util.stream.Stream;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.Test;

import TestComponents.Retry;

import PageObjects.CustomerInfo;
import PageObjects.LandingPage;
import PageObjects.MyCart;
import PageObjects.OrderConfirmation;
import PageObjects.ProductCatalogue;
import TestComponents.BaseTest;
import io.github.bonigarcia.wdm.WebDriverManager;

public class ErrorValidation extends BaseTest {

	@Test(retryAnalyzer=Retry.class)
	public void LoginErrorValidation() throws IOException, InterruptedException {
		// TODO Auto-generated method stub
		String productName = "ZARA COAT 3";
		String countryName = "ind";
		landingPage.loginApplication("udaymehrotra42@gmail.com", "Uday@13");
		Assert.assertEquals(landingPage.getErrorMessage(), "Incorrect email or password.");
	}
	
	@Test
	public void ProductErrorValidation() throws IOException, InterruptedException {
		// TODO Auto-generated method stub
		String productName = "ZARA COAT 3";
		String countryName = "ind";
		Thread.sleep(2000);
		ProductCatalogue productCatalogue = landingPage.loginApplication("udaymehrotra42@gmail.com", "Uday@123");
		Thread.sleep(5000);
		//List<WebElement> products = productCatalogue.getProductList();
		productCatalogue.addProductToCart(productName);
		MyCart myCart = productCatalogue.goToCartPage();
		Boolean match = myCart.verifyItemList("ZARA COAT 33");
		Assert.assertFalse(match);
	}

}
 