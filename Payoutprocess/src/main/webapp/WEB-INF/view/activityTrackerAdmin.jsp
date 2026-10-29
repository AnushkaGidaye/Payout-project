
<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>

<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Activity Tracker Admin</title>

<style>
body {
    margin: 0;
    padding: 25px;
    font-family: Arial, sans-serif;
    background: linear-gradient(135deg, #d7eee9, #b9ded5, #0f5268);
    min-height: 100vh;
    box-sizing: border-box;
}

.container {
    max-width: 850px;
    margin: 25px auto;
    padding: 28px;
    background: #fff;
    border-radius: 14px;
    box-shadow: 0 8px 25px rgba(0,0,0,.15);
}

h2 {
    color: #0d6b5e;
    text-align: center;
    margin-top: 0;
}

h3 {
    color: #0d6b5e;
    margin-top: 28px;
}

.form-grid {
    display: grid;
    grid-template-columns: repeat(2, minmax(0, 1fr));
    gap: 16px;
}

.field label {
    display: block;
    font-weight: bold;
    margin-bottom: 7px;
    font-size: 14px;
}

.field input,
.field select {
    width: 100%;
    padding: 11px;
    border: 1px solid #b8d8d0;
    border-radius: 7px;
    box-sizing: border-box;
    background: white;
}

.field input:focus,
.field select:focus {
    outline: none;
    border-color: #0d6b5e;
}

.submit-btn {
    margin-top: 22px;
    padding: 12px 22px;
    border: none;
    border-radius: 7px;
    background: #0d6b5e;
    color: white;
    font-weight: bold;
    cursor: pointer;
}

.submit-btn:hover {
    background: #095449;
}

.message {
    padding: 11px;
    margin: 12px 0;
    border-radius: 6px;
    font-size: 14px;
}

.error {
    color: #a61b1b;
    background: #fff0f0;
}

.success {
    color: #176b37;
    background: #eaf8ee;
}

.note {
    color: #526b65;
    font-size: 13px;
    margin-top: 6px;
}

.top-links {
    text-align: right;
    margin-bottom: 18px;
}

.top-links a {
    color: #0d6b5e;
    text-decoration: none;
    font-weight: bold;
}

@media (max-width: 600px) {
    body {
        padding: 12px;
    }

    .container {
        padding: 20px;
        margin: 10px auto;
    }

    .form-grid {
        grid-template-columns: 1fr;
    }
}
</style>
</head>

<body>
<div class="container">

    <div class="top-links">
        <a href="${pageContext.request.contextPath}/activityTracker/logout">
            Logout
        </a>
    </div>

    <h2>Activity Tracker - Admin</h2>

    <c:if test="${not empty error}">
        <div class="message error">
            <c:out value="${error}"/>
        </div>
    </c:if>

    <c:if test="${not empty success}">
        <div class="message success">
            <c:out value="${success}"/>
        </div>
    </c:if>

    <h3>Add Employee</h3>

    <form
        action="${pageContext.request.contextPath}/activityTracker/admin/employee/add"
        method="post">

        <div class="form-grid">

            <div class="field">
                <label for="actualEmployeeId">Employee ID</label>
                <input type="text"
                       id="actualEmployeeId"
                       name="actualEmployeeId"
                       maxlength="50"
                       required>
                <div class="note">
                    This will also be the login username.
                </div>
            </div>

            <div class="field">
                <label for="employeeName">Employee Name</label>
                <input type="text"
                       id="employeeName"
                       name="employeeName"
                       maxlength="100"
                       required>
            </div>

            <div class="field">
                <label for="password">Initial Password</label>
                <input type="password"
                       id="password"
                       name="password"
                       maxlength="255"
                       autocomplete="new-password"
                       required>
            </div>

            <div class="field">
                <label for="role">Role</label>
                <select id="role" name="role" required>
                    <option value="USER" selected>USER</option>
                    <option value="ADMIN">ADMIN</option>
                </select>
            </div>

            <div class="field">
                <label for="processName">Assigned Process</label>
                <select id="processName" name="processName" required>
                    <option value="">-- Select Process --</option>
                    <c:forEach var="process" items="${processes}">
                        <option value="<c:out value='${process}'/>">
                            <c:out value="${process}"/>
                        </option>
                    </c:forEach>
                </select>
            </div>

        </div>

        <button type="submit" class="submit-btn">
            Add Employee
        </button>

    </form>

</div>
</body>
</html>
