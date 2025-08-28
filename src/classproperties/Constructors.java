package classproperties;

public class Constructors {
	//Constructor are method with method names = class name , cannot be static and should not have return type like void or return
	public Constructors() {
		
		System.out.println("No Arg Cons");
	}
	
	public Constructors(int a) {
		this(); // this() is used for calling constructor in another constructor , it should be first line in method
		System.out.println("1 Arg Cons");
	
	}
	
	public static void main(String[] args) {
		//constructor will be executed when object is created
		Constructors cons = new Constructors(1);
		
	}

}
