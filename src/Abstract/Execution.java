package Abstract;

public class Execution {
	
	public static void main(String[] args) {
		
		//We can not create object of abstract class
		//Mumbai m = new Mumbai();
		//Pune p = new Pune();
		
		Thane t = new Thane();
		
		t.alpha();
		t.demo();
		t.beta();
		
		Mumbai.test();
		
		Pune.test();
		
		Thane.test();
		
	}

}
