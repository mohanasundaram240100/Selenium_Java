package Java_Collections;

import java.util.ArrayList;
import java.util.Iterator;

public class ArrayListExample {
	
	public static void main (String[] args) {
		
		ArrayList myList = new ArrayList();
		myList.add("Mohan");
		myList.add(100);
		myList.add(10.5);
		myList.add(100);
		myList.add("Mohan");
		
		System.out.println(myList);
		
		for(int i=0;i<myList.size();i++)
		{
			System.out.println(myList.get(i));
			
		}
		
		
		for(Object x:myList)
		{
			System.out.println(x);
		}
		
		
		Iterator<Object> it  = myList.iterator();
		
		while(it.hasNext())
		{
			System.out.println(it.next());
		}
		
		
	}

}
