package ConditionalStatement;

public class ThreeWhichSecondLargest {
	
	public static void main(String[] args) {
		
		int a = 5000; 
		int b = 5000;
		int c = 5000;
		
		if(a>b) 
		{
			if(a>c)
			{	
				if(b>c)
				{	
				    System.out.println("b is second largest --> " + b);
			    }
		        else
			    {
				    System.out.println("c is second largest --> " + c);
			    }
		    }
			else 
			{
				System.out.println("a is second largest --> " + a);
			}
		}
		else 
		{
		if(b>c)
		   {
		   if(a>c)
		        {
					System.out.println("c is second largest --> " + a);
				}
			    else
			    {
			         System.out.println("a is second largest --> " + c);
			    }	
		   }
		else
		{
			System.out.println("b is second largest --> " + b);
		}
	   } 
	}
}
