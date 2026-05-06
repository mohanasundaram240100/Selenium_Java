package Java_Collections;

import java.util.HashMap;

public class HashMapExample {
	
	public static void main (String[] args) {
		
		HashMap myMap = new HashMap();
		myMap.put("Name", "Mohan");
		myMap.put(10, 13213136522222L);
		myMap.put("Age",26);
		myMap.put("Age",27);
		//myMap.remove("Age");
		
		System.out.println(myMap);
		
		for(Object x:myMap.entrySet())
		{
			System.out.println(x);
		}
		
	}

}
