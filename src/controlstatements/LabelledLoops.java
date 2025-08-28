package controlstatements;

public class LabelledLoops {

		
	public static void main(String[] args) {
	
		L1:
			for(int i=0;i<3;i++) {
				
				L2:
				for(int j=0;j<3;j++) {
					
					System.out.println("Hi");
					break L1; // break will break inner loop by default but Break L1 will break outer loop
					
					
				}
					
								
					
				
			}

	}

}
