package com.solvd.lawfirm.service.interfaces;

import com.solvd.lawfirm.model.Client;
import java.sql.SQLException;
import java.util.List;

public interface IClientService {
    Client getById(int id) throws SQLException;
    List<Client> getAll() throws SQLException;
    void save(Client entity) throws SQLException;
    void update(Client entity) throws SQLException;
    void deleteById(int id) throws SQLException;
}
