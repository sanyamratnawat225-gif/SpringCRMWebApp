
<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>

<html>
<head>
    <title>Add Customer</title>
</head>
<body>

    <h2>Customer Registration Form</h2>

    <form action="${pageContext.request.contextPath}/registerCustomer"
          method="post">

        First Name:
        <input type="text" name="firstName" required>
        <br><br>

        Last Name:
        <input type="text" name="lastName" required>
        <br><br>

        City:
        <input type="text" name="city" required>
        <br><br>

        <input type="submit" value="Register Customer">

    </form>

    <br>

    <a href="${pageContext.request.contextPath}/cxinfo">
        Back to Customer List
    </a>

</body>
</html>
