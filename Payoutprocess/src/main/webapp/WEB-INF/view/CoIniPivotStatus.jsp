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
						    <th align="center"><b>Apr-24</b></th>
							  <th align="center"><b>May-24</b></th>
							<th align="center"><b>Jun-24</b></th>
							<th align="center"><b>Jul-24</b></th>
							<th align="center"><b>Aug-24</b></th>
							<th align="center"><b>Total</b></th>
<!-- 							<th align="center"><b>Actionable</b></th> -->
							
							
						</tr>
					</thead>

					<tbody>
<%-- 						<c:forEach var="marqueCount" items="${ marqueCount }"> --%>
						
						<tr>
								<td scope="row" style="background-color: yellow;" align="left"><b>PRODATA</b></td>
								<td scope="row" align="center" style="background-color: yellow;"><b>35,353</b></td>
								<td scope="row" align="center" style="background-color: yellow;"><b>37,038</b></td>
								<td scope="row" align="center" style="background-color: yellow;"><b>42,385</b></td>
								<td scope="row" align="center" style="background-color: yellow;"><b>45,540</b></td>
								<td scope="row" align="center" style="background-color: yellow;"><b>45,268</b></td>
								<td scope="row" align="center" style="background-color: yellow;"><b>2,05,584</b></td>
								
								
<%-- 								<td data-title="Released" align="center">${ marqueCount.getOkToProcessOneRs() }</td> --%>
<!-- 								<td data-title="Studio" align="center"><a id="" -->
<!-- 									href="../statusExportBaseFile/okToProcessExport">Download</a></td> -->

							</tr>

							<tr>
								<td scope="row" align="left" ><b>OK To Process</b></td>
								<td scope="row" align="center"><b>25,473</b></td>
								<td scope="row" align="center"><b>28,222</b></td>
								<td scope="row" align="center"><b>32,477</b></td>
								<td scope="row" align="center"><b>34,021</b></td>
									<td scope="row" align="center"><b>34,883</b></td>
								<td scope="row" align="center"><b>1,55,076</b></td>
								

							</tr>
							<tr>
								<td scope="row" align="left"><b>No Mandate</b></td>
								<td scope="row" align="center"><b>8,272</b></td>
								<td scope="row" align="center"><b>4,950</b></td>
								<td scope="row" align="center"><b>5,848</b></td>
								<td scope="row" align="center"><b>7,053</b></td>
									<td scope="row" align="center"><b>6,541</b></td>
								<td scope="row" align="center"><b>32,664</b></td>
								
<%-- 								<td data-title="Released" align="center">${ marqueCount.getCheckingDone() }</td> --%>
							
							</tr>
							<tr>
								<td scope="row" align="left"><b>Detachment Done</b></td>
								<td scope="row" align="center"><b>1,608</b></td>
								<td scope="row" align="center"><b>2,661</b></td>
								<td scope="row" align="center"><b>2,504</b></td>
								<td scope="row" align="center"><b>1,714</b></td>
									<td scope="row" align="center"><b>2,091</b></td>
								<td scope="row" align="center"><b>10,578</b></td>
								
								
<%-- 								<td data-title="Released" align="center">${ marqueCount.getPartialOk() }</td> --%>
								
							</tr>
							<tr>
								<td scope="row" align="left"><b>Detachment Not Done Due To New EPM Request Received</b></td>
									<td scope="row" align="center"><b>0</b></td>
									<td scope="row" align="center"><b>689</b></td>
								<td scope="row" align="center"><b>605</b></td>
								<td scope="row" align="center"><b>0</b></td>
									<td scope="row" align="center"><b>0</b></td>
								<td scope="row" align="center"><b>1,294</b></td>
								
								
<%-- 								<td data-title="Released" align="center">${ marqueCount.getPartialOkPending() }</td> --%>
								
							</tr>
							<tr>
								<td scope="row" align="left"><b>Confirmation Pending From Repat Team</b></td>
								<td scope="row" align="center"><b>0</b></td>
								<td scope="row" align="center"><b>56</b></td>
								<td scope="row" align="center"><b>4</b></td>
								<td scope="row" align="center"><b>105</b></td>
									<td scope="row" align="center"><b>116</b></td>
								<td scope="row" align="center"><b>281</b></td>
								
								
<%-- 								<td data-title="Released" align="center">${ marqueCount.getNeedToBeCheck() }</td> --%>
							
							</tr>
							<tr>
								<td scope="row" align="left"><b>Rectification Pending</b></td>
								<td scope="row" align="center"><b>0</b></td>
								
								<td scope="row" align="center"><b>460</b></td>
								<td scope="row" align="center"><b>947</b></td>
								<td scope="row" align="center"><b>2,647</b></td>
								<td scope="row" align="center"><b>1,637</b></td>
									<td scope="row" align="center"><b>5,691</b></td>
								
<%-- 								<td data-title="Released" align="center">${ marqueCount.getNeedToBeCheckPending() }</td> --%>
							
							</tr>
							<tr>
								<td scope="row" align="left" style="background-color: yellow;"><b>IPRU</b></td>
								<td scope="row" align="center" style="background-color: yellow;"><b>0</b></td>
									<td scope="row" align="center" style="background-color: yellow;"><b>248</b></td>
								<td scope="row" align="center" style="background-color: yellow;"><b>1,478</b></td>
								<td scope="row" align="center" style="background-color: yellow;"><b>1,955</b></td>
									<td scope="row" align="center" style="background-color: yellow;"><b>2,142</b></td>
								<td scope="row" align="center" style="background-color: yellow;"><b>5,823</b></td>
								
<%-- 								<td data-title="Released" align="center">${ marqueCount.getOneRsNotFound() }</td> --%>
								
							</tr>
							
							<tr>
								<td scope="row" align="left"><b>Pending From IPRU For Name Mismatch Confirmation </b></td>
								<td scope="row" align="center"><b>0</b></td>
									<td scope="row" align="center"><b>248</b></td>
								<td scope="row" align="center"><b>1,478</b></td>
								<td scope="row" align="center"><b>1,955</b></td>
									<td scope="row" align="center"><b>2,142</b></td>
								<td scope="row" align="center"><b>5,823</b></td>
								
								
							</tr>
							<tr>
								<td scope="row" align="left"><b>Grand Total (Total Base File Received )</b></td>
							<td scope="row" align="center"><b>35,353</b></td>
									<td scope="row" align="center"><b>37,286</b></td>
								<td scope="row" align="center"><b>43,863</b></td>
								<td scope="row" align="center"><b>47,495</b></td>
									<td scope="row" align="center"><b>47,410</b></td>
								<td scope="row" align="center"><b>2,11,407</b></td>
								
								
								
							</tr>
							

<%-- 						</c:forEach> --%>
					</tbody>
				</table>
			
			</div>

		
		</div>
		<br>
		<br>
		<div class="col-md-6 col-sm-6">
    <div class="form-outline">
    <form action="../baseFilePiovt/pivotExport" method="get">
        <input type="submit"  class="mybutton2" style="" value="Download Report">
<!--         <a id="" href="../baseFilePiovt/pivotExport"></a> -->
        </form>
    </div>
</div>

								
	</div>
</body>
</html>