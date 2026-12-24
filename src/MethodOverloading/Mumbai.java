package MethodOverloading;

public class Mumbai {

	// Overloading with non-static only

	void test2() {

		System.out.println("Hello i am non-static method test2 from mumbai ");
	}
	
	void test2(int h) {

		System.out.println("Hello i am non-static method test2 from mumbai with arguments");
	}
	
	int test3() {
		
		System.out.println("BY this method is having return type test3");
		return 0;
	}
	
	double test3(int a) {
		System.out.println("By this method is having return type test3 with arguments");
		return 0;
	}

}
