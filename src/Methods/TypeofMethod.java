package Methods;

public class TypeofMethod {

	// static method
	static void test() {
		System.out.println("static method call");
	}

	// Static Method Without return
	static void add(int a, int b) {
		int c = a + b;
		System.out.println("Add Two Number Print  --> " + c);
	}

	// Static Method With return (int type returns)
	static int addreturn(int a, int b) {
		int c = a + b;
		return c;
	}

	// Non static method
	void Demo() {
		System.out.println("Non Static Method");
	}

	// Non Static Method Without return
	void addNon(int a, int b) {
		int c = a + b;
		System.out.println("Add Two Number Print Non S--> " + c);
	}

	// Non Static Method With return (int type returns)
	int addreturnNon(int a, int b) {
		int c = a + b;
		return c;
	}

	public static void main(String[] args) {

		// Static call
		TypeofMethod.test();
		TypeofMethod.add(10, 20);
		TypeofMethod.add(100, 200);
		TypeofMethod.add(1000, 4000);
		int f = TypeofMethod.addreturn(50, 45);
		System.out.println("Print Through return variable ---> " + f);

		// Non static call
		TypeofMethod t = new TypeofMethod();
		t.Demo();
		t.addNon(50, 55);
		int e = t.addreturnNon(155, 255);
		System.out.println("Print Through return variable Non s ---> " + e);

	}
}
