package collection;

import java.util.*;
//put,
public class HMap {

	public static void main(String[] args) {
		HashMap<String,Integer> hm = new HashMap();
	//put method	
		hm.put("Idly",50);
		hm.put("Dosa",100);
		hm.put("Poori",80);
		hm.put("Chappathi",80);
		hm.put("Pongal",50);
		hm.put("SakkaraiPongal",70);
		hm.put("GheeIdly",150);
		System.out.println("Scenario 1 "+hm);
		
	//remove with key
		hm.remove("Pongal"); // use key reference as duplicate not allowed for key
		////remove with key will return value of key removed
		System.out.println("Scenario 2 "+hm);
		
	//get
		Integer ii = hm.get("Chappathi"); // get method will be accessed by key and will return value
		System.out.println("Scenario 3 "+ii);
		
	//remove key value
		hm.remove("GheeIdly",150); 
		System.out.println("Scenario 4 "+hm);
		
	//replace
		hm.replace("Chappathi",120);
		System.out.println("Scenario 5 "+hm);
			
//keys = key set , values = collection values , entry = entry set
	
			//Keylist
			Set Ss = hm.keySet(); //will convert the keys into set , keys will be set since no duplicates
			System.out.println("Scenario 6 "+Ss);

			//Values
			Collection CC = hm.values();//will convert the values into set without duplicates/list with duplicates hence its collection of values
			System.out.println("Scenario 7 "+CC); 
	
			//entry set
			Set Es = hm.entrySet(); //will convert the key&values into set 
			System.out.println("Scenario 8 "+Es);
	
			//contains
			System.out.println(hm.containsKey("Idly"));
			System.out.println(hm.containsKey("pizza"));
			System.out.println(hm.containsValue(50));	
			
			
	
		
		
	}

}
