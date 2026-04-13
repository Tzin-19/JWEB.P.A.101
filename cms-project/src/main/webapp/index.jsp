<%@ page contentType="text/html;charset=UTF-8" language="java" isELIgnored="false" %>
<%@ page import="com.cms.model.Member" %>
<%
    Member user = (Member) session.getAttribute("loggedUser");
%>
<!DOCTYPE html>
<html lang="vi">
<head>
    <meta charset="UTF-8">
    <title>Trang chủ - CMS</title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/style.css">
</head>
<body>

<nav class="navbar">
    <span class="brand">CMS System</span>
    <div>
        <span style="color:#bdc3c7;font-size:14px">Xin chào, <%= user.getFullname() != null ? user.getFullname() : user.getUsername() %></span>
        <a href="${pageContext.request.contextPath}/content?action=form">+ Thêm bài</a>
        <a href="${pageContext.request.contextPath}/profile">Hồ sơ</a>
        <a href="${pageContext.request.contextPath}/logout">Đăng xuất</a>
    </div>
</nav>

<div class="container">
    <div class="card">
        <h2>Danh sách bài viết</h2>

        <!-- Search bar -->
        <div class="search-bar">
            <input type="text" id="searchInput" placeholder="Tìm kiếm theo tiêu đề hoặc mô tả...">
            <button class="btn btn-primary" onclick="loadContents()">Tìm kiếm</button>
            <button class="btn btn-secondary" onclick="clearSearch()">Xóa</button>
        </div>

        <!-- Bảng kết quả (load bằng Ajax) -->
        <div id="contentArea">
            <p style="text-align:center;color:#999;padding:20px">Đang tải...</p>
        </div>
    </div>
</div>

<script>
const ctx = '${pageContext.request.contextPath}';

function loadContents() {
    const keyword = document.getElementById('searchInput').value.trim();
    const url = ctx + '/content?action=list' + (keyword ? '&keyword=' + encodeURIComponent(keyword) : '');

    fetch(url)
        .then(r => r.json())
        .then(data => renderTable(data))
        .catch(() => {
            document.getElementById('contentArea').innerHTML =
                '<div class="alert alert-danger">Không thể tải dữ liệu.</div>';
        });
}

function renderTable(data) {
    if (!data || data.length === 0) {
        document.getElementById('contentArea').innerHTML =
            '<p style="text-align:center;color:#999;padding:20px">Không có bài viết nào.</p>';
        return;
    }

    let html = `<table class="table">
        <thead><tr>
            <th>#</th><th>Tiêu đề</th><th>Mô tả ngắn</th>
            <th>Tác giả</th><th>Ngày tạo</th><th>Thao tác</th>
        </tr></thead><tbody>`;

    data.forEach((item, i) => {
        const date = item.createDate ? item.createDate.substring(0, 10) : '';
        const title = esc(item.title);
        const brief = esc(item.brief);
        const author = esc(item.authorName || '');
        html += '<tr>'
            + '<td>' + (i + 1) + '</td>'
            + '<td><strong>' + title + '</strong></td>'
            + '<td>' + brief + '</td>'
            + '<td>' + author + '</td>'
            + '<td>' + date + '</td>'
            + '<td>'
            + '<a href="' + ctx + '/content?action=edit&id=' + item.id + '" class="btn btn-primary" style="padding:6px 12px;font-size:12px">Sửa</a> '
            + '<a href="' + ctx + '/content?action=delete&id=' + item.id + '" class="btn btn-danger" style="padding:6px 12px;font-size:12px" onclick="return confirm(\'Xác nhận xóa?\')">Xóa</a>'
            + '</td>'
            + '</tr>';
    });

    html += '</tbody></table>';
    document.getElementById('contentArea').innerHTML = html;
}

function clearSearch() {
    document.getElementById('searchInput').value = '';
    loadContents();
}

function esc(str) {
    if (!str) return '';
    return str.replace(/&/g,'&amp;').replace(/</g,'&lt;').replace(/>/g,'&gt;').replace(/"/g,'&quot;');
}

function escHtml(str) { return esc(str); }

// Tìm kiếm khi nhấn Enter
document.getElementById('searchInput').addEventListener('keypress', function(e) {
    if (e.key === 'Enter') loadContents();
});

// Load ngay khi trang mở
loadContents();
</script>
</body>
</html>
