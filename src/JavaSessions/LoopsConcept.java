package JavaSessions;

public class LoopsConcept {

	public static void main(String[] args) {

		int j = 1;

		// While loop
		while (j <= 10) {
			System.out.println(j);
			j++;
		}

		// do-while loop
		int k = 1;
		System.out.println("********");
		do {
			System.out.println(k);
			k++;
		} while (k <= 10);

		System.out.println("---------------");

		for (int i = 1; i <= 10; i++) {

			System.out.println(i);
		}

		/*
		 * Infinite loop for(;;) { System.out.println("Anuuuu"); }
		 */

		// even numbers 2 4 6 8 10

		for (int even = 0; even <= 10; even = even + 2) {
			System.out.println(even);
		}

		// odd numbers 1 3 5 7 9

		System.out.println("Odd numbers");

		for (int odd = 1; odd <= 10; odd = odd + 2) {
			System.out.println(odd);
		}

	}

}
