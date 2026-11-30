
<%@ page contentType="text/html;charset=UTF-8" %>
<!DOCTYPE html>
<html>
<head>
    <title>Verify OTP | Finora</title>
    <link rel="stylesheet" href="css/style.css">
</head>
<body class="login">
<div class="loginbox">
    <div class="brand">Fin<span>ora</span></div>

    <h1>Verify OTP</h1>
    <p class="muted">
        Enter the 6-digit OTP sent to your registered email address.
    </p>

    <% if(request.getAttribute("error") != null) { %>
        <div class="alert error">
            <%= com.finance.security.HtmlUtil.escape(request.getAttribute("error")) %>
        </div>
    <% } %>

    <form action="verify-otp" method="post">
        <input type="hidden" name="csrfToken"
            value="<%= com.finance.security.HtmlUtil.escape(session.getAttribute("csrfToken")) %>">

        <input type="text"
            name="otp"
            placeholder="Enter 6-digit OTP"
            inputmode="numeric"
            pattern="[0-9]{6}"
            maxlength="6"
            required>

        <button class="btn" type="submit">Verify OTP</button>
    </form>

    <p class="muted" style="margin-top:18px">
        <a href="forgot-password.jsp">Back</a>
    </p>
</div>
</body>
</html>
