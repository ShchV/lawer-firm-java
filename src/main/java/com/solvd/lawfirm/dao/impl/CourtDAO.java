package com.solvd.lawfirm.dao.impl;

import com.solvd.lawfirm.dao.interfaces.IMySQLDAO;
import com.solvd.lawfirm.model.Court;
import com.solvd.lawfirm.util.ConnectionPool;
import java.sql.*;
import java.util.*;

public class CourtDAO implements IMySQLDAO<Court> {
    @Override
    public Court getById(int id) throws SQLException {
        Court selected = null;
        String sql = "SELECT * FROM Court WHERE court_id = ?";
        Connection connection = ConnectionPool.getConnection();
        PreparedStatement statement = connection.prepareStatement(sql);
        statement.setInt(1, id);
        ResultSet resultSet = statement.executeQuery();
        if (resultSet.next()) {
            selected = new Court(
                    resultSet.getInt("court_id"),
                    resultSet.getString("name"),
                    resultSet.getString("location"),
                    resultSet.getString("jurisdiction")
            );
        }
        ConnectionPool.releaseConnection(connection);
        return selected;
    }

    @Override
    public List<Court> getAll() throws SQLException {
        List<Court> list = new ArrayList<>();
        String sql = "SELECT * FROM Court";
        Connection connection = ConnectionPool.getConnection();
        Statement statement = connection.createStatement();
        ResultSet resultSet = statement.executeQuery(sql);
        while (resultSet.next()) {
            list.add(new Court(
                    resultSet.getInt("court_id"),
                    resultSet.getString("name"),
                    resultSet.getString("location"),
                    resultSet.getString("jurisdiction")
            ));
        }
        ConnectionPool.releaseConnection(connection);
        return list;
    }

    @Override
    public void save(Court entity) throws SQLException {
        String sql = "INSERT INTO Court(['court_id', 'name', 'location', 'jurisdiction']) VALUES (?, ?, ?, ?)";
        Connection connection = ConnectionPool.getConnection();
        PreparedStatement statement = connection.prepareStatement(sql);
            statement.setInt(1, entity.court_id());
            statement.setString(2, entity.name());
            statement.setString(3, entity.location());
            statement.setString(4, entity.jurisdiction());
        statement.executeUpdate();
        ConnectionPool.releaseConnection(connection);
    }

    @Override
    public void update(Court entity) throws SQLException {
        String sql = "UPDATE Court SET name = ?, location = ?, jurisdiction = ? WHERE court_id = ?";
        Connection connection = ConnectionPool.getConnection();
        PreparedStatement statement = connection.prepareStatement(sql);
            statement.setString(1, entity.name());
            statement.setString(2, entity.location());
            statement.setString(3, entity.jurisdiction());
            statement.setInt(4, entity.court_id());
        statement.executeUpdate();
        ConnectionPool.releaseConnection(connection);
    }

    @Override
    public void deleteById(int id) throws SQLException {
        String sql = "DELETE FROM Court WHERE court_id = ?";
        Connection connection = ConnectionPool.getConnection();
        PreparedStatement statement = connection.prepareStatement(sql);
        statement.setInt(1, id);
        statement.executeUpdate();
        ConnectionPool.releaseConnection(connection);
    }
}
