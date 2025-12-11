package com.airtribe.meditrack.util.csv;

import com.airtribe.meditrack.entity.Patient;

public class PatientCsvMapper {

    public static Patient fromCsv(String line) {
        String[] p = line.split(",");

        return new Patient(
                p[0],                   // id (from Person)
                p[1],                   // name (from Person)
                Integer.parseInt(p[2]), // age (from Person)
                p[3],                   // gender
                p[4]                    // phone (from Person)
        );
    }

    public static String toCsv(Patient p) {
        return p.getId() + "," +
                p.getName() + "," +
                p.getAge() + "," +
                p.getGender() + "," +
                p.getPhone();
    }
}
