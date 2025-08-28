package javapgmsinterview;

public class SequenceDesign {

	public static void main(String[] args) {
	
		for(int i=0;i<5;i++) {
			
			for(int j=0;j<=i;j++) {
				
				System.out.print("*"); //will print all in same line
			
			}
			
			
			System.out.println(); // this is to print in next line for next outer loop
			
		}
		
		for(int i=5;i>0;i--) {
			
			for(int j=1;j<i;j++) {
				
				System.out.print("*"); //will print all in same line
			
			}
						
			System.out.println(); // this is to print in next line for next outer loop
			
		}

	}

}


//j<=i
//i = 0 , j = 0 ( 1 time)
//i = 1 , j = 0 , 1
//i = 2 , j = 0 , 1 ,2


