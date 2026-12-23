<%@ page import="com.finance.model.User,com.finance.dao.UserDAO,java.util.*" %>
<%@ page contentType="text/html;charset=UTF-8" %>
<% User user=(User)session.getAttribute("user"); if(user==null||!"ADMIN".equals(user.getRole())){response.sendRedirect(request.getContextPath()+"/login.jsp");return;} List<User> users=new UserDAO().findAll(); String ctx=request.getContextPath(); %>
<!DOCTYPE html><html><head><title>Admin | Finora</title><link rel="stylesheet" href="<%=ctx%>/css/style.css"></head><body><div class="layout">
<div class="sidebar"><div class="brand">Fin<span>ora</span></div><div class="nav"><a class="active" href="<%=ctx%>/admin.jsp">⌂ Admin Dashboard</a><a href="<%=ctx%>/admin/settings">⚙ Settings</a><a href="<%=ctx%>/admin/reports">▤ Reports</a><form action="<%=ctx%>/logout" method="post"><input type="hidden" name="csrfToken" value="<%=session.getAttribute("csrfToken")%>"><button class="nav-button" type="submit">⇥ Logout</button></form></div></div>
<div class="main"><div class="topbar"><div><h1>Admin Control Center</h1><div class="muted">Users, security and system oversight.</div></div><div class="userpill">ADMIN</div></div>
<%if(request.getParameter("msg")!=null){%>
<div class="alert" id="adminMessage">
    <%=com.finance.security.HtmlUtil.escape(request.getParameter("msg"))%>
</div>
<%}%>
<div class="grid"><div class="card"><div class="stat"><%=users.size()%></div><div class="label">Total users</div></div><div class="card"><div class="stat">BCrypt</div><div class="label">Password hashes</div></div><div class="card"><div class="stat">ON</div><div class="label">Access control</div></div><div class="card"><div class="stat">INR</div><div class="label">Currency</div></div></div>
<div class="card">
    <h2>Change Admin Email</h2>
    <p class="muted">Update the email address linked to your administrator account.</p>

    <form action="<%=ctx%>/admin/user" method="post">
        <input type="hidden" name="csrfToken"
               value="<%=session.getAttribute("csrfToken")%>">

        <input type="hidden" name="action" value="updateEmail">

        <label>Current admin email</label>
        <input type="email"
               value="<%=com.finance.security.HtmlUtil.escape(user.getEmail())%>"
               readonly>

        <label>New email address</label>
        <input type="email" name="email"
               maxlength="150"
               placeholder="Enter new email address"
               required>

        <button class="btn" type="submit">Update Admin Email</button>
    </form>
</div><div class="two"><div class="card"><h2>User Management</h2>
<label for="userSearch">Search existing users</label>
<input id="userSearch" type="search"
       placeholder="Search by name or email..."
       autocomplete="off">
<div class="filter-controls">
    <label for="roleFilter">Filter by Role</label>
    <select id="roleFilter">
        <option value="ALL">All Roles</option>
        <option value="USER">USER</option>
        <option value="ADMIN">ADMIN</option>
    </select>

    <label for="statusFilter">Filter by Status</label>
    <select id="statusFilter">
        <option value="ALL">All Status</option>
        <option value="ACTIVE">ACTIVE</option>
        <option value="INACTIVE">INACTIVE</option>
    </select>

    <button type="button" class="btn light" id="clearFilters">
        Clear Filters
    </button>
