package AccessSpecifier;

public class Thane {
		public static void main(String[] args) {
			
			System.out.println(Dadar.a);  //Public call
			System.out.println(Dadar.b);  // default
		//	System.out.println(Dadar.c);  //private not call
			System.out.println(Dadar.d);  // protected
		}

}
