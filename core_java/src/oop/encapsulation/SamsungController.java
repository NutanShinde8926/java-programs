package oop.encapsulation;

public class SamsungController {
public static void main(String[] args) {
	Samsung samsung = new Samsung("S26" ,78990);
	samsung.display();
	
	// samsung.brand = "Apple";
	//samsung.model = "S25";
	
	samsung.setModel("S26 Ultra");
	samsung.setPrice(90876);
	samsung.display();
	
	System.out.println(samsung.getBrand());
}
}
