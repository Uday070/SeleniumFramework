package main;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;
import org.testng.Assert;

public class LabelAssignment {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		System.setProperty("webdriver.chrome.driver", "C:\\Users\\user\\eclipse-workspace\\Introduction\\Driver\\chromedriver.exe");
		WebDriver driver = new ChromeDriver();
		driver.get("https://rahulshettyacademy.com/AutomationPractice/");
		driver.findElement(By.xpath("//input[@type='checkbox']")).click();
		String text =  driver.findElement(By.xpath("//input[@type='checkbox']/..")).getText();
		// dropdown with select tag
		WebElement staticDropdown = driver.findElement(By.xpath("//select[@id='dropdown-class-example']"));
		Select dropdown = new Select(staticDropdown);
		dropdown.selectByVisibleText(text);
		driver.findElement(By.xpath("//input[@id='name']")).sendKeys(text);
		driver.findElement(By.xpath("//input[@id='alertbtn']")).click();
		Assert.assertEquals(text, driver.switchTo().alert().getText().split(" ")[1].split(",")[0]);
	}

}
