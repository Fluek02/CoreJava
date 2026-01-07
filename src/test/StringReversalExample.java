package test;

public class StringReversalExample {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		String str = "Java is good language";
		String output = "";
		for(int i = 0;i < str.length();i ++) {
			output = str.charAt(i) + output;
//				System.out.println(output[1]);
			}
		System.out.println(output);
	}
}
