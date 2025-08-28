package classproperties;

public class JavaAreas {

	static int x = 100;
	int y = 200;
	static int a = 300;
	int b = 400;
	
		//2.Static to Instance Calling(direct Access or Class)
		//4.Instance to Instance Calling(direct Access)
		public void m1() {
		
			System.out.println(JavaAreas.a);
			System.out.println(b);
		
	}
	
	public static void main(String[] args) {
	
		//1.Static to Static Calling(direct Access or Class)
		System.out.println(JavaAreas.x);
		
		//object creation
		JavaAreas obj = new JavaAreas();
		
		//3.Instance to Static Area calling(Call with Object created for Class)
		System.out.println(obj.y);
		obj.m1();
	}

}
