package JavaProblems;

public class sumOfDigits {

	public static void main(String[] args) {

		long num=123445569995L;
		long sum=0;
		
		while(num>0)
		{
			sum=sum+num%10;
			num=num/10;
			
		}
		System.out.println("Sum of digits is: " + sum);
		
		
	}

}
