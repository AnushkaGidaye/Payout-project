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
.save {
	background-color: #007bff; /* green */
	color: white;
	padding: 8px 20px;
	font-size: 14px;
	font-weight: 600;
	border: none;
	border-radius: 5px;
	cursor: pointer;
	transition: 0.3s ease;
}

.save:hover {
	background-color: #0056b3;
}

.save:active {
	transform: scale(0.96);
}
</style>



</head>
<body>

	<form action="saveIncident" method="post">

		<table class="table table-bordered" style="width: 100%;">

			<tr>
				<th>Date of Incident</th>
				<td><input type="date" name="dateOfIncident"
					class="form-control"></td>

				<th>Policy No</th>
				<td><input type="text" name="policyNo" class="form-control"></td>

				<th>PRN</th>
				<td><input type="text" name="prn" class="form-control"></td>
			</tr>

			<tr>
				<th>Amount</th>
				<td><input type="number" name="amount" class="form-control"></td>

				<th>Reported By</th>
				<td><select name="reportedBy" class="form-control" required>
						<option value="">-- Select Reported By --</option>
						<option value="Sarvesh Sawant">Sarvesh Sawant</option>
						<option value="Prasad Angane">Prasad Angane</option>
						<option value="Akshata Labde">Akshata Labde</option>
				</select></td>


				<th>Department</th>
				<!--         <td><input type="text" name="department" class="form-control"></td -->
				<td><select name="department" class="form-control">
						<option value="">-- Select Department --</option>
						<option value="Data Entry">Data Entry</option>
						<option value="Sampling">Sampling</option>
						<option value="Group Asia">Group Asia</option>
						<option value="EFT">EFT</option>
						<option value="MIS">MIS</option>
						<option value="Exception">Exception</option>
						<option value="Hold">Hold</option>
						<option value="Disbursement">Disbursement</option>
						<option value="Cheque Printing">Cheque Printing</option>
						<option value="TOF">TOF</option>
						<option value="Annuity">Annuity</option>
						<option value="COI">COI</option>
						<option value="NB">NB</option>
						<option value="FL">FL</option>
						<option value="SUPW">SUPW</option>
						<option value="Assignment">Assignment</option>
						<option value="CHQR">CHQR</option>
						<option value="SRU">SRU</option>
						<option value="REPAT">REPAT</option>
						<option value="Cams & Vegas">Cams & Vegas</option>
				</select></td>
			</tr>

			<tr>
				<th>Affected Process</th>
				<td><input type="text" name="affectedProcess"
					class="form-control"></td>

				<th>Incident Type</th>
				<td><input type="text" name="incidentType" class="form-control"></td>

				<th>Responsible Person</th>
				<td><input type="text" name="responsiblePerson"
					class="form-control"></td>
			</tr>

			<tr>

					<th>Reviewed By</th>
				<td><select name="reviewedBy" class="form-control" required>
						<option value="">-- Select Reviewed By --</option>
						<option value="Anand Sir">Anand Sir</option>
						<option value="Pravin K">Pravin K</option>
						<option value="Jitesh D">Jitesh D</option>
				</select></td>

				<th>Penalty</th>
				<td><input type="text" name="penalty" class="form-control"></td>

				<th>Incident Description</th>
				<td colspan="3"><textarea name="incidentDescription"
						class="form-control" rows="2"></textarea></td>
			</tr>

		</table>

		<div style="text-align: center; margin-top: 15px;">
			<button type="submit" class="save">Save</button>
		</div>

	</form>

	<div style="text-align: center; margin-top: 15px;">
		<form action="../IncidentProcess/viewList" method="post">
			<button type="submit" class="mybutton2">View Incidents</button>
		</form>
	</div>

</body>

</html>