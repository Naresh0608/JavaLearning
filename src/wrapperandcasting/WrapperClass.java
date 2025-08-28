package wrapperandcasting;

public class WrapperClass {

	public static void main(String[] args) {
		//1.converting primitive to wrapper class object
		
		//Wrapping to x1(Class object) from primitive data type
		int x = 100;
		Integer x1 = Integer.valueOf(x);
		System.out.println(x1);
		
		//Auto Boxing
		Integer x2 = x;
		System.out.println(x2);
		
		//2.converting wrapper class object to primitive
	
		//UnWrapping from x1(Wrapped Class object) to primitive data type
		int y1 = x1.intValue();
		System.out.println(y1);
		
		//Auto unBoxing
		int y2 = x2;
		System.out.println(y2);
		
		
		//parseXxx method to convert datatype
		String s1 = "12";
		int s2 = Integer.parseInt(s1);
		System.out.println(s2*2);
	
	}

}
