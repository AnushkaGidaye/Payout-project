
<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>COI Tracker - Change Password</title>
<style>
* { box-sizing: border-box; }

body {
    margin: 0;
    min-height: 100vh;
    padding: 20px;
    display: flex;
    justify-content: center;
    align-items: center;
    font-family: Arial, sans-serif;
    background: linear-gradient(135deg, #d7eee9, #0f5268, #0d6b5e);
}

.container {
    width: 400px;
    max-width: 100%;
    padding: 35px;
    border-radius: 16px;
    background: #f5fbfa;
    box-shadow: 0 20px 45px rgba(0,0,0,0.2);
}

h2 {
    color: #0d6b5e;
    text-align: center;
    margin-top: 0;
}

.subtitle {
    text-align: center;
    color: #555;
    font-size: 14px;
    margin-bottom: 25px;
}

.group { margin-bottom: 17px; }

label {
    display: block;
    margin-bottom: 7px;
    color: #0f5268;
    font-weight: bold;
    font-size: 14px;
}

input {
    width: 100%;
    padding: 11px;
    border: 1px solid #b9d9d2;
    border-radius: 6px;
    font-size: 14px;
}

button {
    width: 100%;
    padding: 12px;
    border: none;
    border-radius: 7px;
    color: white;
    background: linear-gradient(135deg, #0f5268, #0d6b5e);
    font-weight: bold;
    font-size: 15px;
    cursor: pointer;
}

.message {
    padding: 10px;
    margin-bottom: 15px;
    border-radius: 6px;
    text-align: center;
    font-size: 13px;
}

.error {
    color: #914848;
    background: #fff1f0;
    border: 1px solid #e2b9b6;
}

.back {
    margin-top: 20px;
    text-align: center;
}

a {
    color: #0d6b5e;
    text-decoration: none;
    font-weight: bold;
    font-size: 14px;
}
</style>
</head>
<body>

<div class="container">
    <h2>Change Password</h2>
    <div class="subtitle">Update your COI Tracker password</div>

    <% if (request.getAttribute("error") != null) { %>
        <div class="message error">
            <%= request.getAttribute("error") %>
        </div>
    <% } %>

    <form action="${pageContext.request.contextPath}/coiTracker/changePassword"
          method="post">

        <div class="group">
            <label for="username">Username</label>
            <input type="text" id="username" name="username"
                   autocomplete="username" required>
        </div>

        <div class="group">
            <label for="currentPassword">Current Password</label>
            <input type="password" id="currentPassword"
                   name="currentPassword"
                   autocomplete="current-password" required>
        </div>

        <div class="group">
            <label for="newPassword">New Password</label>
            <input type="password" id="newPassword" name="newPassword"
                   autocomplete="new-password" required>
        </div>

        <div class="group">
            <label for="confirmPassword">Confirm New Password</label>
            <input type="password" id="confirmPassword"
                   name="confirmPassword"
                   autocomplete="new-password" required>
        </div>

        <button type="submit">Change Password</button>
    </form>

    <div class="back">
        <a href="${pageContext.request.contextPath}/coiTracker/login">
            Back to Login
        </a>
    </div>
</div>

</body>
</html>
