package Selenium_Test;

import org.testng.Assert;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

public class Assertions {
	
	SoftAssert sa1;
	
	 //@Test
	void test_HardAssertions()
	{
		String chars="Qwerty";
		String chars1="Asdfgh";
		
		System.out.println(chars);
		System.out.println(chars1);
		
		Assert.assertEquals(1,1);
		
		System.out.println("poiuytdlkv");
	}

	@Test
	void SoftAssertions()
	{
		String chars="Qwerty";
		String chars1="Asdfgh";
		
		System.out.println(chars);
		System.out.println(chars1);
		
		SoftAssert sa = new SoftAssert();
		sa.assertEquals(12, 12);
		sa.assertAll();
		
		System.out.println("posgriuytdlkv");
		
		sa1.assertNotEquals(10, 20);
		
	}
}
