package org.example.backend.repository.impl;

import org.example.backend.repository.IAccountRepository;
import org.example.entity.Account;
import org.example.utils.JDBCUtils;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

public class AccountRepositoryImpl implements IAccountRepository {
    @Override
    public boolean checkEmailExists(String email, Integer id) {
        Connection connection = null;

        try {
            connection = JDBCUtils.getConnection();
            String sql = "select * from Account where email = ?";
            if (Objects.nonNull(id)) {
                sql += " and account_id != ?";
            }
            PreparedStatement statement = connection.prepareStatement(sql);
            statement.setString(1, email);
            if (Objects.nonNull(id)) {
                statement.setInt(2, id);
            }
            ResultSet rs = statement.executeQuery();
            while (rs.next()) {
                return true;
            }
        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            JDBCUtils.closeConnection(connection);
        }
        return false;
    }

    @Override
    public boolean checkAccExists(String email, String password) {
        Connection connection = null;

        try {
            connection = JDBCUtils.getConnection();
            String sql = "select * from Account where email = ? and password = ?";

            PreparedStatement statement = connection.prepareStatement(sql);
            statement.setString(1, email);
            statement.setString(2, password);

            ResultSet rs = statement.executeQuery();
            while (rs.next()) {
                return true;
            }
        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            JDBCUtils.closeConnection(connection);
        }
        return false;
    }
}
