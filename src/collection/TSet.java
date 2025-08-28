package collection;

import java.util.*;

//No Duplicates allowed
//homegeneous data(TreeSet) , Ascending order is printed(use colelctions.reverseorder for printing in reverse order)

public class TSet {

	public static void main(String[] args) {
		
		TreeSet Tr = new TreeSet();
		Tr.add(200);
		Tr.add(100);
		Tr.add(200);
		System.out.println(Tr);
		
		Iterator IIT = Tr.iterator();
		
		while(IIT.hasNext()) {
			
			Object oo = IIT.next();
			System.out.println(oo);
			
		
			
		}
		
		
	}

}
