package OOPS_Inheritance;

public class BMW  extends Car{
	
	
	@Override
	public void start() {
		System.out.println("BMW--> Start");
	}
	
	public void autoParking() {
		System.out.println("BMW--->Auto parking");
	}
	
	public static void wheels() {
		System.out.println("BMW --> Wheels");
	}
	
	@Override
	public void engine() {
		System.out.println("BMW--> engine");
	}
	
	
	

}
