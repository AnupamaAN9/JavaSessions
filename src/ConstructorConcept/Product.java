package ConstructorConcept;

import java.util.ArrayList;

public class Product {

	String name;
	double price;
	String color;

	ArrayList<String> selletList;

	public Product(String name, double price) {
		this.name = name;
		this.price = price;
	}

	public Product(String name, double price, String color, ArrayList<String> selletList) {
		this.name = name;
		this.price = price;
		this.color = color;
		this.selletList = selletList;
	}

}
