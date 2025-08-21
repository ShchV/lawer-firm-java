package com.solvd.lawfirm.model;
import java.math.BigDecimal;
import java.sql.Date;

public record Payment(int payment_id, int invoice_id, Date payment_date, BigDecimal amount, String method) {
}
