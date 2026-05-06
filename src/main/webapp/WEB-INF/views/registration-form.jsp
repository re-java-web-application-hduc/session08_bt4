<%@ taglib prefix="form" uri="http://www.springframework.org/tags/form" %>
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<html>
<head>
    <title>Đăng ký thành viên</title>
    <style>
        .error-msg {
            color: red;
            font-size: 0.85em;
            display: block;
            margin-top: 5px;
        }
        .form-row {
            margin-bottom: 15px;
        }
        label {
            display: inline-block;
            width: 150px;
        }
    </style>
</head>
<body>
<h2>Tạo tài khoản mạng xã hội</h2>

<form:form action="register" modelAttribute="user" method="post">

    <div class="form-row">
        <label>Tên đăng nhập:</label>
        <form:input path="username" />
        <form:errors path="username" cssClass="error-msg" />
    </div>

    <div class="form-row">
        <label>Mật khẩu:</label>
        <form:input path="password" type="password" />
        <form:errors path="password" cssClass="error-msg" />
    </div>

    <div class="form-row">
        <label>Xác nhận mật khẩu:</label>
        <form:input path="confirmPassword" type="password" />

        <form:errors path="confirmPassword" cssClass="error-msg" />
    </div>

    <div class="form-row">
        <button type="submit">Đăng ký ngay</button>
    </div>

</form:form>

<p><small>* Lưu ý: Mật khẩu và xác nhận mật khẩu phải giống hệt nhau.</small></p>
</body>
</html>