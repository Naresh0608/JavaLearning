package controlstatements;

public class Continue {

	public static void main(String[] args) {

		
		for(int j=0;j<5;j++) {
				
				if(j==1){		
				continue;
				}
				System.out.println("hello");
			}
			
		}

}


//when execution reaches word "continue" stop iteration of loop and go for next iteration in loop
// if j==1 , continue word is hit so go to j==2 rather than executing sop statement