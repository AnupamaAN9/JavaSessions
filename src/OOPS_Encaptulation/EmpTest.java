package OOPS_Encaptulation;

public class EmpTest {

	public static void main(String[] args) {
		
		Employee emp= new Employee();
		emp.setName("Anupama");
		System.out.println(emp.getName());
		
		Company c1=new Company();
		c1.setName("TVS");
		System.out.println(c1.getName());
		
		c1.getPolicyInfo();

	}

}
