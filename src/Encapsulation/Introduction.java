package Encapsulation;

public class Introduction {
	
	//Hiding the all variable of the class from other classes with the help of private access specifier is called as encapsulation.

	private int a ;
	
	private int b ;
	
	Introduction()
	{
		a = 10;
		b = 20;
	}
	
	Introduction(int x)
	{
		a = 120;
		b = 80;
	}
	
	public void add() 
	{
		int c = a + b;
		System.out.println(c);
	}
	
}
