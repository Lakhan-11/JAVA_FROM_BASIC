package ConditionalStatement;

public class ThreeWhichLargest {

	public static void main(String[] args) {
		
		int a = 1000; 
		int b = 2000;
		int c = 3000;
		
		if(a>b) 
		{
			if(a>c)
			{	
				System.out.println("a is largest --> " + a);
			}
		    else
			{
				System.out.println("c is largest --> " + b);
			}
		}	
		else 
			{
			if(b>c)
				{
					System.out.println("b is largest --> " + b);
				}
			else
			{
			      System.out.println("c is largest --> " + c);
			}	
		}	
	}
}