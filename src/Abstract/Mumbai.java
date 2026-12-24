package Abstract;

public abstract class Mumbai {
	
	void alpha() {
		System.out.println("Non-Static super class that is abstarct");
	}
	
	static void test() {
		System.out.println("static Super class from abstract");
	}
	
	//Abstract Method 
	public abstract void demo();
	
	public abstract void beta();

}
