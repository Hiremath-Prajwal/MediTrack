package com.airtribe.meditrack.entity;

public class Doctor extends Person {
    private String specialization;
    private String phone;
    private int Amount;

    public Doctor(String id, String name, int age, String specialization, String phone, int Amount) {
        super(id, name, age);
        this.specialization = specialization;
        this.phone = phone;
        this.Amount =  Amount;
    }



    public String getSpecialization() { return specialization; }
    public String getPhone() { return phone; }
    public int getAmount(){return Amount;}
    public void setSpecialization(String s) { specialization = s; }
    public void setPhone(String p) { phone = p; }
    public void setAmount(int s){Amount = s;}
}
