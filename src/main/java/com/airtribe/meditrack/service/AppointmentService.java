package com.airtribe.meditrack.service;

import com.airtribe.meditrack.entity.Appointment;
import com.airtribe.meditrack.entity.Bill;
import com.airtribe.meditrack.entity.Doctor;
import com.airtribe.meditrack.entity.Patient;
import com.airtribe.meditrack.exception.AppointmentNotFoundException;
import com.airtribe.meditrack.exception.InvalidDataException;
import com.airtribe.meditrack.util.CSVUtil;
import com.airtribe.meditrack.util.DataStore;
import com.airtribe.meditrack.util.DateUtil;
import com.airtribe.meditrack.util.Validator;
import com.airtribe.meditrack.util.csv.AppointmentCsvMapper;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.List;

public class AppointmentService {

    private final String csvPath = "data/appointments.csv";
    private DataStore<Appointment> appointmentStore = new DataStore<>();
    DoctorService doctorService = new DoctorService();
    PatientService patientService = new PatientService();
    public AppointmentService() {
        loadAppointments();
    }

    // ----------------- CSV Persistence -----------------

    private void loadAppointments() {
        List<Appointment> appointments = CSVUtil.readCsv(csvPath, AppointmentCsvMapper::fromCsv);
        for (Appointment a : appointments) {
            appointmentStore.add(a.getId(), a);
        }
    }

    private void saveAppointments() {
        CSVUtil.writeCsv(csvPath, appointmentStore.getAll(), AppointmentCsvMapper::toCsv);
    }

    // ----------------- Existing Methods -----------------

    public void addAppointment(Appointment a) throws AppointmentNotFoundException {
        Validator.validateAppointment(a);
        //check weather time slot is matching or not

        boolean flag = DateUtil.isAvailable(a.getDoctorId(), a.getDate(), a.getTime(), appointmentStore);

        if(!flag){
            throw new AppointmentNotFoundException("Appointment already exists at the time Slot, Date :" + a.getTime()+ a.getDate());
        }

        appointmentStore.add(a.getId(), a);
        saveAppointments();
    }

    public Appointment findById(String id) {
        return appointmentStore.findById(id);
    }

    public void updateAppointment(Appointment a) {
        appointmentStore.update(a.getId(), a);
        saveAppointments();
    }

    public boolean deleteAppointment(String id) throws AppointmentNotFoundException {
        Appointment a = appointmentStore.findById(id);
        if (a == null) throw new AppointmentNotFoundException("Appointment not found: " + id);
        appointmentStore.remove(id);
        saveAppointments();
        return true;
    }

    public List<Appointment> listAll() { return appointmentStore.getAll(); }

    public List<Appointment> search(String query) {
        return appointmentStore.getAll().stream()
                .filter(a -> a.getId().contains(query))
                .toList();
    }

    public List<Appointment> listByDoctor(String doctorId) {
        return appointmentStore.getAll().stream()
                .filter(a -> a.getDoctorId().equals(doctorId))
                .toList();
    }

    public List<Appointment> listByPatient(String patientId) {
        return appointmentStore.getAll().stream()
                .filter(a -> a.getPatientId().equals(patientId))
                .toList();
    }

    public Appointment reschedule(String appointmentId, LocalDate newDate, LocalTime newTime) throws AppointmentNotFoundException {
        Appointment a = appointmentStore.findById(appointmentId);
        if (a == null) throw new AppointmentNotFoundException("Appointment not found: " + appointmentId);
        a.setDate(newDate);
        a.setTime(newTime);
        appointmentStore.update(a.getId(), a);
        saveAppointments();
        return a;
    }

    public Bill generateBill(String appointmentId) throws AppointmentNotFoundException , InvalidDataException {
        Appointment a = appointmentStore.findById(appointmentId);
        if (a == null) throw new AppointmentNotFoundException("Appointment not found: " + appointmentId);

        Doctor d = doctorService.findById(a.getDoctorId());

        Patient p = patientService.findById(a.getPatientId());
        double amount = d.getAmount(); // placeholder
        double tax = amount * 0.05;
        return new Bill("BILL-" + appointmentId, appointmentId, amount, tax);
    }
}
