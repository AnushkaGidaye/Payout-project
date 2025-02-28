<%@ page language="java" contentType="text/html; charset=ISO-8859-1"
	pageEncoding="ISO-8859-1"%>
<%@taglib uri="http://www.springframework.org/tags" prefix="spring"%>
<%@taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="ISO-8859-1">
<title>Data Entry Screen</title>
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
	padding: 6px 20px;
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
	<div align="center">
		<form action="../disFileUpload/searchData" method="post">
			<label>Policy No:</label><input type="text" name="policyNo"
				id="policyNo" autocomplete="off"><input
				class="exebtn" id="searchpolicy" type="submit"
				value="Submit"> 
				
				
			
				
				<label>REQNO:</label><input type="text"
				name="reqno" id="reqno" autocomplete="off"><input
				class="exebtn" id="searchreqno" type="submit"
				value="Submit"> <label>UTR NO:</label><input type="text"
				name="utrNo" id="utrNo" autocomplete="off"><input
				class="exebtn" id="searchutrNo" type="submit"
				value="Submit">

			<button type="submit" class="mybutton2"
				formaction="../ExportWebFile/exportFile" formmethod="get">Execute</button>
			<br>


			<table class="table table-responsive table bordered report_tbl">
				<thead>
					<tr>
						<th>Auth_Date</th>
						<th>REQNNO</th>
						<th>PAYAMT</th>
						<th>REQNTYPE</th>
						<th>CHDRNUM</th>
						<th>TTMPRCNO</th>
						<th>Customer Name</th>
						<th>CNTTYPE</th>
						<th>PYMTSURC1</th>
						<th>DESCR</th>
						<th>UTR_No</th>
						<th>Disbursal Date</th>
						<th>Status_Decision</th>
						<th>Remarks</th>
						<th>Status</th>
						<th>Final_Remark</th>
					</tr>
				</thead>
				<tbody id="print">
					<c:forEach var="listofcase" items="${ listofcase }">
						<tr align="center">

							<td>${listofcase.getAuthDate() }</td>
							<td>${listofcase.getReqno() }</td>
							<td>${listofcase.getPayamt() }</td>
							<td>${listofcase.getReqnType() }</td>
							<td>${listofcase.getChdrnum() }</td>
							<td>${listofcase.getTtmprcno() }</td>
							<td>${listofcase.getCustName() }</td>
							<td>${listofcase.getCnttype() }</td>
							<td>${listofcase.getPymtsurc1() }</td>
							<td>${listofcase.getDescr() }</td>
							<td>${listofcase.getUtrNo() }</td>
							<td>${listofcase.getDisbursalDate() }</td>
							<td>${listofcase.getStatusDecision() }</td>
							<td>${listofcase.getRemarks() }</td>
							<td>${listofcase.getStatus() }</td>
							<td>${listofcase.getFinalRemark() }</td>

						</tr>

					</c:forEach>
				</tbody>
			</table>
		</form>
	</div>

</body>
</html>