package test;

public class SwapNumbers {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int num1 = 20;
		int num2 = 15;
		
		System.out.println("Before swaping");
		System.out.println("Num1 is " + num1);
		System.out.println("Num2 is " + num2);
		
		int temp = 0;
		
		temp = num1;
		num1 = num2;
		num2 = temp;
		
		System.out.println("after swaping");
		System.out.println("Num1 is " + num1);
		System.out.println("num2 is " + num2);
		
		//Method2
		
		int a = 50;
		int b = 60;
		
		a = a + b;
		b = a - b;
		a = a - b;
		
		System.out.println("After swaping");
		System.out.println("a is " + a);
		System.out.println("b is " + b);
		
	}

}
