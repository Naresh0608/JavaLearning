package javapgmsinterview;

public class ReverseNo {

	public static void main(String[] args) {
	
		int number = 7689;
		int Quotient;
		int reminder;
		
		 while(number!=0) {
			 
			 Quotient=number/10;
			 reminder=number%10;
			 System.out.print(reminder);
			 number=Quotient;
		 }
		 
		 
		 

	}

}
