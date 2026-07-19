package ConstructorConcept;

public class Person {

	// class var
	String name;
	int age;
	int empId;
	double salary;
	boolean isPermanent;

	public Person(String name, int empId, double salary) {
		this.name = name;
		this.empId = empId;
		this.salary = salary;
	}

	char gender;

	public Person(String name, int age, int empId, double salary, boolean isPermanent, char gender) {
		this.name = name;
		this.age = age;
		this.empId = empId;
		this.salary = salary;
		this.isPermanent = isPermanent;
		this.gender = gender;
	}

	public static void main(String[] args) {

		Person p1 = new Person("Anu", 34, 123, 23.20, true, 'F');
		System.out.println(p1.name + " " + p1.age);

	}

}
