package com.solvd.lawfirm.dao.impl;

import com.solvd.lawfirm.dao.interfaces.IMySQLDAO;
import com.solvd.lawfirm.model.Client;
import com.solvd.lawfirm.util.ConnectionPool;
import java.sql.*;
import java.util.*;

public class ClientDAO implements IMySQLDAO<Client> {
    @Override
    public Client getById(int id) throws SQLException {
        Client selected = null;
        String sql = "SELECT * FROM Client WHERE client_id = ?";
        Connection connection = ConnectionPool.getConnection();
        PreparedStatement statement = connection.prepareStatement(sql);
        statement.setInt(1, id);
        ResultSet resultSet = statement.executeQuery();
        if (resultSet.next()) {
            selected = new Client(
                    resultSet.getInt("client_id"),
                    resultSet.getString("name"),
                    resultSet.getString("phone"),
                    resultSet.getString("email")
            );
        }
        ConnectionPool.releaseConnection(connection);
        return selected;
    }

    @Override
    public List<Client> getAll() throws SQLException {
        List<Client> list = new ArrayList<>();
        String sql = "SELECT * FROM Client";
        Connection connection = ConnectionPool.getConnection();
        Statement statement = connection.createStatement();
        ResultSet resultSet = statement.executeQuery(sql);
        while (resultSet.next()) {
            list.add(new Client(
                    resultSet.getInt("client_id"),
                    resultSet.getString("name"),
                    resultSet.getString("phone"),
                    resultSet.getString("email")
            ));
        }
        ConnectionPool.releaseConnection(connection);
        return list;
    }

    @Override
    public void save(Client entity) throws SQLException {
        String sql = "INSERT INTO Client(['client_id', 'name', 'phone', 'email']) VALUES (?, ?, ?, ?)";
        Connection connection = ConnectionPool.getConnection();
        PreparedStatement statement = connection.prepareStatement(sql);
            statement.setInt(1, entity.client_id());
            statement.setString(2, entity.name());
            statement.setString(3, entity.phone());
            statement.setString(4, entity.email());
        statement.executeUpdate();
        ConnectionPool.releaseConnection(connection);
    }

    @Override
    public void update(Client entity) throws SQLException {
        String sql = "UPDATE Client SET name = ?, phone = ?, email = ? WHERE client_id = ?";
        Connection connection = ConnectionPool.getConnection();
        PreparedStatement statement = connection.prepareStatement(sql);
            statement.setString(1, entity.name());
            statement.setString(2, entity.phone());
            statement.setString(3, entity.email());
            statement.setInt(4, entity.client_id());
        statement.executeUpdate();
        ConnectionPool.releaseConnection(connection);
    }

    @Override
    public void deleteById(int id) throws SQLException {
        String sql = "DELETE FROM Client WHERE client_id = ?";
        Connection connection = ConnectionPool.getConnection();
        PreparedStatement statement = connection.prepareStatement(sql);
        statement.setInt(1, id);
        statement.executeUpdate();
        ConnectionPool.releaseConnection(connection);
    }
}
