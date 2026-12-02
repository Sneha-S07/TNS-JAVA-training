package com.tns.constructor;

import java.util.Scanner;
class RailwayReservation{
	String trainName;
	String passengername;
	int Availableseats;
	int bookedseats;
	
	//default
	RailwayReservation(){
		trainName="Vande Bharath";
		Availableseats=10;
		bookedseats=0;
		
	}
	void booktickets(String name,int seats) {
		if(seats<=Availableseats && seats>0) {
			passengername=name;
			bookedseats=seats;
			Availableseats=Availableseats-seats;
			
			System.out.println("ticked booked successfully");
		}
			else {
				System.out.println("seats not Available");
			}
		}
	void display() {
		System.out.println("train :"+trainName);
		System.out.println("passenger :"+passengername);
		System.out.println("booked seats "+bookedseats);
		System.out.println("Availableseats :"+Availableseats);
		
	}
}

public class Main {
public static void main(String[] args) {
	Scanner sc=new Scanner(System.in);
	RailwayReservation r=new RailwayReservation();
	System.out.println("The passenger name :");
	String name=sc.nextLine();
	
	System.out.println("enter the number of seats");
	int seats=sc.nextInt();
	
	r.booktickets(name, seats);


}
}