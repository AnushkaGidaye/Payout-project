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
	    background: linear-gradient(120deg, #d7eee9, #a8d3ca, #0f5268);
	}

	.login-card {
	    width: 370px;
	    max-width: calc(100% - 32px);
	    padding: 30px 35px;
	    border-radius: 18px;
	    background: linear-gradient(145deg, #ffffff, #e7f3ef);
	    box-shadow: 0 10px 28px rgba(0, 0, 0, 0.18);
	}

	h2 {
	    margin: 0 0 7px;
	    text-align: center;
	    color: #0d6b5e;
	    font-size: 27px;
	    font-weight: bold;
	}

	.subtitle {
	    text-align: center;
	    color: #555;
	    font-size: 13px;
	    margin-bottom: 24px;
	}

	.form-group {
	    margin-bottom: 16px;
	}

	.form-group label {
	    display: block;
	    margin-bottom: 7px;
	    color: #064b5d;
	    font-size: 13px;
	    font-weight: bold;
	}

	input {
	    display: block;
	    width: 100%;
	    padding: 10px;
	    border: 1px solid #b8d8d0;
	    border-radius: 7px;
	    font-size: 13px;
	    background: #ffffff;
	}

	input:focus {
	    outline: none;
	    border-color: #0d6b5e;
	    box-shadow: 0 0 4px rgba(13, 107, 94, 0.25);
	}

	.login-btn {
	    width: 100%;
	    padding: 10px;
	    margin-top: 2px;
	    border: none;
	    border-radius: 7px;
	    background: linear-gradient(90deg, #105568, #0d6b5e);
	    color: white;
	    font-size: 15px;
	    font-weight: bold;
	    cursor: pointer;
	    box-shadow: 0 5px 11px rgba(0, 70, 75, 0.20);
	}

	.login-btn:hover {
	    background: #095449;
	}

	.message {
	    text-align: center;
	    font-size: 12px;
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
	    margin-top: 15px;
	}

	.change-password .change-btn {
	    display: inline-block;
	    width: 170px;
	    padding: 8px;
	    border: 1px solid #0f766e;
	    border-radius: 6px;
	    background: transparent;
	    color: #0f766e;
	    font-size: 13px;
	    font-weight: bold;
	    text-decoration: none;
	}

	.change-password .change-btn:hover {
	    background: #e5f3ef;
	}

	.change-password .back-btn {
	    display: inline-block;
	    margin-top: 9px;
	    color: #0f5268;
	    font-size: 13px;
	    font-weight: bold;
	    text-decoration: none;
	}

	.change-password .back-btn:hover {
	    text-decoration: underline;
	}

	.footer {
	    text-align: center;
	    margin-top: 20px;
	    color: #52736c;
	    font-size: 11px;
	}

	@media (max-width: 480px) {
	    .login-card {
	        padding: 27px 24px;
	    }

	    h2 {
	        font-size: 24px;
	    }
	}

</style>
</head>

<body>

<div class="login-card">

    <h2>Activity Tracker</h2>

    <div class="subtitle">
        Login to continue
    </div>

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

        <div class="form-group">
            <label for="username">Username</label>
            <input type="text"
                   id="username"
                   name="username"
                   placeholder="Enter username"
                   autocomplete="username"
                   required>
        </div>

        <div class="form-group">
            <label for="password">Password</label>
            <input type="password"
                   id="password"
                   name="password"
                   placeholder="Enter password"
                   autocomplete="current-password"
                   required>
        </div>

        <button type="submit" class="login-btn">
            Login
        </button>

    </form>

    <div class="change-password">

        <a class="change-btn"
           href="${pageContext.request.contextPath}/activityTracker/changePassword">
            Change Password
        </a>

        <br>

        <a class="back-btn"
           href="${pageContext.request.contextPath}/user/main">
            Back to Payout
        </a>

    </div>

    <div class="footer">
        Activity Tracker
    </div>

</div>

</body>
</html>