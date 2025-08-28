package collection;

import java.util.*;

public class ListColl {

	public static void main(String[] args) {
	//Hetrogeneous Data	
		ArrayList Ar = new ArrayList();
		Ar.add(100);
		Ar.add("Naresh");
		
		System.out.println(Ar);
		
			Iterator I = Ar.iterator();
			while(I.hasNext()) {
				
				System.out.println(I.next());
					
			}
		
	//Homogeneous Data	
		LinkedList Ll = new LinkedList();
		Ll.add(300);
		Ll.add(500);
		
		System.out.println(Ll);
		
		ListIterator Li = Ll.listIterator();
		
		while(Li.hasNext()) {
			
			Integer Ii = (Integer)Li.next(); // option 1 ==> Type Casting for object to Integer Class Conversion
			System.out.println(Ii);
			
					
		}
			
		ListIterator<Integer> Li1 = Ll.listIterator();
		
		while(Li1.hasNext()) {
			
			Integer Ii1 = Li1.next(); // option 2 ==> Type Safety at Iterator level
			System.out.println(Ii1);
			
					
		}
		
		
		//Printing in reverse order in reverse order
		
		ArrayList<Integer> Ar1 = new ArrayList<Integer>();
		Ar1.add(2000);
		Ar1.add(3000);
		
		ListIterator<Integer> Lar1 =Ar1.listIterator(Ar1.size()); // we should provide size to print from reverse direction
		
		while(Lar1.hasPrevious()){
			
			Integer IAr1=Lar1.previous();
			System.out.println(IAr1);
			
		}

	}

}
