<%@ page language="java" contentType="text/html; charset=ISO-8859-1"
	pageEncoding="ISO-8859-1"%>
<%@taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>
<%@taglib uri="http://www.springframework.org/tags" prefix="spring"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="ISO-8859-1">
<title>Re One Status</title>

<spring:url value="/css/bootstrap.min.css" var="bootstrapmincss" />
<link rel="stylesheet" href="${ bootstrapmincss }">

<spring:url value="../css/jquery-confirm.min.css" var="jqueryconfirmcss" />
<link rel="stylesheet" href="${ jqueryconfirmcss }">

<spring:url value="../css/font-awesome.min.css" var="fontawesome" />
<link rel="stylesheet" href="${ fontawesome }">

<jsp:include page="onlyheader.jsp"></jsp:include>
<link rel="stylesheet" href="../css/dataentry.css">
<link rel="stylesheet" href="../css/todolist.css">

</head>
<body>
	<div class="mainborder">
		<form action="/Payoutprocess/Assignment/save" method="post">
			<div class="panel-body" id="border">
				<div class="panel-mainheading" id="refont" align="center">
					<b>&#8377 1 STATUS Search Filter</b>
				</div>
				<div class="row scriteria" id="content">

					<div class="col-sm-4 col-md-4">
						<table class="tablerowspace">

							<tr>
								<td><b>Policy No</b></td>
								<td style="padding-left: 10px;"><input type="text"
									name="policyNo" id="policyNo" onDrag="return false"
									onDrop="return false"></td>
							</tr>

							<tr>
								<td><b>From Date </b></td>
								<td style="padding-left: 10px;"><input type="date"
									name="fromDate" id="fromDate" onDrag="return false"
									onDrop="return false"></td>
							</tr>

						</table>
					</div>

					<div class="col-sm-4 col-md-4">
						<table class="tablerowspace">

							<tr>
								<td><b>Account No</b></td>
								<td style="padding-left: 10px;"><input type="text"
									name="accNo" id="accNo" onDrag="return false"
									onDrop="return false"></td>
							</tr>

							<tr>
								<td><b>To Date</b></td>
								<td style="padding-left: 10px;"><input type="date"
									name="toDate" id="toDate" onDrag="return false"
									onDrop="return false"></td>
							</tr>

						</table>
					</div>
					<div class="col-sm-4 col-md-4">
						<table class="tablerowspace">

							<tr>
								<td><b>Status</b></td>
								<td style="padding-left: 10px;"><select name="status"
									id="status">
										<option>--------select--------</option>
										<option>Pending</option>
										<option>Paid</option>
										<option>Cancelled</option>
								</select></td>
							</tr>


							<tr>
								<td><input type="submit" value="Reset"
									formaction="../reOneAuthentication/reset"></td>
								<td><input type="submit" value="Search"
									formaction="../reOneAuthentication/Search" formmethod="post">
									<input type="submit" value="Back"
									formaction="../reOneAuthentication/back" formmethod="post">
								</td>
							</tr>

						</table>




					</div>
				</div>
			</div>
		</form>

		<div class="panel-group">
			<div class="panel panel-primary">
				<div class="panel-heading" id="refont" align="center">
					<b>&#8377 1 Status ( ${ count } )</b>
				</div>
				<div class="panel-body">
					<div class="row mainrow">
						<table class="table niya">
							<thead>
								<tr class="clr" align="center">
									<th><b>Policy No</b></th>
									<th><b>Beneficiary Name</b></th>
									<th><b>Bank Ben Name</b></th>
									<th><b>Beneficiary Acc No</b></th>
									<th><b>Payment Reason</b></th>
									<th><b>Uploaded By</b></th>
									<th><b>Uploaded On</b></th>
									<th><b>Bank Status</b></th>
									<th><b>Name Match</b></th>
									<th><b>Cordys Status</b></th>
									<th><b>Cordys Remark</b></th>
									<th><b>Final Status By</b></th>
								</tr>
							</thead>
							<tbody id="print">
								<c:forEach var="listofcase" items="${listofcase}">
									<tr align="center" id="myUL">
										<td>${listofcase.getPolicyNo() }</td>
										<td>${listofcase.getBeneficiaryName() }</td>
										<td>${listofcase.getBankBeneName() }</td>
										<td>${listofcase.getBeneficiaryAccNo() }</td>
										<td>${listofcase.getPaymentReason() }</td>
										<td>${listofcase.getUploadedBy() }</td>
										<td>${listofcase.getUploadedOn() }</td>
										<td>${listofcase.getBankStatus() }</td>
										<td>${listofcase.getNameMatch() }</td>
										<td>${listofcase.getCordysStatus() }</td>
										<td>${listofcase.getCordysRemark() }</td>
										<td>${listofcase.getFinalStatus() }</td>
									</tr>
								</c:forEach>
							</tbody>
						</table>
					</div>
				</div>
			</div>
		</div>

	</div>
</body>
</html>