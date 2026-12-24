package String;

public class MethodsOfString {
	
	public static void main(String[] args) {
		
		String a = "Velocity";
		String x = "Velocity";
		String y = new String("Velocity");
		
		String b = "velocity";
		
		String c = "Lakhan";
		
		String d = "Patil";
		
		// String class method
		
		//1)  .equal method :-> used to data comparison data same or not

		System.out.println(a.equals(x));  // true --> Return type boolean
		
		System.out.println(a.equals(b));
		
		
		//2)  .equals IgnoreCase Method :-> used to check character to character does not matter character is capital or small
		 
		boolean eim = a.equalsIgnoreCase("veLocity");
		System.out.println(".equals IgnoreCase Method --> " + eim); //true
		
		//3) .to UpperCase Method :-> used to convert all string in upper case
		
	    // { return type -> String }
		
		String u = c.toUpperCase();
		System.out.println("toUpperCase method --> " + u);
		
		//4) .to LowerCase Method :-> used to convert all string in lower case 
		
		// { return type -> String }
		
		String l = u.toLowerCase();
		System.out.println("toLowerCase method --> " + l);
		
		//5) .CharAt Method :-> used to show index number of character present in given string
		
		// { return type -> Character }   arguments accept --> integer type (i.e index value)
		
		char cAt = a.charAt(2);
		System.out.println(".charAt Method --> " + cAt);
		
		//6) .length Method :-> used to count the character of string. it is also count space because space is character
		
		// { return type -> integer } 
		
		int size = a.length();
		System.out.println(".length Method --> " + size);
		
		//7) .concat Method :-> means add another string in front of mentioned string
		
		// { return type -> String } 
		
		String cm = a.concat(" Class");
		System.out.println(".concat Method --> " + " " + cm);
		
		//8) .indexOf method :-> used to show first index of repeated string character present in given string 
		
		// { return type -> integer }    arguments accept --> int ch  (negative index is not considered)
		
		int iOf = c.indexOf("a");
		
		System.out.println(".indexOf(c) Method --> "+ iOf);
		
		//9) .lastIndexof Method :-> used to first index of repeated string and present last repeated and count show last repeated of given string
		
		// { return type -> integer }   arguments accept --> int ch
		
		int liOf = c.lastIndexOf("a");
		System.out.println(".lastIndexof(c) Method --> " + liOf);
		
		//10) .replace Method :-> used to replace the words present in the string

		// { return type -> String } 
		
		String rm = d.replace("i", "e");
		System.out.println(".replace Method --> " + rm);
		
		//11) .trim Method :-> used to trim or delete the spaces before string and after string removes spaces starting and ending  
		
		// { return type -> String } 
		
		String MNP = "      Velocity class_pune";
		
		String trim = MNP.trim();
		System.out.println(".trim Method Before use--> " + MNP);
		System.out.println(".trim Method After use --> " + trim);
		
		//12) .Split Method :-> used to split a string into multiple strings given the delimiter that separate them
		
		//{ return type -> String[] }   string of array
		
	    String[]h=	MNP.split("_");
     	for(int i=0; i<h.length; i++)
     	{
	     	System.out.println(".Split Method --> " + h[i]);
	    }
     	
     	//13) .substring(int begin index) Method :-> used to index value from string 
     	
     	//{ return type -> String }   arguments accept --> integer type 
	
     	String f = a.substring(4);
     	String ss = MNP.substring(15);
     	System.out.println(".substring Method --> " + f);
     	System.out.println(".substring Method MNP --> " + ss);
     	
     	//14) .substring(int begin index, int end index) Method :-> used to given middle values of index given

     	//{ return type -> String }   arguments accept --> integer type 
     	
     	String pm = a.substring(4, 8);
     	
     	System.out.println(".substring middle string Method --> " + pm);
     	
	}
}