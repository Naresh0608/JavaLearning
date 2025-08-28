package exceptionhandling;

public class TestException {

	public static void main(String[] args) {
		try {
		int a = 10;
		if(a==10) {
				
				throw new ArithmeticException("correct");
				
			} else {
				
				System.out.println("incorrect");
			}
					
			
		}catch(ArithmeticException ar) {
			
			System.out.println(ar);
			
		}
		
			
			

	}

}
