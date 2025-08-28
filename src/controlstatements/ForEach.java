package controlstatements;

public class ForEach {

	public static void main(String[] args) {
		//for each loop will execute all data inside array by default
		String [] Students = {"Naresh","Kaarvi","Madhu"};
		
		for(String s:Students) {
			
			System.out.println(s);
		
	}
		//Use Break statement inside to break the for each loop with conditions	
		String [] family = {"Naresh","Kaarvi","Madhu"};
		
		for(String s1:family) {
			
			if(s1.contains("ar")) {
			System.out.println(s1);
			break; //without break both Naresh and Kaarvi will be printed 
						
			}
			
			
			
	}
		
		
		
		int [] nanos = {1,2,3,4,5,6,7,8,9,10};
		
		for(int result:nanos) {
			
			if(result%2==1) {
				
				System.out.println(result+" Odd Number");
			}
			
			else{
				
				System.out.println(result+" Even Number");
			}
				
			}
		
		String stt = "love";
				
		char ctt [] = stt.toCharArray();
		
		for(char c1:ctt) {
			
			System.out.println(c1);
			
		}


	
	}

}
