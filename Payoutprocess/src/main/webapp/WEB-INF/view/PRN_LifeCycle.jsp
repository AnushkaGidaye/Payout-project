<%@ page language="java" contentType="text/html; charset=ISO-8859-1"
	pageEncoding="ISO-8859-1"%>
<%@taglib uri="http://www.springframework.org/tags" prefix="spring"%>
<%@taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="ISO-8859-1">
<title>Data Entry Screen</title>
<spring:url value="../css/bootstrap.min.css" var="bootstrapcssUrl" />
<link rel="stylesheet" href="${ bootstrapcssUrl }">
<spring:url value="../js/jquery.min.js" var="jqueryjsUrl" />
<script src="${ jqueryjsUrl }"></script>
<spring:url value="../js/bootstrap.min.js" var="bootstrapjsUrl" />
<script src="${ bootstrapjsUrl }"></script>
<spring:url value="../js/validation.js" var="validation" />
<script src="${ validation }"></script>
<link rel="stylesheet" href="../css/dataentry.css">
</head>
<body>
	<jsp:include page="header.jsp"></jsp:include>
	<div align="center">
		<form action="../disFileUpload/searchData" method="post">
			<label>Policy No:</label><input type="text" name="policyNo"
				id="policyNo" autocomplete="off"><input
				class="btn btn-success" id="searchpolicy" type="submit"
				value="Submit"> <label>REQNO:</label><input type="text"
				name="reqno" id="reqno" autocomplete="off"><input
				class="btn btn-success" id="searchreqno" type="submit"
				value="Submit"> <label>UTR NO:</label><input type="text"
				name="utrNo" id="utrNo" autocomplete="off"><input
				class="btn btn-success" id="searchutrNo" type="submit"
				value="Submit">

			<button type="submit" class="button button1"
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