package com.airtribe.meditrack.util.csv;

import com.airtribe.meditrack.entity.Doctor;

public class DoctorCsvMapper {

    public static Doctor fromCsv(String line) {
        String[] p = line.split(",");

        return new Doctor(
                p[0],               // id (from Person)
                p[1],               // name (from Person)
                Integer.parseInt(p[2]), // age (from Person)
                p[3],               // specialization
                p[4],
                Integer.parseInt(p[5])// phone (from Person)
        );
    }

    public static String toCsv(Doctor d) {
        return d.getId() + "," +
                d.getName() + "," +
                d.getAge() + "," +
                d.getSpecialization() + "," +
                d.getPhone()+ "," +
                 d.getAmount();
    }
}
