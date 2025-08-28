package classproperties;

public class Strings {

	public static void main(String[] args) {
		//== assignment operator will look for references and to compare variables
		
		//string literal syntax=SCP Memory , where same data will be mapped to same references
		String s1 = "Naresh";
		String s2 = "Naresh";
		boolean b1=s1==s2;
		System.out.println(b1);
		System.out.println(s1==s2);
		
		//new keyword syntax=Heap Memory , where same data will be mapped to same references	
		String s3 = new String("Kumar");
		String s4 = new String("Kumar");
		boolean b2=s3==s4;
		System.out.println(b2);
		System.out.println(s3==s4);
		
		//equals method will look for content inside Variable
		boolean b3=s1.equals(s2);
		System.out.println(b3);
	
		
		

	}

}
