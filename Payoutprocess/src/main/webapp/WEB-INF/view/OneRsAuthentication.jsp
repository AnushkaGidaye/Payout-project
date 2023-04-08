<%@ page language="java" contentType="text/html; charset=ISO-8859-1"
	pageEncoding="ISO-8859-1"%>
<%@taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>
<%@taglib uri="http://www.springframework.org/tags" prefix="spring"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="ISO-8859-1">
<title>Re One Authentication</title>

<spring:url value="/css/bootstrap.min.css" var="bootstrapmincss" />
<link rel="stylesheet" href="${ bootstrapmincss }">

<spring:url value="../css/jquery-confirm.min.css" var="jqueryconfirmcss" />
<link rel="stylesheet" href="${ jqueryconfirmcss }">

<spring:url value="../css/font-awesome.min.css" var="fontawesome" />
<link rel="stylesheet" href="${ fontawesome }">

<jsp:include page="onlyheader.jsp"></jsp:include>
<link rel="stylesheet" href="../css/dataentry.css">
<spring:url value="../js/OneRsStatus.js" var="OneRsStatusjs" />
<script src="${ OneRsStatusjs }"></script>
</head>
<body>
	<div class="container border">
		<h1 class="headStyle" align="center">&#8377 1 Upload and Download
			File</h1>
		<br>
		<div class="row ">
			<div class="col-md-6 col-sm-6" align="center">
				<h2 align="center" class="successmsg">${validationMessageass }</h2>
				<h2 align="center" class="notsuccessmsg">${notvalidationMessageass }</h2>
				<form action="../reOneAuthentication/uplOneRsAuthentication"
					name="excel" enctype="multipart/form-data">
					<table>
						<tr>
							<td><b><input type="file" name="file" class="file" /></b></td>
							<td class="mytest"><b> <input type="submit" id="upload"
									class="upload" formmethod="post" value="Upload File"></b></td>
						</tr>
					</table>
				</form>
				<br> <br>
				<table class="table niya">
					<thead>
						<tr class="clr" align="center">
							<th><b>Emp Id</b></th>
							<th><b>Sucess</b></th>
							<th><b>Reject</b></th>
							<th><b>Total</b></th>
						</tr>
					</thead>
					<tbody id="print">
						<c:forEach var="listOfCount" items="${ listOfCount }">
							<tr align="center" id="myUL">
								<td>${listOfCount.getEmpId()}</td>
								<td>${listOfCount.getSucess()}</td>
								<td><a href="">${listOfCount.getReject()}</a></td>
								<td>${listOfCount.getTotal()}</td>
							</tr>
						</c:forEach>
					</tbody>
				</table>
			</div>
			<br> <br>
			<div class="col-md-6 col-sm-6">
				<form action="../reOneAuthentication/ExportOneRsAuthentication"
					method="post">
					<c:if test="${ role == 'User'}">
						<div style="margin-left: 71px">
							<b>Select File:</b> <select name="exportDropDown">
								<option>&#8377 1 Reject File</option>
								<option>&#8377 1 Sample File</option>
							</select>
						</div>
					</c:if>
					<c:if test="${ role == 'TL'}">
						<div style="margin-left: 71px">
							<b>Select File:</b> <select name="exportDropDown">
								<option>&#8377 1 UploadSample File</option>
								<option>&#8377 1 Reject File</option>
								<option>&#8377 1 Sample File</option>
							</select>
						</div>
					</c:if>
					<br> <b>Start Date :</b> <input type="date" name="startdate">
					<b>End Date :</b> <input type="date" name="enddate"> <br>
					<br> <input type="submit" class="mybutton2"
						style="margin-left: 160px" formmethod="post"
						value="Download Report">
				</form>
			</div>
		</div>

		<div align="center">
			<label>Account No : </label> <input type="text" id="accNO"
				name="accNo" autocomplete="off" class="readonly" onblur="status()">
		</div>
		<br>
		<div id="container" align="center">
			<table id="statustable" border="1">
				<tr id="col">
					<td align="center"></td>
				</tr>
			</table>
		</div>

	</div>
</body>
</html>