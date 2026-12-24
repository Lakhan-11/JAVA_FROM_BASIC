package AccessSpecifier;

public class Dadar {
	
	public static int a = 10;
	static int b = 45;
	private static int c = 36;
	protected static int d = 87;
	
	static void test() {
		System.out.println(a);
	}
	
	public int e  = 70;
	int f = 40;
	private int g = 30;
	protected int h = 10;
	
	void test1() {
		System.out.println(e);
	}
	
	public static void main(String[] args) {
		
		System.out.println(a);  // Public
		System.out.println(b);  // default
		System.out.println(c);  // private
		System.out.println(d);  // protected 
		Dadar.test();
		
		
		Dadar d = new Dadar();
		System.out.println(d.e);
		System.out.println(d.f);
		System.out.println(d.g);
		System.out.println(d.h);
		d.test1();
	}

}
