package accessmodifiers2;

import accessmodifiers1.ParentClass;

public class ChildClass1 extends ParentClass {

	public static void main(String[] args) {
		
		ChildClass1 newobj = new ChildClass1();
		newobj.Test();
		//1.Protected Method can be used within Package or outside package
		//2.If Protected Method is used outside package in another class then import the base package and extend the class by subclass
		//3.Test() is protected method which can be called by using inheritance by using extends keyword
		//3.Object should be created at child class to access Parent Method
		
	}

}
