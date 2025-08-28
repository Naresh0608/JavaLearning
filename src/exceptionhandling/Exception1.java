package exceptionhandling;
//try catch method
public class Exception1 {

	public static void main(String[] args) {

	
		int x =10;
		int y = 0;
		try{
			System.out.println(x/y);
		}
	catch(ArithmeticException ar) {
		ar.printStackTrace();		
		System.out.println("Arithmentic Exception");
		}	
		
		catch(Exception ex) {
			ex.printStackTrace();		
			System.out.println("Exception Parent class"); // if this is not there JVM displays exception & tostring is substituted
		}
	finally {
		
		System.out.println("finally"); //finally block will execute mandatory , either catch or finally should be present with try block
	}
	
		System.out.println("Catch class allows further execution"); // this will be execute only if u have catch block
		
	}
	
	
	

}
