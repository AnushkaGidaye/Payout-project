<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>

<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Activity Tracker - Change Password</title>

<style>
* {
    box-sizing: border-box;
}

body {
    margin: 0;
    min-height: 100vh;
    display: flex;
    justify-content: center;
    align-items: center;
    font-family: Arial, sans-serif;
    background: linear-gradient(120deg, #d7eee9, #a8d3ca, #0f5268);
}

.card {
    width: 370px;
    max-width: calc(100% - 32px);
    padding: 30px 35px;
    border-radius: 18px;
    background: linear-gradient(145deg, #ffffff, #e7f3ef);
    box-shadow: 0 10px 28px rgba(0,0,0,0.18);
}

h2 {
    text-align: center;
    color: #0d6b5e;
    margin: 0 0 8px;
}

.subtitle {
    text-align: center;
    color: #555;
    font-size: 13px;
    margin-bottom: 22px;
}

.form-group {
    margin-bottom: 15px;
}

label {
    display: block;
    margin-bottom: 7px;
    color: #064b5d;
    font-size: 13px;
    font-weight: bold;
}

input {
    width: 100%;
    padding: 10px;
    border: 1px solid #b8d8d0;
    border-radius: 7px;
    font-size: 13px;
}

input:focus {
    outline: none;
    border-color: #0d6b5e;
}

button {
    width: 100%;
    padding: 10px;
    border: none;
    border-radius: 7px;
    background: linear-gradient(90deg, #105568, #0d6b5e);
    color: white;
    font-size: 14px;
    font-weight: bold;
    cursor: pointer;
}

.message {
    text-align: center;
    font-size: 12px;
    margin-bottom: 12px;
}

.error {
    color: #b42318;
}

.back {
    display: block;
    text-align: center;
    margin-top: 17px;
    color: #0f5268;
    font-size: 13px;
    font-weight: bold;
    text-decoration: none;
}
</style>
</head>

<body>

<div class="card">

    <h2>Change Password</h2>

    <div class="subtitle">Activity Tracker</div>

    <% if (request.getAttribute("error") != null) { %>
        <div class="message error">
            <%= request.getAttribute("error") %>
        </div>
    <% } %>

    <form action="${pageContext.request.contextPath}/activityTracker/changePassword"
          method="post">

        <div class="form-group">
            <label>Username</label>
            <input type="text" name="username"
                   placeholder="Enter username" required>
        </div>

        <div class="form-group">
            <label>Current Password</label>
            <input type="password" name="currentPassword"
                   placeholder="Enter current password" required>
        </div>

        <div class="form-group">
            <label>New Password</label>
            <input type="password" name="newPassword"
                   placeholder="Enter new password" required>
        </div>

        <div class="form-group">
            <label>Confirm New Password</label>
            <input type="password" name="confirmPassword"
                   placeholder="Confirm new password" required>
        </div>

        <button type="submit">Change Password</button>

    </form>

    <a class="back"
       href="${pageContext.request.contextPath}/activityTracker/login">
       Back to Login
    </a>

</div>

</body>
</html>
