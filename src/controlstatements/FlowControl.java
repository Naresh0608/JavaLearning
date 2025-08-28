package controlstatements;

public class FlowControl {

	public void EmpName(String Student){
		
		if(Student=="Naresh") {
			
			System.out.println("The Student Name is "+Student);
		}
		else if(Student=="Kumar") {
			
			System.out.println("The Student Name is "+Student);
		}
		else{
			
			System.out.println("The Student Name is unknown");
		}
		
		}
	
	
	public static void main(String[] args) {
	
		FlowControl Cons = new FlowControl();
		Cons.EmpName("Madhu");
	}

}
