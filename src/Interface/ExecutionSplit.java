package Interface;

public class ExecutionSplit {
	
	public static void main(String[] args) {
		
	//	Testinter ti = new Textinter();  //Super class not create object b/c abstract method 
		
	//	ImpleMumbai Im = new ImpleMumbai();  //implements class not create object b/c abstract method 
	
		// concrete class 
		
		ConcreteMumbai cm = new ConcreteMumbai();
		
		cm.test();
		cm.demo();
		
		System.out.println(Textinter.a);
		System.out.println(ImpleMumbai.a);
		System.out.println(ConcreteMumbai.a);
	
	}

}
