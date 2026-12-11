
<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>

<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Customer Information</title>

    <style>
        body {
            font-family: Arial, sans-serif;
            margin: 30px;
        }

        table {
            border-collapse: collapse;
            width: 100%;
            margin-top: 20px;
        }

        th, td {
            border: 1px solid black;
            padding: 10px;
            text-align: left;
        }

        th {
            background-color: #eeeeee;
        }

        a {
            text-decoration: none;
            margin-right: 5px;
        }

        .add-btn {
            display: inline-block;
            padding: 10px 15px;
            background-color: green;
            color: white;
        }
    </style>
</head>

<body>

    <h2>Customer Information</h2>

    <a class="add-btn"
       href="${pageContext.request.contextPath}/addCustomer">
        Add New Customer
    </a>

    <table>
        <tr>
            <th>ID</th>
            <th>First Name</th>
            <th>Last Name</th>
            <th>City</th>
            <th>Actions</th>
        </tr>

        <c:forEach var="cx" items="${customerList}">
            <tr>
                <td>${cx.id}</td>
                <td>${cx.firstName}</td>
                <td>${cx.lastName}</td>
                <td>${cx.city}</td>

                <td>
                    <a href="${pageContext.request.contextPath}/editCustomer?id=${cx.id}">
                        Edit
                    </a>

                    |

                    <a href="${pageContext.request.contextPath}/deleteCustomer?id=${cx.id}"
                       onclick="return confirm('Are you sure you want to delete this customer?')">
                        Delete
                    </a>
                </td>
            </tr>
        </c:forEach>

    </table>

</body>
</html>

