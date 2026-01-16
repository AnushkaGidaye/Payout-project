<%@ page language="java" contentType="text/html; charset=ISO-8859-1"
	pageEncoding="ISO-8859-1"%>
<%@taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>
<%@taglib uri="http://www.springframework.org/tags" prefix="spring"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="ISO-8859-1">
<title>Incident File Page</title>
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

<spring:url value="../js/Exception.js" var="Exceptionjs" />
<script src="${ Exceptionjs }"></script>

<spring:url value="../js/datePicker.js" var="datepickerjs" />
<script src="${ datepickerjs }"></script>

<link href="../css/style.css" rel='stylesheet' type='text/css' />

<style>

/* ===== Incident Report Page ===== */
body {
	background-color: #f4f6f9;
	font-family: "Segoe UI", Tahoma, Arial, sans-serif;
}

/* Page Heading */
h3 {
	margin: 20px 0;
	font-weight: 600;
	color: #2c3e50;
}

/* Table Styling */
.table {
	background-color: #ffffff;
	box-shadow: 0 2px 8px rgba(0, 0, 0, 0.08);
}

.table thead th {
	background-color: #2c3e50;
	color: #ffffff;
	text-align: center;
	vertical-align: middle;
	font-size: 14px;
}

.table tbody td {
	vertical-align: middle;
	font-size: 13px;
	color: #333;
}

/* Zebra striping */
.table-striped tbody tr:nth-of-type(odd) {
	background-color: #f9f9f9;
}

/* Hover effect */
.table tbody tr:hover {
	background-color: #eef4ff;
}

/* No records text */
.table tbody tr td[colspan] {
	font-weight: 600;
	color: #888;
}

/* Button styling */
.btn-primary {
	background-color: #2c7be5;
	border-color: #2c7be5;
	padding: 8px 20px;
	font-size: 14px;
	border-radius: 4px;
}

.btn-primary:hover {
	background-color: #1a68d1;
	border-color: #1a68d1;
}

/* Responsive fix */
.table-responsive {
	margin: 20px;
}

.table thead th {
	text-align: center;
}

.table tbody td:last-child {
	font-weight: 600;
	color: #c0392b;
}
</style>
</head>
<body>





	<div class="row align-items-center mb-3">

		<!-- Empty left space -->
		<div class="col-md-4"></div>

		<!-- Center Heading -->
		<div class="col-md-4 text-center">
			<h1 class="mb-0">Incident Report</h1>
		</div>

		<!-- Right side buttons -->
		<div class="col-md-4 text-right">



			<form action="../IncidentProcess/exportfile" method="post"
				style="display: inline;">


				<div class="row">
					<div class="col-md-6 mb-4">
						<div class="form-outline">
							<input type="date" name="startdate" id="form3Example1"
								class="form-control" /> <label class="form-label"
								for="form3Example1">Start Date</label>
						</div>
					</div>
					<div class="col-md-6 mb-4">
						<div class="form-outline">
							<input type="date" name="enddate" class="form-control" /> <label
								class="form-label" for="form3Example2">End Date </label>
						</div>
					</div>
				</div>

				<input type="hidden" name="dropdown" value="Download Report" />


				<button type="submit" class="mybutton2">Download</button>
			</form>
			<a href="../IncidentProcess/incidentReport"
				class="btn btn-primary mr-2"> Back </a>

			<div style="font-weight: bold; margin-bottom: 8px;">
				Grand Total Penalty : <span style="color: green;  font-size: 26px;"> &#8377; <c:out
						value="${grandTotalPenalty}" default="0" /> 
				</span>
			</div>


		</div>

	</div>
	<form action="../IncidentProcess/viewList" method="get"
		style="margin-bottom: 15px;">

		<label><b>Reported By :</b></label> <select name="reportedBy"
			onchange="this.form.submit()" class="form-control"
			style="width: 200px; display: inline-block; margin-left: 10px;">

			<option value="">-- All --</option>

			<c:forEach var="rb" items="${reportedByList}">
				<option value="${rb}"
					<c:if test="${rb == selectedReportedBy}">selected</c:if>>
					${rb}</option>
			</c:forEach>

		</select> <label style="margin-left: 20px;"><b>Month :</b></label> <input
			type="month" name="month" value="${selectedMonth}"
			class="form-control"
			style="width: 180px; display: inline-block; margin-left: 10px;">

		<button type="submit" class="btn btn-primary btn-sm"
			style="margin-left: 10px;">Filter</button>


	</form>



	<div class="table-responsive">
		<table class="table table-bordered table-striped"
			style="width: 100%; border-collapse: collapse;">
			<thead>
				<tr>
					<th>Date of Incident</th>
					<th>PolicyNo</th>
					<th>PRN</th>
					<th>Amount</th>
					<th>Reported By</th>
					<th>Department</th>
					<th>Affected Process</th>
					<th>Incident Type</th>
					<th>Description</th>
					<th>Responsible</th>
					<th>Reviewed By</th>
					<th>Penalty</th>
				</tr>
			</thead>

			<tbody>
				<c:forEach var="inc" items="${incidentList}">
					<tr>
						<td>${inc.dateOfIncident}</td>
						<td>${inc.policyNo}</td>
						<td>${inc.prn}</td>
						<td>${inc.amount}</td>
						<td>${inc.reportedBy}</td>
						<td>${inc.department}</td>
						<td>${inc.affectedProcess}</td>
						<td>${inc.incidentType}</td>
						<td>${inc.incidentDescription}</td>
						<td>${inc.responsiblePerson}</td>
						<td>${inc.reviewedBy}</td>
						<td>${inc.penalty}</td>
					</tr>
				</c:forEach>

				<c:if test="${empty incidentList}">
					<tr>
						<td colspan="9" align="center">No Records Found</td>
					</tr>
				</c:if>
			</tbody>
		</table>
	</div>



</body>
</html>




































