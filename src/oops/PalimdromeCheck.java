package oops;

public class PalimdromeCheck {

	public static void main(String[] args) {

		// TODO Auto-generated method stub
		String str = "racecar";
		String p = "";
		for (int i = 0; i < str.length(); i++) {
			p = str.charAt(i) + p;
		}
		if (str.equalsIgnoreCase(str)) {
			System.out.println("It is a palidrome");
		} else {
			System.out.println("Not Palidrome");
		}
	}

}
