package com.solvd.lawfirm.model;
import java.sql.Date;

public record CaseFile(int case_id, String case_number, String title, String case_type, Date start_date, String status, String court_name) {
}
