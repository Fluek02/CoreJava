package oops;

public class Person {
	
	String name;
	int age;
	int ssn;
	String city;
	
	public Person() {
		System.out.println("Default Constructor");
	}
	
	public Person(String s1, int n1, int n2, String s2) {
		
		name = s1;
		age = n1;
		ssn = n2;
		city = s2;
	}
	public void Display() {
		System.out.println(name);
		System.out.println(age);
		System.out.println(ssn);
		System.out.println(city);
	}
	
//	public Employee(int n3,int n4, String s3) {
//		
//	}
//	public void Employee() {
//		System.out.println(empId);
//		System.out.println(salary);
//		System.out.println(companyName);
//	}
}
