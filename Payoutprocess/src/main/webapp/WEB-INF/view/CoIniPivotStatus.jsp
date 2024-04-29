<%@ page language="java" contentType="text/html; charset=ISO-8859-1"
	pageEncoding="ISO-8859-1"%>
<%@taglib uri="http://www.springframework.org/tags/form" prefix="form"%>
<%@taglib uri="http://www.springframework.org/tags" prefix="spring"%>
<%@taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="ISO-8859-1">
<title>Totat Count Mis</title>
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
		<div class="row ">

			<div class="col-md-12 col-sm-12">
				<table class="responsive-table" id="statusTable">

					<thead>
						<tr>
							<th align="center"><b>Status</b></th>
						    <th align="center"><b>APR-24</b></th>
							  <th align="center"><b>MAY-24</b></th>
							<th align="center"><b>JUN-24</b></th>
							<th align="center"><b>Total</b></th>
<!-- 							<th align="center"><b>Actionable</b></th> -->
							
							
						</tr>
					</thead>

					<tbody>
<%-- 						<c:forEach var="marqueCount" items="${ marqueCount }"> --%>
						
						<tr>
								<td scope="row" align="center"><b>PRODATA</b></td>
								<td scope="row" align="center"><b>35,281</b></td>
								<td scope="row" align="center"><b>36,900</b></td>
								<td scope="row" align="center"><b>42,228</b></td>
								<td scope="row" align="center"><b>1,14,409</b></td>
								
								
<%-- 								<td data-title="Released" align="center">${ marqueCount.getOkToProcessOneRs() }</td> --%>
<!-- 								<td data-title="Studio" align="center"><a id="" -->
<!-- 									href="../statusExportBaseFile/okToProcessExport">Download</a></td> -->

							</tr>

							<tr>
								<td scope="row" align="left"><b>OK TO PROCESS</b></td>
								<td scope="row" align="center"><b>25,389</b></td>
								<td scope="row" align="center"><b>27,959</b></td>
								<td scope="row" align="center"><b>32,477</b></td>
								<td scope="row" align="center"><b>85,825</b></td>
<%-- 								<td data-title="Released" align="center">${ marqueCount.getOkToProcessOneRs() }</td> --%>
<!-- 								<td data-title="Studio" align="center"><a id="" -->
<!-- 									href="../statusExportBaseFile/okToProcessExport">Download</a></td> -->

							</tr>
							<tr>
								<td scope="row" align="left"><b>No Mandate</b></td>
								<td scope="row" align="center"><b>8,272</b></td>
								<td scope="row" align="center"><b>4,950</b></td>
								<td scope="row" align="center"><b>5,848</b></td>
								<td scope="row" align="center"><b>19,070</b></td>
<%-- 								<td data-title="Released" align="center">${ marqueCount.getCheckingDone() }</td> --%>
							
							</tr>
							<tr>
								<td scope="row" align="left"><b>Detachment done</b></td>
								<td scope="row" align="center"><b>1,595</b></td>
								<td scope="row" align="center"><b>2,608</b></td>
								<td scope="row" align="center"><b>2,347</b></td>
								<td scope="row" align="center"><b>6,550</b></td>
								
<%-- 								<td data-title="Released" align="center">${ marqueCount.getPartialOk() }</td> --%>
								
							</tr>
							<tr>
								<td scope="row" align="left"><b>Detachment Not Done Due to New EPM Request received</b></td>
									<td scope="row" align="center"><b>0</b></td>
									<td scope="row" align="center"><b>689</b></td>
								<td scope="row" align="center"><b>605</b></td>
								<td scope="row" align="center"><b>1,294</b></td>
								
<%-- 								<td data-title="Released" align="center">${ marqueCount.getPartialOkPending() }</td> --%>
								
							</tr>
							<tr>
								<td scope="row" align="left"><b>Confirmation pending from Repat Team</b></td>
								<td scope="row" align="center"><b>0</b></td>
								<td scope="row" align="center"><b>89</b></td>
								<td scope="row" align="center"><b>4</b></td>
								<td scope="row" align="center"><b>93</b></td>
								
<%-- 								<td data-title="Released" align="center">${ marqueCount.getNeedToBeCheck() }</td> --%>
							
							</tr>
							<tr>
								<td scope="row" align="left"><b>Rectification Pending</b></td>
								<td scope="row" align="center"><b>25</b></td>
								<td scope="row" align="center"><b>605</b></td>
								<td scope="row" align="center"><b>947</b></td>
								<td scope="row" align="center"><b>1577</b></td>
								
<%-- 								<td data-title="Released" align="center">${ marqueCount.getNeedToBeCheckPending() }</td> --%>
							
							</tr>
							<tr>
								<td scope="row" align="center"><b>IPRU</b></td>
								<td scope="row" align="center"><b>72</b></td>
									<td scope="row" align="center"><b>380</b></td>
								<td scope="row" align="center"><b>1,635</b></td>
								<td scope="row" align="center"><b>2,093</b></td>
								
<%-- 								<td data-title="Released" align="center">${ marqueCount.getOneRsNotFound() }</td> --%>
								
							</tr>
							
							<tr>
								<td scope="row" align="left"><b>Pending from IPRU for Name mismatch Confirmation </b></td>
								<td scope="row" align="center"><b>72</b></td>
									<td scope="row" align="center"><b>380</b></td>
								<td scope="row" align="center"><b>1,635</b></td>
								<td scope="row" align="center"><b>2,093</b></td>
								
								
							</tr>
							<tr>
								<td scope="row" align="left"><b>Grand Total (total base file received )</b></td>
								<td scope="row" align="center"><b>35,353</b></td>
									<td scope="row" align="center"><b>37,286</b></td>
								<td scope="row" align="center"><b>43,863</b></td>
								<td scope="row" align="center"><b>1,16,502</b></td>
								
								
							</tr>
							

<%-- 						</c:forEach> --%>
					</tbody>
				</table>
			</div>
		</div>
	</div>
</body>
</html>