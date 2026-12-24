package AccessSpecifier;

public class Katraj {

	// Static with constructor
	public static int a = 60;
	static int b = 40;
	private static int c = 30;
	protected static int d = 10;

	// Non Static
	public int e = 70;
	int f = 40;
	private int g = 30;
	protected int h = 10;

	public Katraj() {
		a = 70;
		e = 60;
	}

	public Katraj(int p) {
		b = 30;
		f = 30;
	}

	public Katraj(char q) {
		c = 10;
		g = 20;
	}

	public Katraj(int q, int p) {
		d = 20;
		h = 20;
	}

	public static void main(String[] args) {

		// Static call
		new Katraj();
		System.out.println(a);

		new Katraj(34);
		System.out.println(b);

		new Katraj('$');
		System.out.println(c);

		new Katraj(10, 20);
		System.out.println(d);

		// Non static call
		Katraj k = new Katraj();
		System.out.println(k.e);

		Katraj p = new Katraj(34);
		System.out.println(p.f);

		Katraj l = new Katraj('$');
		System.out.println(l.g);

		Katraj g = new Katraj(10, 20);
		System.out.println(g.h);

	}

}
