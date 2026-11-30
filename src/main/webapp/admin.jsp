<%@ page import="com.finance.model.User,com.finance.dao.UserDAO,java.util.*" %>
<%@ page contentType="text/html;charset=UTF-8" %>
<% User user=(User)session.getAttribute("user"); if(user==null||!"ADMIN".equals(user.getRole())){response.sendRedirect("login.jsp");return;} List<User> users=new UserDAO().findAll(); %>
<!DOCTYPE html><html><head><title>Admin | Finora</title><link rel="stylesheet" href="css/style.css"></head><body><div class="layout">
<div class="sidebar"><div class="brand">Fin<span>ora</span></div><div class="nav"><a class="active" href="admin.jsp">⌂ Admin Dashboard</a><form action="logout" method="post"><input type="hidden" name="csrfToken" value="<%=session.getAttribute("csrfToken")%>"><button class="nav-button" type="submit">⇥ Logout</button></form></div></div>
<div class="main"><div class="topbar"><div><h1>Admin Control Center</h1><div class="muted">Users, security and system oversight.</div></div><div class="userpill">ADMIN</div></div>
<%if(request.getParameter("msg")!=null){%><div class="alert"><%=com.finance.security.HtmlUtil.escape(request.getParameter("msg"))%></div><%}%>
<div class="grid"><div class="card"><div class="stat"><%=users.size()%></div><div class="label">Total users</div></div><div class="card"><div class="stat">BCrypt</div><div class="label">Password hashes</div></div><div class="card"><div class="stat">ON</div><div class="label">Access control</div></div><div class="card"><div class="stat">INR</div><div class="label">Currency</div></div></div>
<div class="two"><div class="card"><h2>User Management</h2>
<table>
<tr>
    <th>Name</th>
    <th>Email</th>
    <th>Role</th>
    <th>Status</th>
    <th>Action</th>
</tr>
<%for(User u:users){%><tr><td><%=com.finance.security.HtmlUtil.escape(u.getName())%></td><td><%=com.finance.security.HtmlUtil.escape(u.getEmail())%></td><td><span class="tag"><%=com.finance.security.HtmlUtil.escape(u.getRole())%></span></td><td><%=com.finance.security.HtmlUtil.escape(u.getStatus())%></td>

<td><form action="admin/user" method="post"><input type="hidden" name="csrfToken" value="<%=session.getAttribute("csrfToken")%>"><input type="hidden" name="id" value="<%=u.getId()%>"><button class="btn danger" name="action" value="delete">Delete</button></form></td></tr><%}%></table></div>
<div class="card"><h2>Create user</h2><form action="admin/user" method="post"><input type="hidden" name="csrfToken" value="<%=session.getAttribute("csrfToken")%>"><input name="name" placeholder="Full name" required><input name="email" type="email" placeholder="Email" required><input name="password" type="password" minlength="8" placeholder="Password (at least 8 characters)" required><select name="role"><option>USER</option><option>ADMIN</option></select><button class="btn">Create user</button></form></div></div>
<div class="three"><div class="card"><h2>🔐 Data Security</h2><p class="muted">Stored data encryption: not enabled</p><p class="muted">Access controls enabled</p><p class="muted">Login security enabled</p><button class="btn light">Security settings</button></div><div class="card"><h2>⚙ System Settings</h2><p class="muted">Application: Finora</p><p class="muted">Currency: INR</p><p class="muted">Notifications: Enabled</p><button class="btn light">System settings</button></div><div class="card"><h2>📊 Reports</h2><p class="muted">Account activity and security overview.</p><button class="btn light">View reports</button></div></div>
</div></div></body></html>
