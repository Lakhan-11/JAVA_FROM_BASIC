package TypeofInheritance;

public class SingleLevelInheritance extends Intro {
	
	public static void data() {
		System.out.println("SingleLevelInheritance class Method Print");
	}

	public static void main(String[] args) {

		SingleLevelInheritance SLI = new SingleLevelInheritance();

		int x = SLI.demo();
		System.out.println("Non Static Method Print Intro C ---> " + x);
		
		String y = SingleLevelInheritance.test();
		System.out.println("Static Method Print Intro c ---> " + y);

		// All constructor call of Intro class
		new Intro();
		
		new Intro(5);
		
		// variable call Intro call
		System.out.println(SLI.a);
		System.out.println(SLI.b);
	}

}
