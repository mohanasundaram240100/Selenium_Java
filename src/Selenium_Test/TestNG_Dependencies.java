package Selenium_Test;

import org.testng.Assert;
import org.testng.annotations.Test;

public class TestNG_Dependencies {
	
	/*
	 * open application
	 * loginApp
	 * search 
	 * advanced search
	 * logoutApp
	 */
	
	@Test (priority = 1)
	void openApp()
	{
		Assert.assertTrue(true);
	}
	
	@Test (priority = 2, dependsOnMethods= {"openApp"})
	void loginApp()
	{
		Assert.assertTrue(true);
	}
	
	@Test (priority = 3, dependsOnMethods= {"loginApp"})
	void search()
	{
		Assert.assertTrue(true);
	}
	
	@Test (priority = 4, dependsOnMethods= {"loginApp"})
	void advancedSearch()
	{
		Assert.assertTrue(true);
	}
	
	
	@Test (priority = 5, dependsOnMethods= {"loginApp"})
	void logoutApp()
	{
		Assert.assertTrue(true);
	}

}
