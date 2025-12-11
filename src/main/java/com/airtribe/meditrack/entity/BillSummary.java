package com.airtribe.meditrack.entity;

public record BillSummary(String appointmentId, String doctorName, String patientName, double amount) {
}
