package test;

public class SwitchCaseExample {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int num = 9; //Today is monday
		
		switch(num) {
		
		case 1:
			System.out.println("Today is Monday");
			break;
		case 2:
			System.out.println("Today is Tuesday");
			break;
		case 3:
			System.out.println("Today is Wed");
			break;
		case 4:
			System.out.println("Today is Thurdays");
			break;
		case 5:
			System.out.println("Today is Friday");
			break;
		case 6:
			System.out.println("Today is Saturday");
			break;
		case 7:
			System.out.println("Today is Sunday");
			break;
		default:
			System.out.println("Invalid number");
			break;
		}
	}

}
