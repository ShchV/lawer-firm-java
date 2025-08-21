package com.solvd.lawfirm.dao.impl;

import com.solvd.lawfirm.dao.interfaces.IMySQLDAO;
import com.solvd.lawfirm.model.Payment;
import com.solvd.lawfirm.util.ConnectionPool;
import java.math.BigDecimal;
import java.sql.*;
import java.sql.Date;
import java.util.*;

public class PaymentDAO implements IMySQLDAO<Payment> {
    @Override
    public Payment getById(int id) throws SQLException {
        Payment selected = null;
        String sql = "SELECT * FROM Payment WHERE payment_id = ?";
        Connection connection = ConnectionPool.getConnection();
        PreparedStatement statement = connection.prepareStatement(sql);
        statement.setInt(1, id);
        ResultSet resultSet = statement.executeQuery();
        if (resultSet.next()) {
            selected = new Payment(
                    resultSet.getInt("payment_id"),
                    resultSet.getInt("invoice_id"),
                    resultSet.getDate("payment_date"),
                    resultSet.getBigDecimal("amount"),
                    resultSet.getString("method")
            );
        }
        ConnectionPool.releaseConnection(connection);
        return selected;
    }

    @Override
    public List<Payment> getAll() throws SQLException {
        List<Payment> list = new ArrayList<>();
        String sql = "SELECT * FROM Payment";
        Connection connection = ConnectionPool.getConnection();
        Statement statement = connection.createStatement();
        ResultSet resultSet = statement.executeQuery(sql);
        while (resultSet.next()) {
            list.add(new Payment(
                    resultSet.getInt("payment_id"),
                    resultSet.getInt("invoice_id"),
                    resultSet.getDate("payment_date"),
                    resultSet.getBigDecimal("amount"),
                    resultSet.getString("method")
            ));
        }
        ConnectionPool.releaseConnection(connection);
        return list;
    }

    @Override
    public void save(Payment entity) throws SQLException {
        String sql = "INSERT INTO Payment(['payment_id', 'invoice_id', 'payment_date', 'amount', 'method']) VALUES (?, ?, ?, ?, ?)";
        Connection connection = ConnectionPool.getConnection();
        PreparedStatement statement = connection.prepareStatement(sql);
            statement.setInt(1, entity.payment_id());
            statement.setInt(2, entity.invoice_id());
            statement.setDate(3, entity.payment_date());
            statement.setBigDecimal(4, entity.amount());
            statement.setString(5, entity.method());
        statement.executeUpdate();
        ConnectionPool.releaseConnection(connection);
    }

    @Override
    public void update(Payment entity) throws SQLException {
        String sql = "UPDATE Payment SET invoice_id = ?, payment_date = ?, amount = ?, method = ? WHERE payment_id = ?";
        Connection connection = ConnectionPool.getConnection();
        PreparedStatement statement = connection.prepareStatement(sql);
            statement.setInt(1, entity.invoice_id());
            statement.setDate(2, entity.payment_date());
            statement.setBigDecimal(3, entity.amount());
            statement.setString(4, entity.method());
            statement.setInt(5, entity.payment_id());
        statement.executeUpdate();
        ConnectionPool.releaseConnection(connection);
    }

    @Override
    public void deleteById(int id) throws SQLException {
        String sql = "DELETE FROM Payment WHERE payment_id = ?";
        Connection connection = ConnectionPool.getConnection();
        PreparedStatement statement = connection.prepareStatement(sql);
        statement.setInt(1, id);
        statement.executeUpdate();
        ConnectionPool.releaseConnection(connection);
    }
}
