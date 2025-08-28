package wrapperandcasting;

public class Wrapper {
	//primitive to wrapper class and vice versa
	public static void main(String[] args) {
		//1.Boxing=using Wrapperclass.valueOf
		int x = 300;
		Integer it = Integer.valueOf(x);
		System.out.println(it);
		
		char c = 'a';
		Character ch = Character.valueOf(c);
		System.out.println(ch);
		
		//2.Unboxing=using wrapperobject.xxxValue (xxx = Primitive data type)
		int x1 = it.intValue();
		System.out.println(x1);
		
		char c1 = ch.charValue();
		System.out.println(c1);
		
		//3.Convert Datatypes
		
		String St = "12";
		int s1 = Integer.parseInt(St);
		System.out.println(s1*2);
		
			
	}

}
