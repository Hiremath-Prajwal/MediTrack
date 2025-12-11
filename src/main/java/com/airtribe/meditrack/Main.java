package com.airtribe.meditrack;

import com.airtribe.meditrack.entity.*;
import com.airtribe.meditrack.exception.AppointmentNotFoundException;
import com.airtribe.meditrack.service.*;
import com.airtribe.meditrack.util.IdGenerator;

import java.time.LocalDate;
import java.time.LocalTime;

public class Main {

    public static void main(String[] args) {
        System.out.println("=== MediTrack System Demo with Auto IDs ===\n");

        // Initialize services
        DoctorService doctorService = new DoctorService();
        PatientService patientService = new PatientService();
        AppointmentService appointmentService = new AppointmentService();

        // ---------------------------
        // Add Doctors with auto IDs
        // ---------------------------
        Doctor doc1 = new Doctor(IdGenerator.generateId("D"), "Dr. Arjun", 45, "Cardiology", "123456789");
        Doctor doc2 = new Doctor(IdGenerator.generateId("D"), "Dr. Sharma", 38, "Neurology", "987654321");
        doctorService.addDoctor(doc1);
        doctorService.addDoctor(doc2);

        System.out.println("Doctors:");
        doctorService.listAll().forEach(d -> System.out.println("- " + d.getId() + ": " + d.getName() + ", " + d.getSpecialization()));

        // ---------------------------
        // Add Patients with auto IDs
        // ---------------------------
        Patient p1 = new Patient(IdGenerator.generateId("P"), "Rashmi", 30, "Female", "5551234");
        Patient p2 = new Patient(IdGenerator.generateId("P"), "Karthik", 25, "Male", "5555678");
        patientService.addPatient(p1);
        patientService.addPatient(p2);

        System.out.println("\nPatients:");
        patientService.listAll().forEach(p -> System.out.println("- " + p.getId() + ": " + p.getName() + ", " + p.getGender()));

        // ---------------------------
        // Book Appointments with auto IDs
        // ---------------------------
        Appointment a1 = new Appointment(IdGenerator.generateId("A"), LocalDate.now().plusDays(1), LocalTime.of(10, 0), doc1.getId(), p1.getId());
        Appointment a2 = new Appointment(IdGenerator.generateId("A"), LocalDate.now().plusDays(2), LocalTime.of(11, 30), doc2.getId(), p2.getId());
        appointmentService.addAppointment(a1);
        appointmentService.addAppointment(a2);

        System.out.println("\nAppointments:");
        appointmentService.listAll().forEach(a ->
                System.out.println("- " + a.getId() + " with Doctor " + a.getDoctorId() + " for Patient " + a.getPatientId() +
                        " on " + a.getDate() + " at " + a.getTime())
        );

        // ---------------------------
        // Reschedule Appointment
        // ---------------------------
        try {
            appointmentService.reschedule(a1.getId(), LocalDate.now().plusDays(3), LocalTime.of(14, 0));
            System.out.println("\nRescheduled " + a1.getId() + ":");
            Appointment rescheduled = appointmentService.findById(a1.getId());
            System.out.println("- " + rescheduled.getId() + " on " + rescheduled.getDate() + " at " + rescheduled.getTime());
        } catch (AppointmentNotFoundException e) {
            System.out.println(e.getMessage());
        }

        // ---------------------------
        // Cancel Appointment
        // ---------------------------
        try {
            boolean canceled = appointmentService.deleteAppointment(a2.getId());
            System.out.println("\nCanceled " + a2.getId() + ": " + canceled);
        } catch (AppointmentNotFoundException e) {
            System.out.println(e.getMessage());
        }

        // ---------------------------
        // Generate Bill
        // ---------------------------

        try {
            Bill bill = appointmentService.generateBill(a1.getId());
            System.out.println("\nGenerated Bill:");
            System.out.println("- Bill ID: " + bill.getBillId());
            System.out.println("- Amount: " + bill.getAmount());
            System.out.println("- Total with tax: " + bill.calculateTotal());

            // ---- Create Bill Summary ----
            Doctor doc = doctorService.findById(a1.getDoctorId());
            Patient pat = patientService.findById(a1.getPatientId());

            BillSummary summary = new BillSummary(
                    a1.getId(),
                    doc.getName(),
                    pat.getName(),
                    bill.calculateTotal()
            );

            System.out.println("\nBill Summary:");
            System.out.println("- Appointment: " + summary.appointmentId());
            System.out.println("- Doctor: " + summary.doctorName());
            System.out.println("- Patient: " + summary.patientName());
            System.out.println("- Total Amount: " + summary.amount());

        } catch (AppointmentNotFoundException e) {
            System.out.println(e.getMessage());
        }

        System.out.println("\n=== Demo Completed ===");
    }
}
