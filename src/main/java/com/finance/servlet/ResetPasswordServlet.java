
package com.finance.servlet;

import java.io.IOException;

import com.finance.dao.PasswordResetDAO;
import com.finance.security.PasswordUtil;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

@WebServlet("/reset-password")
public class ResetPasswordServlet extends HttpServlet {

    private final PasswordResetDAO dao = new PasswordResetDAO();

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {

        HttpSession session = req.getSession(false);

        if (session == null
                || !(session.getAttribute("pendingResetUserId") instanceof Integer)
                || !Boolean.TRUE.equals(session.getAttribute("passwordResetVerified"))) {
            resp.sendRedirect(req.getContextPath() + "/forgot-password.jsp");
            return;
        }

        int userId = (Integer) session.getAttribute("pendingResetUserId");

        String password = req.getParameter("password");
        String confirmPassword = req.getParameter("confirmPassword");

        if (password == null || !password.equals(confirmPassword)) {
            req.setAttribute("error", "Passwords do not match.");
            req.getRequestDispatcher("/reset-password.jsp").forward(req, resp);
            return;
        }

        try {
            // Validate password policy before updating the database.
            PasswordUtil.hash(password);

            dao.updatePassword(userId, password);

            session.removeAttribute("pendingResetUserId");
            session.removeAttribute("passwordResetVerified");

            resp.sendRedirect(req.getContextPath() + "/login.jsp?reset=success");

        } catch (IllegalArgumentException ex) {
            req.setAttribute("error", ex.getMessage());
            req.getRequestDispatcher("/reset-password.jsp").forward(req, resp);

        } catch (Exception ex) {
            throw new ServletException("Password reset could not be completed.", ex);
        }
    }
}
