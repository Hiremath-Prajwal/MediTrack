package com.airtribe.meditrack.service;

import com.airtribe.meditrack.entity.Doctor;
import com.airtribe.meditrack.exception.InvalidDataException;
import com.airtribe.meditrack.util.CSVUtil;
import com.airtribe.meditrack.util.DataStore;
import com.airtribe.meditrack.util.Validator;
import com.airtribe.meditrack.util.csv.DoctorCsvMapper;

import java.util.ArrayList;
import java.util.List;

public class DoctorService {

    private final String csvPath = "data/doctors.csv";
    private DataStore<Doctor> doctorStore = new DataStore<>();

    public DoctorService() {
        loadDoctors();
    }

    // ----------------- CSV Persistence -----------------
    private void loadDoctors() {
        List<Doctor> doctors = CSVUtil.readCsv(csvPath, DoctorCsvMapper::fromCsv);
        for (Doctor d : doctors) {
            doctorStore.add(d.getId(), d);
        }
    }

    private void saveDoctors() {
        CSVUtil.writeCsv(csvPath, doctorStore.getAll(), DoctorCsvMapper::toCsv);
    }

    // ----------------- Existing Methods -----------------
    public void addDoctor(Doctor d) {
        Validator.validateDoctor(d);
        doctorStore.add(d.getId(), d);
        saveDoctors();
    }

    public Doctor findById(String id) throws InvalidDataException {

        Doctor doc = doctorStore.findById(id);

        if (doc == null) {
            throw new InvalidDataException(
                    "Doctor not found with ID: " + id
            );
        }

        return doc;


    }

    public void updateDoctor(Doctor d) {
        doctorStore.update(d.getId(), d);
        saveDoctors();
    }

    public boolean deleteDoctor(String id) {
        if (doctorStore.findById(id) != null) {
            doctorStore.remove(id);
            saveDoctors();
            return true;
        }
        return false;
    }

    public List<Doctor> listAll() {
        return doctorStore.getAll();
    }

    public List<Doctor> search(String query) {
        List<Doctor> result = new ArrayList<>();
        for (Doctor d : doctorStore.getAll()) {
            if (d.getName().toLowerCase().contains(query.toLowerCase()) ||
                    d.getSpecialization().toLowerCase().contains(query.toLowerCase())) {
                result.add(d);
            }
        }
        return result;
    }
}
