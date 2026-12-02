package com.tns.inheritance;

import java.util.Scanner;
//demo for inheritance
//parent class
class Vehicle{
	String brand;
	double RentPerDay;	
	
	public Vehicle(String brand, double RentPerDay) {
		super();
		this.brand = brand;
		this.RentPerDay = RentPerDay;
	}
	void displayDetails() {
		System.out.println("brand :" + brand);
		System.out.println("rent perday " + RentPerDay);
	}
}
//child class
class Car extends Vehicle{	
	int seatingCapcity;
	public Car(String brand, double RentPerDay, int seatingCapcity) {
		super(brand, RentPerDay);
		this.seatingCapcity = seatingCapcity;
	}
	void calculaterent(int days) {
		double total = RentPerDay*days;
		
		System.out.println("--- RENTAL DETAILS ---");
		System.out.println("seating capcity :"+seatingCapcity);
		System.out.println("rental days :"+days);
		System.out.println("Total rent"+total);
	}
}

public class VehiclesDemo {
public static void main(String[] args) {
	Scanner sc=new Scanner(System.in);
	System.out.println("enter vehicle brand");
	String brand=sc.nextLine();
	
	System.out.println("enter rent per day");
	double rent=sc.nextDouble();
	
	System.out.println("enter seating capcity");
	int seats=sc.nextInt();
	
	System.out.println("enter rental days");
	int days=sc.nextInt();
	
	Car c=new Car(brand,rent,seats);
	c.calculaterent(days);
}
}
