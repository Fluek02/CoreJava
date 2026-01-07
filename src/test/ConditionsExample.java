package test;

public class ConditionsExample {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int num1 = 33;
		int num2 = 25;
		
		if(num1 == num2) {
			System.out.println("matching");
		}else if(num1 > num2){
			System.out.println("Num1 is bigger");
		}else {
			System.out.println("Num2 is bigger");
		}
		String name1 = "Bryan";
		String name2 = "bryan ";
		//if string use equal
		//if(name1.equalsIgnoreCase(name2)) {
		if(name1.equals(name2)) {
			System.out.println("Names Matching");
		}else {
			System.out.println("Names not Matching");
		}
	}

}
