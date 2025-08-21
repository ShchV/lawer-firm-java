package com.solvd.lawfirm.service.impl;

import com.solvd.lawfirm.dao.impl.LawFirmDAO;
import com.solvd.lawfirm.dao.interfaces.IMySQLDAO;
import com.solvd.lawfirm.model.LawFirm;
import com.solvd.lawfirm.service.interfaces.ILawFirmService;

import java.sql.SQLException;
import java.util.List;

public class LawFirmService implements ILawFirmService {
    private static final IMySQLDAO<LawFirm> dao = new LawFirmDAO();

    @Override
    public LawFirm getById(int id) throws SQLException { return dao.getById(id); }

    @Override
    public List<LawFirm> getAll() throws SQLException { return dao.getAll(); }

    @Override
    public void save(LawFirm entity) throws SQLException { dao.save(entity); }

    @Override
    public void update(LawFirm entity) throws SQLException { dao.update(entity); }

    @Override
    public void deleteById(int id) throws SQLException { dao.deleteById(id); }
}
