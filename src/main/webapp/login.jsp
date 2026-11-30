<%@ page contentType="text/html;charset=UTF-8" %>
<!DOCTYPE html>
<html><head><title>Finora Login</title><link rel="stylesheet" href="css/style.css"></head>
<body class="login">
<div class="loginbox">
    <div class="brand">Fin<span>ora</span></div>
    <h1>Welcome back</h1>
    <p class="muted">Manage your money with clarity and confidence.</p>
    <% if(request.getAttribute("error")!=null){ %><div class="alert error"><%=com.finance.security.HtmlUtil.escape(request.getAttribute("error"))%></div><% } %>
    <% if("1".equals(request.getParameter("registered"))){ %><div class="alert">Account created. Please sign in.</div><% } %>
    <% if("success".equals(request.getParameter("reset"))){ %>
    <div class="alert">
        Password reset successful! Please sign in with your new password.
    </div>
<% } %>
    <form action="login" method="post">
        <input type="hidden" name="csrfToken" value="<%=com.finance.security.HtmlUtil.escape(session.getAttribute("csrfToken"))%>">
        <input type="email" name="email" placeholder="Email address" autocomplete="username" required>
        <input type="password" name="password" placeholder="Password" autocomplete="current-password" required>
        <button class="btn" type="submit">Sign in</button>
    </form>
    <p style="text-align:right; margin-top:12px;">
    <a href="forgot-password.jsp">Forgot Password?</a>
</p>
    <p class="muted" style="margin-top:18px">New to Finora? <a href="register.jsp">Create an account</a></p>
    <p class="muted" style="font-size:12px">Local demo accounts are documented in README.md.</p>
</div>
</body></html>
