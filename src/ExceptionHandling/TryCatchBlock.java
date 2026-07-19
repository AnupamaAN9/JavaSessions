package ExceptionHandling;

public class TryCatchBlock {

	public static void main(String[] args) {

		System.out.println("Hi");

		System.out.println("Hi");
		System.out.println("Hi");

		try {
			System.out.println("hello");
			int i = 8 / 0;
			System.out.println("testing");
		} catch (ArithmeticException e) {

			System.out.println("Some exception is coming..bye");
			e.printStackTrace();

		}

		System.out.println("Hi");
		System.out.println("Hi");
	}
}
