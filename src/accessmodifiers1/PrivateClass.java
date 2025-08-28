package accessmodifiers1;

public class PrivateClass {

	private void private1() {
	System.out.println("Private Method");
	}
	private static void private2() {
	System.out.println("Private Method2");
	}
	
	public static void main(String[] args) {
	
		PrivateClass priv = new PrivateClass();
		priv.private1();
		PrivateClass.private2();
				
	
		//1.Private Method can used within same Class only.
		//2.private1() is private method which can  be called with object if instance method or class if static method
	
		
		}

}
