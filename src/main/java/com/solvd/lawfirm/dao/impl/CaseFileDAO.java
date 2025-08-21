package com.solvd.lawfirm.dao.impl;

import com.solvd.lawfirm.dao.interfaces.IMySQLDAO;
import com.solvd.lawfirm.model.CaseFile;
import com.solvd.lawfirm.util.ConnectionPool;
import java.sql.*;
import java.sql.Date;
import java.util.*;

public class CaseFileDAO implements IMySQLDAO<CaseFile> {
    @Override
    public CaseFile getById(int id) throws SQLException {
        CaseFile selected = null;
        String sql = "SELECT * FROM CaseFile WHERE case_id = ?";
        Connection connection = ConnectionPool.getConnection();
        PreparedStatement statement = connection.prepareStatement(sql);
        statement.setInt(1, id);
        ResultSet resultSet = statement.executeQuery();
        if (resultSet.next()) {
            selected = new CaseFile(
                    resultSet.getInt("case_id"),
                    resultSet.getString("case_number"),
                    resultSet.getString("title"),
                    resultSet.getString("case_type"),
                    resultSet.getDate("start_date"),
                    resultSet.getString("status"),
                    resultSet.getString("court_name")
            );
        }
        ConnectionPool.releaseConnection(connection);
        return selected;
    }

    @Override
    public List<CaseFile> getAll() throws SQLException {
        List<CaseFile> list = new ArrayList<>();
        String sql = "SELECT * FROM CaseFile";
        Connection connection = ConnectionPool.getConnection();
        Statement statement = connection.createStatement();
        ResultSet resultSet = statement.executeQuery(sql);
        while (resultSet.next()) {
            list.add(new CaseFile(
                    resultSet.getInt("case_id"),
                    resultSet.getString("case_number"),
                    resultSet.getString("title"),
                    resultSet.getString("case_type"),
                    resultSet.getDate("start_date"),
                    resultSet.getString("status"),
                    resultSet.getString("court_name")
            ));
        }
        ConnectionPool.releaseConnection(connection);
        return list;
    }

    @Override
    public void save(CaseFile entity) throws SQLException {
        String sql = "INSERT INTO CaseFile(['case_id', 'case_number', 'title', 'case_type', 'start_date', 'status', 'court_name']) VALUES (?, ?, ?, ?, ?, ?, ?)";
        Connection connection = ConnectionPool.getConnection();
        PreparedStatement statement = connection.prepareStatement(sql);
            statement.setInt(1, entity.case_id());
            statement.setString(2, entity.case_number());
            statement.setString(3, entity.title());
            statement.setString(4, entity.case_type());
            statement.setDate(5, entity.start_date());
            statement.setString(6, entity.status());
            statement.setString(7, entity.court_name());
        statement.executeUpdate();
        ConnectionPool.releaseConnection(connection);
    }

    @Override
    public void update(CaseFile entity) throws SQLException {
        String sql = "UPDATE CaseFile SET case_number = ?, title = ?, case_type = ?, start_date = ?, status = ?, court_name = ? WHERE case_id = ?";
        Connection connection = ConnectionPool.getConnection();
        PreparedStatement statement = connection.prepareStatement(sql);
            statement.setString(1, entity.case_number());
            statement.setString(2, entity.title());
            statement.setString(3, entity.case_type());
            statement.setDate(4, entity.start_date());
            statement.setString(5, entity.status());
            statement.setString(6, entity.court_name());
            statement.setInt(7, entity.case_id());
        statement.executeUpdate();
        ConnectionPool.releaseConnection(connection);
    }

    @Override
    public void deleteById(int id) throws SQLException {
        String sql = "DELETE FROM CaseFile WHERE case_id = ?";
        Connection connection = ConnectionPool.getConnection();
        PreparedStatement statement = connection.prepareStatement(sql);
        statement.setInt(1, id);
        statement.executeUpdate();
        ConnectionPool.releaseConnection(connection);
    }
}
