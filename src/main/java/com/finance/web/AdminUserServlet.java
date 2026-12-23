package com.finance.web;

import java.io.IOException;
import java.sql.SQLException;

import com.finance.dao.UserDAO;
import com.finance.model.User;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

@WebServlet("/admin/user")
public class AdminUserServlet extends HttpServlet {

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {

        HttpSession session = req.getSession(false);

        if (session == null) {
            resp.sendError(HttpServletResponse.SC_FORBIDDEN);
            return;
        }

        User current = (User) session.getAttribute("user");

        if (current == null || !"ADMIN".equals(current.getRole())) {
            resp.sendError(HttpServletResponse.SC_FORBIDDEN);
            return;
        }

        String action = req.getParameter("action");
        UserDAO dao = new UserDAO();

        try {
            if ("updateEmail".equals(action)) {
                String email = req.getParameter("email");

                if (email == null || email.isBlank()
                        || email.trim().length() > 150
                        || !email.trim().matches(
                        "^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+\\.[A-Za-z]{2,}$")) {
                    resp.sendRedirect(req.getContextPath()
                            + "/admin.jsp?msg=Please+enter+a+valid+email");
                    return;
                }

                String newEmail = email.trim().toLowerCase();

                boolean updated = dao.updateEmail(current.getId(), newEmail);

                if (updated) {
                    current.setEmail(newEmail);
                    session.setAttribute("user", current);

                    resp.sendRedirect(req.getContextPath()
                            + "/admin.jsp?msg=Admin+email+updated+successfully");
                } else {
                    resp.sendRedirect(req.getContextPath()
                            + "/admin.jsp?msg=Admin+account+not+found");
                }
                return;
            }if ("updateStatus".equals(action)) {
    int id = Integer.parseInt(req.getParameter("id"));
    String status = req.getParameter("status");

    if (id == current.getId()) {
        resp.sendRedirect(req.getContextPath()
                + "/admin.jsp?msg=You+cannot+change+your+own+status");
        return;
    }

    if (!"ACTIVE".equals(status) && !"INACTIVE".equals(status)) {
        resp.sendError(HttpServletResponse.SC_BAD_REQUEST, "Invalid status.");
        return;
    }

    boolean updated = dao.updateStatus(id, status);

    String msg = updated
            ? ("ACTIVE".equals(status) ? "User+activated" : "User+deactivated")
            : "User+not+found";

    resp.sendRedirect(req.getContextPath() + "/admin.jsp?msg=" + msg);
    return;
}

            if ("updateRole".equals(action)) {
                int id = Integer.parseInt(req.getParameter("id"));
                String role = req.getParameter("role");

                if (id == current.getId()) {
                    resp.sendRedirect(req.getContextPath()
                            + "/admin.jsp?msg=You+cannot+change+your+own+role");
                    return;
                }

                if (!"ADMIN".equals(role) && !"USER".equals(role)) {
                    resp.sendError(HttpServletResponse.SC_BAD_REQUEST, "Invalid role.");
                    return;
                }

                boolean updated = dao.updateRole(id, role);
                String msg = updated ? "User+role+updated" : "User+not+found";

                resp.sendRedirect(req.getContextPath() + "/admin.jsp?msg=" + msg);
                return;
            }

            if ("delete".equals(action)) {
                int id = Integer.parseInt(req.getParameter("id"));

                if (id == current.getId()) {
                    resp.sendRedirect(req.getContextPath()
                            + "/admin.jsp?msg=You+cannot+delete+yourself");
                    return;
                }

                dao.delete(id);
                resp.sendRedirect(req.getContextPath() + "/admin.jsp?msg=User+deleted");
                return;
            }

            if (action == null || action.isBlank()) {
                String role = req.getParameter("role");
                if (!"ADMIN".equals(role)) role = "USER";

                String name = req.getParameter("name");
                String email = req.getParameter("email");
                String password = req.getParameter("password");

                if (name == null || name.isBlank() || name.trim().length() > 100
                        || email == null || email.isBlank() || email.trim().length() > 150
                        || password == null || password.length() < 8) {
                    resp.sendRedirect(req.getContextPath()
                            + "/admin.jsp?msg=Please+check+the+user+details");
                    return;
                }

                dao.save(new User(0, name.trim(), email.trim(), password, role, "ACTIVE"));

                resp.sendRedirect(req.getContextPath() + "/admin.jsp?msg=User+created");
                return;
            }

            resp.sendError(HttpServletResponse.SC_BAD_REQUEST, "Unknown admin action.");

        } catch (NumberFormatException ex) {
            resp.sendError(HttpServletResponse.SC_BAD_REQUEST, "Invalid user ID.");

        } catch (SQLException ex) {
            if ("23000".equals(ex.getSQLState())) {
                resp.sendRedirect(req.getContextPath()
                        + "/admin.jsp?msg=That+email+already+exists");
            } else {
                throw new ServletException("Admin user operation failed.", ex);
            }

        } catch (IllegalArgumentException ex) {
            resp.sendRedirect(req.getContextPath()
                    + "/admin.jsp?msg=Please+check+the+user+details");
        }
    }
}
