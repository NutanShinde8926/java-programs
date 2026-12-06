package oop.encapsulation;

public class Samsung {
	private String brand = "Samsung";
	private String model;
	private double price;

	public Samsung() {
		// TODO Auto-generated constructor stub
	}

	// Alt + Shift + S -> Open source
	public Samsung(String model, double price) {
		super();
		this.model = model;  
		this.price = price;
	}

	public String getModel() {
		return model;
	}

	public void setModel(String model) {
		this.model = model;
	}

	public double getPrice() {
		return price;
	}

	public void setPrice(double price) {
		this.price = price;
	}

	public String getBrand() {
		return brand;
	}

	public void display() {
		System.out.println("Brand: " + brand + ", Model: " + model + ", Price: " + price);
	}
}