</div>
<table id="usersTable"><tr><th>Name</th><th>Email</th><th>Role</th><th>Status</th><th>Manage role</th><th>Action</th></tr>
<%for(User u:users){%><tr class="user-row"
    data-name="<%=com.finance.security.HtmlUtil.escape(String.valueOf(u.getName()))%>"
    data-email="<%=com.finance.security.HtmlUtil.escape(String.valueOf(u.getEmail()))%>"><td><%=com.finance.security.HtmlUtil.escape(u.getName())%></td><td><%=com.finance.security.HtmlUtil.escape(u.getEmail())%></td><td><span class="tag"><%=com.finance.security.HtmlUtil.escape(u.getRole())%></span></td><td><%=com.finance.security.HtmlUtil.escape(u.getStatus())%></td>
<td><%if(u.getId()!=user.getId()){%><form action="<%=ctx%>/admin/user" method="post"><input type="hidden" name="csrfToken" value="<%=session.getAttribute("csrfToken")%>"><input type="hidden" name="id" value="<%=u.getId()%>"><select name="role" aria-label="Role for <%=com.finance.security.HtmlUtil.escape(u.getEmail())%>"><option value="USER" <%= "USER".equals(u.getRole())?"selected":"" %>>USER</option><option value="ADMIN" <%= "ADMIN".equals(u.getRole())?"selected":"" %>>ADMIN</option></select><button class="btn light" type="submit" name="action" value="updateRole">Save role</button></form><%}else{%><span class="muted">Current admin</span><%}%></td>
<td>
<%if(u.getId()!=user.getId()){%>

<form action="<%=ctx%>/admin/user" method="post"
onsubmit="return confirm('Are you sure you want to change this user status?');">
<input type="hidden" name="csrfToken" value="<%=session.getAttribute("csrfToken")%>">
<input type="hidden" name="id" value="<%=u.getId()%>">
<input type="hidden" name="status"
value="<%="ACTIVE".equals(u.getStatus())?"INACTIVE":"ACTIVE"%>">

<button class="btn light" type="submit"
name="action" value="updateStatus">
<%="ACTIVE".equals(u.getStatus())?"Deactivate":"Activate"%>
</button>
</form>

<form action="<%=ctx%>/admin/user" method="post"
onsubmit="return confirm('Delete this user?');">
<input type="hidden" name="csrfToken" value="<%=session.getAttribute("csrfToken")%>">
<input type="hidden" name="id" value="<%=u.getId()%>">
<button class="btn danger" type="submit"
name="action" value="delete">Delete</button>
</form>

<%}else{%>
<span class="muted">Protected</span>
<%}%>
</td></tr><%}%></table></div>
<div class="card"><h2>Create user</h2><form action="<%=ctx%>/admin/user" method="post"><input type="hidden" name="csrfToken" value="<%=session.getAttribute("csrfToken")%>"><input name="name" maxlength="100" placeholder="Full name" required><input name="email" type="email" maxlength="150" placeholder="Email" required><input name="password" type="password" minlength="8" placeholder="Password (at least 8 characters)" required><select name="role"><option value="USER">USER</option><option value="ADMIN">ADMIN</option></select><button class="btn" type="submit">Create user</button></form></div></div>
<div class="three"><div class="card"><h2>🔐 Data Security</h2><p class="muted">Manage persisted security controls.</p><a class="btn light" href="<%=ctx%>/admin/settings#security">Security settings</a></div><div class="card"><h2>⚙ System Settings</h2><p class="muted">Application name, currency and notifications.</p><a class="btn light" href="<%=ctx%>/admin/settings#system">System settings</a></div><div class="card"><h2>📊 Reports</h2><p class="muted">Live account and transaction summaries.</p><a class="btn light" href="<%=ctx%>/admin/reports">View reports</a></div></div>
</div></div><script>
document.addEventListener("DOMContentLoaded", function () {

 // SMART USER SEARCH
// SMART SEARCH + ROLE + STATUS FILTERS
const searchInput = document.getElementById("userSearch");
const roleFilter = document.getElementById("roleFilter");
const statusFilter = document.getElementById("statusFilter");
const clearFilters = document.getElementById("clearFilters");

const userRows = document.querySelectorAll("#usersTable .user-row");

function filterUsers() {
    const searchTerm = searchInput.value.toLowerCase().trim();

    const selectedRole = roleFilter.value;
    const selectedStatus = statusFilter.value;

    userRows.forEach(function (row) {
        const name = (row.dataset.name || "").toLowerCase();
        const email = (row.dataset.email || "").toLowerCase();

        const role = row.cells[2].textContent.trim();
        const status = row.cells[3].textContent.trim();

        const matchesSearch =
            searchTerm === "" ||
            name.startsWith(searchTerm) ||
            email.startsWith(searchTerm);

        const matchesRole =
            selectedRole === "ALL" || role === selectedRole;

        const matchesStatus =
            selectedStatus === "ALL" || status === selectedStatus;

        row.style.display =
            matchesSearch && matchesRole && matchesStatus ? "" : "none";
    });
}

if (searchInput && roleFilter && statusFilter && clearFilters) {
    searchInput.addEventListener("input", filterUsers);
    roleFilter.addEventListener("change", filterUsers);
    statusFilter.addEventListener("change", filterUsers);

    clearFilters.addEventListener("click", function () {
        searchInput.value = "";
        roleFilter.value = "ALL";
        statusFilter.value = "ALL";
        filterUsers();
    });
}
    // AUTO-HIDE ALL ADMIN MESSAGES
    const message = document.getElementById("adminMessage");

    if (message) {
        setTimeout(function () {
            message.style.transition = "opacity 0.4s ease";
            message.style.opacity = "0";

            setTimeout(function () {
                message.remove();
            }, 450);
        }, 4000);

        // Remove old message parameter from URL
        const url = new URL(window.location.href);
        url.searchParams.delete("msg");

        window.history.replaceState(
            {},
            document.title,
            url.pathname + url.search + url.hash
        );
    }

});
</script></body></html>