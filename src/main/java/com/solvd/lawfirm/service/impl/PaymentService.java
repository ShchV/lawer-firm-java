package com.solvd.lawfirm.service.impl;

import com.solvd.lawfirm.dao.impl.PaymentDAO;
import com.solvd.lawfirm.dao.interfaces.IMySQLDAO;
import com.solvd.lawfirm.model.Payment;
import com.solvd.lawfirm.service.interfaces.IPaymentService;

import java.sql.SQLException;
import java.util.List;

public class PaymentService implements IPaymentService {
    private static final IMySQLDAO<Payment> dao = new PaymentDAO();

    @Override
    public Payment getById(int id) throws SQLException { return dao.getById(id); }

    @Override
    public List<Payment> getAll() throws SQLException { return dao.getAll(); }

    @Override
    public void save(Payment entity) throws SQLException { dao.save(entity); }

    @Override
    public void update(Payment entity) throws SQLException { dao.update(entity); }

    @Override
    public void deleteById(int id) throws SQLException { dao.deleteById(id); }
}
