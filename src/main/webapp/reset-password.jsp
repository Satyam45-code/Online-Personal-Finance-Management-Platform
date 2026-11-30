
<%@ page contentType="text/html;charset=UTF-8" %>
<!DOCTYPE html>
<html>
<head>
    <title>Reset Password | Finora</title>
    <link rel="stylesheet" href="css/style.css">
</head>
<body class="login">
<div class="loginbox">
    <div class="brand">Fin<span>ora</span></div>

    <h1>Create New Password</h1>
    <p class="muted">Enter your new password below.</p>

    <% if(request.getAttribute("error") != null) { %>
        <div class="alert error">
            <%= com.finance.security.HtmlUtil.escape(request.getAttribute("error")) %>
        </div>
    <% } %>

    <form action="reset-password" method="post">
        <input type="hidden" name="csrfToken"
            value="<%= com.finance.security.HtmlUtil.escape(session.getAttribute("csrfToken")) %>">

        <input type="password"
            name="password"
            placeholder="New password (minimum 8 characters)"
            minlength="8"
            required>

        <input type="password"
            name="confirmPassword"
            placeholder="Confirm new password"
            minlength="8"
            required>

        <button class="btn" type="submit">Reset Password</button>
    </form>
</div>
</body>
</html>
