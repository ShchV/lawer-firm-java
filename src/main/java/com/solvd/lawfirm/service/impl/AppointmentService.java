package com.solvd.lawfirm.service.impl;

import com.solvd.lawfirm.dao.impl.AppointmentDAO;
import com.solvd.lawfirm.dao.interfaces.IMySQLDAO;
import com.solvd.lawfirm.model.Appointment;
import com.solvd.lawfirm.service.interfaces.IAppointmentService;

import java.sql.SQLException;
import java.util.List;

public class AppointmentService implements IAppointmentService {
    private static final IMySQLDAO<Appointment> dao = new AppointmentDAO();

    @Override
    public Appointment getById(int id) throws SQLException { return dao.getById(id); }

    @Override
    public List<Appointment> getAll() throws SQLException { return dao.getAll(); }

    @Override
    public void save(Appointment entity) throws SQLException { dao.save(entity); }

    @Override
    public void update(Appointment entity) throws SQLException { dao.update(entity); }

    @Override
    public void deleteById(int id) throws SQLException { dao.deleteById(id); }
}
