package com.tns.scannerPgm;
import java.util.Scanner;

public class ATMsystem {
public static void main(String[] args) {
	Scanner sc = new Scanner(System.in);
	double balance = 10000;
	int choice = 0;
	
	while(choice != 4) {
		System.out.println("---ATM Menu---");
		System.out.println("1. Check Balance");
		System.out.println("2. Deposit money");
		System.out.println("3. Money Withdraw");
		System.out.println("4. Exit");
		
		System.out.println("Enter your choice:");
		choice = sc.nextInt();
		
		if(choice == 1) {
			System.out.println("Available balance:" + balance);	
		}
		if (choice == 2)
		{
			System.out.println("Enter deposit amt:");
			double deposit = sc.nextDouble();
			
			if(deposit > 0)
			{
				balance = balance + deposit;
				System.out.println("Deposit Sucessfully");
				System.out.println("Updated balance:" + balance);
			}
			else {
				System.out.println("Invalid Deposit amt");
			}
		}
		else if(choice == 3) {
			System.out.println("Enter withdraw amount:");
			double withdraw = sc.nextDouble();
				
			if(withdraw > 0) {
					if (withdraw <= balance) {
						System.out.println("Invalid withdraw amount");
				}
			}
		}
		else if(choice == 4) {
			System.out.println("Thank you! Visit again");
		}
		else {
			System.out.println("out of order");
		}
	}
}
}
