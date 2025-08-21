package com.solvd.lawfirm.model;
import java.math.BigDecimal;
import java.sql.Date;

public record Invoice(int invoice_id, int client_id, Date issue_date, Date due_date, BigDecimal total_amount, String status) {
}
