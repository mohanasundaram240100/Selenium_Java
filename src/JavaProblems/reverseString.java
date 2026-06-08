package JavaProblems;

public class reverseString {

	public static void main(String[] args)
	{
		//Using normal for loop

		String input = "Mohan";
		String rev="";
		
		for (int i=input.length()-1;i>=0;i--)
		{

			rev=rev+input.charAt(i);
		}
		
		System.out.println("Reverse of the string is : "+rev);
		
		//Using char array
		
		String input1 ="Mohanasundaram";
		String rev1="";
		
		char[] arr = input1.toCharArray();
		
		for(int i=arr.length-1;i>=0;i--)
		{
			rev1=rev1+arr[i];
		}
		
		System.out.println("Reverse of the string is : "+ rev1);
		
		//Using StringBuffer/StringBuilder class
		
		StringBuilder sb = new StringBuilder(input1);
		//sb.append(input);
		sb.reverse();
		System.out.println("Reverse of the string is : "+ sb);
		
	}

}
