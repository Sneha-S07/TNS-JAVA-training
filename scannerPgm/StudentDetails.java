package com.tns.scannerPgm;

import java.util.Scanner;

public class StudentDetails {
    public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
	    System.out.println("Enter student name:");
	    String name = sc.nextLine();
	    
	    System.out.println("Enter th Roll no:");
	    int roll_no = sc.nextInt();
	    
	    System.out.println("Enter age:");
	    int age = sc.nextInt();
	    
	    
	    System.out.println("Name:" + name);
	    System.out.println("USN:" + roll_no);
	    System.out.println("Age:" + age);
	}
}
