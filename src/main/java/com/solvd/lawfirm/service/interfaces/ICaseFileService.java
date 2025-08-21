package com.solvd.lawfirm.service.interfaces;

import com.solvd.lawfirm.model.CaseFile;
import java.sql.SQLException;
import java.util.List;

public interface ICaseFileService {
    CaseFile getById(int id) throws SQLException;
    List<CaseFile> getAll() throws SQLException;
    void save(CaseFile entity) throws SQLException;
    void update(CaseFile entity) throws SQLException;
    void deleteById(int id) throws SQLException;
}
