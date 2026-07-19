package ConstructorConcept;

import java.util.ArrayList;

public class PersonTest {
	
	public static void main(String[] args) {
		
		Product p1=new Product("Nike Shoes", 4000);
		System.out.println(p1.name+" "+p1.price);
		
		ArrayList<String> appleSelletList = new ArrayList<String>();
		appleSelletList.add("Neon Enterprise ltd");
		appleSelletList.add("Xeon Computers");
		appleSelletList.add("Ali IT Softwares");
		
		Product p2=new Product("Macbook",98000,"Gray" ,appleSelletList);
		System.out.println(p2.name +" "+p2.price+" " +p2.color+ appleSelletList);
		
		for(String s:appleSelletList) {
			System.out.println(s);
		}
		

		}

}
