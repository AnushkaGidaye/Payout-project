<%@ page language="java" contentType="text/html; charset=ISO-8859-1"
	pageEncoding="ISO-8859-1"%>
<%@taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>
<%@taglib uri="http://www.springframework.org/tags" prefix="spring"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="ISO-8859-1">
<meta name="viewport" content="width=device-width, initial-scale=1">
<link rel="stylesheet"
	href="https://cdnjs.cloudflare.com/ajax/libs/font-awesome/4.7.0/css/font-awesome.min.css">
<title>Status Page</title>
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

<spring:url value="../js/sru.js" var="srujs" />
<script src="${ srujs }"></script>

<jsp:include page="onlyheader.jsp"></jsp:include>

</head>
<link href="../css/style.css" rel='stylesheet' type='text/css' />
<link href="../css/dataentry.css" rel='stylesheet' type='text/css' />
<body>
	<div class="container border">
		<div class="row ">
			<div class="col-md-6 col-sm-6">

				<table class="responsive-table" id="statusTable">

					<thead>
						<tr>
							<th scope="col" align="center"><b>Current Status</b></th>
							<th scope="col" align="center"><b>Total Count</b></th>
							<th scope="col" align="center"><b>Download Report</b></th>
						</tr>
					</thead>

					<tbody>
						<c:forEach var="countOfCurrentStatus"
							items="${ countOfCurrentStatus }">
							<tr>
								<td scope="row" align="left"><b>DE Pool</b></td>
								<td data-title="Released" align="center">${ countOfCurrentStatus.getDePool() }</td>
								<td data-title="Studio" align="center"><a id=""
									href="../statusExportSRU/dePoolExport">Download</a></td>

							</tr>
							<tr>
								<td scope="row" align="left"><b>ReOne Pool</b></td>
								<td data-title="Released" align="center">${ countOfCurrentStatus.getReOnePool() }</td>
								<td data-title="Studio" align="center"><a id=""
									href="../statusExportSRU/reOnePool">Download</a></td>

							</tr>
							<tr>
								<td scope="row" align="left"><b>Discrepancy Pool</b></td>
								<td data-title="Released" align="center">${ countOfCurrentStatus.getDiscrepancyPool() }</td>
								<td data-title="Studio" align="center"><a id=""
									href="../statusExportSRU/discrepancyPoolExport">Download</a></td>

							</tr>
							<tr>
								<td scope="row" align="left"><b>Ok To Process</b></td>
								<td data-title="Released" align="center">${ countOfCurrentStatus.getOkToProcess() }</td>
								<td data-title="Studio" align="center"><a id=""
									href="../statusExportSRU/okToProcessExport">Download</a></td>

							</tr>
							<tr>
								<td scope="row" align="left"><b>Partila Ok</b></td>
								<td data-title="Released" align="center">${ countOfCurrentStatus.getPartialOK() }</td>
								<td data-title="Studio" align="center"><a id=""
									href="../statusExportSRU/partialOkExport">Download</a></td>

							</tr>
							<tr>
								<td scope="row" align="left"><b>Need To Be Check</b></td>
								<td data-title="Released" align="center">${ countOfCurrentStatus.getNeedToBeCheck() }</td>
								<td data-title="Studio" align="center"><a id=""
									href="../statusExportSRU/needToBeCheckExport">Download</a></td>

							</tr>
							<tr>
								<td scope="row" align="left"><b>Stop Payment</b></td>
								<td data-title="Released" align="center">${ countOfCurrentStatus.getStopPayment() }</td>
								<td data-title="Studio" align="center"><a id=""
									href="../statusExportSRU/stopPayemntExport">Download</a></td>

							</tr>
							<tr>
								<td scope="row" align="left"><b>Unclaim</b></td>
								<td data-title="Released" align="center">${ countOfCurrentStatus.getUnclaim() }</td>
								<td data-title="Studio" align="center"><a id=""
									href="../statusExportSRU/unclaimExport">Download</a></td>

							</tr>
							<tr>
								<td scope="row" align="left"><b>Payment Creation Done</b></td>
								<td data-title="Released" align="center">${ countOfCurrentStatus.getPaymentCreationPool() }</td>
								<td data-title="Studio" align="center"><a id=""
									href="../statusExportSRU/paymentCreationExport">Download</a></td>

							</tr>
							<tr>
								<td scope="row" align="left"><b>Bulk Assignment</b></td>
								<td data-title="Released" align="center">${ countOfCurrentStatus.getDiscrepancyPool() }</td>
								<td data-title="Studio" align="center"><a id=""
									href="../statusExportSRU/discrepancyPoolExport">Download</a></td>

							</tr>
						</c:forEach>
					</tbody>
				</table>

			</div>
			<div class="col-md-6 col-sm-6">

				<form class="example" style="margin: auto; max-width: 300px">
					<input type="text" placeholder="Search Policy No..."
						name="policyNo">
					<button type="submit" formaction="../SruProcess/searchStatusPolicy">
						<i class="fa fa-search"></i>
					</button>
					<button type="submit" class="back backdata" id="back" name="back"
					formmethod="post" formaction="../SruProcess/backSruSohel">Back</button>

				</form>
				
			
							
				<br>
				<table class="responsive-table" id="statusTable1">
					<thead>
						<tr>
							<th scope="col" align="center"><b>Call ID</b></th>
							<th scope="col" align="center"><b>Policy No</b></th>
						</tr>
					</thead>
					<tbody>
						<c:forEach var="PolicyList" items="${ PolicyList }">
							<tr>

								<td scope="row" align="center"><b>${ PolicyList.getCallid() }</b></td>
								<td scope="row" align="center"><b>${ PolicyList.getPolicyno() }</b></td>

							</tr>
						</c:forEach>
					</tbody>
				</table>

				<br>

				<table class="responsive-table" id="statusTable1">
					<thead>
						<tr>
							<th scope="col" align="center"><b>Remarks</b></th>
						</tr>
					</thead>
					<tbody>
						<c:forEach var="PolicyList" items="${ PolicyList }">
							<tr>
								<td scope="row" align="center"><b>${ PolicyList.getCurrentStatus() }</b></td>

							</tr>
						</c:forEach>
					</tbody>
				</table>

				<br>

				<table class="responsive-table" id="statusTable1">
					<thead>
						<tr>
							<th scope="col" align="center"><b>Reason</b></th>
						</tr>
					</thead>
					<tbody>
						<c:forEach var="PolicyList" items="${ PolicyList }">
							<tr>
								<td scope="row" align="center"><b>${ PolicyList.getReason() }</b></td>
							</tr>
						</c:forEach>
					</tbody>
				</table>
				
		
			</div>
		</div>
	</div>
	
	
</body>
</html>