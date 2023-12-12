<%@ page language="java" contentType="text/html; charset=ISO-8859-1"
	pageEncoding="ISO-8859-1"%>
<%@taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>
<%@taglib uri="http://www.springframework.org/tags" prefix="spring"%>

<!DOCTYPE html>
<html>
<head>
<meta charset="ISO-8859-1">
<title>Base File Page</title>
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
	<div class="container border" style="margin-top: -30px;">
		<!-- 		<marquee width="100%" direction="left" height="100px" -->
		<!-- 			scrollamount="16"> -->
		<%-- 			<c:forEach var="marqueCount" items="${ marqueCount }"> --%>
		<%-- 				<b> T-180 -- OK TO PROCESS ONE RS = "${ marqueCount.getOkToProcessOneRs() }" --%>
		<%-- 					PARTIAL OK = "${ marqueCount.getPartialOk() }" NEED TO BE CHECK = --%>
		<%-- 					"${ marqueCount.getNeedToBeCheck() }" ONE RS NOT FOUND = "${ marqueCount.getOneRsNotFound() }" --%>
		<%-- 					DISCREPANCY CASES = "${ marqueCount.getDiscrepancyCases() }" </b> --%>
		<!-- 				<br> -->
		<%-- 				<b>T-04 -- OK TO PROCESS = "${ marqueCount.getOkToProcess() }" --%>
		<%-- 					PARTIAL OK = "${ marqueCount.getPartialOk() }" NEED TO BE CHECK = --%>
		<%-- 					"${ marqueCount.getNeedToBeCheck() }" </b> --%>
		<!-- 				<br> -->
		<%-- 				<b>T-01 -- OK TO PROCESS = "${ marqueCount.getOkToProcess() }" --%>
		<%-- 					PARTIAL OK = "${ marqueCount.getPartialOk() }" NEED TO BE CHECK = --%>
		<%-- 					"${ marqueCount.getNeedToBeCheck() }" </b> --%>
		<%-- 			</c:forEach> --%>
		<!-- 		</marquee> -->
		<nav class="navigation">
			<ul class="menu">
				<li>T - 180
					<ul class="sub-menu">
						<li><a href="../basefileprocess/partialOk?status=partialOk">Partial
								Ok</a></li>
						<li><a
							href="../basefileprocess/NeedToBeCheck?status=NeedToBeCheck">Need
								To Be Check</a></li>
						<li><a
							href="../basefileprocess/discrepancyCase?status=discrepancyCase">Discrepancy
								Pool</a></li>
					</ul>
				</li>
				<li>T - 04
					<ul class="sub-menu">
						<li><a href="../baseFileT_04/partialOk?status=partialOk">Partial
								Ok</a></li>
						<li><a
							href="../baseFileT_04/NeedToBeCheck?status=NeedToBeCheck">Need
								To Be Check</a></li>
<!-- 						<li><a -->
<!-- 							href="../baseFileT_04/Discrepancy?status=Discrepancy">Discrepancy</a></li> -->
										
					</ul>
				</li>
				<li>T - 01
					<ul class="sub-menu">
						<li><a href="../baseFileT_01/dataEntryT1?status=dataEntryT1">Data
								Entry</a></li>

						<li><a href="../baseFileT_01/partialOk?status=partialOk">Partial
								Ok</a></li>
						<li><a
							href="../baseFileT_01/NeedToBeCheck?status=NeedToBeCheck">Need
								To Be Check</a></li>
					</ul>
				</li>

				<li>Dashboard
					<ul class="sub-menu">

						<li><a href="../basefileprocess/baseFileStatus">T - 180</a></li>
					</ul>
				</li>


				<!-- 				<li><a href="../basefileprocess/status">Status</a></li> -->
				<!-- 				<li><a href="../basefileprocess/baseFileStatus">Dashboard</a></li> -->
			</ul>
		</nav>
		<br> <br> <br> <br> <br>

		<div class="row ">
			<div class="col-md-6 col-sm-6">
				<h2 class="successmsg">${validationMessageass }</h2>
				<h2 class="notsuccessmsg">${notvalidationMessageass }</h2>

				<form action="../uploadBaseFile/uploadFile" name="excel"
					enctype="multipart/form-data">
					<b>Select File:</b> <select name="dropdownfiles" id="dropdownfiles"
						style="width: 200px; height: 30px"
						class="selectpicker show-menu-arrow">
						<option>--------select--------</option>
						<c:forEach var="uploadList" items="${uploadList }">
							<option value="${uploadList}">${uploadList}</option>
						</c:forEach>
					</select> <input type="submit" id="reUpload" class="upload"
						formaction="../uploadBaseFile/reUpload" value="Re Upload">
					<table>
						<tr>
							<td><b><input type="file" name="file" class="file" /></b></td>
							<td class="mytest"><b> <input type="submit" id="upload"
									class="upload" formmethod="post" value="Upload File"></b></td>
						</tr>
					</table>
					<br> <b>Select Date : </b><input type="text"
						class="datepicker2" name="dateT01" id="dateT01" autocomplete="off">

					<button formaction="../basefileprocess/exeQuery" formmethod="post"
						class="exebtn">Execute Files</button>
						
					
					<button formaction="../basefileprocess/updateRemark" formmethod="post"
						class="exebtn">update remark</button>	
				</form>
			</div>
			<br> <br>
			<div class="col-md-6 col-sm-6">
				<form action="../exportcoinitiated/exportfile" method="post">
					<div align="center">
						<b>Select File:</b> <select name="coinitiateddropdown"
							style="width: 250px; height: 30px"
							class="selectpicker show-menu-arrow">
							<option>Mandate Verification File</option>
							<option>Payment Creation File</option>
							<option>Re1 Authentication File</option>
							<option>I Bank Manual File</option>
							<option>Hold Bifurcation File</option>
							<option>Bulk call Creation File</option>
							<option>180 Summary File</option>
							<option>Base File Report</option>
							<option>Sampling Productivity Report</option>
							<option>Sampling Conso Report</option>
							<option>Co-initiated Payoutfile</option>
							<option>Co-initiated Epm Payoutfile</option>
						</select>
					</div>
					<br> <b>Start Date : </b><input type="text"
						class="datepicker1" name="startdate" autocomplete="off"> <b>End
						Date : </b><input type="text" class="datepicker1" name="enddate"
						autocomplete="off"> <br> <br>
					<div align="center">
						<input type="submit" class="mybutton2" style="margin-left: 160px"
							formmethod="post" value="Download Report">
					</div>
				</form>
			</div>
		</div>
	</div>
</body>
</html>