package oopsconcepts;

public class MethodOverriding2 extends MethodOverriding1 {
	//MethodOverriding is run time polymorphism
	public void Agent() {
		
		System.out.println("Agents in Child Class");	
	}
	

	public static void main(String[] args) {
	
		StringBuffer sb = new StringBuffer("love");
		System.out.println(sb.toString()); //every class will have toString method and will extend to object class
//stringbuffers tostring overrides object classes toString that is why printing love . object class toString will print classname hexadecimal but stringbuffers tostring printing the obeject variables value
	
		MethodOverriding2 mo = new MethodOverriding2();
		System.out.println(mo.toString());
		//object variable mo is created for class MethodOverloading that is why tostring is returning MethodOverriding2@5c8da9624
		
		
		mo.Agent(); //child class Agent method will get execute cos 
//2 classes needed
//same method name with same method signature
//inheritance relationship should be there 
//same return type(void,int,string)
//should not reduce permission(child class > parent class) , parent public and child default not allowed but increasing privileges allowed
//cannot override static method(static to static can be overridden) , 
//final/private class method /class cannot be overridden as scope is within one class only
		
		
		
		
		
		}

}
