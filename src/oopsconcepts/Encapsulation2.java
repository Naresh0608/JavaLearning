package oopsconcepts;
// refer bean class
public class Encapsulation2 {

	public static void main(String[] args) {
		
		Bean be = new Bean();
		//within same package so no needed inheritance , create object for parent class and access methods in parent class
		
		be.setEmpid(2360312);
		int id=be.getEmpid();
		System.out.println(id);
		
		be.setEmpname("Naresh");
		String Name=be.getEmpname();
		System.out.println(Name);
		
	}

}
