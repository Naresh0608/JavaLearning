package wrapperandcasting;

import java.util.Scanner;

public class UpcastingChild extends UpcastingParent {
	
	public void childcastingmethod() {
		
		System.out.println("childmethod");
	}
	

	public static void main(String[] args) {
		
		Scanner scanw = new Scanner(System.in);
		byte b = 50;
		int a = b;
		System.out.println(a); // autoconversion for upcasting
		
		int x = 300;
		byte y = (byte)x;
		System.out.println(y);// loss of data as byte cannot hold 300 for downcasting
		
		
		
		UpcastingParent up = new UpcastingChild(); // creating object for child class and assigning to parent class reference
		
		up.parentcastingmethod(); // with this logic parent class reference can access only parent class methods
		
		UpcastingChild ch = (UpcastingChild)up; // assigning parent class reference to child class using class casting then we can access child class method
		
		ch.childcastingmethod();
		
	}

}
