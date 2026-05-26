<%--
  Created by IntelliJ IDEA.
  User: xuanTruong
  Date: 3/4/2026
  Time: 2:12 PM
  To change this template use File | Settings | File Templates.
--%>
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<html>
<head>
    <title>Title</title>
</head>
<body>
update:
<form action="/pgg/update" method="post">
    id: <input type="text" name="id" value="${pgg.id}"> <br>
    ma: <input type="text" name="ma" value="${pgg.ma}"> <br>
    ten: <input type="text" name="ten" value="${pgg.ten}"><br>
    so luong: <input type="text" name="soLuong" value="${pgg.soLuong}"><br>
    loai giam: <input type="text" name="loaiGiam" value="${pgg.loaiGiam}"><br><br>
    <button type="submit">save</button>
</form>
</body>
</html>
