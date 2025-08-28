package collection;

import java.util.*;

public class CollLists {

	public static void main(String[] args) {
	
		ArrayList<Integer> Acoll = new ArrayList();
		Acoll.add(500);
		Acoll.add(5000);
		Acoll.add(24000);
		System.out.println(Acoll);
		
		
		Acoll.set(1, 50000);
		System.out.println(Acoll);
		
		Acoll.remove(1);
		System.out.println(Acoll);
		
		Integer Inte = Acoll.get(0); // need get method to fetch using index and return type needs type Safety , but in arrays it will be Arr [1]
		System.out.println(Inte);
		
		
		
//		Iterator<Integer> Ii = Acoll.iterator();
//		
//		while(Ii.hasNext()) {
//				
//			Integer In = Ii.next();
//			System.out.println(In);
//			
//		}
//		

	}

}
