package StaticandDefaultMethod;

public class Execution {
	
	public static void main(String[] args) {
		
		MumbaiImpli m = new MumbaiImpli();
		
		m.demo();
		m.test();
		
		m.beta(); //default method call
		// TestInter.beta();
		
		//static method of interface (Used of interface name)
		TestInter.alpha();
		
		//MumbaiImpli.alpha();   //can not call
		
		System.out.println(MumbaiImpli.a);
	}

}
