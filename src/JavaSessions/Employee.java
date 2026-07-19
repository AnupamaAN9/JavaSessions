package JavaSessions;

import java.util.ArrayList;

public class Employee {

	public static void main(String[] args) {

		Employee e1 = new Employee();
		String asset_Sheetal[] = e1.getEployeeAsset("Sheetal");

		for (String s : asset_Sheetal) {
			System.out.println(s);
		}
		
		System.out.println("*************************************");
		
		ArrayList<String>  orderList_tom=e1.getEmpOrders("Jem");
		System.out.println("total orders : "+orderList_tom.size());
		for(String l:orderList_tom) {
			
			System.out.println(l);
			
		}
		
		

	}

	// WAM : where we have to pass the employee name and return the emp assets list

	public String[] getEployeeAsset(String empName) {

		
		System.out.println("Emploee name is : " + empName);

		String asset[] = new String[4];

		if (empName.equals("Sheetal")) {

			asset[0] = "MacBook";
			asset[1] = "Mouse";
			asset[2] = "Keyboard";
			asset[3] = "IPhone X";

		} else if (empName.equals("Poorav")) {

			asset[0] = "Windows";
			asset[1] = "Mouse";
			asset[2] = "Keyboard";
			asset[3] = "Headphone";

		}

		return asset;

	}

	public ArrayList<String> getEmpOrders(String empName) {

		ArrayList<String> orderList = new ArrayList<String>();
		
		System.out.println("Emp Name :" +empName);

		if (empName.equals("Tom")) {

			orderList.add("iphone");
			orderList.add("Laptop");
			orderList.add("Tshirt");
			orderList.add("Shoes");

		}else if (empName.equals("Steve")) {
			orderList.add("iphone");
			orderList.add("Laptop");
		}
		
		else {
			System.out.println("this employee "+empName + "is not found");
			return null;
		}
		
		return orderList;

	}

}
