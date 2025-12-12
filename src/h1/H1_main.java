package h1;

public class H1_main {

	public static void main(String[] args) {
		Bruch b = new Bruch (25, -5);
		System.out.println(b.zaehler + ":" + b.nenner);
		b.shorten();
		System.out.println(b.zaehler + ":" + b.nenner);
		System.out.println(b.hasSameValueAs(b));
	}

}
