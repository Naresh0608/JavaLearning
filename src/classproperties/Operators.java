package classproperties;

public class Operators {
	
	public static void And() {
		
		int z = 20;
		int y = 10;
		int x = 15;
	
		if(z>y || y>x) {
			System.out.println("True");
		}
		else
		{
			System.out.println("false");
		}
			
		}

	

	public static void main(String[] args) {
		
		
		Operators.And();
		int no;
		
		for(no=20;no>0;no--) {
			
			if(no%2==1) {
				System.out.println(no+" odd number");
			}
			else
			{
				System.out.println(no+" even number");
			}
			
		}
			

	}

}
