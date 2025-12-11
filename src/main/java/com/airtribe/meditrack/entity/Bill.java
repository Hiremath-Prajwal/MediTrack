package com.airtribe.meditrack.entity;

public class Bill {
    private String billId;
    private String appointmentId;
    private double amount;
    private double tax;
    private  double finalAmount;

    public Bill(String billId, String appointmentId, double amount, double tax) {
        this.billId = billId;
        this.appointmentId = appointmentId;
        this.amount = amount;
        this.tax = tax;
        this.finalAmount = amount + tax;
    }

    public double calculateTotal() { return finalAmount; }
    public String getBillId() { return billId; }
    public double getAmount() { return amount; }
}
