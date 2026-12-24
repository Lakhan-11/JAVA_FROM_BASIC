package String;

public class InterviewPrep {
		
	public static void main(String[] args) {
		
		String a = "Lakhan";
		String b = "Patil";
		String c = "Lakhan Patil";
		String d = "Selenium Java Automation";
		String Pali = "Madam";
		String isOrNot = "";
		
		
		//1) Reverse String Program
		
		for(int i = a.length()-1; i>=0; i--)
		{
			System.out.print(a.charAt(i));
		}
		System.out.println();
		
		//2)check palindrome string program
	
		for(int i = Pali.length()-1; i>=0; i--) 
		{
			isOrNot = isOrNot + Pali.charAt(i);
		}
		if(isOrNot.equalsIgnoreCase(Pali)) 
		{
			System.out.println("Is Palindrome");
		}
		else
		{
			System.out.println("Is Not Palindrome");
		}
	}

}
