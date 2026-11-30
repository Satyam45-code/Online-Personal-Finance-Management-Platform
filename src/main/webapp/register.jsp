<%@ page contentType="text/html;charset=UTF-8" %>
<!DOCTYPE html>
<html>
<head><title>Create account | Finora</title><link rel="stylesheet" href="css/style.css"></head>
<body class="login">
<div class="loginbox">
    <div class="brand">Fin<span>ora</span></div>
    <h1>Create your account</h1>
    <p class="muted">Start organizing your personal finances.</p>
    <% if(request.getAttribute("error") != null) { %>
      <div class="alert error"><%= com.finance.security.HtmlUtil.escape(request.getAttribute("error")) %></div>
    <% } %>
    <form action="register" method="post">
        <input type="hidden" name="csrfToken" value="<%= com.finance.security.HtmlUtil.escape(session.getAttribute("csrfToken")) %>">
        <input name="name" maxlength="100" placeholder="Full name" autocomplete="name" required>
        <input type="email" name="email" maxlength="150" placeholder="Email address" autocomplete="email" required>
        <input type="password" name="password" minlength="8" maxlength="72" placeholder="Password (8–72 characters)" autocomplete="new-password" required>
        <button class="btn" type="submit">Create account</button>
    </form>
    <p class="muted" style="margin-top:18px">Already registered? <a href="login.jsp">Sign in</a></p>
</div>
</body></html>
