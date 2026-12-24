package TypeofInheritance;

public class Intro {
	
	 int a;
	 int b;
	 int c;
	 static int m;
	 static int n;
	 static int p;
	
	//Non Static Constructor
	public Intro(){
		a = 10;
		b = 20;
		c = a + b;
		System.out.println("constructor print intro class --> " + c);
	}
	
    // Static Constructor
	 public Intro(int x) {		 
		m = 95;
		n = 5;		
		p = m + n;
		System.out.println("Static constructor call of Intro class ---> " + p);		 
	 }
	
	
	public int demo() {
		
		a = 40;
		b = 60;
		c = a + b ;
		
		return c ;
	}
	
	public static String test() {
		
		String a = "Lakhan";
		String d = " ";
		String b = "Patil";
		
		String c = a + d + b;
		
		return c ;
	}

}
