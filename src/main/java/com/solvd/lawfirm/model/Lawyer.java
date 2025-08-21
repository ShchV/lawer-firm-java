package com.solvd.lawfirm.model;


public record Lawyer(int lawyer_id, int firm_id, int employee_id, String name, String specialization, String phone, String email) {
}
