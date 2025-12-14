package com.airtribe.meditrack.util;

import com.airtribe.meditrack.entity.Appointment;
import com.airtribe.meditrack.entity.Doctor;
import com.airtribe.meditrack.entity.Patient;
import com.airtribe.meditrack.exception.InvalidDataException;
import com.airtribe.meditrack.service.DoctorService;

import javax.print.Doc;
import java.time.LocalDate;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
import java.util.Scanner;

public class Validator {

    // Validate a Doctor
    public static void validateDoctor(Doctor d) {
        if (d.getName() == null || d.getName().isEmpty())
            throw new IllegalArgumentException("Doctor name cannot be empty");
        if (d.getAge() <= 0)
            throw new IllegalArgumentException("Doctor age must be positive");
        if (d.getSpecialization() == null || d.getSpecialization().isEmpty())
            throw new IllegalArgumentException("Specialization cannot be empty");
    }

    // Validate a Patient
    public static void validatePatient(Patient p) {
        if (p.getName() == null || p.getName().isEmpty())
            throw new IllegalArgumentException("Patient name cannot be empty");
        if (p.getAge() <= 0)
            throw new IllegalArgumentException("Patient age must be positive");
        if (p.getGender() == null || p.getGender().isEmpty())
            throw new IllegalArgumentException("Patient gender cannot be empty");
    }

    // Validate an Appointment
    public static void validateAppointment(Appointment a) {
        if (a.getDoctorId() == null || a.getDoctorId().isEmpty())
            throw new IllegalArgumentException("Doctor ID cannot be empty");

        if (a.getPatientId() == null || a.getPatientId().isEmpty())
            throw new IllegalArgumentException("Patient ID cannot be empty");
        if (a.getDate() == null || a.getDate().isBefore(LocalDate.now()))
            throw new IllegalArgumentException("Appointment date must be today or future");
        if (a.getTime() == null)
            throw new IllegalArgumentException("Appointment time cannot be empty");
    }



    public static LocalDate readValidDate(Scanner sc) {
        while (true) {
            System.out.print("Appointment Date (yyyy-mm-dd): ");
            try {
                LocalDate date = LocalDate.parse(sc.nextLine().trim());
                if (date.isBefore(LocalDate.now())) {
                    throw new InvalidDataException("Date must be today or future");
                }
                return date;
            } catch (Exception e) {
                System.out.println("❌ Invalid date format or value");
            }
        }
    }

    public static LocalTime readValidTime(Scanner sc) {
        DateTimeFormatter formatter =
                DateTimeFormatter.ofPattern("[H:mm][HH:mm]");

        while (true) {
            System.out.print("Appointment Time (HH:mm): ");
            try {
                return LocalTime.parse(sc.nextLine().trim(), formatter);
            } catch (Exception e) {
                System.out.println("❌ Invalid time format");
            }
        }
    }

    public static boolean validateDoctorExistence(String docId) throws InvalidDataException{

        DoctorService doctorService = new DoctorService();

        try{
            Doctor doc = doctorService.findById(docId);
            return true;
        }catch (Exception e) {
            return false;
        }
    }

}
