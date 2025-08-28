package accessmodifiers1;

public class DefaultClass extends ParentClass {

	public static void main(String[] args) {
	
		DefaultClass imp = new DefaultClass();
		imp.Test1();
				
	//1.Default Method can used within same package only.
	//2.Test1() is default method which can be called by using inheritance by using extends keyword
	//3.Object should be created at child class to access Parent Method
	//4.Default keyword should not be used , method without access modifier is default method
		
	}

}
