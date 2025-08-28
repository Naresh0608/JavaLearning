package javapgmsinterview;

import java.util.*;

public class CountCharacters {

	public static void main(String[] args) {
		String EmpName = "nareshkumar";
		char [] Emp = EmpName.toCharArray();
		HashMap<Character,Integer> EmpNames = new HashMap<Character,Integer>();
		
		for(int i =0;i<Emp.length;i++) {
			
			if(EmpNames.containsKey(Emp[i])) {
				
				EmpNames.put(Emp[i],EmpNames.get(Emp[i])+1);
				
				
				
			}else {
				
				EmpNames.put(Emp[i], 1);
				
			}
			
			
		}
		
		System.out.println(EmpNames);
		
		
	}

}
