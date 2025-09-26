<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8"/>
    <title>Quản lý điện thoại</title>
    <style>
        body { font-family: Arial, sans-serif; margin: 20px; }
        nav a { margin-right: 15px; }
        header { margin-bottom: 20px; }
        footer { margin-top: 20px; font-size: 0.9em; color: #666; }
    </style>
</head>
<body>
<header>
    <h1>Quản lý điện thoại</h1>
    <nav>
        <a href="${pageContext.request.contextPath}/danh-sach">Danh sách</a>
        <a href="${pageContext.request.contextPath}/them-dien-thoai">Thêm</a>
        <a href="${pageContext.request.contextPath}/quan-ly">Quản lý</a>
    </nav>
</header>

<jsp:include page="${param.body}"/>

<footer>NguyenHoangSang-22689301-DHKTPM18CTT</footer>
</body>
</html>
