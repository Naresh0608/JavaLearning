package classproperties;

public class NestedMethods {

	public static String EmpName() {
		String str = "Naresh";
		System.out.println("My Name is "+str);
		return str;
	}
	
	
	public void Sex() {
		String Gender = "Male";
		System.out.println("Sex is "+Gender);
		NestedMethods.EmpName(); //Calling static method to instance using classname
		
	}
	
	public static void EmployeeNo() {
		String Name = NestedMethods.EmpName();
		System.out.println(Name);
		NestedMethods TCS = new NestedMethods();
		TCS.Sex();
		int EmpNo = 12345;
		System.out.println("My Number is "+EmpNo);
		
	}
	
	
	public static void main(String[] args) {
		
		NestedMethods.EmployeeNo();

	}

}
