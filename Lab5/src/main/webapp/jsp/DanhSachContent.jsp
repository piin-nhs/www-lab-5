<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>

<h2>Tìm kiếm nhà cung cấp</h2>

<form method="get" action="${pageContext.request.contextPath}/danh-sach">
  <input type="text" name="search" placeholder="Nhập mã, tên, địa chỉ hoặc SĐT NCC">
  <button type="submit">Tìm</button>
</form>

<c:if test="${not empty nccList}">
  <h3>Kết quả tìm NCC</h3>
  <table border="1" cellpadding="5" cellspacing="0">
    <tr>
      <th>Mã NCC</th>
      <th>Tên NCC</th>
      <th>Địa chỉ</th>
      <th>Số điện thoại</th>
    </tr>
    <c:forEach var="ncc" items="${nccList}">
      <tr>
        <td>${ncc.maNCC}</td>
        <td>${ncc.tenNCC}</td>
        <td>${ncc.diaChi}</td>
        <td>${ncc.soDienThoai}</td>
      </tr>
    </c:forEach>
  </table>
</c:if>

<hr/>

<h2>Danh sách điện thoại theo NCC</h2>
<form method="get" action="${pageContext.request.contextPath}/danh-sach">
  <label>Chọn NCC:
    <select name="mancc" onchange="this.form.submit()">
      <option value="">--Chọn nhà cung cấp--</option>
      <c:forEach var="ncc" items="${nccList}">
        <option value="${ncc.maNCC}" <c:if test="${ncc.maNCC == selectedNCC}">selected</c:if>>
            ${ncc.tenNCC}
        </option>
      </c:forEach>
    </select>
  </label>
</form>

<c:choose>
  <c:when test="${not empty dienThoaiList}">
    <table border="1" cellpadding="5" cellspacing="0">
      <tr>
        <th>Mã</th><th>Tên</th><th>Năm</th><th>Cấu hình</th><th>Ảnh</th><th>Hành động</th>
      </tr>
      <c:forEach var="dt" items="${dienThoaiList}">
        <tr>
          <td>${dt.maDT}</td>
          <td>${dt.tenDT}</td>
          <td>${dt.namSanXuat}</td>
          <td>${dt.cauHinh}</td>
          <td><img src="${pageContext.request.contextPath}/uploads/${dt.hinhAnh}" width="100"/></td>
          <td>
            <a href="${pageContext.request.contextPath}/quan-ly?action=delete&madt=${dt.maDT}"
               onclick="return confirm('Xóa điện thoại này?')">Xóa</a>
          </td>
        </tr>
      </c:forEach>
    </table>
  </c:when>
  <c:otherwise>
    <p style="color:red;">Không có điện thoại nào được chọn.</p>
  </c:otherwise>
</c:choose>
