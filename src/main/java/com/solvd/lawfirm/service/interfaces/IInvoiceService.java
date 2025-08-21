package com.solvd.lawfirm.service.interfaces;

import com.solvd.lawfirm.model.Invoice;
import java.sql.SQLException;
import java.util.List;

public interface IInvoiceService {
    Invoice getById(int id) throws SQLException;
    List<Invoice> getAll() throws SQLException;
    void save(Invoice entity) throws SQLException;
    void update(Invoice entity) throws SQLException;
    void deleteById(int id) throws SQLException;
}
