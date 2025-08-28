package accessmodifiers2;

import accessmodifiers1.ParentClass;

public class PublicChildClass1 {

	public static void main(String[] args) {
		
		ParentClass pub1 = new ParentClass();
		pub1.Test2();
		
		
		//1.Public Method can used anywhere within project , within package , within class
		//2.Test2() is public method , no need of inheritance keyword/extends keyword but package needs to be imported
		//3.Object should be created at parent class to access Parent public Method

	}

}
