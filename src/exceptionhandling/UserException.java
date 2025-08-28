package exceptionhandling;

import java.util.Scanner;

public class UserException {
// to manually alter display msg on default exception classes
	public static void main(String[] args) {
		
		Scanner scan = new Scanner(System.in);
		
		try {
		 int age=scan.nextInt();	
	
		 if (age>18)
		  {
		
			 System.out.println("eligible for voting");
			 
		 }else{
			
			 throw new ArithmeticException("under age for voting"); 
			 
		 }
		 
		 
		 
		}
		
		catch(ArithmeticException vo){
			
			System.out.println(vo);
		}
		
		
	

	}

}
