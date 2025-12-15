package com.airtribe.meditrack.test;

import com.airtribe.meditrack.service.DoctorService;
import com.airtribe.meditrack.entity.Doctor;

public class TestRunner {
    public static void runAll() {
        DoctorService ds = new DoctorService();
        Doctor doc = new Doctor("D001","Dr. Smith",40,"Cardiology","123456789",500);
        ds.addDoctor(doc);
        System.out.println(ds.listAll());
    }
}
