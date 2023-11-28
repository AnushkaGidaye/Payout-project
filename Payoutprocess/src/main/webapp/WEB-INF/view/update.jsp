<%@ page language="java" contentType="text/html; charset=ISO-8859-1"
	pageEncoding="ISO-8859-1"%>
<%@taglib uri="http://www.springframework.org/tags" prefix="spring"%>
<%@taglib uri="http://www.springframework.org/tags/form" prefix="form"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="ISO-8859-1">
<meta charset="UTF-8" />
<meta name="viewport" content="width=device-width, initial-scale=1.0" />
<script src="https://kit.fontawesome.com/64d58efce2.js"></script>
<link rel="stylesheet" href="../css/update.css">
<spring:url value="../js/jquery.min.js" var="jqueryminjs" />
<script src="${ jqueryminjs }"></script>
<spring:url value="../js/jquery-confirm.min.js" var="jqueryconfminjs" />
<script src="${ jqueryconfminjs }"></script>
<spring:url value="../js/jquery-ui.min.js" var="jqueryuiminjs" />
<script src="${ jqueryuiminjs }"></script>
<spring:url value="../js/update.js" var="updatejs" />
<script src="${ updatejs }"></script>

<title>Update </title>
</head>
<body>
<c:set var="user" scope="session" value="${ user}"/>
	<div class="container">
		<div class="forms-container">
			<div class="signin-signup">

				<form action="../user/updatePassword" method="post" class="sign-in-form">
					<h2 class="title">Payout</h2>
					<h3 class="errormsg">${ error }</h3>
					<input type="hidden" value="${count}" name="count">
					<div class="input-field">
						<i class="fas fa-id-card"></i> <input type="text" name="empid" value="${empid}"
							autocomplete="off" placeholder="EmployeeID" id="empid"
							onblur="expireid()" />
					</div>
					<div class="input-field">
						<i class="fas fa-lock"></i> <input type="password" name="password" id="password"
							autocomplete="off" placeholder="Password"  oninput="validatePassword()" 
							pattern="^(?=.*\d)(?=.*[a-z])(?=.*[A-Z]).{8,}$" required/>
					</div>
					<input type="submit" value="Update" class="btn solid" id="submit" />
				</form>
 			</div>
		</div>
		<div class="panels-container">
			<div class="panel left-panel">
				<div class="content">
					<h2>PRODATA</h2>
					<p>
					<h4>IF &#128521; you want to shine like a sun &#127774; first
						&#128293; burn like a sun &#127774;</h4>
					<br>
					<button class="btn transparent" id="sign-up-btn">Change
						Password</button>
				</div>
				<img src="../image/login.svg" class="image" alt="login" />
			</div>
			<div class="panel right-panel">
				<div class="content">
					<h2>PRODATA</h2>
					<p>
					<h4>All Birds &#128037; find shelter &#127795; during a rain
						&#127752; But Eagle &#128038; avoids rain &#127752; by flying
						above the clouds &#9925;</h4>
					<br>
					<button class="btn transparent" id="sign-in-btn">Sign in</button>
				</div>
				<img src="../image/register.svg" class="image" alt="register" />
			</div>
		</div>


	</div>
	<script src="../js/login.js"></script>
	<script src="../js/loginvalidation.js"></script>
</body>
</html>