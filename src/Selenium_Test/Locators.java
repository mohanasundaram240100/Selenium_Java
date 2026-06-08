package Selenium_Test;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Locators {
	
	public static void main (String [] args) {
		
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.amazon.com/");
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.findElement(By.xpath("//*[@class='glow-toaster-footer']/span/child::span")).click();
		
		WebElement searchBox = driver.findElement(By.xpath("//*[@id='twotabsearchtextbox']"));
		searchBox.sendKeys("iPhone 14 Pro Max");
		
		//span[contains(text() , 'iPhone 15 ')]/ancestor::div[@data-component-type='s-search-result']//span[@class='a-price-whole']
		
		
	}

}
