package com.airtribe.meditrack.service;

import com.airtribe.meditrack.entity.*;
import com.airtribe.meditrack.exception.AppointmentNotFoundException;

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

    public BillSummary generateSummary(String appointmentId) throws AppointmentNotFoundException {
        Appointment a = appointmentService.findById(appointmentId);
        if (a == null) throw new AppointmentNotFoundException("Appointment not found: " + appointmentId);

        Doctor d = doctorService.findById(a.getDoctorId());
        Patient p = patientService.findById(a.getPatientId());

        // derive amount; you can instead use appointmentService.generateBill(appointmentId)
        double amount = 1000.0;
        return new BillSummary(a.getId(), d != null ? d.getName() : "Unknown",
                p != null ? p.getName() : "Unknown", amount);
    }
}
