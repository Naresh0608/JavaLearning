package oopsconcepts;

public class ImplementClass implements IT1 {

	public void StudentName() {
		
		System.out.println("Name is Kaarvi");
	}

	public void Studentage() {
		
		System.out.println("age is 4");
	}	
	
	public static void main(String[] args) {
		
		ImplementClass ic = new ImplementClass(); 
		ic.StudentName();
		ic.Studentage();
		System.out.println(ImplementClass.mark); //final static variable by default so called by class reference
		System.out.println(IT1.mark);//final static variable by default so called by interface class reference
	
		

		
	}

	

}
