package JavaProblems;

public class Palindrome {

	public static void main(String[] args) {

		String input="malayalam";
		String rev="";
		
		for(int i=input.length()-1;i>=0;i--)
		{
			rev=rev+input.charAt(i);
			
		}
		if(rev==input)
		{
			System.out.println("The given string is a palindrome");
		}
		else
		{
			System.out.println("The given string is not a palindrome");
		}
	}

}
