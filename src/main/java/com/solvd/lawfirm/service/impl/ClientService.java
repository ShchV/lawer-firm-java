package com.solvd.lawfirm.service.impl;

import com.solvd.lawfirm.dao.impl.ClientDAO;
import com.solvd.lawfirm.dao.interfaces.IMySQLDAO;
import com.solvd.lawfirm.model.Client;
import com.solvd.lawfirm.service.interfaces.IClientService;

import java.sql.SQLException;
import java.util.List;

public class ClientService implements IClientService {
    private static final IMySQLDAO<Client> dao = new ClientDAO();

    @Override
    public Client getById(int id) throws SQLException { return dao.getById(id); }

    @Override
    public List<Client> getAll() throws SQLException { return dao.getAll(); }

    @Override
    public void save(Client entity) throws SQLException { dao.save(entity); }

    @Override
    public void update(Client entity) throws SQLException { dao.update(entity); }

    @Override
    public void deleteById(int id) throws SQLException { dao.deleteById(id); }
}
