<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>

<h2>Thêm điện thoại mới</h2>

<c:if test="${not empty errors}">
  <ul style="color:red;">
    <c:forEach var="err" items="${errors}">
      <li>${err}</li>
    </c:forEach>
  </ul>
</c:if>

<form method="post" enctype="multipart/form-data" action="${pageContext.request.contextPath}/them-dien-thoai">
  <label>Mã ĐT: <input type="text" name="madt" required></label><br/>
  <label>Tên: <input type="text" name="tendt" required></label><br/>
  <label>Năm SX: <input type="text" name="namsx" required pattern="\d{4}" title="4 chữ số"></label><br/>
  <label>Cấu hình: <textarea name="cauhinh" maxlength="255" required></textarea></label><br/>
  <label>Nhà cung cấp:
    <select name="mancc">
      <c:forEach var="ncc" items="${nccList}">
        <option value="${ncc.maNCC}">${ncc.tenNCC}</option>
      </c:forEach>
    </select>
  </label><br/>
  <label>Hình ảnh: <input type="file" name="hinhanh" accept="image/png,image/jpeg" required></label><br/>
  <button type="submit">Thêm</button>
</form>
