package com.airtribe.meditrack.util.csv;

import com.airtribe.meditrack.entity.Appointment;

import java.time.LocalDate;
import java.time.LocalTime;

public class AppointmentCsvMapper {

    public static Appointment fromCsv(String line) {
        String[] p = line.split(",");

        // Create appointment object
        Appointment a = new Appointment(
                p[0],                   // id
                LocalDate.parse(p[3]),  // date
                LocalTime.parse(p[4]),  // time
                p[1],                   // doctorId
                p[2]                    // patientId
        );

        // Set notes if present
        if (p.length > 5) {
            a.setNotes(p[5]);
        }

        return a;
    }

    public static String toCsv(Appointment a) {
        String notes = a.getNotes() != null ? a.getNotes() : "";
        return a.getId() + "," +
                a.getDoctorId() + "," +
                a.getPatientId() + "," +
                a.getDate() + "," +
                a.getTime() + "," +
                notes;
    }
}
