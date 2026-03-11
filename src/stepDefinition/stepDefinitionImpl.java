package stepDefinition;

import java.io.IOException;

import org.testng.Assert;

import PageObjects.CustomerInfo;
import PageObjects.LandingPage;
import PageObjects.MyCart;
import PageObjects.OrderConfirmation;
import PageObjects.ProductCatalogue;
import TestComponents.BaseTest;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class stepDefinitionImpl extends BaseTest{
	
	public LandingPage landingPage;
	public ProductCatalogue productCatalogue;
	public MyCart myCart;
	public OrderConfirmation confirmation;
	@Given("I landed on Ecommerce Page")
	public void I_landed_on_Ecommerce_Page () throws IOException {
		landingPage=launchApplication();
		
	}
	@Given("^Logged in with username (.+) and password (.+)$")
	public void logged_in_username_and_password(String username, String password) throws InterruptedException {
		productCatalogue = landingPage.loginApplication(username,password);
		Thread.sleep(5000);
	}
	
	@When("^I add product (.+) to cart$")
	public void i_add_product_to_cart(String productName) {
		productCatalogue.addProductToCart(productName);
		myCart = productCatalogue.goToCartPage();
	}
	@When("^Checkout (.+) and submit the order$")
	public void checkout_submit_order(String productName) {
		MyCart myCart = productCatalogue.goToCartPage();
		Boolean match = myCart.verifyItemList(productName);
		Assert.assertTrue(match);
		CustomerInfo placeOrder = myCart.checkOutPaget();
		confirmation = placeOrder.orderPlacement("india");
		confirmation.orderConfirmation();
	}
	@Then("{string} message is displayed on ConfirmationPage")
	public void message_displayed_confirmationPage(String string) {
		confirmation.orderConfirmation();
	}
	@Then("{string} message is displayed")
	public void something_messgae_is_displayed(String string){
		Assert.assertEquals(landingPage.getErrorMessage(),string);
		
	}
	
}
