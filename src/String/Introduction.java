package String;

public class Introduction {
	
	public static void main(String[] args) {
		
		String a = "Velocity";  // Constant pool area
		
		String b = "Velocity";  // Constant pool area
		
		System.out.println(a == b);  //True
		
		System.out.println("===============");
		
		String c = "Velocity";
		
		String d = "velocity";
		
		System.out.println(c == d);  //false
		
		System.out.println("===============");
		
		String x = new String("Velocity"); // Non-Constant pool area
		String y = new String("Velocity"); // Non-Constant pool area
		
		System.out.println(x);
		System.out.println(y);
		
		System.out.println("===============");
		
		System.out.println(x == y);
		
		System.out.println("===============");
		
		System.out.println(a == b);  // true
		System.out.println(x == y);  // false
		System.out.println(a == x);  // false
		System.out.println(a == y);  // false
		System.out.println(b == x);  // false
		System.out.println(b == y);  // false
		
		//  (==) means memory location of string
		//  (.equal) Compare data of string
	}
	
	
	
    

}
