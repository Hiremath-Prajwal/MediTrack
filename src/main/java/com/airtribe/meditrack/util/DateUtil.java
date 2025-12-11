package com.airtribe.meditrack.util;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.List;

import com.airtribe.meditrack.entity.Appointment;

public class DateUtil {

    // Check if the given date/time is in the past
    public static boolean isPastDate(LocalDate date) {
        return date.isBefore(LocalDate.now());
    }

    // Check if a doctor is available at the given date/time
    public static boolean isAvailable(String doctorId, LocalDate date, LocalTime time, DataStore<Appointment> store) {
        List<Appointment> appointments = store.getAll();
        for (Appointment a : appointments) {
            if (a.getDoctorId().equals(doctorId) && a.getDate().equals(date) && a.getTime().equals(time)) {
                return false;
            }
        }
        return true;
    }
}
