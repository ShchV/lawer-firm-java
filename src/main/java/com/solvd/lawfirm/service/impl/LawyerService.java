package com.solvd.lawfirm.service.impl;

import com.solvd.lawfirm.dao.impl.LawyerDAO;
import com.solvd.lawfirm.dao.interfaces.IMySQLDAO;
import com.solvd.lawfirm.model.Lawyer;
import com.solvd.lawfirm.service.interfaces.ILawyerService;

import java.sql.SQLException;
import java.util.List;

public class LawyerService implements ILawyerService {
    private static final IMySQLDAO<Lawyer> dao = new LawyerDAO();

    @Override
    public Lawyer getById(int id) throws SQLException { return dao.getById(id); }

    @Override
    public List<Lawyer> getAll() throws SQLException { return dao.getAll(); }

    @Override
    public void save(Lawyer entity) throws SQLException { dao.save(entity); }

    @Override
    public void update(Lawyer entity) throws SQLException { dao.update(entity); }

    @Override
    public void deleteById(int id) throws SQLException { dao.deleteById(id); }
}
