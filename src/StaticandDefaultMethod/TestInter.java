package StaticandDefaultMethod;

public interface TestInter {
	
	void test();
	
	void demo();
	
	int a = 10;
	
	static void alpha()    //Public 
	{
		System.out.println("static method of Interface");
	}
	
	//introduce jdk 1.8
	default void beta()     //Public 
	{   
		System.out.println("Default method of interface");
	}

}
