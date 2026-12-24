package ConditionalStatement;

public class FiveWhichLargest {
	
	public static void main(String[] args) {
		
	int a = 100;
	int b = 200;
	int c = 300;
	int d = 400;
	int e = 500;
	
	if(a>b) {
		if(a>c) {
			if(a>d) {
				    if(a>e)
				    {
					    System.out.println("a is largest --> " + a);
				    }
				    else
				    {
					    System.out.println("e is largest --> " + e);
				    }					
				}
			}
		}
	else {
		if(b>c) {
			if(b>d) {
				if(b>e) 
				{
					System.out.println("b is largest --> " + b);
				}
				else 
				{
					System.out.println("e is largest --> " + e);
				}
			}
		}
		else {
			if(c>d) {
				if(c>e) 
				{
					System.out.println("c is largest --> " + c);
				}
				else
				{
					System.out.println("e is largest --> " + e);	
				}				
		    }
		   else {
				if(d>e) 
				{
					System.out.println("d is largest --> " + d);	
				}
				else
				{
						System.out.println("e is largest --> " + e);
				}
			}
		 }
      }
   }
}