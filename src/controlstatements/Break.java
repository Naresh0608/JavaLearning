package controlstatements;

public class Break {

	public static void main(String[] args) {
	
		for(int i=0;i<5;i++) {
			
			for(int j=0;j<5;j++) {
				
				if(i==2||j==1)	{		
					System.out.println("hello");
					break;
			
				}
			
			}
			
		}
	}

}

//i=0,j=1 , Break will terminate inner loop or loop where break is used
//i=1,j=1 , Break will terminate inner loop or loop where break is used
