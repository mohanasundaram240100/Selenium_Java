package JavaProblems;

public class swapTwoNumbers {
	
	public static void main (String[] args) {
		
		//Using third variables
		int a=10;
		int b=20;
		
		System.out.println(a);
		System.out.println(b);
		
		int t=a;
		a=b;
		b=t;
		System.out.println(a);
		System.out.println(b);

		//Without using third variables
		
		int x=15;
		int y=25;
		
		System.out.println(x);
		System.out.println(y);
		
		x=x+y;
		y=x-y;
		x=x-y;
		
		System.out.println(x);
		System.out.println(y);
		
		
	}

}
