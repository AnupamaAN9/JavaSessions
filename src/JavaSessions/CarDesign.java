package JavaSessions;

public class CarDesign {

	String name;
	int price;
	String model;
	static int wheels = 4;

	public void start() {
		System.out.println("Car start");
	}

	public void stop() {
		System.out.println("Car stop");
	}

	public static void run() {
		System.out.println("Car run");

	}

	public static void main(String[] args) {

		// 1.Static var or fun can be called directly without creating object

		wheels = 4;
		run();

		// Static var of fun will be stored in Permanent gen . after JDK 1.8 its named
		// as Meta space (increases the memory as required)

		CarDesign c1 = new CarDesign();
		c1.name = "BMW";
		c1.model = "S1";
		c1.price = 80000;

		System.out.println(c1.name + " " + c1.model + " " + c1.price + " " + CarDesign.wheels);

	}

}
