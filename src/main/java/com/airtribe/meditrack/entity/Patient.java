package com.airtribe.meditrack.entity;

public class Patient extends Person {
    private String gender;
    private String phone;

    public Patient(String id, String name, int age, String gender, String phone) {
        super(id, name, age);
        this.gender = gender;
        this.phone = phone;
    }

    public String getGender() { return gender; }
    public String getPhone() { return phone; }
    public void setGender(String g) { gender = g; }
    public void setPhone(String p) { phone = p; }
}
