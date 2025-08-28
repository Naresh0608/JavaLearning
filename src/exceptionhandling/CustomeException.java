package exceptionhandling;

import java.util.Scanner;


class UnderAgeException extends Exception {
		
	UnderAgeException(String error){
		super(error);
		
	}
	
	
	
}

public class CustomeException {

	public static void main(String[] args) {
	
		Scanner Scanf = new Scanner(System.in);
		
		try {
			int age = Scanf.nextInt();
			
			if(age<21) {
				
				throw new UnderAgeException("under age");
			}
			
			
		}
		catch(UnderAgeException ua) {
			System.out.println(ua);
			
		}
		
		catch(Exception uk) {
			System.out.println(uk);
			
		}
		
		
		
		
		

	}

}
