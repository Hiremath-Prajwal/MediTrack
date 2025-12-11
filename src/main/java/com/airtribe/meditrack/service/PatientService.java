package com.airtribe.meditrack.service;

import com.airtribe.meditrack.entity.Patient;
import com.airtribe.meditrack.util.CSVUtil;
import com.airtribe.meditrack.util.DataStore;
import com.airtribe.meditrack.util.Validator;
import com.airtribe.meditrack.util.csv.PatientCsvMapper;

import java.util.ArrayList;
import java.util.List;

public class PatientService {

    private final String csvPath = "data/patients.csv";
    private DataStore<Patient> patientStore = new DataStore<>();

    public PatientService() {
        loadPatients();
    }

    // ----------------- CSV Persistence -----------------
    private void loadPatients() {
        List<Patient> patients = CSVUtil.readCsv(csvPath, PatientCsvMapper::fromCsv);
        for (Patient p : patients) {
            patientStore.add(p.getId(), p);
        }
    }

    private void savePatients() {
        CSVUtil.writeCsv(csvPath, patientStore.getAll(), PatientCsvMapper::toCsv);
    }

    // ----------------- Existing Methods -----------------
    public void addPatient(Patient p) {
        Validator.validatePatient(p);
        patientStore.add(p.getId(), p);
        savePatients();
    }

    public Patient findById(String id) {
        return patientStore.findById(id);
    }

    public void updatePatient(Patient p) {
        patientStore.update(p.getId(), p);
        savePatients();
    }

    public boolean deletePatient(String id) {
        if (patientStore.findById(id) != null) {
            patientStore.remove(id);
            savePatients();
            return true;
        }
        return false;
    }

    public List<Patient> listAll() {
        return patientStore.getAll();
    }

    public List<Patient> search(String query) {
        List<Patient> result = new ArrayList<>();
        for (Patient p : patientStore.getAll()) {
            if (p.getName().toLowerCase().contains(query.toLowerCase()) ||
                    p.getGender().toLowerCase().contains(query.toLowerCase())) {
                result.add(p);
            }
        }
        return result;
    }
}
