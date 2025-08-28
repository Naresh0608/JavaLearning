package classproperties;

public class NestedMethods2 {
	
	public static void Method1() {
		
		System.out.println("Static Method");
	}

	public void Method2() {

		//Calling static method to instance using Local Variable/Object
	//	NestedMethods2 App1 = new NestedMethods2();
	//	App1.Method1();
		System.out.println("Instance Method");
		
		
	}

	public static void main(String[] args) {

		NestedMethods2 App = new NestedMethods2();
		App.Method2();

	}

}
