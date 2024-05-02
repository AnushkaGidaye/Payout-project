<%@ page language="java" contentType="text/html; charset=ISO-8859-1"
	pageEncoding="ISO-8859-1"%>
<%@taglib uri="http://www.springframework.org/tags/form" prefix="form"%>
<%@taglib uri="http://www.springframework.org/tags" prefix="spring"%>
<%@taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="ISO-8859-1">
<title>Base DashBoard</title>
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

<link href="../css/style.css" rel='stylesheet' type='text/css' />
<spring:url value="../js/companyinitiated.js" var="companyinitiatedjs" />
<script src="${ companyinitiatedjs }"></script>

<spring:url value="../js/datePicker.js" var="datepickerjs" />
<script src="${ datepickerjs }"></script>


<jsp:include page="onlyheader.jsp"></jsp:include>
</head>
<body>
	<div class="container border" style="margin-top: -30px;">
	
	
	<h1 style=" text-align: center; font-weight: 900">Base File Report For The Month Of November 2024</h1>
	<br>
		<div class="row ">
			<div class="col-md-6 col-sm-6">
				<div align="center">
					<form action="/Payoutprocess/basefileprocess/showDashBorad"
						method="post">
						<div align="center">
							<label><b>Select Username : </b> </label><select name="empList"
								id="empList"><option>--------select--------</option>
								<option value="all">All User</option>
								<c:forEach var="empIdList" items="${empIdList }">
									<option value="${empIdList.getUsername()}">${empIdList.getUsername()}</option>
								</c:forEach></select>
						</div>

						<br>
						<div>
							<b>Start Date : </b><input type="text" class="datepicker1"
								placeholder="Select Start Date ..." name="sdate"
								autocomplete="off"> <b>End Date : </b><input type="text"
								placeholder="Select End Date ..." class="datepicker1"
								name="edate" autocomplete="off">
						</div>
						<br>

						<div align="center">
							<button class="button-21" role="button">Submit</button>
						</div>

						<c:set var="error" value="${error }"></c:set>
						<h2 style="color: red" id="error">${error}</h2>

					</form>
				</div>

				<br>

				<table class="responsive-table" id="statusTable">

					<thead>
						<tr>
							<th scope="col" align="center"><b>Username</b></th>
							<th scope="col" align="center"><b>Partial OK</b></th>
							<th scope="col" align="center"><b>Need To Be Check</b></th>
							<th scope="col" align="center"><b>Complete Task</b></th>
						</tr>
					</thead>

					<tbody>
						<c:forEach var="report" items="${ report }">
							<tr>
								<td scope="row" align="center"><b>${report.userName}</b></td>
								<td data-title="Released" align="center">${report.partialOkDone}</td>
								<td data-title="Studio" align="center">${report.needToBeCheckDone}</td>
								<td data-title="Studio" align="center">${report.total}</td>

							</tr>
						</c:forEach>

					</tbody>
				</table>
			</div>
			<div class="col-md-6 col-sm-6">
				<table class="responsive-table" id="statusTable">

						<c:forEach var="marqueCount" items="${ marqueCount }">
  					<thead>
						<tr>
						  	<th align="center"><b>Status</b></th>
							<th align="center"><b>Count</b></th>
							<th align="center"><b>Download Report</b></th>
						</tr>
					</thead>

					<tbody>

						
							<tr>
								<td scope="row" align="left"><b>OK TO PROCESS</b></td>
								<td data-title="Released" align="center">${ marqueCount.getOkToProcessOneRs() }</td>
								<td data-title="Studio" align="center"><a id=""
									href="../statusExportBaseFile/okToProcessExport">Download</a></td>

							</tr>

							<tr>
								<td scope="row" align="left"><b>NO MANDATE</b></td>
								<td data-title="Released" align="center">${ marqueCount.getNoMandate() }</td>
								<td data-title="Studio" align="center"><a id=""
									href="../statusExportBaseFile/noMandate">Download</a></td>

							</tr>

							<input type="hidden" id="PartialPendingCount"
								value="${marqueCount.getPartialOkPending()}">

							<tr id="PartialOkPending">
								<td scope="row" align="left"><b>PARTIAL OK PENDING</b></td>
								<td data-title="Released" align="center"
									id="PartialPendingCount">
									${marqueCount.getPartialOkPending()}</td>
								<td data-title="Studio" align="center"><a id=""
									href="../statusExportBaseFile/partialOKPending">Download</a></td>
							</tr>

							<input type="hidden" id="NeedToBeCheckPending"
								value="${marqueCount.getNeedToBeCheckPending()}">

							<tr id="needtobecheckpending" >
								<td scope="row" align="left"><b>NEED TO BE CHECK
										PENDING</b></td>
								<td data-title="Released" align="center">${ marqueCount.getNeedToBeCheckPending() }</td>
								<td data-title="Studio" align="center"><a id=""
									href="../statusExportBaseFile/needToBeCheckPending">Download</a></td>

							</tr>
							
							<input type="hidden" id="OneRsNotFound"
								value="${marqueCount.getOneRsNotFound()}">
							
							
							<tr id="oneRsNotDone">
								<td scope="row" align="left"><b>ONE RS NOT DONE</b></td>
								<td data-title="Released" align="center">${ marqueCount.getOneRsNotFound() }</td>
								<td data-title="Studio" align="center"><a id=""
									href="../statusExportBaseFile/oneRsNotDone">Download</a></td>

							</tr>
							<tr>
								<td scope="row" align="left"><b>DETACHMENT PENDING</b></td>
								<td data-title="Released" align="center">${ marqueCount.getDiscrepancyCases() }</td>
								<td data-title="Studio" align="center"><a id=""
									href="../statusExportBaseFile/discrepancyCase">Download</a></td>

							</tr>
							
							<input type="hidden" id="DEPending"
								value="${marqueCount.getDataEntryPending()}">
							
							
							<tr id="dataEntryPending" >
								<td scope="row" align="left"><b>DATA ENTRY PENDING</b></td>
								<td data-title="Released" align="center">${ marqueCount.getDataEntryPending() }</td>
								<td data-title="Studio" align="center"><a id=""
									href="../statusExportBaseFile/dataEntryPending">Download</a></td>

							</tr>


							<input type="hidden" id="DEDone"
								value="${marqueCount.getDataEntry()}">

							<tr id="DataEntryDone" >
								<td scope="row" align="left"><b>DATA ENTRY</b></td>
								<td data-title="Released" align="center">${ marqueCount.getDataEntry() }</td>
								<td data-title="Studio" align="center"><a id=""
									href="../statusExportBaseFile/dataEntry">Download</a></td>

							</tr>


							<tr>
								<td scope="row" align="left" style="font-weight: 900"><b>BASEFILE COUNT ${MonthName} 2024</b></td>
								<td data-title="Released" align="center">${ marqueCount.getConsoCount() }</td>
								<td data-title="Studio" align="center"><a id=""
									href="../statusExportBaseFile/ConsoReport">Download</a></td>

							</tr>


							<%-- <tr>
								<td scope="row" align="left"><b>CHECKING DONE</b></td>
								<td data-title="Released" align="center">${ marqueCount.getCheckingDone() }</td>
								<td data-title="Studio" align="center"><a id=""
									href="../statusExportBaseFile/chekingDone">Download</a></td>

							</tr>
 --%>
<!--  							<tr> -->
<!-- 								<td scope="row" align="left"><b>PARTIAL OK DONE</b></td> -->
<%-- 								<td data-title="Released" align="center">${ marqueCount.getPartialOk() }</td> --%>
<!-- 								<td data-title="Studio" align="center"><a id="" -->
<!-- 									href="../statusExportBaseFile/partialOKExport">Download</a></td> -->

<!-- 							</tr> -->

<!-- 							<tr> -->
<!-- 								<td scope="row" align="left"><b>NEED TO BE CHECK DONE</b></td> -->
<%-- 								<td data-title="Released" align="center">${ marqueCount.getNeedToBeCheck() }</td> --%>
<!-- 								<td data-title="Studio" align="center"><a id="" -->
<!-- 									href="../statusExportBaseFile/needToBeCheck">Download</a></td> -->

<!-- 							</tr> -->
								

						</c:forEach>
					</tbody>
				</table>
			</div>
		</div>
	</div>
</body>
</html>