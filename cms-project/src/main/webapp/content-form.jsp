<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ page import="com.cms.model.Content" %>
<%
    Content c = (Content) request.getAttribute("content");
    boolean isEdit = c != null;
%>
<!DOCTYPE html>
<html lang="vi">
<head>
    <meta charset="UTF-8">
    <title><%= isEdit ? "Sửa bài viết" : "Thêm bài viết" %> - CMS</title>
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
        <h2><%= isEdit ? "Sửa bài viết" : "Thêm bài viết mới" %></h2>

        <% if (request.getAttribute("error") != null) { %>
            <div class="alert alert-danger">${error}</div>
        <% } %>

        <form action="${pageContext.request.contextPath}/content" method="post" id="contentForm" novalidate>
            <% if (isEdit) { %>
                <input type="hidden" name="id" value="<%= c.getId() %>">
            <% } %>

            <div class="form-group">
                <label for="title">Tiêu đề *</label>
                <input type="text" id="title" name="title"
                       value="<%= isEdit ? c.getTitle() : "" %>"
                       placeholder="Nhập tiêu đề bài viết" required>
                <span id="err-title" style="color:red;font-size:12px;"></span>
            </div>
            <div class="form-group">
                <label for="brief">Mô tả ngắn *</label>
                <textarea id="brief" name="brief" rows="3"
                          placeholder="Mô tả ngắn về bài viết"><%= isEdit ? c.getBrief() : "" %></textarea>
                <span id="err-brief" style="color:red;font-size:12px;"></span>
            </div>
            <div class="form-group">
                <label for="content">Nội dung *</label>
                <textarea id="content" name="content" rows="8"
                          placeholder="Nội dung chi tiết"><%= isEdit ? c.getContent() : "" %></textarea>
                <span id="err-content" style="color:red;font-size:12px;"></span>
            </div>
            <div class="form-group">
                <label for="sort">Thứ tự sắp xếp</label>
                <input type="number" id="sort" name="sort"
                       value="<%= isEdit ? c.getSort() : 0 %>" min="0">
            </div>

            <button type="submit" class="btn btn-primary">
                <%= isEdit ? "Cập nhật" : "Đăng bài" %>
            </button>
            <a href="${pageContext.request.contextPath}/index" class="btn btn-secondary">Hủy</a>
        </form>
    </div>
</div>

<script>
document.getElementById('contentForm').addEventListener('submit', function(e) {
    let valid = true;
    ['title','brief','content'].forEach(f => document.getElementById('err-' + f).textContent = '');

    if (!document.getElementById('title').value.trim()) {
        document.getElementById('err-title').textContent = 'Tiêu đề không được để trống.';
        valid = false;
    }
    if (!document.getElementById('brief').value.trim()) {
        document.getElementById('err-brief').textContent = 'Mô tả ngắn không được để trống.';
        valid = false;
    }
    if (!document.getElementById('content').value.trim()) {
        document.getElementById('err-content').textContent = 'Nội dung không được để trống.';
        valid = false;
    }
    if (!valid) e.preventDefault();
});
</script>
</body>
</html>
