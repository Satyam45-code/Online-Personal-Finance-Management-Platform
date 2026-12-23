package com.finance.web;

import com.finance.dao.DatabaseConnection;
import com.finance.model.User;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;
import java.io.IOException;
import java.sql.*;

@WebServlet(urlPatterns = {"/admin/settings", "/admin/reports"})
public class AdminPortalServlet extends HttpServlet {
    private boolean isAdmin(HttpServletRequest req, HttpServletResponse resp) throws IOException {
        HttpSession session = req.getSession(false);
        User user = session == null ? null : (User) session.getAttribute("user");
        if (user == null || !"ADMIN".equals(user.getRole())) {
            resp.sendError(HttpServletResponse.SC_FORBIDDEN);
            return false;
        }
        return true;
    }

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        if (!isAdmin(req, resp)) return;
        String path = req.getServletPath();
        try (Connection c = DatabaseConnection.getConnection()) {
            if ("/admin/settings".equals(path)) {
                try (PreparedStatement p = c.prepareStatement("SELECT encryption_enabled,access_control_enabled,login_security_enabled FROM security_settings WHERE id=1");
                     ResultSet r = p.executeQuery()) {
                    if (r.next()) {
                        req.setAttribute("encryptionEnabled", r.getBoolean(1));
                        req.setAttribute("accessControlEnabled", r.getBoolean(2));
                        req.setAttribute("loginSecurityEnabled", r.getBoolean(3));
                    }
                }
                try (PreparedStatement p = c.prepareStatement("SELECT application_name,currency,notifications_enabled FROM system_settings WHERE id=1");
                     ResultSet r = p.executeQuery()) {
                    if (r.next()) {
                        req.setAttribute("applicationName", r.getString(1));
                        req.setAttribute("currency", r.getString(2));
                        req.setAttribute("notificationsEnabled", r.getBoolean(3));
                    }
                }
                req.getRequestDispatcher("/admin-settings.jsp").forward(req, resp);
            } else {
                try (PreparedStatement p = c.prepareStatement("SELECT COUNT(*) FROM users"); ResultSet r = p.executeQuery()) {
                    r.next(); req.setAttribute("userCount", r.getInt(1));
                }
                try (PreparedStatement p = c.prepareStatement("SELECT COUNT(*),COALESCE(SUM(amount),0) FROM transactions"); ResultSet r = p.executeQuery()) {
                    r.next(); req.setAttribute("transactionCount", r.getInt(1)); req.setAttribute("transactionTotal", r.getBigDecimal(2));
                }
                try (PreparedStatement p = c.prepareStatement("SELECT category,COUNT(*) AS total,COALESCE(SUM(amount),0) AS amount FROM transactions GROUP BY category ORDER BY amount DESC"); ResultSet r = p.executeQuery()) {
                    java.util.List<java.util.Map<String,Object>> rows = new java.util.ArrayList<>();
                    while (r.next()) {
                        java.util.Map<String,Object> row = new java.util.HashMap<>();
                        row.put("category", r.getString("category")); row.put("count", r.getInt("total")); row.put("amount", r.getBigDecimal("amount"));
                        rows.add(row);
                    }
                    req.setAttribute("categoryRows", rows);
                }
                req.getRequestDispatcher("/admin-reports.jsp").forward(req, resp);
            }
        } catch (SQLException ex) {
            throw new ServletException("Unable to load admin portal data.", ex);
        }
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        if (!isAdmin(req, resp)) return;
        String name = req.getParameter("applicationName");
        String currency = req.getParameter("currency");
        if (name == null || name.isBlank() || name.trim().length() > 100 ||
                currency == null || !currency.matches("[A-Z]{3,5}")) {
            resp.sendError(HttpServletResponse.SC_BAD_REQUEST, "Enter a valid application name and currency code.");
            return;
        }
        try (Connection c = DatabaseConnection.getConnection()) {
            try (PreparedStatement p = c.prepareStatement("UPDATE security_settings SET encryption_enabled=?,access_control_enabled=?,login_security_enabled=? WHERE id=1")) {
                p.setBoolean(1, req.getParameter("encryptionEnabled") != null);
                p.setBoolean(2, req.getParameter("accessControlEnabled") != null);
                p.setBoolean(3, req.getParameter("loginSecurityEnabled") != null);
                p.executeUpdate();
            }
            try (PreparedStatement p = c.prepareStatement("UPDATE system_settings SET application_name=?,currency=?,notifications_enabled=? WHERE id=1")) {
                p.setString(1, name.trim()); p.setString(2, currency);
                p.setBoolean(3, req.getParameter("notificationsEnabled") != null);
                p.executeUpdate();
            }
            resp.sendRedirect(req.getContextPath() + "/admin/settings?msg=Settings+saved");
        } catch (SQLException ex) {
            throw new ServletException("Unable to save admin settings.", ex);
        }
    }
}