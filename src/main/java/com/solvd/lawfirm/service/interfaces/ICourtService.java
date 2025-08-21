package com.solvd.lawfirm.service.interfaces;

import com.solvd.lawfirm.model.Court;
import java.sql.SQLException;
import java.util.List;

public interface ICourtService {
    Court getById(int id) throws SQLException;
    List<Court> getAll() throws SQLException;
    void save(Court entity) throws SQLException;
    void update(Court entity) throws SQLException;
    void deleteById(int id) throws SQLException;
}
