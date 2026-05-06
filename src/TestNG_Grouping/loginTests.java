package TestNG_Grouping;

import org.testng.annotations.Test;

public class loginTests {
	
	//Sanity tests
	
	@Test(priority = 1, groups = {"sanity"})
	void loginByGmail()
	{
		System.out.println("Login Successfully by Gmail");
	}
	
	@Test(priority = 2, groups = {"sanity"})
	void loginByYahoo()
	{
		System.out.println("Login Successfully by Yahoo");
	}
	
	@Test(priority = 3, groups = {"sanity"})
	void loginByMicrosoft()
	{
		
		System.out.println("Login successfully by Microsoft");
	}

}
