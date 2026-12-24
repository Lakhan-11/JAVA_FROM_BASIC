package ConditionalStatement;

public class FourWhichLargest {
	
	public static void main(String[] args) {
		
		int a = 400;
		int b = 300;
		int c = 200;
		int d = 100;
		
		if(a>b) {
			if(a>c)
			{
				if(a>d) 
				{
					System.out.println("a is largest --> " + a);					
				}
				else 
				{
					System.out.println("d is largest --> " + d);
				}
			}
		}
	   else {
		    if(b>c) 
		    {
		        if(b>d) 
		        {
						System.out.println("b is largest --> " + b);	
			    }
		        else 
		        {
		        	    System.out.println("d is largest --> " + d);
				}
			}
		    else {
		    	if(c>d)
		    	{
		    		   System.out.println("c is largest --> " + c);
		    	}
		    	else
		    	{
		    		   System.out.println("d is largest --> " + d);
		    	}			
			}
		}	
	}
}
