package com.solvd.lawfirm.service.impl;

import com.solvd.lawfirm.dao.impl.InvoiceDAO;
import com.solvd.lawfirm.dao.interfaces.IMySQLDAO;
import com.solvd.lawfirm.model.Invoice;
import com.solvd.lawfirm.service.interfaces.IInvoiceService;

import java.sql.SQLException;
import java.util.List;

public class InvoiceService implements IInvoiceService {
    private static final IMySQLDAO<Invoice> dao = new InvoiceDAO();

    @Override
    public Invoice getById(int id) throws SQLException { return dao.getById(id); }

    @Override
    public List<Invoice> getAll() throws SQLException { return dao.getAll(); }

    @Override
    public void save(Invoice entity) throws SQLException { dao.save(entity); }

    @Override
    public void update(Invoice entity) throws SQLException { dao.update(entity); }

    @Override
    public void deleteById(int id) throws SQLException { dao.deleteById(id); }
}
