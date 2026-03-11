package main;

import java.lang.reflect.Array;
import java.time.Duration;
import java.util.Arrays;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class WaitPractice {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		System.setProperty("webdriver.chrome.driver", "C:\\Users\\user\\eclipse-workspace\\Introduction\\Driver\\chromedriver.exe");
		ChromeOptions options = new ChromeOptions();
        options.addArguments("--incognito");
        WebDriver driver = new ChromeDriver(options);
		String[] items = {"iphone","Samsung","Nokia","Blackberry"};
		driver.get("https://rahulshettyacademy.com/loginpagePractise/");
		driver.findElement(By.xpath("//input[@id='username']")).sendKeys("rahulshettyacademy");
		driver.findElement(By.xpath("//input[@id='password']")).sendKeys("learning");
		driver.findElement(By.xpath("//span[text()=' User']/following-sibling::span")).click();
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(5)); 
		wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//button[@id='okayBtn']")));
		driver.findElement(By.xpath("//button[@id='okayBtn']")).click();
		driver.findElement(By.xpath("//select[@class='form-control']")).click();
		driver.findElement(By.xpath("//select[@class='form-control']//option[text()='Student']")).click();
		driver.findElement(By.xpath("//input[@id='terms']")).click();
		driver.findElement(By.xpath("//input[@id='signInBtn']")).click();
		wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//h1[@class='my-4']")));
		addItems(driver,items);
		driver.findElement(By.xpath("//a[@class='nav-link btn btn-primary']")).click();
	}
	public static void addItems(WebDriver driver, String[] items) {
		int count = 0;
		List<WebElement> products = driver.findElements(By.xpath("//div[@class='card h-100']//div//a"));
		for(int i=0;i<products.size();i++) {
			String name = products.get(i).getText().split(" ")[0];
			System.out.println(name);
			//format it to get the actual items name
			//convert array into arraylist for easy search
			List item = Arrays.asList(items);
			//check weather name you extracted is present in the arraylist
			if(item.contains(name)) {
				//Click on add to cart
				driver.findElements(By.xpath("//div[@class='card h-100']//button[@class='btn btn-info']")).get(i).click();
				count++;
				if(count==items.length)
					break;
			}
			
		}
	}

}
