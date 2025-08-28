package accessmodifiers1;

public class ChildClass extends ParentClass {

	public static void main(String[] args) {
		
		ChildClass abc = new ChildClass();
		abc.Test(); 
		//1.Protected Method can be used within Package or outside package
		//2.If Protected Method is used within package in another class then only extend the class
		//3.Test() is protected method which can be called by using inheritance  by using extends keyword
		//4.Object should be created at child class to access Parent Method
		

	}

}
