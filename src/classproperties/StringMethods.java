package classproperties;

public class StringMethods {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		String str1 = "MADHU";
					
		char[] ch = str1.toCharArray();
							
		for(int i=ch.length-1;i>=0;i--) {
			System.out.print(ch[i]);
			}
		
		int x = str1.indexOf('H');
		System.out.println(x);
		
		int b = str1.length();
		System.out.println(b);
		
		boolean re = str1.equalsIgnoreCase("madhu");
		System.out.println(re);
		
		byte [] ab = str1.getBytes();
		System.out.println(ab[1]);
		
		String[] a1 = str1.split("A");
		System.out.println(a1[0]);
		
		String a2 = str1.replace('D','R');
		System.out.println(a2);
		
		String a3 = a2.toLowerCase();
		System.out.println(a3);
		
		String str2 = " MADHU ";
		System.out.println(str2);
		System.out.println(str2.trim());
	
		
	}

}
