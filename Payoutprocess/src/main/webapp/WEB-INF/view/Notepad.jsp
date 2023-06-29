<%@ page language="java" contentType="text/html; charset=ISO-8859-1"
	pageEncoding="ISO-8859-1"%>
<%@taglib uri="http://www.springframework.org/tags" prefix="spring"%>
<%@taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>
<!DOCTYPE html>
<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=ISO-8859-1">
<title>Notepad</title>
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
	<center>
		<h2 class="uploadtitle">
			<b>NOTEPAD CONVERTER INTO EXCEL</b>
		</h2>
		<br></br>


		<div class="row uploaddiv">
			<div class="upload_form_cont">
				<form id="upload_form"
					action="/disbursalsk/disFileUpload/upldNotepad" method="post">

					<label for="fileInput">Select a file:</label> <input type="file"
						id="fileInput" name="fileInput" accept=".xls,.csv"> <br>
					<div>
						<button name="upload" value="upload">upload</button>
					</div>
				</form>
			</div>
		</div>
</body>
</html>