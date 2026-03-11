package main;

import java.time.Duration;
import java.util.Arrays;
import java.util.List;


import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.openqa.selenium.support.ui.ExpectedConditions;

public class GreenCart {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		System.setProperty("webdriver.chrome.driver", "C:\\Users\\user\\eclipse-workspace\\Introduction\\Driver\\chromedriver.exe");
		WebDriver driver = new ChromeDriver();
		driver.get("https://rahulshettyacademy.com/seleniumPractise/");
		//implicit wait
		//driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
		//explicit wait
		//WebDriverWait w = new WebDriverWait(driver, Duration.ofSeconds(5));
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(5));
		String[] vegetables = {"Brocolli","Cucumber","Beetroot","Carrot"};
		addItems(driver,vegetables);
		driver.findElement(By.xpath("//img[@alt='Cart']")).click();
		driver.findElement(By.xpath("//button[text()='PROCEED TO CHECKOUT']")).click();
		//w.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//input[@class='promoCode']")));
		wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//input[@class='promoCode']")));
		driver.findElement(By.xpath("//input[@class='promoCode']")).sendKeys("rahulshettyacademy");
		driver.findElement(By.xpath("//button[@class='promoBtn']")).click();
		//explicit wait
		//w.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//span[@class='promoInfo']")));
		wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//span[@class='promoInfo']")));
		System.out.println(driver.findElement(By.xpath("//span[@class='promoInfo']")).getText());
	}
	
	public static void addItems(WebDriver driver, String[] vegetables) {
		
		int count = 0;
		List<WebElement> products = driver.findElements(By.xpath("//h4[@class='product-name']"));
		for(int i=0; i<products.size();i++) {
			String name = products.get(i).getText().split(" -")[0];
			//format it to get the actual vegetable name
			//convert array into arraylist for easy search
			//check weather name you extracted is present in the arraylist
			List itemsNeeded = Arrays.asList(vegetables);
			if(itemsNeeded.contains(name)) {
				//Click on add to cart
				count++;
				driver.findElements(By.xpath("//div[@class='product-action'] //button[@type='button']")).get(i).click();
				if(count==vegetables.length) {
					break;
				}
			}
		}
	}
}
