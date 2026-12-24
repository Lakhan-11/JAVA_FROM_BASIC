package Array;

public class ArrayDeclaration {
	
	public static void main(String[] args) {
		
		//array declaration and initialization at the same time 
		
		int a[] = {10, 20, 30, 40};
		
		char b[] = {'@','$','%','&'};
		
		System.out.println(b[0]);
		
		//array declaration and initialization separately
		
		int c[] = new int[5];
		char []d = new char[3];
		
		System.out.println(c[2]);
		System.out.println("print char type --> " + d);
		
		
		//size or length of array always start from zero
		int size = a.length;
		System.out.println("size is = " + size);
		
		for(int i = 0; i<=a.length-1; i++) 
		{
			System.out.println(a[i]);
		}
		
		
		int e[] = {12,24,36,48,60};
		char[]f = {'@','%','5','K'};
		
	//declaration only 
		
		int g[] = new int [4];
		String []h = new String[2];
 
		g[0] = 58;
		g[1] = 48;
		g[2] = 38;
		g[3] = 28;
		
		h[0] = "lakhan";
		h[1] = "class";
		
		System.out.print(h[0] + " ");
		System.out.println(h[1]);
 }
}
