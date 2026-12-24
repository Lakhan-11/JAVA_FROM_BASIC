package ConditionalStatement;

public class NestedIfStatement {

	public static void main(String[] args) {

		int a = 30;
		int b = 20;
		int c = 70;

		if(a>b) {
			if(b>c) {
				
				System.out.println("b is greater than equal to c --->" + b);
			}
			else {
				
				System.out.println("a is greater than equal to b --->" + a);
			}
		}

	}

}
