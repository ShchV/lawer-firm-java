package com.solvd.lawfirm.service.interfaces;

import com.solvd.lawfirm.model.LawFirm;
import java.sql.SQLException;
import java.util.List;

public interface ILawFirmService {
    LawFirm getById(int id) throws SQLException;
    List<LawFirm> getAll() throws SQLException;
    void save(LawFirm entity) throws SQLException;
    void update(LawFirm entity) throws SQLException;
    void deleteById(int id) throws SQLException;
}
