package ForLoops;

public class StarPrintLogicProgram {

	public static void main(String[] args) {

		// Print this pattern
		// *****
		// *****
		// *****
		// *****
		// *****

//		for (int j = 1; j <= 5; j++) 
//		{
//			for (int i = 1; i <= 5; i++) 
//			{
//				System.out.print("*");
//			}
//
//			System.out.println("");
//		}

		// print this pattern
		// *
		// **
		// ***
		// ****
		// *****

//		for (int j = 1; j <= 5; j++) 
//		{
//			for (int i = 1; i <= j; i++)
//			{
//				System.out.print("*");
//			}
//			System.out.println(" ");
//		}

		// print this pattern (Inverted)
		// *****
		// ****
		// ***
		// **
		// *

//		for (int j = 5; j>=1; j--)
//		{
//			for (int i = 1; i <= j; i++) 
//			{
//				System.out.print("*");
//			}
//			System.out.println("");
//		}

		// print this pattern (Mirror)
		// *
		// **
		// ***
		// ****
		// *****

//		for (int j = 1; j <= 5; j++) 
//		{
//			for (int i =(5-j); i>=1; i--) 
//			{
//				System.out.print(" ");
//			}
//			for (int k = 1; k <= j; k++) 
//			{
//				System.out.print("*");
//			}
//			System.out.println("");
//		}

		// print this pattern (Mirror inverted)
		// *****
		// ****
		// ***
		// **
		// *

//		for (int j = 5; j >= 1; j--) 
//		{
//			for (int i =(5-j); i>=1; i--) 
//			{
//				System.out.print(" ");
//			}
//			for (int k = 1; k <= j; k++) 
//			{
//				System.out.print("*");
//			}
//			System.out.println("");
//		}

		// print this pattern (pyramid pattern)
		//     *
		//    * *
		//   * * *
		//  * * * *
		// * * * * *

//		for (int j = 1; j <= 9; j++) 
//		{
//			for (int i = (9 - j); i >= 1; i--) 
//			{
//				System.out.print(" ");
//			}
//			for (int k = 1; k <= j; k++) 
//			{
//				System.out.print("* ");
//			}
//			System.out.println("");
//		}

		// print this pattern (Inverted pyramid pattern)
		// * * * * *
		//  * * * *
		//   * * *
		//    * * 
		//     *

//		for (int j =9; j >= 1; j--) 
//		{
//			for (int i = (9 - j); i >= 1; i--)
//			{
//				System.out.print(" ");
//			}
//			for (int k = 1; k <= j; k++) 
//			{
//				System.out.print("* ");
//			}
//			System.out.println("");
//		}

		//Same Above but one star print than instead of two is three 
		
//		for (int j = 1; j <= 9; j++) 
//		{
//			for (int i = (9 - j); i >= 1; i--) 
//			{
//				System.out.print(" ");
//			}
//			for (int k = 1; k <=(j*2-1); k++) 
//			{
//				System.out.print("*");
//			}
//			System.out.println("");
//		}
		
		//Same Above but one star print than instead of two is three (Inverted)
//		for (int j =9; j >= 1; j--) 
//		{
//			for (int i = (9 - j); i >= 1; i--)
//			{
//				System.out.print(" ");
//			}
//			for (int k = 1; k <= (j*2-1); k++) 
//			{
//				System.out.print("*");
//			}
//			System.out.println("");
//		}
		
	    //Print Like this
		
		// *
		//   *
	    // *    *
		//   *     *
		// *	*     *
		//   *     *
		// *	*
		//   *
        // *		
		
		
		for(int b=1; b<=5; b++) 
		{
			for(int a = 1; a<=b; a++) 
			{
				System.out.print("*");
			}
			    System.out.println("");
		}
		
	    for(int b = 5; b>=1; b--) 
	    {
	     for(int a=(5); a<=b; a++) 
	     {
	    	 System.out.print("*");
	     }
	        System.out.println("");
	    }
	    
	    //Print Like this(Inverted)
	    
	    for(int b=1; b<=10; b++) 
		{
			for(int a = (10-b); a>=1; a--) 
			{
				System.out.print("  ");
			}
			for(int a=1; a<=b; a++) 
			{
				System.out.print("  * ");
			}
			    System.out.println("");
		}
	    for(int b =9; b>=1; b--) 
	    {
	     for(int a=(10-b); a>=1; a--) 
	     {
	    	 System.out.print("  ");
	     }
	     for(int a=1; a<=b; a++) 
	     {
	    	 System.out.print("  * ");
	     }
	        System.out.println("");
	    }
		
		
	}
}
