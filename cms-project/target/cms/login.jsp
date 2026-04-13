<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<!DOCTYPE html>
<html lang="vi">
<head>
    <meta charset="UTF-8">
    <title>Đăng nhập - CMS</title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/style.css">
</head>
<body>
<div class="auth-wrapper">
    <div class="card auth-card">
        <h2>Đăng nhập</h2>

        <%-- Thông báo đăng ký thành công --%>
        <% if ("true".equals(request.getParameter("registered"))) { %>
            <div class="alert alert-success">Đăng ký thành công! Vui lòng đăng nhập.</div>
        <% } %>

        <%-- Thông báo lỗi từ server --%>
        <% if (request.getAttribute("error") != null) { %>
            <div class="alert alert-danger">${error}</div>
        <% } %>

        <form action="${pageContext.request.contextPath}/login" method="post" id="loginForm" novalidate>
            <div class="form-group">
                <label for="username">Tên đăng nhập</label>
                <input type="text" id="username" name="username" placeholder="Nhập username"
                       value="${param.username}" required>
                <span class="field-error" id="err-username" style="color:red;font-size:12px;"></span>
            </div>
            <div class="form-group">
                <label for="password">Mật khẩu</label>
                <input type="password" id="password" name="password" placeholder="Nhập mật khẩu" required>
                <span class="field-error" id="err-password" style="color:red;font-size:12px;"></span>
            </div>
            <button type="submit" class="btn btn-primary" style="width:100%">Đăng nhập</button>
        </form>

        <div class="auth-footer">
            Chưa có tài khoản?
            <a href="${pageContext.request.contextPath}/register">Đăng ký ngay</a>
        </div>
    </div>
</div>

<script>
// Client-side validation
document.getElementById('loginForm').addEventListener('submit', function(e) {
    let valid = true;

    const username = document.getElementById('username').value.trim();
    const password = document.getElementById('password').value;

    document.getElementById('err-username').textContent = '';
    document.getElementById('err-password').textContent = '';

    if (!username) {
        document.getElementById('err-username').textContent = 'Vui lòng nhập username.';
        valid = false;
    }
    if (!password) {
        document.getElementById('err-password').textContent = 'Vui lòng nhập mật khẩu.';
        valid = false;
    }
    if (!valid) e.preventDefault();
});
</script>
</body>
</html>
