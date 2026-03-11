<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib uri="jakarta.tags.core" prefix="c" %>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Contact List</title>
    <style>
        body { font-family: Arial; margin: 20px; background: #f0f2f5; }
        .container { max-width: 800px; margin: 40px auto; background: white; padding: 30px; border-radius: 10px; box-shadow: 0 2px 10px rgba(0,0,0,0.1); }
        table { width: 100%; border-collapse: collapse; margin-top: 20px; }
        th { background: #007bff; color: white; padding: 12px; text-align: left; }
        td { padding: 12px; border-bottom: 1px solid #ddd; }
        .success { background: #d4edda; color: #155724; padding: 12px; border-radius: 4px; margin-bottom: 20px; }
        .floating-btn { position: fixed; bottom: 30px; right: 30px; background: #007bff; color: white; padding: 15px 30px; border-radius: 50px; text-decoration: none; box-shadow: 0 4px 10px rgba(0,0,0,0.2); }
        .floating-btn:hover { background: #0056b3; }
    </style>
</head>
<body>
    <div class="container">
        <h2>Contact List</h2>
        <c:if test="${not empty sessionScope.successMessage}">
            <div class="success">${sessionScope.successMessage}</div>
            <c:remove var="successMessage" scope="session" />
        </c:if>
        <c:choose>
            <c:when test="${empty contacts}">
                <p>No contacts found.</p>
            </c:when>
            <c:otherwise>
                <table>
                    <tr><th>ID</th><th>Name</th><th>Email</th><th>Phone</th></tr>
                    <c:forEach var="c" items="${contacts}">
                        <tr>
                            <td>${c.id}</td>
                            <td><c:out value="${c.name}" /></td>
                            <td><c:out value="${c.email}" /></td>
                            <td><c:out value="${c.phone}" /></td>
                        </tr>
                    </c:forEach>
                </table>
            </c:otherwise>
        </c:choose>
        <a href="${pageContext.request.contextPath}/contacts?action=add" class="floating-btn">+ Add Contact</a>
    </div>
</body>
</html>