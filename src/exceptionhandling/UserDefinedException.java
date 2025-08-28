package exceptionhandling;

	class OverAgeException extends Exception{
	
	OverAgeException(String msg){
		
		super(msg);
	}
	
}



public class UserDefinedException {
	
	

	public static void main(String[] args) {
		
		int a = 50;
	try {
			if(a>20)
				throw new OverAgeException("Age Barred");
			
		}
		catch(OverAgeException ov) {
			
			System.out.println(ov);
			
		}
		
		

	}

}
