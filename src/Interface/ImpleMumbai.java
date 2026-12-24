package Interface;

public abstract class ImpleMumbai implements Textinter{

	//now this class implements Textinter interface and only provide one abstract method body 
	//and one is still abstract so because of this we need to declared the abstract class other wise getting compile time error
	//because constructor concepts is not present in interface 
	
	public void test()
	{
		System.out.println("test method from abstract class b/c of implements");
	}
	
	
}
