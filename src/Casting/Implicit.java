package Casting;

public class Implicit {
	// converting lower data type to higher data type
	public static void main(String[] args) {
		
		byte a = 10;   //size 1 byte
		
		//implicit casting
		int b = a ;    // size 4 byte
		
		System.out.println(a);
		System.out.println(b);
		
		int c = 12;   // 4 byte
		double d = c;  // 8  byte
		
		System.out.println(c);
		System.out.println(d);
		
	}

}
