package javapgmsinterview;

import java.util.*;

public class CharacterCount {

	public static void main(String[] args) {
		
		String Name = "MMdhumathi";
		char N [] = Name.toCharArray();
		HashMap<Character,Integer> NameMap = new HashMap();
		
		for(int i=0;i<N.length;i++) {
			//N[0]=M , N[1] = a
			//i=0
			if(NameMap.containsKey(N[i])) {
				
			NameMap.put(N[i],NameMap.get(N[i])+1); //get method in map will return its value
			
						
			} else {
				
			NameMap.put(N[i], 1);
								
					
			}
				
					
		}
		
		System.out.println(NameMap);
	}

}
