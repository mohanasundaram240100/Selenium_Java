package Selenium_Test;

import java.sql.Driver;
import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class TestNG_Test1 {
	
	/*
	1. Open application
	2. Login to the application 
	3. Logout application 
	*/

	WebDriver driver;
	
	@BeforeMethod
	void openApp()
	{
		driver = new ChromeDriver();
		driver.get("https://www.apple.com");
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(1));
		
	}
	
	@Test (priority = 2)
	void loginApp()
	
	{
		String name1="Mohan";
		String name2="Mohan";
		Assert.assertEquals(name1, name2);
		
		
	}
	
	@AfterMethod
	void logoutApp()
	{
		//driver.quit();
		
	}
	
	
	
}
