package h2;

public class H2_main {

	public static void main(String[] args) {
		int i, j, k, min, max;
		i = 2999;
		j = 10000;
		k = -100;
		min = 0;
		max = 0;
		if (i < j) {
			min = i;
			max = j;
		} else {
			min = j;
			max = i;
		}
		if (max < k) {
			max = k;
		}
		if (k < min) {
			min = k;
		}
		System.out.println(min);
		System.out.println(max);
	}

}
