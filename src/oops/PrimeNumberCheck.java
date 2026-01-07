package oops;

public class PrimeNumberCheck {

	public static void main(String[] args) {

//		int num = 1;
//		int total = 50;
//	
//		for(int i = num; i <= total; i++) {
//			System.out.println(num % i);
//		}
//		// TODO Auto-generated method stub
////		if(num <= 1) {
////			return false;
////		}
////		
////		// Prime Number 2, 3, 5, 7, 11, 13, 17, 19, 23, 29, 31, 37, 41, 43, and 47.
////		for(int i = 2;i <= 50;i ++) {
////			if(num %)
////		}
/// 

		int num = 2;

		while (num < 50) {
			boolean flag = true;

			for (int i = 2; i < num; i++) {
				if (num % i == 0) {
					flag = false;
				}
			}
			if (flag == true) {
				System.out.println("Number is" + num);
				System.out.println("Given number is Prime? " + flag);
			}
			num++;
		}

	}
}
