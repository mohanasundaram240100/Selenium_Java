package TestNG_DataProvider;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

public class DataProviderTests {
	
	WebDriver driver;
	
	@BeforeClass
	void setup()
	{
		driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.facebook.com/");
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		
	}
	
	@Test(dataProvider = "dp")
	void loginTest(String username, String pass)
	{
		
		driver.findElement(By.xpath("//input[@id='_r_3_']")).sendKeys(username);
		driver.findElement(By.xpath("//input[@id='_r_6_']")).sendKeys(pass);
		driver.findElement(By.xpath("//*[@class=\"x1lliihq x193iq5w x6ikm8r x10wlt62 xlyipyv xuxw1ft\"]")).click();
		
		String CurrentURL= driver.getCurrentUrl();
		String expURL ="rg.nmsrdgdlkna";
		
		if(CurrentURL==expURL)
		{
			Assert.assertTrue(true);
		}else {
			
			Assert.fail();
		}
		
	}

	@AfterClass
	void tearDown()
	{
		driver.quit();
	}
	
	
	
	@DataProvider(name="dp", indices= {0,3}) //indices for execute the specific data
	Object[][] testData()
	{

		Object[][] data= {
				
				{"username", "pass"},
				{"username", "pass"},
				{"username", "pass"},
				{"username", "pass"}
						 
						 };
		return data;
		
	}
	
	
	
}
