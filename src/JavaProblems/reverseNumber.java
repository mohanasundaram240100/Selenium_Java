package JavaProblems;

import java.util.Scanner;

public class reverseNumber {

	public static void main(String[] args) {

		Scanner sc = new Scanner(System.in);
		System.out.println("Enter a number : ");
		int input =sc.nextInt();
		
		int rev=0;
		
		//Using algo
		
		while(input!=0)
		{
			rev=rev*10+input%10;
			input=input/10;
		}
		
		//System.out.println("Reverse of the number is : "+rev);
		System.out.println("Reverse of the number is : "+rev);
		
	}

}
