package h3;

public class H3_main {

	public static void main(String[] args) {
		int i, j, k;
		i = 300;
		j = 100;
		k = -10;

		boolean b1 = i > j;
		boolean b2 = i > 200;
		boolean b3 = j > 100;

		if (b1) {
			k = 1;
			if (b2) {
				k = 2;
				if (b3) {
					k = 3;
				}

			}

		}
		if (!b1 && !b2 && !b3) {
			k = 4;
		}
		System.out.println(k);

	}

}
