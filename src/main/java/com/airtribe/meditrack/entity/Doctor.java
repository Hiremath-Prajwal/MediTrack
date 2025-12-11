package com.airtribe.meditrack.entity;

public class Doctor extends Person {
    private String specialization;
    private String phone;

    public Doctor(String id, String name, int age, String specialization, String phone) {
        super(id, name, age);
        this.specialization = specialization;
        this.phone = phone;
    }

    public String getSpecialization() { return specialization; }
    public String getPhone() { return phone; }
    public void setSpecialization(String s) { specialization = s; }
    public void setPhone(String p) { phone = p; }
}
