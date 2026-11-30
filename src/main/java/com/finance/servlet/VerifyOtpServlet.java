
package com.finance.servlet;

import java.io.IOException;

import com.finance.dao.PasswordResetDAO;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

@WebServlet("/verify-otp")
public class VerifyOtpServlet extends HttpServlet {

    private final PasswordResetDAO dao = new PasswordResetDAO();

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {

        HttpSession session = req.getSession(false);

        if (session == null
                || !(session.getAttribute("pendingResetUserId") instanceof Integer)) {
            resp.sendRedirect(req.getContextPath() + "/forgot-password.jsp");
            return;
        }

        int userId = (Integer) session.getAttribute("pendingResetUserId");
        String otp = req.getParameter("otp");

        if (otp == null || !otp.matches("\\d{6}")) {
            req.setAttribute("error", "Please enter a valid 6-digit OTP.");
            req.getRequestDispatcher("/verify-otp.jsp").forward(req, resp);
            return;
        }

        try {
            if (dao.verifyOtp(userId, otp)) {
                session.setAttribute("passwordResetVerified", Boolean.TRUE);
                resp.sendRedirect(req.getContextPath() + "/reset-password.jsp");
            } else {
                req.setAttribute("error", "Invalid or expired OTP. Please try again.");
                req.getRequestDispatcher("/verify-otp.jsp").forward(req, resp);
            }
        } catch (Exception ex) {
            throw new ServletException("OTP verification could not be completed.", ex);
        }
    }
}
