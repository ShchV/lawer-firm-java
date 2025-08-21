package com.solvd.lawfirm.service.impl;

import com.solvd.lawfirm.dao.impl.CourtDAO;
import com.solvd.lawfirm.dao.interfaces.IMySQLDAO;
import com.solvd.lawfirm.model.Court;
import com.solvd.lawfirm.service.interfaces.ICourtService;

import java.sql.SQLException;
import java.util.List;

public class CourtService implements ICourtService {
    private static final IMySQLDAO<Court> dao = new CourtDAO();

    @Override
    public Court getById(int id) throws SQLException { return dao.getById(id); }

    @Override
    public List<Court> getAll() throws SQLException { return dao.getAll(); }

    @Override
    public void save(Court entity) throws SQLException { dao.save(entity); }

    @Override
    public void update(Court entity) throws SQLException { dao.update(entity); }

    @Override
    public void deleteById(int id) throws SQLException { dao.deleteById(id); }
}
