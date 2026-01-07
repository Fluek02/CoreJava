package oops;

public class Calculator {
	
	public void add(int num1, int num2) {
		System.out.println(num1 + num2);
	}
	
	public void sub(int num1, int num2) {
		System.out.println(num1 + num2);
	}
	public boolean isEven(int num) {
		
		boolean flag = false;
		
		int rem = num % 2;
		if(rem == 0) {
			flag = true;
		}
		return flag;
	}
	
	public boolean isOdd(int num) {
		
		boolean flag = true;
		
		int rem = num % 2;
		if (rem == 0) {
			flag = false;
		}
		return flag;
		
	}

	
}
