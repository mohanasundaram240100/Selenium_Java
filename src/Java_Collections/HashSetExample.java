package Java_Collections;

import java.util.HashSet;
import java.util.Iterator;

public class HashSetExample {
	
	public static void main (String[] args) {
		
		HashSet mySet = new HashSet();
		mySet.add("Mohan");
		mySet.add(100);
		mySet.add(10.5);
		mySet.add(100);
		mySet.add("Mohan");
		
		System.out.println(mySet);
		
		for(Object x :mySet)
		{
			System.out.println(x);
			
		}
		
		
		Iterator<Object> it =mySet.iterator();
		
		while(it.hasNext())
		{
			
			System.out.println(it.next());
		}
		
		
		
	}

}
