<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%--
  Created by IntelliJ IDEA.
  User: xuanTruong
  Date: 2/3/2026
  Time: 7:33 PM
  To change this template use File | Settings | File Templates.
--%>
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<html>
<head>
    <title>Title</title>
</head>
<body>
tim kiem:
<form action="/pgg/tim-kiem" method="get">
    gia min: <input type="text" name="" > <br>
    gia max: <input type="text" name=""> <br>
    loai giam : <input type="text" name="loaiGiam" > <br>
    <button type="submit">save</button>

</form>
<table border="1">
    <thead>
    <tr>
        <td>STT</td>
        <td>MA</td>
        <td>TEN</td>
        <td>SL</td>
        <td>LOAI GIAM</td>
    </tr>
    </thead>
    <tbody>
    <c:forEach items="${listPGG}" var="pgg">
        <c:if test="${pgg.soLuong > 30}" >
            <tr>
                <td>${pgg.id}</td>
                <td>${pgg.ma}</td>
                <td>${pgg.ten}</td>
                <td>${pgg.soLuong}</td>
                <td>${pgg.loaiGiam}</td>
                <td>
                    <a href="/pgg/view-update?id=${pgg.id}">update</a>
                </td>
            </tr>
        </c:if>
    </c:forEach>
    </tbody>
</table>
</body>
</html>
