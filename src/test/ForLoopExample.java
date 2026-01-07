package test;

public class ForLoopExample {

	public static void main(String[] args) {
		
		// 1 to 20
		// TODO Auto-generated method stub
		for(int i = 1;i <= 20;i ++) {
			System.out.println(i);
		}
		System.out.println("End of first for loop");
		//20 to 1
		for(int i = 20; i >= 1; i--) {
			System.out.println(i);
		}
		System.out.println("End of Second for loop");
		
		//print the table for number
		int num = 23;
		
		for(int i = 1; i <= 10; i++) {
			System.out.println(num * i);
		}
		System.out.println("End of Third for Loop");
		
		//for each loop
		
		int[] numbers = {3,5,7,12,17};
		
		for(int n:numbers) {
			System.out.println(n);
		}
		//exercise
		System.out.println("Exercises");
		String str = "Java is programming language";
		String[] words = str.split(" ");
		System.out.println("Total values in numbers array " + words.length);
		for(String w:words) {
			System.out.println(w);
			
		}
	}

}
