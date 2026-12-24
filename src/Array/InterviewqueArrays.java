package Array;

public class InterviewqueArrays {

	public static void main(String[] args) {
	
	//	1) print all elements of an array
		int a[] = {12, 24, 36, 48, 60};
		int b[] = {60, 48, 37, 24, 12};
		for(int i =0 ; i<=a.length-1; i++) 
		{
			//b=a;
			System.out.println(b[i]);
		}
	
	//  2) find length of an array	
	    int length = a.length-1;
		System.out.println("find length of array --> " + length);
		
		 System.out.println("-------------------------------------");
		
	//  3) find the sum of all elements
		int lap[] = {10, 20, 30, 40};
		int sum = 0;
		for(int i=0; i<lap.length; i++)
		{
			 sum += lap[i] ;
		}
		System.out.println("Print sum of all elements --> " + sum);
		
		 System.out.println("-------------------------------------");
		
	//  4) find	the largest elements of array
		
		int lar[]  = {10, 50, 20, 30};
		
		int largest = lar[0];
		
		System.out.println("Before largest find ---> " + largest);
		
		for(int i =0; i<lar.length; i++)
		{
			if(lar[i] > largest) 
			{
				largest = lar[i];
			}
		}
		System.out.println("Largest elements of array --> " + largest);
		
		 System.out.println("-------------------------------------");
		
	//	5) find the smallest elements of array 
		
		int small[] = {10, 50, 5, 30};
		
		int smallest = small[0];
		
		System.out.println("Before smallest find ---> " + smallest);
		
		for(int i =0; i<small.length; i++) 
		{
			if(small[i] < smallest) 
			{
				smallest = small[i];
			}
		}
		System.out.println("Smallest elements of array -->" + smallest);
		
		 System.out.println("-------------------------------------");
		
	//  6) 	find the average of array element 
	//	Ans :- To find the average of array element use formula 
	//	Average :- sum of all elements / number of elements 
		
		int ave[] = {10, 20, 30, 40}; 
		
		int avesum = 0;
		
		for(int i = 0; i<ave.length; i++)
		{
			avesum = avesum + ave[i];
		}
		
		double average = (double) avesum / ave.length ;
		
		System.out.println("Average of aaray element --> " + average);
		
		 System.out.println("-------------------------------------");
		
	// 7) find count even and odd numbers in an array
		//Logic :-> if a number is divisible by 2 (num%2 ==0) it is even
		
		int EvenOdd[] = {10, 15, 20, 25, 30, 8, 3};
		
		int EvenCount = 0;
		int OddCount = 0;
		
		for(int i = 0; i<EvenOdd.length; i++)
		{
			if(EvenOdd[i] % 2 == 0)
			{
				EvenCount++;
			}
			else
			{
				OddCount++;
			}
		}
		System.out.println("find Even Count of array --> " + EvenCount);
		System.out.println("find Odd Count of array --> " + OddCount);
		
		 System.out.println("-------------------------------------");
		
	//  8) Reverse an array
		int Reverse[] = {60, 48, 36, 24, 12};
		
		System.out.println("Reverse array");
		for(int i =Reverse.length-1 ; i>=0; i--) 
		{
			System.out.println(Reverse[i]);
		}
		
		 System.out.println("-------------------------------------");
		
	//  9) Swap two elements of array
		
		int []arr = {12, 24};
		
		System.out.println("Before swapping");
		
		System.out.println(arr[0] + " " + arr[1]);
		
		int temp = arr[0];
		arr[0] = arr[1];
		arr[1] = temp;
		
		System.out.println("After swapping");
		System.err.println(arr[1] + " " + arr[0]);
		
		 System.out.println("-------------------------------------");
		
	// 10) Find Second largest element of an array	
		int slarg[] = {10, 60, 20, 30, 51};
		
		int largests = slarg[0];
		int slargests = slarg[0];
		
		for(int i = 1; i<slarg.length; i++)
		{
			if(slarg[i] > largests)
			{
				slargests = largests;
				largests = slarg[i];
			}
			else if(slarg[i] > slargests && slarg[i] !=largest)
			{
				slargests = slarg[i];
			}
		}
		System.out.println("Find Second largest of given array --> " + slargests);
		
		 System.out.println("-------------------------------------");
	
		//  11) Find Second Smallest element of an array
		
		int SSmall[] = {10, 2, 3, 4, 5};
		int Smallest = SSmall[0];
		int SecondSmallest = SSmall[0];
		
		for(int i = 1; i<SSmall.length; i++)
		{
			if(SSmall[i] < Smallest)
			{
				SecondSmallest = Smallest;
				Smallest = SSmall[i];
			}
			else if(SSmall[i] < SecondSmallest && SSmall[i] !=Smallest)
			{
				SecondSmallest = SSmall[i];
			}
		}
		System.out.println("Find Second Smallest of given array --> " + SecondSmallest);
		
		 System.out.println("-------------------------------------");
		
		//  12) Find duplicate element of an array	
		
		int dup[] = {10, 20, 10, 30, 20}; 
		
		for(int i = 0; i<dup.length; i++)
		{ 
			for(int j = i + 1; j<dup.length; j++)
		    {
		    	if(dup[i] == dup[j]) 
		     	{
				    System.out.println(dup[i]);
			    }
		    }
		}
		 System.out.println("-------------------------------------");
		
	//  13) Search element of an array	
	//  given task search = 30
		
		int ser[] = {10, 20, 30, 40};
		
		int search = 40;
		boolean found = false;
		
		for (int i = 0; i<ser.length; i++) 
		{
		   if(ser[i] == search)
		   {
			   System.out.println("Search is Found at Index --> " + i);
			   found = true;
			   break;
		   }
		}
		
		if(!found)
		{
			System.out.println("Search Element is Not Found");
		}
		
		 System.out.println("-------------------------------------");
		
   //   14) Move all zeros to end given array
		
		int all[] = {1, 0, 2, 0, 3};
		int index = 0 ; 
		
		for(int i = 0; i<all.length; i++)
		{
			if(all[i] !=0)
			{
				all[index] = all[i];
				index++;
			}
		}
		
		while(index < all.length) 
		{
			all[index] = 0;
			index++;
		}
		
		for(int find : all)
		{
			System.out.println(find + " ");
		}
		
		 System.out.println("-------------------------------------");
		
	//  15) Find Missing Number given array	
	
		int miss[] = {1, 2, 3, 5};
		
		int n = 5;
		int expectedsum = n * (n + 1)/2;
		int actualsum = 0;
		
		for(int i=0; i<miss.length; i++) 
		{
			actualsum += miss[i];
		}
		
		int missingNbr = expectedsum - actualsum;
		System.out.println("Find Missing Nbr is ---> " + missingNbr);
		
		 System.out.println("-------------------------------------");
		
    //  16) multiple number swapping
		
		//logic
		//b[i] = a[3-i]  or we can write this in code 
		//b[i] = a[(a.length-1-i)]
		
	     int c[] = {12, 30, 40, 60};
	     int d[] =new int[c.length];
		
		 for(int i = 0; i<a.length-1; i++) 
		 {
			 d[i] = c[(c.length-1)-i];
			System.out.println("print vlaue of loop --> " + d[i]);
		 }
		 System.out.println("-------------------------------------");
		 
    //   17)find Count Frequency of given array
		 
		 int count[] = {10, 20, 10, 30, 20, 10};
		 
		 for(int i= 0; i<count.length; i++)
		 {
			 int counts = 1;
			 boolean visited  = false;
			 
			 for(int k = 0; k<i; k++)
			 {
				 if(count[i] == count[k])
				 {
					 visited = true ;
					 break;
				 }
			 }
			 
			 if(visited)
			 continue;
			 
			 for(int j=i+1; j<count.length; j++) 
			 {
				 if(count[i] == count[j])
				 {
					 counts++;
				 }
			 }
			 System.out.println(count[i] + " = " + counts);
		 }
		 System.out.println("-------------------------------------");
		 
	 //  18) Sort array (Bubble sort) without using Arrays.sort();
		 
		 int bsort[] = {50, 10, 40, 20};
		 
		 for(int i = 0; i<bsort.length - 1; i++)
		 {
			 for(int j = 0; j < bsort.length-1-i; j++)
			 {
				 if(bsort[j]>bsort[j+1])
				 {
					 int temps = bsort[j];
					 bsort[j] = bsort[j + 1];
					 bsort[j + 1] = temps;
				 }
			 }
		 }
		 
		 for(int sort : bsort) {
			 System.out.println(sort + " ");
		 }
		 
		 System.out.println("-------------------------------------");
		 
	//   19) Merge Two Array
		 
		 int m[] = {1, 2, 3, 4};
		 int o[] = {5, 6, 7, 8};
		 
		 int p[] = new int[m.length +  o.length];
		 
		 for(int i=0; i<m.length; i++)
		 {
			 p[i] = m[i];
		 }
		 
		 for(int i=0; i<o.length; i++)
		 {
			 p[m.length + i] = o[i];
		 }
		 
		 for(int merge : p) 
		 {
			 System.out.print(merge + " ");
			 System.out.println();
		 }
		
		 System.out.println("-------------------------------------");
		 
	 //  20) reverse array without extra array
		 
		 int arrays[] = {10, 20, 30, 40};
		 
		 int start = 0;
		 int end = arrays.length-1;
		 
		 while(start < end)
		 {
			 int temps1 = arrays[start];
			 arrays[start] = arrays[end];
			 arrays[end] = temps1;
			 
			 start++;
			 end--;
		 }
		 for(int reverse : arrays) 
		 {
			 System.out.print(reverse + " ");
			 System.out.println();
		 }
		
		 System.out.println("-------------------------------------");
		 
    //  21) Find Common Elements in two arrays
		 
		 int x[] = {1, 2, 3, 4};
		 int y[] = {3, 4, 5, 6};
		 
		 for (int i = 0; i<x.length; i++) 
		 {
			 for(int j = 0; j<y.length; j++)
			 {
				 if(x[i] == y[j])
				 {
					 System.out.println(x[i]);
				 }
			 }
		 }
		 
		 System.out.println("-------------------------------------");
		 
    //   22) Pair sum equals target
		 
		 int pair[] = {2,7,11,15};
		 
		 int target = 9;
		 
		 for(int i = 0; i<pair.length; i++)
		 {
			 for(int j = i+1; j<pair.length; j++)
			 {
				 if(pair[i] + pair[j] == target) 
				 {
					 System.out.println(pair[i] + " + " + pair[j]);
				 }
			 }
			 
		 }
	}
}
