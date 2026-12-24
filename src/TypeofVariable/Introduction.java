package TypeofVariable;

public class Introduction {

	int a;          // Global variable (Non Static)
	static int b;   // Global variable (Static)
	int c;

	// Without or Zero arguments 
	Introduction()
	{
		 a = 10;    // Local Variable
		 b = 20;
		 c = a + b;
	}
	
	// with arguments
	Introduction(int x)
	{
		 a = 65;
		 b = 45;
		 c = a + b;
	}
	
	Introduction(char x)
	{
		 a = 45;
		 b = '*';
	}
	
	Introduction(char m, int n)
	{
		 a = 45;
		 b = 90;
		 c = a + b;
	}
	
	static void test()   // static method 
	{
		int g = 45;
		int f = 50;
		System.out.println("Static Method Execute");
	}
	
    void Demo()   //non-static method 
	{
		int g = 45;
		int f = 50;
		System.out.println("Non-Static Method Execute");
	}
	
	
	
	public static void main(String[] args) {
		
	    //Non Static variable call
		Introduction Intro = new Introduction();
		System.out.println("Non static variable print ---> a" + Intro.a);
		System.out.println(Intro.c);
		
		System.out.println("static variable print ---> b" + Introduction.b);
		
		
		Introduction Intro1 = new Introduction(5);
		System.out.println(Intro1.c);
		
		Introduction char1 = new Introduction('$');
		System.out.println(char1.a);
		System.out.println(Introduction.b);
		
		Introduction mix = new Introduction('$', 5);
		System.out.println(mix.a);
		System.out.println(Introduction.b);
		System.out.println(mix.c);
		
		
		// static method call
		Introduction.test();
		
		//Non-Static Method Call 
		Introduction Intro2 = new Introduction();
		Intro2.Demo();
	}
	
}
