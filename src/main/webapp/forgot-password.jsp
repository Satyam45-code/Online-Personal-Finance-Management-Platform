
<%@ page contentType="text/html;charset=UTF-8" %>
<!DOCTYPE html>
<html>
<head>
    <title>Forgot Password | Finora</title>
    <link rel="stylesheet" href="css/style.css">
</head>
<body class="login">
<div class="loginbox">
    <div class="brand">Fin<span>ora</span></div>

    <h1>Forgot Password?</h1>
    <p class="muted">
        Enter your registered email address to reset your password.
    </p>

    <% if(request.getAttribute("error") != null) { %>
        <div class="alert error">
            <%= com.finance.security.HtmlUtil.escape(request.getAttribute("error")) %>
        </div>
    <% } %>

    <% if(request.getAttribute("message") != null) { %>
        <div class="alert">
            <%= com.finance.security.HtmlUtil.escape(request.getAttribute("message")) %>
        </div>
        <p class="muted">
            <a href="verify-otp.jsp">Continue to OTP Verification</a>
        </p>
    <% } else { %>
        <form action="forgot-password" method="post">
            <input type="hidden" name="csrfToken"
                value="<%= com.finance.security.HtmlUtil.escape(session.getAttribute("csrfToken")) %>">

            <input type="email"
                name="email"
                placeholder="Registered email address"
                maxlength="150"
                required>

            <button class="btn" type="submit">Send OTP</button>
        </form>
    <% } %>

    <p class="muted" style="margin-top:18px">
        <a href="login.jsp">Back to Login</a>
    </p>
</div>
</body>
</html>
