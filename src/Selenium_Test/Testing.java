package Selenium_Test;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

public class Testing {
	
	@Test
	public void Amazon() {
		
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(2));
		driver.get("https://facebook.com");
		WebElement email = driver.findElement(By.id("email"));
		email.sendKeys("7397322050");
		WebElement password = driver.findElement(By.xpath("//div/input[@class='inputtext _55r1 _6luy _9npi']"));
		password.sendKeys("7397322050");
		driver.findElement(By.xpath("//div/button[@name=\"login\"]")).click();
		String  ActualTitle=driver.getTitle();
		String expectedTitle="Facebook - Login/Logout";
		
		if(ActualTitle.equals(expectedTitle)) {
			System.out.println("Verified_Title");
		}else {
			System.out.println("Title_NotVerified");
		}
		
		
	}
	

}
