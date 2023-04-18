<%@ page language="java" contentType="text/html; charset=ISO-8859-1"
	pageEncoding="ISO-8859-1"%>
<%@taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>
<%@taglib uri="http://www.springframework.org/tags" prefix="spring"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="ISO-8859-1">
<title>Sru Title</title>
<spring:url value="/css/bootstrap.min.css" var="bootstrapmincss" />
<link rel="stylesheet" href="${ bootstrapmincss }">

<spring:url value="../js/bootstrap.min.js" var="bootstrapminjs" />
<script src="${ bootstrapminjs }"></script>

<spring:url value="../js/jquery.min.js" var="jqueryminjs" />
<script src="${ jqueryminjs }"></script>

<spring:url value="../css/jquery-ui.min.css" var="jqueryuimincss" />
<link rel="stylesheet" href="${ jqueryuimincss }">

<spring:url value="../js/jquery-confirm.min.js" var="jqueryconfirmmin" />
<script src="${ jqueryconfirmmin }"></script>

<spring:url value="../js/jquery-ui.min.js" var="jqueryuimin" />
<script src="${ jqueryuimin }"></script>

<spring:url value="../css/jquery-confirm.min.css" var="jqueryconfirmcss" />
<link rel="stylesheet" href="${ jqueryconfirmcss }">

<spring:url value="../css/font-awesome.min.css" var="fontawesome" />
<link rel="stylesheet" href="${ fontawesome }">

<spring:url value="../js/datePicker.js" var="datepickerjs" />
<script src="${ datepickerjs }"></script>

<jsp:include page="onlyheader.jsp"></jsp:include>
<link href="../css/style.css" rel='stylesheet' type='text/css' />
</head>
<body>
	<div class="container border">
		<c:forEach var="countOfCurrentStatus"
			items="${ countOfCurrentStatus }">
			<marquee width="100%" direction="left" height="50px"
				scrollamount="19">
				<b> DE POOL = <label>"${ countOfCurrentStatus.getDePool() }"</label>
					ReOne POOL = <label>"${ countOfCurrentStatus.getReOnePool() }"</label>
					DISCREPANCY POOL = <label>"${ countOfCurrentStatus.getDiscrepancyPool() }"</label>
					OK TO PROCESS = <label>"${ countOfCurrentStatus.getOkToProcess() }"</label>
					PARTIAL OK = <label>"${ countOfCurrentStatus.getPartialOK() }"</label>
					NEED TO BE CHECK = <label>"${ countOfCurrentStatus.getNeedToBeCheck() }"</label>
					STOP PAYMENT = <label>"${ countOfCurrentStatus.getStopPayment() }"</label>
					UNCLAIM = <label>"${ countOfCurrentStatus.getUnclaim() }"</label>
					PAYMENT CREATION = <label>"${ countOfCurrentStatus.getPaymentCreationPool() }"</label>
				</b>
			</marquee>
		</c:forEach>
		<nav class="navigation">
			<ul class="menu">
				<li>SRU Cases
					<ul class="sub-menu">
						<li><a href="../SruProcess/toDoListSru?status=dePool">DE
								Pool</a></li>
						<li><a
							href="../SruProcess/toDoListDiscrepancy?status=discrepancyPool">Discrepancy
								Pool</a></li>
						<li><a
							href="../SruProcess/toDoListStopPayemnt?status=stopPaymentPool">Stop
								Payment</a></li>
						<li><a
							href="../SruProcess/toDoListUnclaim?status=unclaimPool">Unclaim
								Payment</a></li>
						<li><a
							href="../SruProcess/toDoListDiscrepancy?status=discrepancyPool">Others</a></li>
					</ul>
				</li>
				<li><a href="../SruProcess/toDoListNameChecking">Name Check</a></li>
				<li><a href="../SruProcess/SruStatus">Status</a></li>
			</ul>
		</nav>

		<div class="row ">
			<div class="col-md-6 col-sm-6">
				<h2 class="successmsg">${validationMessageass }</h2>
				<h2 class="notsuccessmsg">${notvalidationMessageass }</h2>
				<form action="../UploadSruFiles/uploadFiles" name="excel"
					enctype="multipart/form-data">
					<b>Select File:</b> <select name="dropdownfiles"
						style="width: 200px; height: 30px">
						<option>--------select--------</option>
						<c:forEach var="uploadList" items="${uploadList }">
							<option value="${uploadList}">${uploadList}</option>
						</c:forEach>
					</select> <input type="submit" id="reUpload" class="upload"
						formaction="../SruProcess/reUpload" value="Re Upload">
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
							<th><b>Fresh Cases</b></th>
							<th><b>Re-Assigne Cases </b></th>
							<th><b>Total</b></th>
						</tr>
					</thead>
					<tbody id="print">
						<c:forEach var="listOfCount" items="${ listOfCount }">
							<tr align="center" id="myUL">
								<td>${listOfCount.getEmpId()}</td>
								<td>${listOfCount.getFreshCases()}</td>
								<td>${listOfCount.getReAssignCases()}</td>
								<td>${listOfCount.getTotal()}</td>
							</tr>
						</c:forEach>
					</tbody>
				</table>
			</div>
			<div class="col-md-6 col-sm-6">
				<form action="../Sruexport/Exportfile" method="post">
					<div style="margin-left: 71px">
						<b>Select File:</b> <select name="srudropdown"
							style="width: 200px; height: 30px">
							<option>BO Upload(Fresh Case)</option>
							<option>Re1 Authentication</option>
							<option>Payment Creation</option>
							<option>Payment Authorization</option>
							<option>Bulk Assignment Closure</option>
							<option>Bulk Assignment Creation</option>
							<option>Stop Payment</option>
							<option>Unclaim File</option>
							<option>Sru Master File</option>
						</select>
					</div>
					<br> <b>Start Date :</b> <input type="text"
						class="datepicker1" name="startdate" autocomplete="off"> <b>End
						Date :</b> <input type="text" class="datepicker1" name="enddate"
						autocomplete="off"> <br> <br> <input
						type="submit" class="mybutton2" style="margin-left: 190px"
						formmethod="post" value="Download Report">
				</form>
			</div>
		</div>
	</div>
</body>
</html>