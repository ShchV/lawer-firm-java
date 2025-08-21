package com.solvd.lawfirm.service.interfaces;

import com.solvd.lawfirm.model.Payment;
import java.sql.SQLException;
import java.util.List;

public interface IPaymentService {
    Payment getById(int id) throws SQLException;
    List<Payment> getAll() throws SQLException;
    void save(Payment entity) throws SQLException;
    void update(Payment entity) throws SQLException;
    void deleteById(int id) throws SQLException;
}
