package com.solvd.lawfirm.service.interfaces;

import com.solvd.lawfirm.model.Appointment;
import java.sql.SQLException;
import java.util.List;

public interface IAppointmentService {
    Appointment getById(int id) throws SQLException;
    List<Appointment> getAll() throws SQLException;
    void save(Appointment entity) throws SQLException;
    void update(Appointment entity) throws SQLException;
    void deleteById(int id) throws SQLException;
}
