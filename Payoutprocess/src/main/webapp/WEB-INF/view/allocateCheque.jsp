<%@ page language="java" contentType="text/html; charset=ISO-8859-1"
	pageEncoding="ISO-8859-1"%>
<%@taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>
<%@taglib uri="http://www.springframework.org/tags" prefix="spring"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="ISO-8859-1">
<title>Cheque DataEntry Allocation</title>
<spring:url value="/css/bootstrap.min.css" var="bootstrapmincss" />
<link rel="stylesheet" href="${ bootstrapmincss }">

<spring:url value="../js/bootstrap.min.js" var="bootstrapminjs" />
<script src="${ bootstrapminjs }"></script>

<spring:url value="../js/jquery.min.js" var="jqueryminjs" />
<script src="${ jqueryminjs }"></script>

<spring:url value="../js/jquery-confirm.min.js" var="jqueryconfirmmin" />
<script src="${ jqueryconfirmmin }"></script>

<spring:url value="../js/jquery-ui.min.js" var="jqueryuimin" />
<script src="${ jqueryuimin }"></script>

<spring:url value="../css/jquery-confirm.min.css" var="jqueryconfirmcss" />
<link rel="stylesheet" href="${ jqueryconfirmcss }">

<spring:url value="../css/font-awesome.min.css" var="fontawesome" />
<link rel="stylesheet" href="${ fontawesome }">


<spring:url value="../js/RepatDE.js" var="dejs" />
<script src="${ dejs }"></script>

<link rel="stylesheet" href="../css/Todolist.css">

</head>
<jsp:include page="onlyheader.jsp"></jsp:include>
<body>
	<div class="mainborder">
		<div class="nidiv1">
			<div class="panel-heading" id="refont" align="center"
				style="margin-top: -2rem !important;">
				<b>:: Reassign Task ::</b>
			</div>
			<br>
			<form action="../task/allocateCheque" method="post" commandName="member">
				<div class="row rtask">
					<div class="col-sm-6 col-md-6">
						<table class="sparc">


							<tr>
								<td>Assignee :</td>
								<td><select class="emp_choice" name="employee"
									id="employee">
										<option value="">---Select---</option>
										<c:forEach var="username" items="${username }">
											<option value="${username.empid}">${username.username}</option>
										</c:forEach>
								</select> <input type="text" name="transfer" id="transfer"
									autocomplete="off" onkeypress="return IsNumeric(event)"
									placeholder="Enter number to allocate"></td>
							</tr>

						</table>
					</div>

					<div class="col-sm-6 col-md-6">
						<table class="sparc">
							<tr>
								<td>New Assignee :</td>
								<td><select name="assignee" id="newassignee">
										<option value="">---Select---</option>
										<c:forEach var="username" items="${username }">
											<option value="${username.empid}">${username.username}</option>
										</c:forEach>
								</select></td>
							</tr>

						</table>
					</div>
				</div>
				<hr>
				<div class="row">
					<div>
						<center>
							<button type="submit" class="btn btn-success deletebtn"
								id="allocate">Allocate</button>
						</center>
					</div>
				</div>
				<hr>

			</form>
		</div>


		<br>

	</div>
</body>
</html>