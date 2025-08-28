package collection;

import java.util.*;
import java.util.Map.Entry;

public class HmapIter {

	public static void main(String[] args) {
				
		HashMap<String,Integer> hm = new HashMap<String, Integer>();
		//put method	
			hm.put("Idly",50);
			hm.put("Dosa",100);
			hm.put("Poori",80);
			hm.put("Chappathi",80);
			hm.put("Pongal",50);
			hm.put("SakkaraiPongal",70);
			hm.put("GheeIdly",150);
			System.out.println("Scenario 1 "+hm);
		//Sceanrio 1	
		Set Ss = hm.entrySet();
		System.out.println("Scenario 1 Map converted to Set "+Ss); // key+value together is a set item
		
		
			
			
		//Iterator 
	//2.Iterate Entries fully by Converting to set/list
		Iterator Ii = Ss.iterator();
		
		while(Ii.hasNext()) {
				
				Object Oo = Ii.next();
				System.out.println("Sceanrio 2 "+Oo);
				
			}
			
	//3. Iterate Keys alone in Entries
	//convert to entries then use keys and valeus seperately		
		
			Iterator Ii1 = Ss.iterator();	
			while(Ii1.hasNext()) {
				
				Object Oo = Ii1.next(); //returns an object 
				
				
				Map.Entry En = (Map.Entry)Oo;	// this object is type casted to Entry object
				// Always Entry should be coded with Map as Entry is interface inside Map Interface
				//from Entry object we can use entry methods like getkey and get value
				
				System.out.println("Scenario 3 "+En.getKey());
				
				
			}
			
			
			
	//4.Iterate Values alone in Entries
			
			Iterator Ii2 = Ss.iterator();	
			while(Ii2.hasNext()) {
				
				Object Oo = Ii2.next(); //returns an object 
				
				
				Map.Entry En = (Map.Entry)Oo;	// this object is type casted to Entry object
				// Always Entry should be coded with Map as Entry is interface inside Map Interface
				//from Entry object we can use entry methods like getkey and get value
				
				System.out.println("Scenario 4 "+En.getValue());
				
				
			}
		
			

	}

}
