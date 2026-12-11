
<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>

<html>
<head>
    <title>Update Customer</title>
</head>
<body>

    <h2>Update Customer Details</h2>

    <form action="${pageContext.request.contextPath}/updateCustomer"
          method="post">

        <input type="hidden" name="id" value="${customer.id}">

        First Name:
        <input type="text" name="firstName"
               value="${customer.firstName}" required>
        <br><br>

        Last Name:
        <input type="text" name="lastName"
               value="${customer.lastName}" required>
        <br><br>

        City:
        <input type="text" name="city"
               value="${customer.city}" required>
        <br><br>

        <input type="submit" value="Update Customer">

    </form>

    <br>

    <a href="${pageContext.request.contextPath}/cxinfo">
        Back to Customer List
    </a>

</body>
</html>
