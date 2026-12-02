package com.tns.constructor;

//demo for default constr
class Mobile{
	String brand;
	String model;
	double price;
	
	//default const
	Mobile(){
		brand="Samsung";
		model="Galaxy M01s";
		price=8000;
	}
	void display() {
		System.out.println("Brand :"+brand);
		System.out.println("Model : "+model);
		System.out.println("price :"+price);
	}
}
public class ConstructorDemo {
public static void main(String[] args) {
	Mobile m=new Mobile();
	m.display();
}
}