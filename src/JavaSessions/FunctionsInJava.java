package JavaSessions;

public class FunctionsInJava {

	public static void main(String[] args) {

		FunctionsInJava fn = new FunctionsInJava();
		fn.test();
		int s = fn.add();

		System.out.println(s);
		int s1 = fn.getSum(20, 30);
		System.out.println(s1 + 3 + 30);
		String countryCapital = fn.getCapitalName("UK");
		System.out.println(countryCapital);
		System.out.println(fn.getStudentMarks("Anu"));
		if (fn.launchBrowser("IER")) {
			System.out.println("Start the testcases");
		}else
		{
			System.out.println("Sorry there is no browser");
		}

	}

	// No input no return
	// void-- no return

	public void test() {
		System.out.println("test method");

	}

	// no input some return

	public int add() {
		int a = 100;
		int b = 200;
		int c = a + b;

		return c;

	}

	// some input some return

	public int getSum(int a, int b) {

		int sum = a + b;
		return sum;

	}

	// WAP to get getCapitalName

	public String getCapitalName(String countryname) {

		System.out.println("Getting capital name for " + countryname);

		if (countryname.equals("India")) {
			return "New Delhi";
		} else if (countryname.equals("USA")) {
			return "Washington DC";

		} else if (countryname.equals("UK")) {
			return "London";
		} else {
			System.out.println("Country not fount" + countryname);
			return null;
		}

	}

	// WAP to where passing student name and return marks;

	public int getStudentMarks(String studentName) {

		int marks = 0;

		if (studentName.equals("Naveen")) {
			marks = 90;
		} else if (studentName.equals("Praveen")) {
			marks = 100;
		} else if (studentName.equals("Ritu")) {
			marks = 10;
		} else {
			System.out.println("Studen not found");
			return -1;
		}

		return marks;

	}

	public boolean launchBrowser(String browserName) {

		System.out.println("Launch browser : " + browserName);
		boolean flag = false;

		switch (browserName) {
		case "Chrome":
			System.out.println("launching chrome");
			flag = true;
			break;
		case "IE":
			System.out.println("launching IE");
			flag = true;
			break;
		case "Opera":
			System.out.println("launching Opera");
			flag = true;
			break;

		default:
			System.out.println("Browser not found : " + browserName);
		}
		return flag;

	}

}
