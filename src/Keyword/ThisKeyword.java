package Keyword;

public class ThisKeyword {
	
	static int a = 10;  //Global static variable 
	       int b = 20;  //Global Non-Static variable 

	       void test() 
	       {
	    	   int a = 25;  //Local Variable
	    	   int b = 75;  //Local Variable
	    	   
	    	   System.out.println(a);
	    	   System.out.println(b);
	    	   System.out.println(ThisKeyword.a);
	    	   System.out.println(this.a);
	    	   System.out.println(this.b);
	       }
	       
	       public static void main(String[] args) 
	       {
			
	    	   ThisKeyword t = new ThisKeyword();
	    	   
	    	   t.b = 100;
	    	   t.test();
	    	   
	    	   System.out.println("===========");
	    	   
	    	   ThisKeyword m = new ThisKeyword();
	    	   m.b = 200;
	    	   m.test();
		   }
}
