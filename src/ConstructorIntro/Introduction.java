package ConstructorIntro;

public class Introduction {
	
	int a;    // Global variable 
	int b;
	int c;

	// Without or Zero arguments 
	Introduction()
	{
		 a = 10; 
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
	
	public static void main(String[] args) {
		
	
		
		Introduction Intro = new Introduction();
		System.out.println(Intro.c);
		
		Introduction Intro1 = new Introduction(5);
		System.out.println(Intro1.c);
		
		Introduction char1 = new Introduction('$');
		System.out.println(char1.a);
		System.out.println(char1.b);
		
		Introduction mix = new Introduction('$', 5);
		System.out.println(mix.a);
		System.out.println(mix.b);
		System.out.println(mix.c);
		
		//This above mention all constructor is called constructor overloading
	}
}
