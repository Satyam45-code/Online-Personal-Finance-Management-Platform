
package com.finance.servlet;

import java.io.IOException;
import java.util.OptionalInt;

import com.finance.dao.PasswordResetDAO;
import com.finance.security.OtpUtil;
import com.finance.service.MailService;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

@WebServlet("/forgot-password")
public class ForgotPasswordServlet extends HttpServlet {

    private final PasswordResetDAO dao = new PasswordResetDAO();
    private final MailService mailService = new MailService();

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {

        String email = req.getParameter("email");

        HttpSession session = req.getSession(false);
        if (session == null) {
            resp.sendError(HttpServletResponse.SC_FORBIDDEN);
            return;
        }

        session.removeAttribute("pendingResetUserId");
        session.removeAttribute("passwordResetVerified");

        if (email == null || email.isBlank() || email.length() > 150) {
            req.setAttribute("error", "Please enter a valid email address.");
            req.getRequestDispatcher("/forgot-password.jsp").forward(req, resp);
            return;
        }

        email = email.trim().toLowerCase();

        try {
            OptionalInt userId = dao.findActiveUserId(email);

            if (userId.isPresent()) {
                int id = userId.getAsInt();
                session.setAttribute("pendingResetUserId", id);

                if (dao.canSendOtp(id)) {
                    String otp = OtpUtil.generateOtp();
                    dao.saveOtp(id, otp);

                    try {
                        mailService.sendOtp(email, otp);
                    } catch (Exception mailError) {
                        dao.deleteOtp(id);
                        session.removeAttribute("pendingResetUserId");
                        throw mailError;
                    }
                }
            }

            req.setAttribute("message",
                    "If the account is registered, an OTP will be sent to its email address.");

            req.getRequestDispatcher("/forgot-password.jsp").forward(req, resp);

        } catch (Exception ex) {
            throw new ServletException(
                    "Password reset request could not be processed.", ex);
        }
    }
}
