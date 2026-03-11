package main;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class practiceProblem {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		System.setProperty("webdriver.chrome.driver", "C:\\Users\\user\\eclipse-workspace\\Introduction\\Driver\\chromedriver.exe");
		WebDriver driver = new ChromeDriver();
		driver.get("https://rahulshettyacademy.com/AutomationPractice/");
		JavascriptExecutor js = (JavascriptExecutor)driver;
		js.executeScript("window.scrollBy(0,500)");
		System.out.println(driver.findElements(By.xpath("//table[@name='courses']//tr")).size());
		System.out.println(driver.findElements(By.xpath("//table[@name='courses']//tr[3]//td")).size());
		List<WebElement> list = driver.findElements(By.xpath("//table[@name='courses']//tr[3]//td"));
		for(int i=0; i<list.size();i++) {
			System.out.println(list.get(i).getText());
		}
	}

}
