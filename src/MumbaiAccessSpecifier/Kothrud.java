package MumbaiAccessSpecifier;
import AccessSpecifier.Dadar;

public class Kothrud extends Dadar {
	
	public static void main(String[] args) {
		
		//Static 
		System.out.println(Dadar.a);  // public call
	//	System.out.println(Dadar.b ); // Default not call
	//	System.out.println(Dadar.c);  // private not call
		System.out.println(Dadar.d);  // Protected call
		
		//Non Static
		Dadar d = new Dadar();
		
		System.out.println(d.e);  // Public call
		//System.out.println(d.f);  // Default not call
	//	System.out.println(d.h);  // Private not call 
		
		// private is not call becuase objected used in cureent class not extends call 
		
		Kothrud k = new Kothrud();
		
		System.out.println(k.h);
	}

}
