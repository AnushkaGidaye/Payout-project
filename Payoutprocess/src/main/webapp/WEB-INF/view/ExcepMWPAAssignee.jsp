<%@ page language="java" contentType="text/html; charset=ISO-8859-1"
	pageEncoding="ISO-8859-1"%>
<%@taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>
<%@taglib uri="http://www.springframework.org/tags" prefix="spring"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="ISO-8859-1">
<title>MWPA & Assignee Page</title>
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

<spring:url value="../css/jquery-ui.min.css" var="jqueryuimincss" />
<link rel="stylesheet" href="${ jqueryuimincss }">

<spring:url value="../css/font-awesome.min.css" var="fontawesome" />
<link rel="stylesheet" href="${ fontawesome }">

<jsp:include page="onlyheader.jsp"></jsp:include>
<link href="../css/style.css" rel='stylesheet' type='text/css' />

<spring:url value="../js/companyinitiated.js" var="companyinitiatedjs" />
<script src="${ companyinitiatedjs }"></script>

<spring:url value="../js/datePicker.js" var="datepickerjs" />
<script src="${ datepickerjs }"></script>

<link href="../css/style.css" rel='stylesheet' type='text/css' />

<style>
.exebtn {
	text-decoration: none;
	border: none;
	padding: 12px 40px;
	font-size: 16px;
	background-color: blue;
	color: #fff;
	border-radius: 5px;
	box-shadow: 7px 6px 28px 1px rgba(0, 0, 0, 0.24);
	cursor: pointer;
	outline: none;
	transition: 0.2s all;
}

.exebtn:active {
	transform: scale(0.98);
	box-shadow: 3px 2px 22px 1px rgba(0, 0, 0, 0.24);
}
</style>
</head>
<body>

	<table>

		<div class="row p-5	">
			<div class="col-md-6 col-sm-6">
				<h2 class="successmsg">${validationMessageass }</h2>
				<h2 class="notsuccessmsg">${notvalidationMessageass }</h2>

				<form action="" name="excel" method="get"
					enctype="multipart/form-data">

					<b>Select File:</b> 
					<select name="dropdownfiles" id="dropdownfiles"
						style="width: 200px; height: 30px"
						class="selectpicker show-menu-arrow">

						<option>TOT Electronic</option>
						<option>TOT Cheque</option>
						<option>MWPA_BO</option>
						<option>Finops Payout Closure MIS</option>
						<option>Assignee BO</option>
						<option>Need To Be check Lifeasia</option>
						<option>Need to check Assignee</option>
						<option>CordysVendor</option>
						
						

					</select>
					 <br>
					 <br> 
					<button formaction="../Exfileupload/mwpaAssupload" formmethod="get"
						class="exebtn">Upload Files</button>
                      <button formaction="../Exfileupload/exceuteMwpaQuery"
						formmethod="get" class="exebtn">Execute Files</button>

				</form>
			</div>
			<br> <br>
			<div class="col-md-6 col-sm-6">
				<form action="../exportExcepFile/exportfile" method="post">
					<div align="center">
						<b>Select File:</b> <select name="ExceptionElcDropdown"
						id="selectchoice"	style="width: 250px; height: 30px; margin-right: 140px;" 
							class="selectpicker show-menu-arrow" >

							<option>Need To Be check Lifeasia</option>
							<option>Need to check DE Assignee</option>
							<option>Need to check DE MWPA</option>
							<option>AssigneeMWPACasesMIS</option>
<!-- 							<option>Need To Check DE</option> -->

						</select>
					</div>
					<br>
					 <b>Start Date : </b><input type="text"
						class="datepicker1" name="startdate" autocomplete="off" style="padding-right: 3px">
						
						 <b>End
						Date : </b><input type="text" class="datepicker1" name="enddate" style="padding-left: 3px"
						autocomplete="off"> <br> <br>
					<div align="center">
						<input type="submit" class="mybutton2" style="margin-right: 50px;"
							formmethod="post" value="Download Report">
					</div>
				</form>
			</div>
		</div>
</table>
</body>
</html>