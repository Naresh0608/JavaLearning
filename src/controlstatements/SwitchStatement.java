package controlstatements;

public class SwitchStatement {
	
	// Switch(Arg) should match with Case Arg : , can be used only for direct comparison not true/false other return type
	//if any cases pass , remaining cases will execute without checking condition so need to use break statement
	
	public void Browser(String browser) {
		
		switch(browser) {
		
		case "Chrome" :
			System.out.println("Browser is "+browser);
			
		case "Edge" :
			System.out.println("Browser is "+browser);
			break;
		
		default :
			System.out.println("Browser is not available");
				
		}
		
	
	}

	public static void main(String[] args) {
		
		SwitchStatement brow = new SwitchStatement();
		brow.Browser("Edge");
			

		switch('a') {
		
		case 'a':
		System.out.println("Argument is 1");
			
		case 2 : 
		System.out.println("Argument is 2");	
		break;		
				
		default : 
		System.out.println("Argument is default");		
		
		}
	}

}
