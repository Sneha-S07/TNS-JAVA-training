package com.tns.inheritance;

import java.util.Scanner;

class Patient {
    String patientname;
    int age;

    public Patient(String patientname, int age) {
        super();
        this.patientname = patientname;
        this.age = age;
    }

    void displayPatient() {
        System.out.println("Patient name: " + patientname);
        System.out.println("Age: " + age);
    }
}

class Appointment extends Patient {
    String doctorname;
    String appointmentdate;

    public Appointment(String patientname, int age, String doctorname, String appointmentdate) {
        super(patientname, age);
        this.doctorname = doctorname;
        this.appointmentdate = appointmentdate;
    }

    void displayAppointment() {
        displayPatient();
        System.out.println("Doctor: " + doctorname);
        System.out.println("Appointment date: " + appointmentdate);
    }
}

class Consulation extends Appointment {
    double consultationfee;
    String diagnosis;

    public Consulation(String patientname, int age, String doctorname, String appointmentdate, double consultationfee, String diagnosis) {
        super(patientname, age, doctorname, appointmentdate);
        this.consultationfee = consultationfee;
        this.diagnosis = diagnosis;
    }

    void displayBill() {
        System.out.println("\n--- Hospital Bill ---");
        displayAppointment();
        System.out.println("Diagnosis: " + diagnosis);
        System.out.println("Consultation fee: " + consultationfee);
    }
}

public class HospitalSystem {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter patient name:");
        String name = sc.nextLine();

        System.out.println("Enter patient age:");
        int age = sc.nextInt();
        sc.nextLine(); // Clears the buffer

        System.out.println("Enter doctor name:");
        String dName = sc.nextLine();

        System.out.println("Enter appointment date:");
        String date = sc.nextLine();

        System.out.println("Enter fee:");
        double fee = sc.nextDouble();
        sc.nextLine(); // Fix 1: Clears the leftover newline after nextDouble()

        System.out.println("Enter diagnosis:");
        String diagnosis = sc.nextLine();

        // Fix 2: Pass the actual variables instead of repeating 'diagnosis'
        Consulation c = new Consulation(name, age, dName, date, fee, diagnosis);
        c.displayBill();
        
        sc.close();
    }
}