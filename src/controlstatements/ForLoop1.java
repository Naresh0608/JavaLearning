package controlstatements;

public class ForLoop1 {

	public static void main(String[] args) {
	
		for(int i=1;i<=3;i++) {
			System.out.println("Value of i is "+i);
			
			for(int j=1;j<=3;j++) {
				
				System.out.println("InnerLoop");
				if(i==j){
			
					System.out.println("Value of j is "+j);
				}
			}
		
		}

	}

}
