package javapgmsinterview;

public class JavaAssign {

	public static void main(String[] args) {
		
		int numbers [] = new int[5];
		numbers [0] =1;
		numbers [1] =2;
		numbers [2] =3;
		numbers [3] =4;
		numbers [4] =5;
		
		System.out.println(numbers[0]);
		System.out.println(numbers[numbers.length-1]);
		
		for(int i=numbers.length-1;i>=0;i--) {
			
			System.out.print(numbers[i]);
			
		}
		System.out.println();
		System.out.println(numbers.length);
		
		String ias = "hsas aass";
		String [] ips = ias.split(" ");
		System.out.println(ips[0]);
				
	}

}
