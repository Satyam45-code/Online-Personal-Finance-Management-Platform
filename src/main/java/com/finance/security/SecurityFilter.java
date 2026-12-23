package com.finance.security;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.security.SecureRandom;
import java.util.Base64;
import java.util.Set;
import com.finance.dao.UserDAO;
import com.finance.model.User;

import jakarta.servlet.Filter;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.ServletRequest;
import jakarta.servlet.ServletResponse;
import jakarta.servlet.annotation.WebFilter;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

/** Enforces authentication, administrator authorization and synchronizer-token CSRF checks. */
@WebFilter("/*")
public class SecurityFilter implements Filter {
    private static final Set<String> PUBLIC = Set.of(
            "/forgot-password.jsp", "/forgot-password",
            "/verify-otp.jsp", "/verify-otp",
            "/reset-password.jsp", "/reset-password",
            "/", "/index.jsp", "/login.jsp", "/register.jsp", "/login", "/register",
            "/css/style.css", "/favicon.ico"
    );
    private final SecureRandom random = new SecureRandom();

    @Override
    public void doFilter(ServletRequest request, ServletResponse response, FilterChain chain)
            throws IOException, ServletException {
        HttpServletRequest req = (HttpServletRequest) request;
        HttpServletResponse resp = (HttpServletResponse) response;
        String path = req.getRequestURI().substring(req.getContextPath().length());
        HttpSession session = req.getSession(false);

       if (session == null && "GET".equalsIgnoreCase(req.getMethod())
        && ("/login.jsp".equals(path)
        || "/register.jsp".equals(path)
        || "/register".equals(path)
        || "/login".equals(path)
        || "/forgot-password.jsp".equals(path)
        || "/verify-otp.jsp".equals(path)
        || "/reset-password.jsp".equals(path))) {
    session = req.getSession(true);
}
        resp.setHeader("X-Content-Type-Options", "nosniff");
        resp.setHeader("X-Frame-Options", "DENY");
        resp.setHeader("Referrer-Policy", "same-origin");
        resp.setHeader("Cache-Control", "no-store");

        if (!PUBLIC.contains(path)) {
            User user = session == null ? null : (User) session.getAttribute("user");
            if (user == null) {
                resp.sendRedirect(req.getContextPath() + "/login.jsp");
                return;
            }try {
    if (!new UserDAO().isUserActive(user.getId())) {
        session.invalidate();
        resp.sendRedirect(req.getContextPath()
                + "/login.jsp?msg=Your+account+is+inactive");
        return;
    }
} catch (java.sql.SQLException ex) {
    throw new ServletException("Unable to verify user account status.", ex);
}
            if ((path.startsWith("/admin") || "/admin.jsp".equals(path))
                    && !"ADMIN".equals(user.getRole())) {
                resp.sendError(HttpServletResponse.SC_FORBIDDEN);
                return;
            }
        }

        if (session != null && "GET".equalsIgnoreCase(req.getMethod())
                && session.getAttribute("csrfToken") == null) {
            byte[] token = new byte[32];
            random.nextBytes(token);
            session.setAttribute("csrfToken", Base64.getUrlEncoder().withoutPadding().encodeToString(token));
        }

        if ("POST".equalsIgnoreCase(req.getMethod())) {
            String expected = session == null ? null : (String) session.getAttribute("csrfToken");
            String actual = req.getParameter("csrfToken");
            if (expected == null || actual == null
                    || !MessageDigest.isEqual(expected.getBytes(StandardCharsets.UTF_8),
                                              actual.getBytes(StandardCharsets.UTF_8))) {
                resp.sendError(HttpServletResponse.SC_FORBIDDEN, "Invalid CSRF token.");
                return;
            }
        }

        chain.doFilter(request, response);
    }
}
