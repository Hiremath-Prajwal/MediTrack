package com.airtribe.meditrack;

import com.airtribe.meditrack.entity.*;
import com.airtribe.meditrack.exception.AppointmentNotFoundException;
import com.airtribe.meditrack.exception.InvalidDataException;
import com.airtribe.meditrack.service.*;
import com.airtribe.meditrack.util.IdGenerator;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.Scanner;
import com.airtribe.meditrack.util.Validator;

public class Main {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        DoctorService doctorService = new DoctorService();
        PatientService patientService = new PatientService();
        AppointmentService appointmentService = new AppointmentService();

        System.out.println("=== Welcome to MediTrack System ===");

        while (true) {
            System.out.println("\nSelect Role:");
            System.out.println("1. Admin");
            System.out.println("2. Patient");
            System.out.println("3. Exit");

            int choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {
                case 1 -> adminFlow(sc, doctorService);
                case 2 -> patientFlow(sc, doctorService, patientService, appointmentService);
                case 3 -> {
                    System.out.println("Exiting MediTrack...");
                    return;
                }
                default -> System.out.println("Invalid option");
            }
        }
    }



    private static void adminFlow(Scanner sc, DoctorService doctorService) {

        while (true) {
            System.out.println("\n--- Admin Menu ---");
            System.out.println("1. Add Doctor");
            System.out.println("2. View Doctors");
            System.out.println("3. Back");

            int option = sc.nextInt();
            sc.nextLine();

            if (option == 1) {
                System.out.print("Doctor Name: ");
                String name = sc.nextLine();

                System.out.print("Age: ");
                int age = sc.nextInt();
                sc.nextLine();

                System.out.print("Specialization: ");
                String spec = sc.nextLine();

                System.out.print("Contact: ");
                String contact = sc.nextLine();

                System.out.print("Fees: ");
                int Fees = sc.nextInt();
                sc.nextLine();

                Doctor doctor = new Doctor(
                        IdGenerator.generateId("D"),
                        name, age, spec, contact, Fees
                );

                doctorService.addDoctor(doctor);
                System.out.println("Doctor added successfully!");

            } else if (option == 2) {
                doctorService.listAll()
                        .forEach(d -> System.out.println(
                                d.getId() + " | " + d.getName() + " | " + d.getSpecialization()
                        ));
            } else {
                break;
            }
        }
    }


    private static void patientFlow (
            Scanner sc,
            DoctorService doctorService,
            PatientService patientService,
            AppointmentService appointmentService)   {

        System.out.println("\n--- Patient Registration ---");

        System.out.print("Name: ");
        String name = sc.nextLine();

        System.out.print("Age: ");
        int age = sc.nextInt();
        sc.nextLine();

        System.out.print("Gender: ");
        String gender = sc.nextLine();

        System.out.print("Contact: ");
        String contact = sc.nextLine();

        Patient patient = new Patient(
                IdGenerator.generateId("P"),
                name, age, gender, contact
        );
        patientService.addPatient(patient);

        System.out.println("\nAvailable Doctors:");
        doctorService.listAll()
                .forEach(d -> System.out.println(
                        d.getId() + " | " + d.getName() + " | " + d.getSpecialization()
                ));


try{
       System.out.print("\nEnter Doctor ID to book appointment: ");
       String doctorId = sc.nextLine();

       boolean flag  =  Validator.validateDoctorExistence(doctorId);
       LocalDate date =  Validator.readValidDate(sc);
       LocalTime time =  Validator.readValidTime(sc);
        Appointment appointment = new Appointment(
                IdGenerator.generateId("A"),
                date,
                time,
                doctorId,
                patient.getId()
        );

    appointmentService.addAppointment(appointment);

    System.out.println("\nAppointment booked successfully!");



    // Generate Bill
    Bill bill = appointmentService.generateBill(appointment.getId());
    Doctor doc = doctorService.findById(doctorId);





    BillSummary summary = new BillSummary(
            appointment.getId(),
            doc.getName(),
            patient.getName(),
            bill.calculateTotal()
    );

    System.out.println("\n--- Bill Summary ---");
    System.out.println("Appointment ID: " + summary.appointmentId());
    System.out.println("Doctor: " + summary.doctorName());
    System.out.println("Patient: " + summary.patientName());
    System.out.println("Total Amount: ₹" + summary.amount());
}catch (AppointmentNotFoundException | InvalidDataException e){
    System.out.println("Error: " + e.getMessage());
}

    }
}