package com.tns.encapsulationDemo;

class Test {
private String name;
private int age;

public void displayDetails() {
	name = "Sneha";
	age = 21;
	System.out.println("Name :" + name);
	System.out.println("Age " + age);
}
}

public class Student{
	public static void main(String[] args) {
	Test t = new Test();
	t.displayDetails();
}
}