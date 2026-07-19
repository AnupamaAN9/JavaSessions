package JavaSessions;

public class StringManipulation {

	public static void main(String[] args) {

		String str = "This is my first java code and i am so happy";

		System.out.println(str.length());// 44

		System.out.println("Li=" + 0);
		System.out.println("Hi = " + (str.length() - 1));

		System.out.println(str.charAt(0));
		System.out.println(str.charAt(0));
		System.out.println(str.charAt(0));

		System.out.println(str.indexOf("m"));
		System.out.println(str.indexOf("i"));// 1st occurrence of i
		System.out.println(str.indexOf("i", str.indexOf("i") + 1));// 2nd occurrence of i

		System.out.println(str.indexOf("java"));
		System.out.println(str.indexOf("Anu"));

		// trim

		String s = "   hello   ";
		System.out.println(s.trim());

		// replace
		System.out.println(s.trim().replace(" ", ""));

		String dob = "01-01-1990";
		System.out.println(dob.replace("-", "/"));

		// upper/lower cases:
		String s1 = "this is my java code";
		System.out.println(s1.toUpperCase());

		String s2 = "HELLO ANUPAMA HERE";
		System.out.println(s2.toLowerCase());

		// contains
		String s3 = "Your browser is Chrome";
		System.out.println(s3.contains("Chrome"));

		String browser = "chrome";

		if (browser.contains("chrome")) {
			System.out.println("launch chrome browser");
		}

		String f1 = "Hello world";
		String f2 = "Hello World ";

		System.out.println(f1.equals(f2));
		System.out.println(f1.equalsIgnoreCase(f2));
		System.out.println(f1.equalsIgnoreCase(f2.trim()));

		System.out.println(f1.concat(f2));
		System.out.println(f1 + f2);

		// split:

		String lang = "Java;Python;JavaScript;Ruby";
		String lanuange[] = lang.split(";");

		for (String ss : lanuange) {
			System.out.println(ss);

		}

		System.out.println("-------------");

		for (int i = 0; i < lanuange.length; i++) {
			System.out.println(lanuange[i]);
		}

		String test = "xXtestingxXXSeleniumxXCucumber";

		String tester[] = test.split("xX");

		System.out.println("---> " + tester[0]);
		System.out.println("---> " + tester[1]);
		System.out.println("---> " + tester[2]);
		System.out.println("---> " + tester[3]);

		// Substring
		String main = "Your total amount is 3000 ";

		System.out.println(main.substring(5));
		System.out.println(main.substring(5, 12));
		System.out.println(main.substring(main.indexOf("is") + 3, main.length()));
		String amount = main.substring(main.indexOf("is") + 3, main.length());

		System.out.println(amount + 200);

		int amountVal = Integer.parseInt(amount);
		System.out.println(amountVal);

		System.out.println("*************");

		String enroll = "Your transaction id is 12345 please enroll";

		System.out.println(enroll.substring(enroll.indexOf("is") + 3, enroll.length() - 14));

		System.out.println();

	}

}
