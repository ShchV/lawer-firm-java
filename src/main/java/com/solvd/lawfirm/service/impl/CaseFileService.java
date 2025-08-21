package com.solvd.lawfirm.service.impl;

import com.solvd.lawfirm.dao.impl.CaseFileDAO;
import com.solvd.lawfirm.dao.interfaces.IMySQLDAO;
import com.solvd.lawfirm.model.CaseFile;
import com.solvd.lawfirm.service.interfaces.ICaseFileService;

import java.sql.SQLException;
import java.util.List;

public class CaseFileService implements ICaseFileService {
    private static final IMySQLDAO<CaseFile> dao = new CaseFileDAO();

    @Override
    public CaseFile getById(int id) throws SQLException { return dao.getById(id); }

    @Override
    public List<CaseFile> getAll() throws SQLException { return dao.getAll(); }

    @Override
    public void save(CaseFile entity) throws SQLException { dao.save(entity); }

    @Override
    public void update(CaseFile entity) throws SQLException { dao.update(entity); }

    @Override
    public void deleteById(int id) throws SQLException { dao.deleteById(id); }
}
