package ExceptionHandling;

public class TryCatchException2 {

	String name = "Tom";

	public static void main(String[] args) {

		System.out.println("Hi");

		TryCatchException2 obj = new TryCatchException2();

		System.out.println(obj.name);

		try {
			int i = 9 / 0;
		} catch (Throwable t) {

		}

	}

}
