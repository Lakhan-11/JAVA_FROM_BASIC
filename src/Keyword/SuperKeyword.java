package Keyword;

public class SuperKeyword extends Superclass{
	
	static int a = 10;
	       int b = 20;
	       
	       void test() 
	       {
	    	   System.out.println("Print a of SuperKeyword class  --> " + a);
	    	   System.out.println("Print b of SuperKeyword class  --> " + b);
	    	   
	    	   System.out.println("Print Superclass --> " + Superclass.a);
	    	   System.out.println("Print Keyword used --> " + super.a);
	    	   System.out.println("Print keyword Used --> " + super.b);
	       }

	       public static void main(String[] args) {
			
	    	   SuperKeyword m = new SuperKeyword();
	    	   
	    	   m.b = 500;
	    	   
	    	   m.test();
	    	   
		}
}
