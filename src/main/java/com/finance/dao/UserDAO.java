package com.finance.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import com.finance.model.User;
import com.finance.security.PasswordUtil;

public class UserDAO {
    public User login(String email, String password) throws SQLException {
        String sql = "SELECT * FROM users WHERE email=? AND status='ACTIVE'";
        try (Connection c = DatabaseConnection.getConnection();
             PreparedStatement p = c.prepareStatement(sql)) {
            p.setString(1, email == null ? "" : email.trim().toLowerCase());
            try (ResultSet r = p.executeQuery()) {
                if (r.next()) {
                    String storedPassword = r.getString("password");
                    if (PasswordUtil.matches(password, storedPassword)) {
                        return map(r);
                    }

                    // One-time compatibility path for existing users from the old plaintext schema.
                    // A successful legacy login upgrades that row to BCrypt without touching finance data.
                    if (PasswordUtil.matchesLegacyPlaintext(password, storedPassword)) {
                        try {
                            String upgradedHash = PasswordUtil.hash(password);
                            try (PreparedStatement update = c.prepareStatement(
                                    "UPDATE users SET password=? WHERE id=? AND password=?")) {
                                update.setString(1, upgradedHash);
                                update.setInt(2, r.getInt("id"));
                                update.setString(3, storedPassword);
                                update.executeUpdate();
                            }
                            return map(r);
                        } catch (IllegalArgumentException weakLegacyPassword) {
                            // Legacy passwords shorter than the current 8-character policy require reset.
                            return null;
                        }
                    }
                }
            }
        }
        return null;
    }

public User findById(int id) throws SQLException {
    String sql = "SELECT * FROM users WHERE id=?";

    try (Connection c = DatabaseConnection.getConnection();
         PreparedStatement p = c.prepareStatement(sql)) {

        p.setInt(1, id);

        try (ResultSet r = p.executeQuery()) {
            if (r.next()) {
                return map(r);
            }
        }
    }

    return null;
}

    public List<User> findAll() throws SQLException {
        List<User> list = new ArrayList<>();
        try (Connection c = DatabaseConnection.getConnection();
             PreparedStatement p = c.prepareStatement("SELECT * FROM users ORDER BY id DESC");
             ResultSet r = p.executeQuery()) {
            while (r.next()) list.add(map(r));
        }
        return list;
    }

    /** Creates a user with a BCrypt hash; callers must assign roles safely. */
    public void save(User u) throws SQLException {
        String sql = "INSERT INTO users(name,email,password,role,status) VALUES(?,?,?,?,?)";
        try (Connection c = DatabaseConnection.getConnection();
             PreparedStatement p = c.prepareStatement(sql)) {
            p.setString(1, u.getName().trim());
            p.setString(2, u.getEmail().trim().toLowerCase());
            p.setString(3, PasswordUtil.hash(u.getPassword()));
            p.setString(4, u.getRole());
            p.setString(5, u.getStatus());
            p.executeUpdate();
        }
    }

    public boolean updateRole(int id, String role) throws SQLException {
        if (!"ADMIN".equals(role) && !"USER".equals(role)) {
            throw new IllegalArgumentException("Unsupported user role.");
        }
        try (Connection c = DatabaseConnection.getConnection();
             PreparedStatement p = c.prepareStatement("UPDATE users SET role=? WHERE id=?")) {
            p.setString(1, role);
            p.setInt(2, id);
            return p.executeUpdate() == 1;
        }
    }

public boolean isUserActive(int id) throws SQLException {
    String sql = "SELECT status FROM users WHERE id=?";

    try (Connection c = DatabaseConnection.getConnection();
         PreparedStatement p = c.prepareStatement(sql)) {

        p.setInt(1, id);

        try (ResultSet r = p.executeQuery()) {
            return r.next() && "ACTIVE".equals(r.getString("status"));
        }
    }
}

    public boolean updateStatus(int id, String status) throws SQLException {
    if (!"ACTIVE".equals(status) && !"INACTIVE".equals(status)) {
        throw new IllegalArgumentException("Invalid user status.");
    }

    String sql = "UPDATE users SET status=? WHERE id=?";

    try (Connection c = DatabaseConnection.getConnection();
         PreparedStatement p = c.prepareStatement(sql)) {

        p.setString(1, status);
        p.setInt(2, id);

        return p.executeUpdate() == 1;
    }
}
    public boolean updateEmail(int id, String email) throws SQLException {
        if (email == null || email.isBlank() || email.trim().length() > 150
            || !email.trim().matches("^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+\\.[A-Za-z]{2,}$")) {
        throw new IllegalArgumentException("Invalid email.");
        }

        String normalizedEmail = email.trim().toLowerCase();

        try (Connection c = DatabaseConnection.getConnection();
              PreparedStatement p = c.prepareStatement(
                 "UPDATE users SET email=? WHERE id=?")) {
        p.setString(1, normalizedEmail);
        p.setInt(2, id);
        return p.executeUpdate() == 1;
       }
    }


    public void delete(int id) throws SQLException {
        try (Connection c = DatabaseConnection.getConnection();
             PreparedStatement p = c.prepareStatement("DELETE FROM users WHERE id=?")) {
            p.setInt(1, id);
            p.executeUpdate();
        }
    }

    private User map(ResultSet r) throws SQLException {
        return new User(r.getInt("id"), r.getString("name"), r.getString("email"),
                "", r.getString("role"), r.getString("status"));
    }
}
