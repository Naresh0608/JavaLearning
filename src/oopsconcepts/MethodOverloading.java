package oopsconcepts;

public class MethodOverloading {
//MethodOverloading is compile time polymorphism
	//method overloading , same method name different signature
	//constructor overloading , same constructor name/class name different signature
	//Operator overloading + performs addition and concatenation
	public static void Names() {
		
		System.out.println("Method 1");
	}
	
	public void Names(String st) {
		
		System.out.println("Method 2");
		
	}
	
	public static void Names(int a,int b) {
		
		System.out.println("Method 3");
	}
	
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		MethodOverloading.Names(1,2);
		

	}

}
