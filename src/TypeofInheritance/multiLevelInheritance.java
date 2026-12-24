package TypeofInheritance;

public class multiLevelInheritance extends SingleLevelInheritance {
	
	public static void main(String[] args) {
		
		multiLevelInheritance MI = new multiLevelInheritance();

		int x = MI.demo();
		System.out.println("Non Static Method Print Intro C ---> " + x);
		
		String y = SingleLevelInheritance.test();
		System.out.println("Static Method Print Intro c ---> " + y);

		// All constructor call of Intro class
		new Intro();
		
		new Intro(5);
		
		// variable call Intro call
		System.out.println(MI.a);
		System.out.println(MI.b);
		
		multiLevelInheritance.data();
	}

}
