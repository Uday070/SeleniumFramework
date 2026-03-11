package main;

import java.util.Iterator;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class scope {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		//Give me a count of links on the page
		System.setProperty("webdriver.chrome.driver", "C:\\Users\\user\\eclipse-workspace\\Introduction\\Driver\\chromedriver.exe");
		WebDriver driver = new ChromeDriver();
		driver.get("https://rahulshettyacademy.com/AutomationPractice/");
		System.out.println(driver.findElements(By.tagName("a")).size());
		//Count of link in footer section
		System.out.println(driver.findElements(By.xpath("//div[@id='gf-BIG']//a")).size());
		WebElement footerDriver = driver.findElement(By.xpath("//div[@id='gf-BIG']"));
		System.out.println(footerDriver.findElements(By.tagName("a")).size());
		//Count of link in first column of footer section
		System.out.println(driver.findElements(By.xpath("//table[@class='gf-t']//td[1]//a")).size());
		WebElement footerDriverColumn = driver.findElement(By.xpath("//table[@class='gf-t']//td[1]/ul"));
		System.out.println(footerDriverColumn.findElements(By.tagName("a")).size());
		//Click on each link in the column and check if pages are opening
		for(int i = 1;i<footerDriverColumn.findElements(By.tagName("a")).size();i++) {
			String clickOnLinkTabs = Keys.chord(Keys.CONTROL,Keys.ENTER);
			footerDriverColumn.findElements(By.tagName("a")).get(i).sendKeys(clickOnLinkTabs);
			Thread.sleep(3000);
			
		}
		Set<String> windows = driver.getWindowHandles();
		Iterator<String> it = windows.iterator();
		while(it.hasNext()){
			driver.switchTo().window(it.next());
			System.out.println(driver.getTitle());
		}
	}
	}

	 


