package Selenium_Test;

import java.awt.FocusTraversalPolicy;
import java.lang.classfile.instruction.NewMultiArrayInstruction;
import java.util.ArrayList;

public class arrays {
	
	
	public static void main(String[] args) {
		
		ArrayList<String> ar = new ArrayList<>();
		ar.add("M");
		
		
		
		int a[] = new int[2];
		a[0]=1;
		a[1]=2;
		a[2]=3;
		System.out.println(a.length);
		
		int b[][]= {{10,20,30},{11,22,33}};
		//b[0][1]=30;
		//System.out.println(b[0][1]);
		
		//ArrayList<String>() arr = new Arraylist();
		
		
		for(int i=0;i<=b.length;i++)
		{
			System.out.println(b[i]);
		}
		
		
		int a1[]= {19,27,35,44,15};
		
		for(int i=0;i<a1.length;i++)
		{
			System.out.println(a1[i]);
		}
		
		
		int arr[]= {21312,654645,68746};
		
		for (int i=0;i<arr.length;i++) {
			
			System.out.println(arr[i]);
			
		}
	}

}
