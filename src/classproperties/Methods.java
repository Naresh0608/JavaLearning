package classproperties;

public class Methods {
	
	
	public void x1(int a, int b) {
	System.out.println("Instance x1 Method");
	}
	
	public static void x2() {
	System.out.println("Static x2 Method");
	}
	
	public static String x3() {
		System.out.println("Static return type x3 Method");
		return "Return";
		}
	
	public static int x4(int x,int y) {
		int z = x+y;
		System.out.println("sum of two nos is "+z);
		return z;
		}
	
	public static int x5() {
		int c1= 10+20;
		System.out.println(c1);
		int c2=400;
		return c2;
		}
	
	
	public static void main(String[] args) {
	
		Methods ob = new Methods();
		ob.x1(10, 20);
		Methods.x2();
		Methods.x3();
		String Rt = Methods.x3();
		System.out.println(Rt);
		int sum=Methods.x4(50, 60);
		System.out.println(sum);
		int c3=Methods.x5();	
		System.out.println(c3);
	}

}
