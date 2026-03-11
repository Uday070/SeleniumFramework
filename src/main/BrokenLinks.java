package main;

import java.io.IOException;
import java.net.HttpURLConnection;
import java.net.MalformedURLException;
import java.net.URL;
import java.util.List;
import java.net.URI;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.asserts.SoftAssert;

public class BrokenLinks {

	public static void main(String[] args) throws MalformedURLException, IOException {
		// TODO Auto-generated method stub
		System.setProperty("webdriver.chrome.driver", "C:\\Users\\user\\eclipse-workspace\\Introduction\\Driver\\chromedriver.exe");
		WebDriver driver = new ChromeDriver();
		driver.get("https://rahulshettyacademy.com/AutomationPractice/");
		
		//Broken URL
		//Step 1 To get all the URLs tied up to the links using selenium
		//Java method will call URL and get you the status code
		//if status code is>400 then that URL is not working --> link which tied to URL is broken
		List<WebElement> links = driver.findElements(By.xpath("//div[@class=' footer_top_agile_w3ls gffoot footer_style']//a"));
		SoftAssert ass = new SoftAssert();
		for(WebElement link:links) {
			String url = link.getAttribute("href");
			URI uri = URI.create(url);
			URL a = uri.toURL();

			HttpURLConnection conn = (HttpURLConnection) a.openConnection();
			conn.setRequestMethod("HEAD");
			conn.connect();
			ass.assertTrue(conn.getResponseCode()<400, link.getText()+ "is broken");
				
		}
		ass.assertAll();
		
	}

}
