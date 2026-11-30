
package com.finance.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Timestamp;
import java.time.Instant;
import java.util.OptionalInt;

import com.finance.security.OtpUtil;

public class PasswordResetDAO {

    public OptionalInt findActiveUserId(String email) throws SQLException {
        String sql = "SELECT MIN(id), COUNT(*) FROM users "
                + "WHERE email=? AND status='ACTIVE'";

        try (Connection c = DatabaseConnection.getConnection();
             PreparedStatement p = c.prepareStatement(sql)) {

            p.setString(1, email.trim().toLowerCase());

            try (ResultSet r = p.executeQuery()) {
                if (r.next() && r.getInt(2) == 1) {
                    return OptionalInt.of(r.getInt(1));
                }
            }
        }
        return OptionalInt.empty();
    }

    public boolean canSendOtp(int userId) throws SQLException {
        String sql = "SELECT last_sent_at, resend_count FROM password_reset_otps "
                + "WHERE user_id=?";

        try (Connection c = DatabaseConnection.getConnection();
             PreparedStatement p = c.prepareStatement(sql)) {

            p.setInt(1, userId);

            try (ResultSet r = p.executeQuery()) {
                if (!r.next()) return true;

                Instant lastSent = r.getTimestamp("last_sent_at").toInstant();
                int resendCount = r.getInt("resend_count");

                return !Instant.now().isBefore(lastSent.plusSeconds(60))
                        && resendCount < 3;
            }
        }
    }

    public void saveOtp(int userId, String otp) throws SQLException {
        String hash = OtpUtil.hashOtp(otp);

        String sql = "INSERT INTO password_reset_otps "
                + "(user_id, otp_hash, expires_at, attempts, resend_count, last_sent_at) "
                + "VALUES (?, ?, ?, 0, 0, ?) "
                + "ON DUPLICATE KEY UPDATE "
                + "otp_hash=VALUES(otp_hash), "
                + "expires_at=VALUES(expires_at), "
                + "attempts=0, "
                + "resend_count=resend_count+1, "
                + "last_sent_at=VALUES(last_sent_at)";

        Timestamp now = Timestamp.from(Instant.now());
        Timestamp expiry = Timestamp.from(Instant.now().plusSeconds(300));

        try (Connection c = DatabaseConnection.getConnection();
             PreparedStatement p = c.prepareStatement(sql)) {

            p.setInt(1, userId);
            p.setString(2, hash);
            p.setTimestamp(3, expiry);
            p.setTimestamp(4, now);
            p.executeUpdate();
        }
    }

   
public boolean verifyOtp(int userId, String otp) throws SQLException {
    String selectSql = "SELECT otp_hash, expires_at, attempts "
            + "FROM password_reset_otps WHERE user_id=? FOR UPDATE";

    try (Connection c = DatabaseConnection.getConnection()) {
        c.setAutoCommit(false);

        try {
            String hash;
            Timestamp expiry;
            int attempts;

            try (PreparedStatement p = c.prepareStatement(selectSql)) {
                p.setInt(1, userId);

                try (ResultSet r = p.executeQuery()) {
                    if (!r.next()) {
                        c.rollback();
                        return false;
                    }

                    hash = r.getString("otp_hash");
                    expiry = r.getTimestamp("expires_at");
                    attempts = r.getInt("attempts");
                }
            }

            if (attempts >= 5 || expiry.toInstant().isBefore(Instant.now())) {
                c.commit();
                return false;
            }

            boolean valid = OtpUtil.verifyOtp(otp, hash);

            if (valid) {
                try (PreparedStatement p = c.prepareStatement(
                        "DELETE FROM password_reset_otps WHERE user_id=?")) {
                    p.setInt(1, userId);
                    p.executeUpdate();
                }
            } else {
                try (PreparedStatement p = c.prepareStatement(
                        "UPDATE password_reset_otps SET attempts=attempts+1 WHERE user_id=?")) {
                    p.setInt(1, userId);
                    p.executeUpdate();
                }
            }

            c.commit();
            return valid;

        } catch (Exception ex) {
            c.rollback();

            if (ex instanceof SQLException sqlEx) {
                throw sqlEx;
            }

            throw new SQLException("OTP verification failed.", ex);

        } finally {
            c.setAutoCommit(true);
        }
    }
}

    public void updatePassword(int userId, String newPassword)
            throws SQLException {

        String hash = com.finance.security.PasswordUtil.hash(newPassword);

        try (Connection c = DatabaseConnection.getConnection()) {
            c.setAutoCommit(false);

            try {
                try (PreparedStatement p = c.prepareStatement(
                        "UPDATE users SET password=? WHERE id=? AND status='ACTIVE'")) {
                    p.setString(1, hash);
                    p.setInt(2, userId);

                    if (p.executeUpdate() != 1) {
                        throw new SQLException("Password update could not be completed.");
                    }
                }

                try (PreparedStatement p = c.prepareStatement(
                        "DELETE FROM password_reset_otps WHERE user_id=?")) {
                    p.setInt(1, userId);
                    p.executeUpdate();
                }

                c.commit();

            } catch (SQLException ex) {
                c.rollback();
                throw ex;
            }
        }
    }
    public void deleteOtp(int userId) throws SQLException {
    String sql = "DELETE FROM password_reset_otps WHERE user_id=?";

    try (Connection c = DatabaseConnection.getConnection();
         PreparedStatement p = c.prepareStatement(sql)) {

        p.setInt(1, userId);
        p.executeUpdate();
    }
}
}
