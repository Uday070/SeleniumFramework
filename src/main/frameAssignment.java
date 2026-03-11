package main;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class frameAssignment {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		System.setProperty("webdriver.chrome.driver", "C:\\Users\\user\\eclipse-workspace\\Introduction\\Driver\\chromedriver.exe");
		WebDriver driver = new ChromeDriver();
		driver.get("https://the-internet.herokuapp.com/");
		driver.findElement(By.xpath("//a[text()='Nested Frames']")).click();
		//driver.switchTo().frame(driver.findElement(By.xpath("//frameset[@rows='50%,50%']")));
		driver.switchTo().frame(driver.findElement(By.xpath("//frame[@name='frame-top']")));
//		driver.switchTo().frame(driver.findElement(By.xpath("//frameset[@name='frameset-middle']")));
		driver.switchTo().frame(driver.findElement(By.xpath("//frame[@name='frame-middle']")));
		System.out.println(driver.findElement(By.xpath("//div[text()='MIDDLE']")).getText());
	}

}
