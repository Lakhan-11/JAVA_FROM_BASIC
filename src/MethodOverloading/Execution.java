package MethodOverloading;

public class Execution {
	
	public static void main(String[] args) {
		
		//Hydrabad is having static as well as non-static method
		Hydrabad h = new Hydrabad();
		Hydrabad.test();
		h.test(54);
		
		//Punjab is having static method only 
		Punjab.test1();
		Punjab.test1(55);
		
		//mumbai is having non-static method only 
		Mumbai m = new Mumbai();
		m.test2();
		m.test2(10);
		m.test3();
		m.test3(1);
		
	}

}
