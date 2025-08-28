package collection;

import java.util.ArrayList;
import java.util.Iterator;

public class Alist {

	public static void main(String[] args) {
		
		
		ArrayList<Integer> vec = new ArrayList<Integer>();
	
		vec.add(10);
		vec.add(20);
		System.out.println(vec);
		vec.add(20);
	
				Iterator<Integer>  it= vec.iterator(); ///use type safety in Iterator to avoid it considered as Object
				
				while(it.hasNext()) {
					
				Integer In=it.next();
					
				System.out.println(In);
				
				}
		
				for(int i =0;i<3;i++) {
				
				vec.add(i);
				System.out.println(vec);
			}
			
			vec.clear();
			System.out.println(vec);

	}

}
