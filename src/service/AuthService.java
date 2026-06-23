package service;

import db.DatabaseConnection;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class AuthService {
    public boolean authenticate(String username, String password) {
        String sql = "SELECT admin_id FROM admins WHERE username = ? AND password = ?";
        ResultSet rs = null;
        PreparedStatement stmt = null;

        try (Connection conn = DatabaseConnection.getConnection()) {
            stmt = conn.prepareStatement(sql);
            stmt.setString(1, username);
            stmt.setString(2, password);
            rs = stmt.executeQuery();
            return rs.next();
        } catch (SQLException e) {
            throw new RuntimeException("Login query failed.", e);
        } finally {
            closeQuietly(rs);
            closeQuietly(stmt);
        }
    }

    private void closeQuietly(AutoCloseable closeable) {
        if (closeable != null) {
            try {
                closeable.close();
            } catch (Exception ignored) {
            }
        }
    }
}

