package com.solvd.lawfirm.dao.impl;

import com.solvd.lawfirm.dao.interfaces.IMySQLDAO;
import com.solvd.lawfirm.model.LawFirm;
import com.solvd.lawfirm.util.ConnectionPool;
import java.sql.*;
import java.util.*;

public class LawFirmDAO implements IMySQLDAO<LawFirm> {
    @Override
    public LawFirm getById(int id) throws SQLException {
        LawFirm selected = null;
        String sql = "SELECT * FROM LawFirm WHERE firm_id = ?";
        Connection connection = ConnectionPool.getConnection();
        PreparedStatement statement = connection.prepareStatement(sql);
        statement.setInt(1, id);
        ResultSet resultSet = statement.executeQuery();
        if (resultSet.next()) {
            selected = new LawFirm(
                    resultSet.getInt("firm_id"),
                    resultSet.getString("name"),
                    resultSet.getString("address"),
                    resultSet.getString("phone"),
                    resultSet.getString("email")
            );
        }
        ConnectionPool.releaseConnection(connection);
        return selected;
    }

    @Override
    public List<LawFirm> getAll() throws SQLException {
        List<LawFirm> list = new ArrayList<>();
        String sql = "SELECT * FROM LawFirm";
        Connection connection = ConnectionPool.getConnection();
        Statement statement = connection.createStatement();
        ResultSet resultSet = statement.executeQuery(sql);
        while (resultSet.next()) {
            list.add(new LawFirm(
                    resultSet.getInt("firm_id"),
                    resultSet.getString("name"),
                    resultSet.getString("address"),
                    resultSet.getString("phone"),
                    resultSet.getString("email")
            ));
        }
        ConnectionPool.releaseConnection(connection);
        return list;
    }

    @Override
    public void save(LawFirm entity) throws SQLException {
        String sql = "INSERT INTO LawFirm(['firm_id', 'name', 'address', 'phone', 'email']) VALUES (?, ?, ?, ?, ?)";
        Connection connection = ConnectionPool.getConnection();
        PreparedStatement statement = connection.prepareStatement(sql);
            statement.setInt(1, entity.firm_id());
            statement.setString(2, entity.name());
            statement.setString(3, entity.address());
            statement.setString(4, entity.phone());
            statement.setString(5, entity.email());
        statement.executeUpdate();
        ConnectionPool.releaseConnection(connection);
    }

    @Override
    public void update(LawFirm entity) throws SQLException {
        String sql = "UPDATE LawFirm SET name = ?, address = ?, phone = ?, email = ? WHERE firm_id = ?";
        Connection connection = ConnectionPool.getConnection();
        PreparedStatement statement = connection.prepareStatement(sql);
            statement.setString(1, entity.name());
            statement.setString(2, entity.address());
            statement.setString(3, entity.phone());
            statement.setString(4, entity.email());
            statement.setInt(5, entity.firm_id());
        statement.executeUpdate();
        ConnectionPool.releaseConnection(connection);
    }

    @Override
    public void deleteById(int id) throws SQLException {
        String sql = "DELETE FROM LawFirm WHERE firm_id = ?";
        Connection connection = ConnectionPool.getConnection();
        PreparedStatement statement = connection.prepareStatement(sql);
        statement.setInt(1, id);
        statement.executeUpdate();
        ConnectionPool.releaseConnection(connection);
    }
}
