package JavaSessions;

public class ConditionalOperatorIFElse {

	public static void main(String[] args) {

		int a = 10;
		int b = 20;

		if (a > b) {
			System.out.println(" a is greater than b");
		} else {

			System.out.println(" b is greater than a");

		}

		if (true) {

			System.out.println("Hii");
		} else {
			System.out.println("Byeee");// Dead code - not reachanble code
		}

		String s1 = "Hello";
		String s2 = "h ello";

		if (s1.equalsIgnoreCase(s2)) {
			System.out.println("both are equal");
		} else {
			System.out.println("Both are not equal");
		}

		int marks = 89;

		if (marks >= 90) {
			if (marks <= 100) {
				System.out.println("PASS");
			} else {
				System.out.println("Wrong number");
			}
		} else {
			System.out.println("FAIL");
		}

		// WAP to find out highest number where three different numbers are given

		int x = 100;
		int y = 400;
		int z = 300;

		if (x > y && x > z) {
			System.out.println("x is greatest");
		} else if (y > z) {
			System.out.println("y is the greatest");
		} else {
			System.out.println(" z is the geratest");
		}

		String browser = "ytr";

		switch (browser) {

		case "chrome":
			System.out.println("Launch chrome browser");
			break;

		case "safari":
			System.out.println("Launch safari browser");
			break;

		case "IE":
			System.out.println("Launch IE browser");
			break;

		case "opera":
			System.out.println("Launch opera browser");
			break;

		default:
			System.out.println("Please pass the correct browser name");
			break;
		}

	}
}
