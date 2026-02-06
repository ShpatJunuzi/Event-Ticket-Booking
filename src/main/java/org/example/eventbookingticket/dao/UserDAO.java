package org.example.eventbookingticket.dao;

import org.example.eventbookingticket.model.User;
import org.example.eventbookingticket.util.DatabaseConnection;

import java.sql.*;

public class UserDAO {

    public User login(String username, String password) {
        String sql = "{call sp_LoginUser(?, ?)}";

        try (Connection conn = DatabaseConnection.getConnection();
             CallableStatement stmt = conn.prepareCall(sql)) {

            stmt.setString(1, username);
            stmt.setString(2, password);

            ResultSet rs = stmt.executeQuery();

            if (rs.next()) {
                return new User(
                        rs.getInt("userId"),
                        rs.getString("username"),
                        rs.getString("password"),
                        rs.getInt("roleId")
                );
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return null;
    }
}