package com.finance.web;

import java.io.IOException;

import com.finance.dao.UserDAO;
import com.finance.model.User;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/admin/user")
public class AdminUserServlet extends HttpServlet {
    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        try {
            User current = (User) req.getSession(false).getAttribute("user");
            if (current == null || !"ADMIN".equals(current.getRole())) {
    resp.sendError(HttpServletResponse.SC_FORBIDDEN);
    return;
    }


            if ("delete".equals(req.getParameter("action"))) {
                int id = Integer.parseInt(req.getParameter("id"));
                if (id != current.getId()) new UserDAO().delete(id);
                resp.sendRedirect(req.getContextPath() + "/admin.jsp?msg=User+deleted");
                return;
            }

            String role = req.getParameter("role");
            if (!"ADMIN".equals(role)) role = "USER";
            User user = new User(0, req.getParameter("name"), req.getParameter("email"),
                    req.getParameter("password"), role, "ACTIVE");
            new UserDAO().save(user);
            resp.sendRedirect(req.getContextPath() + "/admin.jsp?msg=User+created");
        } catch (Exception ex) {
            throw new ServletException("Admin user operation failed.", ex);
        }
    }
}
