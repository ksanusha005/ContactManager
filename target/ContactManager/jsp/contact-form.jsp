<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib uri="jakarta.tags.core" prefix="c" %>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Add Contact</title>
    <style>
        body { font-family: Arial; margin: 20px; background: #f0f2f5; }
        .container { max-width: 500px; margin: 40px auto; background: white; padding: 30px; border-radius: 10px; box-shadow: 0 2px 10px rgba(0,0,0,0.1); }
        .form-group { margin-bottom: 20px; }
        label { display: block; margin-bottom: 5px; font-weight: bold; }
        input[type="text"] { width: 100%; padding: 8px; border: 1px solid #ddd; border-radius: 4px; }
        .error { color: red; font-size: 12px; }
        .error-field { border: 2px solid red !important; }
        button { background: #007bff; color: white; padding: 10px 20px; border: none; border-radius: 4px; cursor: pointer; }
        button:hover { background: #0056b3; }
    </style>
</head>
<body>
    <div class="container">
        <h2>Add New Contact</h2>
        <form method="post" action="${pageContext.request.contextPath}/add-contact">
            <div class="form-group">
                <label>Name *</label>
                <input type="text" name="name" value="${submittedName}" class="${not empty errors.name ? 'error-field' : ''}">
                <c:if test="${not empty errors.name}"><div class="error">${errors.name}</div></c:if>
            </div>
            <div class="form-group">
                <label>Email *</label>
                <input type="text" name="email" value="${submittedEmail}" class="${not empty errors.email ? 'error-field' : ''}">
                <c:if test="${not empty errors.email}"><div class="error">${errors.email}</div></c:if>
            </div>
            <div class="form-group">
                <label>Phone</label>
                <input type="text" name="phone" value="${submittedPhone}" class="${not empty errors.phone ? 'error-field' : ''}">
                <c:if test="${not empty errors.phone}"><div class="error">${errors.phone}</div></c:if>
            </div>
            <button type="submit">Add Contact</button>
            <a href="${pageContext.request.contextPath}/contacts" style="margin-left: 10px;">Cancel</a>
        </form>
    </div>
</body>
</html>