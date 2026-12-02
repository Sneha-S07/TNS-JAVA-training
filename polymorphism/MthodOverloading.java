package com.tns.polymorphism;

//demo for method overriding
class Payment{
	void makepayment() {
		System.out.println("processing Payment");
	}
}
class UPI extends Payment{
	@Override
	void makepayment() {
		System.out.println("processing through UPI");
	}
}
class Creditcard extends Payment{
	@Override
	void makepayment() {
		System.out.println("Processing through CreditCard");
	}
}


public class MthodOverloading {
	public static void main(String[] args) {
		Payment p;
		p = new Payment();
		p.makepayment();
		p = new UPI();
		p.makepayment();
		p = new Creditcard();
		p.makepayment();

	}
	
}


