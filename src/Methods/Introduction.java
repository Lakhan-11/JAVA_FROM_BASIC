package Methods;

//Method or function are used for code re-usability purpose
public class Introduction {

	// Regular or user define method declared by programmer

	// Non static method
	void lakhan() {
		int a = 10;
		int b = 20;

		int c = a + b;
		System.out.println("Non static Method execute --> " + c);
	}

	// Static method
	static void patil() {
		int d = 40;
		int e = 30;

		int f = d + e;
		System.out.println("Static method execute --> " + f);
	}

	// Declared return method
	static int Dapora() {
		int x = 100;
		int y = 200;

		int z = x + y;

		return z;
	}

	// System define method --> declared by programmer but in-build in jdk
	public static void main(String[] args) {

		// Non-Static method call
		Introduction introduction = new Introduction();
		introduction.lakhan();

		// Static method call
		patil();
		Introduction.patil();
		
	    int M = Dapora();
	    System.out.println("Declared return Method execute --> " + M);

	}
}
