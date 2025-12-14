package com.airtribe.meditrack.service;

import com.airtribe.meditrack.entity.*;
import com.airtribe.meditrack.exception.AppointmentNotFoundException;
import com.airtribe.meditrack.exception.InvalidDataException;

public class BillingService {
    private final DoctorService doctorService;
    private final PatientService patientService;
    private final AppointmentService appointmentService;


    public BillingService(DoctorService doctorService,
                          PatientService patientService,
                          AppointmentService appointmentService) {
        this.doctorService = doctorService;
        this.patientService = patientService;
        this.appointmentService = appointmentService;
    }




    public BillSummary generateSummary(String appointmentId) throws AppointmentNotFoundException, InvalidDataException {
        Appointment a = appointmentService.findById(appointmentId);

        Doctor d = doctorService.findById(a.getDoctorId());

        Patient p = patientService.findById(a.getPatientId());


        double amount = d.getAmount();



        // derive amount; you can instead use appointmentService.generateBill(appointmentId)

        return new BillSummary(
                a.getId(),
                d.getName(),
                p.getName(),
                amount
        );
    }
}
