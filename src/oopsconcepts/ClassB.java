package oopsconcepts;
	//inheritance
public class ClassB extends ClassA{
	//child class
	public static void main(String[] args) {
		
		ClassB B = new ClassB();
		ClassA A = new ClassA();
		System.out.println(A); //SOP needs string or value for object , so here ToStringMethod from object class gets substituted
							//A.ToStringMethod from object class since object class is default inherited
		System.out.println(A.toString());
		
		B.RollNo(); // If we have to access parent class method with childclass object then use extends keyword , better way to access by child class object
		A.RollNo(); // If we have to access parent class method with Parentclass object then no need of extends keyword as long as they are in same package public access modifier of method will handle this
		
		//Real time :
		//In Real time ,we import package we do not have to extend the class inside package 
		//Directly import package of parent class and use the methods by creating objects of parent class
		
		//If within same package then create child class object is better way so we can access both parent and child class methods using extends
	} 

}
