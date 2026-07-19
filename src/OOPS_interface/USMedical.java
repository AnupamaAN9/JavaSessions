package OOPS_interface;

public interface USMedical extends WHO{
	
	int admission_fee=50;

	public void orthoServices();

	public void physioServices();

	public void emergencyServices();

	public void audiologyServices();
	
	
	//After JDK 1.8
	//we can have static method with method body  
	public static void minFee() {
		System.out.println("min fee is 10 USD");
	}
	//we can have default method with body
		default void bloodBank() {
			System.out.println("Blood bank");
		}
	

}
