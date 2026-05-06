package TestNG_Grouping;

import org.testng.annotations.Test;

public class paymentTests {
	
	//Regression tests
	
	@Test( groups= {"regression"})
	void paymentFromGPay()
	{
		System.out.println("Payment received Successfully From GPay");
	}
	
	@Test(priority = -1, groups= {"regression"})
	void paymentFromPhonePe()
	{
		System.out.println("Payment received Successfully From PhonePe");
	}
	

}
