<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ page import="com.cms.model.Member" %>
<%
    Member user = (Member) session.getAttribute("loggedUser");
%>
<!DOCTYPE html>
<html lang="vi">
<head>
    <meta charset="UTF-8">
    <title>Hồ sơ cá nhân - CMS</title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/style.css">
</head>
<body>

<nav class="navbar">
    <span class="brand">CMS System</span>
    <div>
        <a href="${pageContext.request.contextPath}/index">Trang chủ</a>
        <a href="${pageContext.request.contextPath}/profile">Hồ sơ</a>
        <a href="${pageContext.request.contextPath}/logout">Đăng xuất</a>
    </div>
</nav>

<div class="container">
    <div class="card">
        <h2>Chỉnh sửa hồ sơ</h2>

        <% if (request.getAttribute("error") != null) { %>
            <div class="alert alert-danger">${error}</div>
        <% } %>
        <% if (request.getAttribute("success") != null) { %>
            <div class="alert alert-success">${success}</div>
        <% } %>

        <form action="${pageContext.request.contextPath}/profile" method="post" id="profileForm" novalidate>
            <div class="form-group">
                <label>Tên đăng nhập</label>
                <input type="text" value="<%= user.getUsername() %>" disabled style="background:#f8f9fa">
            </div>
            <div class="form-group">
                <label for="fullname">Họ và tên *</label>
                <input type="text" id="fullname" name="fullname"
                       value="<%= user.getFullname() != null ? user.getFullname() : "" %>" required>
                <span id="err-fullname" style="color:red;font-size:12px;"></span>
            </div>
            <div class="form-group">
                <label for="email">Email *</label>
                <input type="email" id="email" name="email"
                       value="<%= user.getEmail() != null ? user.getEmail() : "" %>" required>
                <span id="err-email" style="color:red;font-size:12px;"></span>
            </div>
            <div class="form-group">
                <label for="phone">Số điện thoại</label>
                <input type="text" id="phone" name="phone"
                       value="<%= user.getPhone() != null ? user.getPhone() : "" %>">
            </div>
            <button type="submit" class="btn btn-primary">Lưu thay đổi</button>
            <a href="${pageContext.request.contextPath}/index" class="btn btn-secondary">Hủy</a>
        </form>
    </div>
</div>

<script>
document.getElementById('profileForm').addEventListener('submit', function(e) {
    let valid = true;
    document.getElementById('err-fullname').textContent = '';
    document.getElementById('err-email').textContent = '';

    if (!document.getElementById('fullname').value.trim()) {
        document.getElementById('err-fullname').textContent = 'Họ tên không được để trống.';
        valid = false;
    }
    const email = document.getElementById('email').value.trim();
    if (!/^[\w.-]+@[\w.-]+\.[a-zA-Z]{2,}$/.test(email)) {
        document.getElementById('err-email').textContent = 'Email không hợp lệ.';
        valid = false;
    }
    if (!valid) e.preventDefault();
});
</script>
</body>
</html>
