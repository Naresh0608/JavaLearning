package collection;

import java.util.*;

public class HMapConditions {

	public static void main(String[] args) {
		HashMap<String,Integer> hm = new HashMap<String, Integer>();
		
			hm.put("Idly",50);
			hm.put("Dosa",100);
			hm.put("Poori",80);
			hm.put("Chappathi",80);
			hm.put("Pongal",50);
			hm.put("SakkaraiPongal",70);
			hm.put("GheeIdly",150);
			System.out.println("Map "+hm);
			
			Set Ss = hm.entrySet();
			System.out.println("Set "+Ss);
				Iterator It = Ss.iterator();
		
			//iterate all keys and values seperately	
				while(It.hasNext()) {
					
					Object O1= It.next();
					System.out.println(O1); // iterates each record in set(key plus value together)
					Map.Entry Ee = (Map.Entry)O1; //convert object to entry object through type casting
					System.out.println(Ee.getKey()); // for entry object we have entry methods for key and value seperately
					System.out.println(Ee.getValue());
					
							
				}
			//print only certain values based on condition	
				Iterator It1 = Ss.iterator();
			
					while(It1.hasNext()) {
					
					Object O1= It1.next();
					Map.Entry Ee = (Map.Entry)O1; //convert object to entry object through type casting
					Object Price =Ee.getValue();
					Object Dish =Ee.getKey();
					
				if(Price.equals(80)) {
					
					System.out.println(Dish);
					
				}
				
				
				if(Price.equals(100)) {
					
					Ee.setValue(110);
			
					
				}
				
				if(Dish.equals("Chappathi")) {
					
					Ee.setValue(90);
			
					
				}
				
					
							
				}
					
					System.out.println(Ss);
			

	}

}
