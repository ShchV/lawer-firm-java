package com.solvd.lawfirm.service.interfaces;

import com.solvd.lawfirm.model.Lawyer;
import java.sql.SQLException;
import java.util.List;

public interface ILawyerService {
    Lawyer getById(int id) throws SQLException;
    List<Lawyer> getAll() throws SQLException;
    void save(Lawyer entity) throws SQLException;
    void update(Lawyer entity) throws SQLException;
    void deleteById(int id) throws SQLException;
}
