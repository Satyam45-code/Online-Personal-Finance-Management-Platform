package com.finance.web;

import java.io.IOException;
import java.util.regex.Pattern;

import com.finance.dao.UserDAO;
import com.finance.model.User;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/register")
public class RegisterServlet extends HttpServlet {
    private static final Pattern EMAIL = Pattern.compile("^[^\\s@]+@[^\\s@]+\\.[^\\s@]+$");
    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
        throws ServletException, IOException {

    req.getRequestDispatcher("/register.jsp").forward(req, resp);
    }
    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        String name = req.getParameter("name");
        String email = req.getParameter("email");
        String password = req.getParameter("password");

        if (name == null || name.isBlank() || name.length() > 100
                || email == null || !EMAIL.matcher(email.trim()).matches()
                || password == null || password.length() < 8 || password.getBytes(java.nio.charset.StandardCharsets.UTF_8).length > 72) {
            req.setAttribute("error", "Enter a valid name and email. Password must be 8–72 characters.");
            req.getRequestDispatcher("/register.jsp").forward(req, resp);
            return;
        }

        try {
            User user = new User(0, name.trim(), email.trim().toLowerCase(),
                    password, "USER", "ACTIVE");
            new UserDAO().save(user);
            resp.sendRedirect(req.getContextPath() + "/login.jsp?registered=1");
        } catch (java.sql.SQLIntegrityConstraintViolationException ex) {
            req.setAttribute("error", "An account with this email already exists.");
            req.getRequestDispatcher("/register.jsp").forward(req, resp);
        } catch (Exception ex) {
            throw new ServletException("Could not create the account.", ex);
        }
    }
}
