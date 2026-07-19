package ConstructorConcept;

public class Employee {

	// class var
	String name;
	int age;
	int empId;
	double salary;
	boolean isPermanent;
	char gender;

	// Constructor of the class

	public Employee() {
		System.out.println("default emp contructor...");
		System.out.println("Hello emp..");
	}
	
	public Employee(int i) {
		System.out.println("1 param constructor"+i);
	}
	
	public Employee(int a,int b) {
		System.out.println("2 param constructor" +a +b);
	}
	
	public static void main(String[] args) {
		//Constructor will be called when we create the object class
		System.out.println("Hello");
		Employee e1=new Employee();
		Employee e2=new Employee(10);
		Employee e3=new Employee(10,20);
		
		
	}

}
