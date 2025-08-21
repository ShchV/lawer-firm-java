package com.solvd.lawfirm.dao.impl;

import com.solvd.lawfirm.dao.interfaces.IMySQLDAO;
import com.solvd.lawfirm.model.Appointment;
import com.solvd.lawfirm.util.ConnectionPool;
import java.sql.*;
import java.sql.Timestamp;
import java.util.*;

public class AppointmentDAO implements IMySQLDAO<Appointment> {
    @Override
    public Appointment getById(int id) throws SQLException {
        Appointment selected = null;
        String sql = "SELECT * FROM Appointment WHERE appointment_id = ?";
        Connection connection = ConnectionPool.getConnection();
        PreparedStatement statement = connection.prepareStatement(sql);
        statement.setInt(1, id);
        ResultSet resultSet = statement.executeQuery();
        if (resultSet.next()) {
            selected = new Appointment(
                    resultSet.getInt("appointment_id"),
                    resultSet.getInt("lawyer_id"),
                    resultSet.getInt("client_id"),
                    resultSet.getTimestamp("appointment_date"),
                    resultSet.getString("purpose")
            );
        }
        ConnectionPool.releaseConnection(connection);
        return selected;
    }

    @Override
    public List<Appointment> getAll() throws SQLException {
        List<Appointment> list = new ArrayList<>();
        String sql = "SELECT * FROM Appointment";
        Connection connection = ConnectionPool.getConnection();
        Statement statement = connection.createStatement();
        ResultSet resultSet = statement.executeQuery(sql);
        while (resultSet.next()) {
            list.add(new Appointment(
                    resultSet.getInt("appointment_id"),
                    resultSet.getInt("lawyer_id"),
                    resultSet.getInt("client_id"),
                    resultSet.getTimestamp("appointment_date"),
                    resultSet.getString("purpose")
            ));
        }
        ConnectionPool.releaseConnection(connection);
        return list;
    }

    @Override
    public void save(Appointment entity) throws SQLException {
        String sql = "INSERT INTO Appointment(['appointment_id', 'lawyer_id', 'client_id', 'appointment_date', 'purpose']) VALUES (?, ?, ?, ?, ?)";
        Connection connection = ConnectionPool.getConnection();
        PreparedStatement statement = connection.prepareStatement(sql);
            statement.setInt(1, entity.appointment_id());
            statement.setInt(2, entity.lawyer_id());
            statement.setInt(3, entity.client_id());
            statement.setTimestamp(4, entity.appointment_date());
            statement.setString(5, entity.purpose());
        statement.executeUpdate();
        ConnectionPool.releaseConnection(connection);
    }

    @Override
    public void update(Appointment entity) throws SQLException {
        String sql = "UPDATE Appointment SET lawyer_id = ?, client_id = ?, appointment_date = ?, purpose = ? WHERE appointment_id = ?";
        Connection connection = ConnectionPool.getConnection();
        PreparedStatement statement = connection.prepareStatement(sql);
            statement.setInt(1, entity.lawyer_id());
            statement.setInt(2, entity.client_id());
            statement.setTimestamp(3, entity.appointment_date());
            statement.setString(4, entity.purpose());
            statement.setInt(5, entity.appointment_id());
        statement.executeUpdate();
        ConnectionPool.releaseConnection(connection);
    }

    @Override
    public void deleteById(int id) throws SQLException {
        String sql = "DELETE FROM Appointment WHERE appointment_id = ?";
        Connection connection = ConnectionPool.getConnection();
        PreparedStatement statement = connection.prepareStatement(sql);
        statement.setInt(1, id);
        statement.executeUpdate();
        ConnectionPool.releaseConnection(connection);
    }
}
