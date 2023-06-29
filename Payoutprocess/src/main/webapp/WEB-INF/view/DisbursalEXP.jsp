<%@ page language="java" contentType="text/html; charset=ISO-8859-1"
	pageEncoding="ISO-8859-1"%>
<%@taglib uri="http://www.springframework.org/tags" prefix="spring"%>
<%@taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>
<!DOCTYPE html>
<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=ISO-8859-1">
<title>Disbursal Export</title>
<spring:url value="../css/bootstrap.min.css" var="bootstrapcssUrl" />
<link rel="stylesheet" href="${ bootstrapcssUrl }">
<spring:url value="../js/jquery.min.js" var="jqueryjsUrl" />
<script src="${ jqueryjsUrl }"></script>
<spring:url value="../js/bootstrap.min.js" var="bootstrapjsUrl" />
<script src="${ bootstrapjsUrl }"></script>
<spring:url value="../js/validation.js" var="validation" />
<script src="${ validation }"></script>
<link href="/disbursalsk/css/style1.css" rel='stylesheet'
	type='text/css' />
<style>
.button {
	border: none;
	color: black;
	padding: 12px 30px;
	text-align: center;
	text-decoration: none;
	display: inline-block;
	font-size: 16px;
	margin: 4px 2px;
	cursor: pointer;
}

.button1 {
	background-color: #4CAF50;
} /* Green */
.button2 {
	background-color: #008CBA;
} /* Blue */
</style>
</head>



<body>
	<jsp:include page="header.jsp"></jsp:include>
	<h2 class="systemtitle" align="center">Disbursal Export System</h2>
	<div class="row scriteria" id="content">
		<div class="container mfimaindiv">
		<div class="col-md-4 col-sm-4">
		<form action="#" method="post">
			<b>Select File:</b> <select name="WebCcDropdown">
				<option>Electronic_Payment_Data</option>
			</select> <br> <b>Start Date :</b> <input type="date" name="startdate">
			<b>End Date :</b> <input type="date" name="enddate"> <br>
			<br>
			<button type="submit" class="btn btn-primary" name="download"
				id="download">Download</button>
		</form>
		</div>
		</div>
	</div>
</body>
</html>