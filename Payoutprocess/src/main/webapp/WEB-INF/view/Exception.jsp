<%@ page language="java" contentType="text/html; charset=ISO-8859-1"
	pageEncoding="ISO-8859-1"%>
<%@taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>
<%@taglib uri="http://www.springframework.org/tags" prefix="spring"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>

<!DOCTYPE html>
<html>
<head>
<meta charset="ISO-8859-1">
<title>Exception File Page</title>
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

table {
	border-collapse: collapse;
	width: 50%;
}

th, td {
	border: 1px solid black;
	padding: 8px;
	text-align: center;
}

th {
	background-color: #f2f2f2;
}

.vertical-btns {
	display: flex;
	flex-direction: column;
	align-items: center;
	gap: 12px; /* space between buttons */
	margin-top: 10px;
}

.main-container {
	display: flex;
	justify-content: space-between; /* left-center-right spacing */
	align-items: center; /* vertically center */
	padding: 20px;
}

/* .vertical-btns { */
/*     display: flex; */
/*     flex-direction: column; /* buttons vertical */
* /
	/*     gap: 10px; */
	/* } */ 

.center-btn {
	text-align: center;
}
</style>
</head>
<body>
	<div class="row">
		<div class="col-md-6 col-sm-6">
			<h2 class="successmsg">${validationMessageass}</h2>
			<h2 class="notsuccessmsg">${notvalidationMessageass}</h2>

			<form action="../Exfileupload/excepupload" name="excel" method="get"
				enctype="multipart/form-data">
				<div align="center">
					<b>Select File:</b> <select name="dropdownfiles" id="dropdownfiles"
						style="width: 200px; height: 30px"
						class="selectpicker show-menu-arrow">
						<option>--------select--------</option>
						<c:forEach var="FileNameList" items="${FileNameList}">
							<option value="${FileNameList}">${FileNameList}</option>
						</c:forEach>
					</select>
				</div>
				<br> <br> <br> <br>
				<div align="center">
					<button formaction="../Exfileupload/excepupload" formmethod="get"
						class="exebtn">Upload Files</button>
					<button formaction="../Exfileupload/exceuteQuery" formmethod="get"
						class="exebtn">Execute Files</button>
					<button formaction="../Exfileupload/discrpancy" formmethod="get"
						class="exebtn">Discrepancy</button>
					<button formaction="../Exfileupload/MWPAAssignee" formmethod="get"
						class="exebtn">MWPA & Assignee</button>
					<!-- 					<button formaction="../Exfileupload/excuteQueryEx" formmethod="get" -->
					<!-- 						class="exebtn">Ex-Refund Amt validation</button> -->
				</div>

				<div class="main-container">


					<!-- Left Side -->
					<div class="vertical-btns">
						<button formaction="../Exfileupload/upldisSpoolFile" formmethod="post"
							name="dis9Val" class="upload" value="disVal">Disbursalspool9AM</button>

						<select id="disbursalTime" name="spool">
							<option value="">--Select--</option>
							<option value="9AM">9 AM</option>
						</select> <input type="date" name="disbursalDate" id="disbursalDate" />


						<button formaction="../Upload/upldisSpool4PmFile"
							formmethod="post" name="disVal" class="upload" value="disVal">Disbursalspool4PM</button>
								<select id="disbursalTime" name="spool">
							<option value="">--Select--</option>
							<option value="4PM">4 PM</option>
						</select> <input type="date" name="disbursalDate" id="disbursalDate" />

						<button formaction="../Upload/upldisSpool6PmFile"
							formmethod="post" name="disVal" class="upload" value="disVal">Disbursalspool6PM</button>
									<select id="disbursalTime" name="spool">
							<option value="">--Select--</option>
							<option value="6PM">6 PM</option>
						</select> <input type="date" name="disbursalDate" id="disbursalDate" />

						<button formaction="../Upload/upldisSpool8PmFile"
							formmethod="post" name="disVal" class="upload" value="disVal">Disbursalspool8PM</button>
									<select id="disbursalTime" name="spool">
							<option value="">--Select--</option>
							<option value="8PM">8 PM</option>
						</select> <input type="date" name="disbursalDate" id="disbursalDate" />
					</div>


					<div align="center-btn">
						<button formaction="../Exfileupload/excuteQueryEx"
							formmethod="get" class="exebtn">Ex-Refund Amt validation</button>

					</div>





					<div class="vertical-btns">
						<button formaction="../ExRefundP/exportfile" formmethod="post"
							name="dropdown" class="mybutton2" value="Download Report">Ex-RefundExport
							9AM</button>

						<button formaction="../ExRefundP/exportfile4" formmethod="post"
							name="dropdown4" class="mybutton2" value="Download Report">Ex-RefundExport
							4PM</button>

						<button formaction="../Exfileupload/exportfile6" formmethod="post"
							name="dropdown6" class="mybutton2" value="Download Report">Ex-RefundExport
							6PM</button>

						<button formaction="../Exfileupload/exportfile8" formmethod="post"
							name="dropdown8" class="mybutton2" value="Download Report">Ex-RefundExport
							8PM</button>
					</div>


				</div>





			</form>
		</div>
		<br> <br>
		<div class="col-md-6 col-sm-6">
			<form action="../exportExcepFile/exportfile" method="Post">
				<div align="center">
					<b>Select File:</b> <select name="ExceptionElcDropdown"
						id="selectchoice" style="width: 250px; height: 30px"
						class="selectpicker show-menu-arrow">
						<option>Select</option>
						<option>Assignee Attached CPD & ELE_LOAN CASES</option>
						<option>Assignee Attached_CPD & ELE_IPRU</option>
						<option>BO Run</option>
						<option>Confirmation Required_ELE & CPD LN LO</option>
						<option>Confirmation required_Employer Employee</option>
						<option>CPD DATA</option>
						<option>EFT controls to be implemented at Exception Level</option>
						<option>ELE DATA</option>
						<option>Exception above ₹1.00 Lakhs checking _CLAIM
							CASE</option>
						<option>Exception above ₹1.00 Lakhs checking_PRODATA</option>
						<option>Exception Cordys Report</option>
						<option>Exception Discrepancy Report.PRODATA</option>
						<option>EXCEPTION FINAL REPORT ELE & CPD Cordys</option>
						<!-- <option>EXCEPTION FINAL REPORT ELE & CPD</option> -->
						<option>Medical Charges not deducted</option>
						<option>Servicing of Policies tagged under MWPA</option>
						<option>Stamp duty not deducted</option>
						<option>UploadSingleExceptionBulkFile</option>
						<option>Process confirmation - NPS EXCEPTION</option>
						<option>Ex-RefundExport</option>
						<option>All</option>
					</select>
				</div>
				<br>
				<div align="center">
					<b>Start Date:</b> <input type="date" class="datepicker1"
						name="startdate" autocomplete="off"> <b>End Date:</b> <input
						type="date" class="datepicker1" name="enddate" autocomplete="off">
				</div>
				<br> <br>
				<table>
					<tr>
						<td><b>Spool:</b></td>
						<td></td>
						<td><b>Vendor:</b></td>
					</tr>
					<tr>
						<td><select name="splname" id="splname"
							style="width: 250px; height: 200px" multiple>
								<option></option>
								<option></option>
						</select></td>
						<td></td>
						<td><select name="vendname" id="vendname"
							style="width: 250px; height: 200px" multiple>
								<option></option>
						</select></td>
					</tr>
				</table>
				<br>
				<div align="center">
					<input type="submit" class="mybutton2" style="margin-left: 160px"
						formmethod="post" name="download" id="download"
						value="Download Report">
				</div>
			</form>
		</div>
		<div>
			<div align="center">


				<table border="1">
					<tr>
						<th>Filename</th>
						<th>Count</th>
						<th>ExCount</th>

					</tr>

					<c:forEach var="file" items="${fileData}">
						<tr>
							<td>${file.fileName}</td>
							<td>${file.recordCount}</td>
							<td>${file.exCount}</td>
						</tr>
					</c:forEach>
				</table>

			</div>
		</div>


	</div>




















</body>
</html>