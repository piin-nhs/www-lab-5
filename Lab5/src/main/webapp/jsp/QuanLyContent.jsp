<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>

<h2>Quản lý điện thoại</h2>

<c:if test="${empty dienThoaiList}">
  <p>Không có điện thoại nào trong hệ thống.</p>
</c:if>

<c:if test="${not empty dienThoaiList}">
  <table border="1" cellpadding="5" cellspacing="0">
    <tr>
      <th>Mã</th>
      <th>Tên</th>
      <th>Năm</th>
      <th>Cấu hình</th>
      <th>Nhà cung cấp</th>
      <th>Ảnh</th>
      <th>Hành động</th>
    </tr>
    <c:forEach var="dt" items="${dienThoaiList}">
      <tr>
        <td>${dt.maDT}</td>
        <td>${dt.tenDT}</td>
        <td>${dt.namSanXuat}</td>
        <td>${dt.cauHinh}</td>
        <td>
          <c:forEach var="ncc" items="${nccList}">
            <c:if test="${ncc.maNCC == dt.maNCC}">${ncc.tenNCC}</c:if>
          </c:forEach>
        </td>
        <td>
          <img src="${pageContext.request.contextPath}/uploads/${dt.hinhAnh}" width="100"/>
        </td>
        <td>
          <a href="${pageContext.request.contextPath}/quan-ly?action=delete&madt=${dt.maDT}"
             onclick="return confirm('Bạn có chắc chắn muốn xóa điện thoại này?');">
            Xóa
          </a>
        </td>
      </tr>
    </c:forEach>
  </table>
</c:if>
