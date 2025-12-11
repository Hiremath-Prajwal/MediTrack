package com.airtribe.meditrack.entity;

import java.time.LocalDate;
import java.time.LocalTime;

public class Appointment {
    private String id;
    private LocalDate date;
    private LocalTime time;
    private String doctorId;
    private String patientId;
    private String notes;

    public Appointment(String id, LocalDate date, LocalTime time, String doctorId, String patientId) {
        this.id = id;
        this.date = date;
        this.time = time;
        this.doctorId = doctorId;
        this.patientId = patientId;
    }

    public String getId() { return id; }
    public LocalDate getDate() { return date; }
    public LocalTime getTime() { return time; }
    public String getDoctorId() { return doctorId; }
    public String getPatientId() { return patientId; }
    public String getNotes() { return notes; }

    public void setDate(LocalDate date) { this.date = date; }
    public void setTime(LocalTime time) { this.time = time; }
    public void setNotes(String notes) { this.notes = notes; }
}
