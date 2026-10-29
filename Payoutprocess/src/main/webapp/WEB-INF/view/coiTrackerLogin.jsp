<%@ page language="java" contentType="text/html; charset=UTF-8"
pageEncoding="UTF-8"%>

<!DOCTYPE html>

<html>

<head>

<meta charset="UTF-8">

<title>COI Tracker Login</title>

<style>

* {
    box-sizing: border-box;
}

body {
    margin: 0;
    padding: 0;
    font-family: Arial, sans-serif;
    height: 100vh;
    display: flex;
    justify-content: center;
    align-items: center;

    background: linear-gradient(
        135deg,
        #d7eee9 0%,
        #b9ded5 30%,
        #0f5268 68%,
        #0d6b5e 100%
    );
}


/* Login Box */

.login-container {
    width: 400px;
    padding: 42px;

    border-radius: 18px;

    background: linear-gradient(
        135deg,
        #ffffff 0%,
        #f5fbfa 45%,
        #e4f1ed 100%
    );

    border: 1px solid rgba(255, 255, 255, 0.7);

    box-shadow:
        0 25px 55px rgba(15, 82, 104, 0.30),
        0 8px 20px rgba(13, 107, 94, 0.18);
}


/* COI Heading */

.login-title {
    text-align: center;
    color: #0d6b5e;
    font-size: 29px;
    font-weight: bold;
    margin-bottom: 8px;
}

.login-subtitle {
    text-align: center;
    color: #555;
    font-size: 14px;
    margin-bottom: 30px;
}


/* Form */

.form-group {
    margin-bottom: 20px;
}

.form-group label {
    display: block;
    color: #0f5268;
    font-size: 14px;
    font-weight: bold;
    margin-bottom: 7px;
}


/* Username & Password */

.form-group input {
    width: 100%;
    padding: 12px 13px;

    border: 1px solid #b9d9d2;
    border-radius: 7px;

    font-size: 14px;
    outline: none;
    color: #333;
    background: #ffffff;

    box-shadow:
        inset 0 1px 3px rgba(15, 82, 104, 0.06);

    transition: 0.2s;
}

.form-group input:focus {
    border-color: #0d6b5e;

    background: #ffffff;

    box-shadow:
        0 0 7px rgba(13, 107, 94, 0.20);
}


/* Login Button */

.login-btn {
    width: 100%;
    padding: 12px;

    border: none;
    border-radius: 7px;

    background: linear-gradient(
        135deg,
        #0f5268,
        #0d6b5e
    );

    color: #ffffff;

    font-size: 16px;
    font-weight: bold;

    cursor: pointer;

    box-shadow:
        0 6px 14px rgba(15, 82, 104, 0.28);

    transition: 0.2s;
}

.login-btn:hover {
    background: linear-gradient(
        135deg,
        #0d4659,
        #085448
    );

    box-shadow:
        0 8px 18px rgba(13, 107, 94, 0.35);
}


/* Error */

.error {
    color: #914848;

    background: #fff1f0;

    border: 1px solid #e2b9b6;

    padding: 9px;

    border-radius: 6px;

    text-align: center;

    font-size: 13px;

    margin-bottom: 18px;
}


/* Footer */

.footer-text {
    text-align: center;
    color: #555;
    font-size: 12px;
    margin-top: 25px;
}


.success {
    color: #236b35;
    background: #eaf7ed;
    border: 1px solid #b9d9c2;
    padding: 9px;
    border-radius: 6px;
    text-align: center;
    font-size: 13px;
    margin-bottom: 18px;
}


</style>

</head>

<body>

<div class="login-container">

<div class="login-title">
    COI Tracker
</div>

<div class="login-subtitle">
    Login to continue
</div>


<% if (request.getAttribute("error") != null) { %>

    <div class="error">
        <%= request.getAttribute("error") %>
    </div>

<% } %>



<% if (request.getAttribute("success") != null) { %>
    <div class="success">
        <%= request.getAttribute("success") %>
    </div>
<% } %>


<form action="${pageContext.request.contextPath}/coiTracker/login"
      method="post">

    <div class="form-group">

        <label>Username</label>

        <input type="text"
               name="username"
               placeholder="Enter username"
               required>

    </div>


    <div class="form-group">

        <label>Password</label>

        <input type="password"
               name="password"
               placeholder="Enter password"
               required>

    </div>


    <button type="submit" class="login-btn">
        Login
    </button>

</form>


<div style="text-align:center; margin-top:18px;">

    <a href="${pageContext.request.contextPath}/coiTracker/changePassword"
       style="display:inline-block;
              min-width:180px;
              box-sizing:border-box;
              padding:8px 12px;
              border:1px solid #0d6b5e;
              border-radius:5px;
              color:#0d6b5e;
              font-size:14px;
              font-weight:bold;
              text-decoration:none;
              margin-bottom:10px;">
        Change Password
    </a>

    <br>

    <a href="${pageContext.request.contextPath}/user/main"
       style="color:#0f5268;
              font-size:14px;
              font-weight:bold;
              text-decoration:none;">
        Back to Payout
    </a>

</div>

<div class="footer-text">
    COI Tracker
</div>


</div>

</body>

</html>
