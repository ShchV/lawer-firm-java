package com.solvd.lawfirm.dao.impl;

import com.solvd.lawfirm.dao.interfaces.IMySQLDAO;
import com.solvd.lawfirm.model.Invoice;
import com.solvd.lawfirm.util.ConnectionPool;
import java.math.BigDecimal;
import java.sql.*;
import java.sql.Date;
import java.util.*;

public class InvoiceDAO implements IMySQLDAO<Invoice> {
    @Override
    public Invoice getById(int id) throws SQLException {
        Invoice selected = null;
        String sql = "SELECT * FROM Invoice WHERE invoice_id = ?";
        Connection connection = ConnectionPool.getConnection();
        PreparedStatement statement = connection.prepareStatement(sql);
        statement.setInt(1, id);
        ResultSet resultSet = statement.executeQuery();
        if (resultSet.next()) {
            selected = new Invoice(
                    resultSet.getInt("invoice_id"),
                    resultSet.getInt("client_id"),
                    resultSet.getDate("issue_date"),
                    resultSet.getDate("due_date"),
                    resultSet.getBigDecimal("total_amount"),
                    resultSet.getString("status")
            );
        }
        ConnectionPool.releaseConnection(connection);
        return selected;
    }

    @Override
    public List<Invoice> getAll() throws SQLException {
        List<Invoice> list = new ArrayList<>();
        String sql = "SELECT * FROM Invoice";
        Connection connection = ConnectionPool.getConnection();
        Statement statement = connection.createStatement();
        ResultSet resultSet = statement.executeQuery(sql);
        while (resultSet.next()) {
            list.add(new Invoice(
                    resultSet.getInt("invoice_id"),
                    resultSet.getInt("client_id"),
                    resultSet.getDate("issue_date"),
                    resultSet.getDate("due_date"),
                    resultSet.getBigDecimal("total_amount"),
                    resultSet.getString("status")
            ));
        }
        ConnectionPool.releaseConnection(connection);
        return list;
    }

    @Override
    public void save(Invoice entity) throws SQLException {
        String sql = "INSERT INTO Invoice(['invoice_id', 'client_id', 'issue_date', 'due_date', 'total_amount', 'status']) VALUES (?, ?, ?, ?, ?, ?)";
        Connection connection = ConnectionPool.getConnection();
        PreparedStatement statement = connection.prepareStatement(sql);
            statement.setInt(1, entity.invoice_id());
            statement.setInt(2, entity.client_id());
            statement.setDate(3, entity.issue_date());
            statement.setDate(4, entity.due_date());
            statement.setBigDecimal(5, entity.total_amount());
            statement.setString(6, entity.status());
        statement.executeUpdate();
        ConnectionPool.releaseConnection(connection);
    }

    @Override
    public void update(Invoice entity) throws SQLException {
        String sql = "UPDATE Invoice SET client_id = ?, issue_date = ?, due_date = ?, total_amount = ?, status = ? WHERE invoice_id = ?";
        Connection connection = ConnectionPool.getConnection();
        PreparedStatement statement = connection.prepareStatement(sql);
            statement.setInt(1, entity.client_id());
            statement.setDate(2, entity.issue_date());
            statement.setDate(3, entity.due_date());
            statement.setBigDecimal(4, entity.total_amount());
            statement.setString(5, entity.status());
            statement.setInt(6, entity.invoice_id());
        statement.executeUpdate();
        ConnectionPool.releaseConnection(connection);
    }

    @Override
    public void deleteById(int id) throws SQLException {
        String sql = "DELETE FROM Invoice WHERE invoice_id = ?";
        Connection connection = ConnectionPool.getConnection();
        PreparedStatement statement = connection.prepareStatement(sql);
        statement.setInt(1, id);
        statement.executeUpdate();
        ConnectionPool.releaseConnection(connection);
    }
}
