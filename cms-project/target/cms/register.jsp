<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<!DOCTYPE html>
<html lang="vi">
<head>
    <meta charset="UTF-8">
    <title>Đăng ký - CMS</title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/style.css">
</head>
<body>
<div class="auth-wrapper">
    <div class="card auth-card" style="max-width:500px">
        <h2>Đăng ký tài khoản</h2>

        <% if (request.getAttribute("error") != null) { %>
            <div class="alert alert-danger">${error}</div>
        <% } %>

        <form action="${pageContext.request.contextPath}/register" method="post" id="registerForm" novalidate>
            <div class="form-group">
                <label for="username">Tên đăng nhập *</label>
                <input type="text" id="username" name="username" value="${param.username}"
                       placeholder="4-50 ký tự, chữ/số/gạch dưới" required>
                <span class="field-error" id="err-username" style="color:red;font-size:12px;"></span>
            </div>
            <div class="form-group">
                <label for="password">Mật khẩu *</label>
                <input type="password" id="password" name="password" placeholder="Ít nhất 6 ký tự" required>
                <span class="field-error" id="err-password" style="color:red;font-size:12px;"></span>
            </div>
            <div class="form-group">
                <label for="confirm">Xác nhận mật khẩu *</label>
                <input type="password" id="confirm" name="confirm" placeholder="Nhập lại mật khẩu" required>
                <span class="field-error" id="err-confirm" style="color:red;font-size:12px;"></span>
            </div>
            <div class="form-group">
                <label for="fullname">Họ và tên *</label>
                <input type="text" id="fullname" name="fullname" value="${param.fullname}"
                       placeholder="Nhập họ tên đầy đủ" required>
                <span class="field-error" id="err-fullname" style="color:red;font-size:12px;"></span>
            </div>
            <div class="form-group">
                <label for="email">Email *</label>
                <input type="email" id="email" name="email" value="${param.email}"
                       placeholder="example@email.com" required>
                <span class="field-error" id="err-email" style="color:red;font-size:12px;"></span>
            </div>
            <div class="form-group">
                <label for="phone">Số điện thoại</label>
                <input type="text" id="phone" name="phone" value="${param.phone}"
                       placeholder="Tùy chọn">
            </div>
            <button type="submit" class="btn btn-success" style="width:100%">Đăng ký</button>
        </form>

        <div class="auth-footer">
            Đã có tài khoản?
            <a href="${pageContext.request.contextPath}/login">Đăng nhập</a>
        </div>
    </div>
</div>

<script>
document.getElementById('registerForm').addEventListener('submit', function(e) {
    let valid = true;
    const fields = ['username','password','confirm','fullname','email'];
    fields.forEach(f => document.getElementById('err-' + f).textContent = '');

    const username = document.getElementById('username').value.trim();
    const password = document.getElementById('password').value;
    const confirm  = document.getElementById('confirm').value;
    const fullname = document.getElementById('fullname').value.trim();
    const email    = document.getElementById('email').value.trim();

    if (!/^[a-zA-Z0-9_]{4,50}$/.test(username)) {
        document.getElementById('err-username').textContent = 'Username phải 4-50 ký tự, chỉ chữ/số/gạch dưới.';
        valid = false;
    }
    if (password.length < 6) {
        document.getElementById('err-password').textContent = 'Mật khẩu ít nhất 6 ký tự.';
        valid = false;
    }
    if (password !== confirm) {
        document.getElementById('err-confirm').textContent = 'Mật khẩu xác nhận không khớp.';
        valid = false;
    }
    if (!fullname) {
        document.getElementById('err-fullname').textContent = 'Họ tên không được để trống.';
        valid = false;
    }
    if (!/^[\w.-]+@[\w.-]+\.[a-zA-Z]{2,}$/.test(email)) {
        document.getElementById('err-email').textContent = 'Email không hợp lệ.';
        valid = false;
    }
    if (!valid) e.preventDefault();
});
</script>
</body>
</html>
