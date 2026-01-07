package test;

public class LoopsExample {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
//		int num = 20;
//		
//		while(num >= 1) {
//			System.out.println(num);
//			num = num - 1;
//		}
		char specialChar = '*';
		int num = 0;
		
		while(num <= 5) {
			
			int num2 = 0;
			
			while(num2 <= num) {
				System.out.print(specialChar);
				num2++;
			}
			System.out.println	(specialChar);
			num++;
		
		}
//		int num2 = 13;
//		int i = 1;
//		
//		while ( i <= 10) {
//			System.out.println(num2 * i);
//			i++;
//		}
		
//		int num3 = 1712;
//		int out = 0;
//		
//		while (num3 > 0) {
//			while (num3 > 0) {
//				int rem = num3 % 10;
//				num3 = num3 / 10;
//				out = out + rem;
//			}
//			System.out.println(out);
//		}
//		char x = '*';
//		int i = 1;
//		
//		while ()
	}

}
