<%@ page language="java" contentType="text/html; charset=UTF-8"

    pageEncoding="UTF-8"%>

<!DOCTYPE html>

<html>

<head>

<meta charset="UTF-8">

<title>Activity Tracker Login</title>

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

    background: linear-gradient(135deg, #d7eee9, #b9ded5, #0f5268);

}

.login-card {

    width: 400px;

    max-width: calc(100% - 32px);

    padding: 35px 30px;

    border-radius: 18px;

    background: linear-gradient(145deg, #ffffff, #f0f8f6);

    box-shadow: 0 10px 30px rgba(0, 0, 0, 0.18);

}

h2 {

    margin: 0 0 25px;

    text-align: center;

    color: #0d6b5e;

}

input {

    display: block;

    width: 100%;

    padding: 12px;

    margin: 14px 0;

    border: 1px solid #b8d8d0;

    border-radius: 8px;

    font-size: 14px;

}

input:focus {

    outline: none;

    border-color: #0d6b5e;

    box-shadow: 0 0 4px rgba(13, 107, 94, 0.25);

}

.login-btn {

    width: 100%;

    padding: 12px;

    margin-top: 8px;

    border: none;

    border-radius: 8px;

    background: #0d6b5e;

    color: white;

    font-size: 16px;

    font-weight: bold;

    cursor: pointer;

}

.login-btn:hover {

    background: #095449;

}

.message {

    text-align: center;

    font-size: 13px;

    margin-bottom: 12px;

}

.error {

    color: #b42318;

}

.success {

    color: #16803c;

}

.change-password {

    text-align: center;

    margin-top: 18px;

}

.change-password a {

    color: #0d6b5e;

    font-size: 14px;

    font-weight: bold;

    text-decoration: none;

}

.change-password a:hover {

    text-decoration: underline;

}

.footer {

    text-align: center;

    margin-top: 24px;

    color: #52736c;

    font-size: 12px;

}

</style>

</head>

<body>

<div class="login-card">

    <h2>Activity Tracker Login</h2>

    <% if (request.getAttribute("error") != null) { %>

        <div class="message error">

            <%= request.getAttribute("error") %>

        </div>

    <% } %>

    <% if (request.getAttribute("success") != null) { %>

        <div class="message success">

            <%= request.getAttribute("success") %>

        </div>

    <% } %>

    <form action="${pageContext.request.contextPath}/activityTracker/login"

          method="post">

        <input type="text"

               name="username"

               placeholder="Employee ID"

               autocomplete="username"

               required>

        <input type="password"

               name="password"

               placeholder="Password"

               autocomplete="current-password"

               required>

        <button type="submit" class="login-btn">Login</button>

    </form>

    <div class="change-password">

        <a href="${pageContext.request.contextPath}/activityTracker/changePassword">

            Change Password

        </a>

    </div>

    <div class="footer">

        Activity Tracker

    </div>

</div>

</body>

</html>