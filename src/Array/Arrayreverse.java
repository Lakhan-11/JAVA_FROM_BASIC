package Array;

public class Arrayreverse {

	public static void main(String[] args) {

		int a[] = { 12, 24, 36, 48, 60 };

		for (int i = a.length - 1; i >= 0; i--) {
			System.out.println(a[i]);
		}

		//print horizontal
	
		for (int i = a.length - 1; i >= 0; i--) {
			System.out.print(a[i] + ",");
		}

	}

}
