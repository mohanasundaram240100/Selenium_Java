package TestNG_Grouping;

import org.testng.annotations.Test;

public class logoutTests {
	
	//functional tests
	
	@Test(priority = 1, groups= {"sanity", "regression"})
	void logoutFromGmail()
	{
		System.out.println("Logout Successfully from Gmail");
	}
	
	@Test(priority = 2, groups= {"sanity", "regression"})
	void logoutFromYahoo()
	{
		System.out.println("Logout Successfully from Yahoo");
	}
	
	@Test(priority = 3, groups= {"sanity", "regression"})
	void logoutFromMicrosoft()
	{
		
		System.out.println("Logout successfully from Microsoft");
	}

}
