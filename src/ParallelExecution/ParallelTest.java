package ParallelExecution;
	
	import java.time.Duration;
	import org.openqa.selenium.By;
	import org.openqa.selenium.WebDriver;
	import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.Assert;
	import org.testng.annotations.AfterClass;
	import org.testng.annotations.BeforeClass;
	import org.testng.annotations.Parameters;
	import org.testng.annotations.Test;


	@Test
	public class ParallelTest {
		
		WebDriver driver;
		
		@Parameters({"browser"})
		@BeforeClass
		
		void setUp(String brow)
		{
			
			switch(brow)
			{
			case "chrome":  driver=new ChromeDriver(); break;
			case "edge" : driver=new EdgeDriver(); break;
			case "firefox": driver=new FirefoxDriver(); break;
			
			default: System.out.println("Invalid Browser");
			return;
			}
			
			driver.manage().window().maximize();
			driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
			driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
			
		}

		//@Test
		void testLogo() throws InterruptedException
		{
			Thread.sleep(3000);
			boolean logo =driver.findElement(By.xpath("//*[@class=\"orangehrm-login-branding\"]/child::img")).isDisplayed();
			Assert.assertEquals(logo, true);
		}
		
		void testURL()
		{
			
			String URL=driver.getCurrentUrl();
			Assert.assertEquals(URL, "https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
			System.out.println("CurrentURL is :" + " " + URL);
		}
		
		
		@AfterClass
		void tearDown()
		{
			driver.close();
		}
		
		
	}
