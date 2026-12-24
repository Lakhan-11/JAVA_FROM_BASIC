package Casting;

public class Explicit {
	
	public static void main(String[] args) {
		
		//Converting higher to lower data type
		
		//Without data loss
		int a = 27;
		
		//Explicit casting 
		byte b = (byte)a; 
		
		System.out.println(a);
		System.out.println(b);
		
		double c = 10.00;
		int d = (int)c;
		
		System.out.println(c);
		System.out.println(d);
		
		System.out.println("=================");
		
		//With Data loss
		
		int x = 130;
		
		byte y = (byte)x;
		System.out.println(x);
		System.out.println(y);
		
		double m = 10.56;
		int n = (int) m;
		
		System.out.println(m);
		System.out.println(n);
		
		
	}

}
