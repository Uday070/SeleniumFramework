package main;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Assignment1 {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		System.setProperty("webdriver.chrome.driver", "C:\\Users\\user\\eclipse-workspace\\Introduction\\Driver\\chromedriver.exe");
		WebDriver driver = new ChromeDriver();
		driver.get("https://rahulshettyacademy.com/angularpractice/");
		driver.findElement(By.xpath("//input[@name='name']")).sendKeys("Rahul Gupta");
		driver.findElement(By.xpath("//input[@name='email']")).sendKeys("abc@gmail.com");
		driver.findElement(By.xpath("//input[@id='exampleInputPassword1']")).sendKeys("asdfghj");
		driver.findElement(By.xpath("//input[@id='exampleCheck1']")).click();
		driver.findElement(By.xpath("//select[@id='exampleFormControlSelect1']")).click();
		driver.findElement(By.xpath("//option[text()='Male']")).click();
		driver.findElement(By.xpath("//input[@id='inlineRadio2']")).click();
		driver.findElement(By.xpath("//div[@class='form-group'] //input[@type='date']")).click();
		driver.findElement(By.xpath("//div[@class='form-group'] //input[@type='date']")).sendKeys("26061999");
		driver.findElement(By.xpath("//input[@type='submit']")).click();
		Thread.sleep(2000);
		//System.out.println(driver.findElement(By.xpath("//div[@class='alert alert-success alert-dismissible']")).getText());
		String text = driver.findElement(By.xpath("//div[@class='alert alert-success alert-dismissible']")).getText();
		System.out.println(text.substring(1));
	}

}
