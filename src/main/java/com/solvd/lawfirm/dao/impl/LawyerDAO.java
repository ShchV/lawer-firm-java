package com.solvd.lawfirm.dao.impl;

import com.solvd.lawfirm.dao.interfaces.IMySQLDAO;
import com.solvd.lawfirm.model.Lawyer;
import com.solvd.lawfirm.util.ConnectionPool;
import java.sql.*;
import java.util.*;

public class LawyerDAO implements IMySQLDAO<Lawyer> {
    @Override
    public Lawyer getById(int id) throws SQLException {
        Lawyer selected = null;
        String sql = "SELECT * FROM Lawyer WHERE lawyer_id = ?";
        Connection connection = ConnectionPool.getConnection();
        PreparedStatement statement = connection.prepareStatement(sql);
        statement.setInt(1, id);
        ResultSet resultSet = statement.executeQuery();
        if (resultSet.next()) {
            selected = new Lawyer(
                    resultSet.getInt("lawyer_id"),
                    resultSet.getInt("firm_id"),
                    resultSet.getInt("employee_id"),
                    resultSet.getString("name"),
                    resultSet.getString("specialization"),
                    resultSet.getString("phone"),
                    resultSet.getString("email")
            );
        }
        ConnectionPool.releaseConnection(connection);
        return selected;
    }

    @Override
    public List<Lawyer> getAll() throws SQLException {
        List<Lawyer> list = new ArrayList<>();
        String sql = "SELECT * FROM Lawyer";
        Connection connection = ConnectionPool.getConnection();
        Statement statement = connection.createStatement();
        ResultSet resultSet = statement.executeQuery(sql);
        while (resultSet.next()) {
            list.add(new Lawyer(
                    resultSet.getInt("lawyer_id"),
                    resultSet.getInt("firm_id"),
                    resultSet.getInt("employee_id"),
                    resultSet.getString("name"),
                    resultSet.getString("specialization"),
                    resultSet.getString("phone"),
                    resultSet.getString("email")
            ));
        }
        ConnectionPool.releaseConnection(connection);
        return list;
    }

    @Override
    public void save(Lawyer entity) throws SQLException {
        String sql = "INSERT INTO Lawyer(['lawyer_id', 'firm_id', 'employee_id', 'name', 'specialization', 'phone', 'email']) VALUES (?, ?, ?, ?, ?, ?, ?)";
        Connection connection = ConnectionPool.getConnection();
        PreparedStatement statement = connection.prepareStatement(sql);
            statement.setInt(1, entity.lawyer_id());
            statement.setInt(2, entity.firm_id());
            statement.setInt(3, entity.employee_id());
            statement.setString(4, entity.name());
            statement.setString(5, entity.specialization());
            statement.setString(6, entity.phone());
            statement.setString(7, entity.email());
        statement.executeUpdate();
        ConnectionPool.releaseConnection(connection);
    }

    @Override
    public void update(Lawyer entity) throws SQLException {
        String sql = "UPDATE Lawyer SET firm_id = ?, employee_id = ?, name = ?, specialization = ?, phone = ?, email = ? WHERE lawyer_id = ?";
        Connection connection = ConnectionPool.getConnection();
        PreparedStatement statement = connection.prepareStatement(sql);
            statement.setInt(1, entity.firm_id());
            statement.setInt(2, entity.employee_id());
            statement.setString(3, entity.name());
            statement.setString(4, entity.specialization());
            statement.setString(5, entity.phone());
            statement.setString(6, entity.email());
            statement.setInt(7, entity.lawyer_id());
        statement.executeUpdate();
        ConnectionPool.releaseConnection(connection);
    }

    @Override
    public void deleteById(int id) throws SQLException {
        String sql = "DELETE FROM Lawyer WHERE lawyer_id = ?";
        Connection connection = ConnectionPool.getConnection();
        PreparedStatement statement = connection.prepareStatement(sql);
        statement.setInt(1, id);
        statement.executeUpdate();
        ConnectionPool.releaseConnection(connection);
    }
}
