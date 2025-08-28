package oopsconcepts;

public class ChildClassAb extends AbstractClass {
	
	//No Object in Abstract class but can be created in child class to implement abstract class methods
	//Child class object will help to override child class implementation methods
	//all abstract methods must be implemented in child class else will error 
	
	
	public void Login() {
	
	System.out.println("Login Screen");
	}
	
	public void UserName(){

		System.out.println("User Name");
		
	}
	
	public void Userage() {
		// normal method 
		System.out.println("User Age is 9"); //child class method is overridden
		
	}
	
	public static void main(String[] args) {
		
		ChildClassAb ab = new ChildClassAb();
		ab.Login();
		ab.UserName();
		ab.Userage();
		

	}

}
