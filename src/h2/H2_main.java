package h2;

public class H2_main {
	public static void main(String[] args) {
		boolean a = false;
		boolean b = false;
		boolean c = false;
		boolean x = true;
		boolean y = true;
		int input = 10;
		if (input == 10 || input == 11) {
			x = true;
		} else
			x = false;
		if (input == 11 || input == 1) {
			y = true;
		} else
			y = false;

		if (x && y) {
			a = true;
		} else
			a = false;
		if (x || y) {
			b = true;
		} else
			b = false;
		if (!y) {
			c = true;
		} else
			c = false;
		System.out.println("x:" + x + " y:" + y + " a:" + a + " b:" + b + " c:" + c);

	}

}
