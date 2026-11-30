package com.finance.web;

import com.finance.dao.UserDAO;
import com.finance.model.User;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;

import java.io.IOException;

@WebServlet("/login")
public class LoginServlet extends HttpServlet {
    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        try {
            User user = new UserDAO().login(req.getParameter("email"), req.getParameter("password"));
            if (user == null) {
                req.setAttribute("error", "Invalid email or password.");
                req.getRequestDispatcher("/login.jsp").forward(req, resp);
                return;
            }

            HttpSession oldSession = req.getSession(false);
            if (oldSession != null) oldSession.invalidate();

            HttpSession session = req.getSession(true);
            req.changeSessionId();
            session.setAttribute("user", user);
            // The filter creates a fresh CSRF token on the next GET request.
            resp.sendRedirect(req.getContextPath()
                    + ("ADMIN".equals(user.getRole()) ? "/admin.jsp" : "/dashboard.jsp"));
        } catch (Exception ex) {
            throw new ServletException("Login could not be completed.", ex);
        }
    }
}
