package com.solvd.lawfirm.model;
import java.sql.Timestamp;

public record Appointment(int appointment_id, int lawyer_id, int client_id, Timestamp appointment_date, String purpose) {
}
