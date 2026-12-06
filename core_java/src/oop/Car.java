package oop;

public class Car {
String name;
double price;
String color;

Car (String name,double price,String color){
	super();
	this.name = name;
	this.price = price;
	this.color = color;
}
public void display() {
	System.out.println("Name:" + name);
	System.out.println("Price:" + price);
	System.out.println("Color:" + color);
}
}
