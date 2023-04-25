<%@ page language="java" contentType="text/html; charset=ISO-8859-1"
	pageEncoding="ISO-8859-1"%>
<%@taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>
<%@taglib uri="http://www.springframework.org/tags" prefix="spring"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="ISO-8859-1">
<title>Name Checking Sru</title>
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

<link rel="stylesheet" href="../css/dataentry.css">
</head>
<jsp:include page="onlyheader.jsp"></jsp:include>
<body>
	<div class="mainborder">


		<form action="/Payoutprocess/SruProcess/saveNameChecking"
			method="post">
			<c:forEach var="policylist" items="${ policylist }">
				<div class="panel panel-primary" id="onerscredit">
					<div class="panel-body" id="border">
						<div class="panel-heading" align="center">
							<b>One Rupee Credit</b>
						</div>
						<div class="row scriteria" id="content">
							<div class="col-sm-6 col-md-6">
								<table class="fdetails">

									<tr>
										<td><b>Policy no </b></td>
										<td style="padding-left: 10px;"><input type="text"
											name="policyno" id="policyno" class="readonly" readonly
											value="${policylist.getPolicyno() }"></td>
									</tr>

									<tr>
										<td><b>Rs1 Name </b></td>
										<td class="nameradio" style="padding-left: 10px;"><input
											type="text" name="onersname" readonly
											value="${policylist.getOnersname() }" id="onersname"
											style="width: 360px" class="readonly"></td>
									</tr>

									<tr>
										<td><b>Rs1 Acc Number </b></td>
										<td style="padding-left: 10px;"><input type="text"
											id="onersAccountNumber" readonly
											value="${policylist.getOnersaccno() }"
											name="onersAccountNumber" onDrag="return false"
											onDrop="return false" class="readonly"></td>
									</tr>

									<tr>
										<td><b>Rs1 IFSC code </b></td>
										<td style="padding-left: 10px;"><input type="text"
											name="onersifscCode" id="onersifscCode" readonly
											value="${policylist.getOnersifsc() }" onDrag="return false"
											onDrop="return false" class="readonly"></td>
									</tr>

									<tr>
										<td><b>Bank Status </b></td>
										<td style="padding-left: 10px;"><input type="text"
											id="bankStatus" readonly
											value="${policylist.getBankStatus() }" name="bankStatus"
											onDrag="return false" onDrop="return false"
											autocomplete="off" class="readonly"></td>
									</tr>

									<tr>
										<td><b>Bank Remark </b></td>
										<td style="padding-left: 10px;"><input type="text"
											id="bankRemark" readonly
											value="${policylist.getBankRemarks() }" name="bankRemarks"
											onDrag="return false" onDrop="return false"
											autocomplete="off" class="readonly"></td>
									</tr>

								</table>
							</div>
							<div class="col-sm-6 col-md-6">
								<table class="fdetails">


									<tr>
										<td><b>Call Id </b></td>
										<td style="padding-left: 10px;"><input type="text"
											name="callid" value="${policylist.getCallid() }"
											class="readonly" readonly></td>
									</tr>

									<tr>
										<td><b>Customer Name </b></td>
										<td style="padding-left: 10px;"><input type="text"
											value="${policylist.getCustname() }" name="customername"
											id="customername" class="readonly" style="width: 380px"></td>
									</tr>

									<tr id="namePageremarks">
										<td><b>Remarks </b></td>
										<td style="padding-left: 10px;"><input type="hidden"
											value="${policylist.getRemarks() }" name="remarks"
											id="remarks" class="readonly" style="width: 380px"></td>
									</tr>

									<tr>
										<td><b>Bank Proof </b></td>
										<td style="padding-left: 10px;"><select name="bankproof"
											id="bankproof" style="width: 185px;" tabindex=1>
												<option value="select">---- Select ----</option>
												<option value="Cheque Copy" id="cheqcopy">Cheque
													Copy</option>
												<option value="Passbook" id="passbook">Passbook</option>
												<option value="Bank Statement" id="bankstatement">Bank
													Statement</option>
										</select></td>
									</tr>

									<tr>
										<td><b>Name matched</b>&nbsp;&nbsp;&nbsp;&nbsp;<input
											type="radio" name="checkName" id="Namechecked"
											value="Name Match" class="fakeradio"></td>
										<td style="padding-left: 10px;"></td>

									</tr>

									<tr>
										<td><b>Name Mismatch</b>&nbsp;<input type="radio"
											name="checkName" id="namenotmatch" class="fakeradio"
											value="Name Mismatch"></td>
										<td style="padding-left: 10px;"><input type="text"
											name="reason" id="newadddiscr" autocomplete="off"
											style="width: 360px"></td>
									</tr>



								</table>
							</div>
						</div>
					</div>
				</div>

				<div class="panel panel-primary">
					<div class="panel-body" id="border">
						<div class="panel-heading" align="center">
							<b>Other Remarks</b>
						</div>
						<div class="row scriteria" id="content">
							<div class="col-sm-6 col-md-6">
								<table class="">
									<tr>
										<td><b>Remarks By </b></td>
										<td class="oremark" style="padding-left: 10px;"><input
											type="text" readonly value="${user.getEmpid() }"
											name="remarkby" onDrag="return false" onDrop="return false"
											class="readonly"></td>
									</tr>



								</table>
							</div>
							<div class="col-sm-6 col-md-6">
								<table class="">
									<tr>
										<td><b>Remark Date </b></td>
										<td class="oremark" style="padding-left: 10px;"><input
											type="text" readonly name="remarkdate" id="remarkDate"
											onDrag="return false" onDrop="return false" class="readonly"
											value="${currentdate}"></td>
									</tr>
									
									<tr id="trId">
										<td style="padding-left: 10px; margin-top: 5px;"><input
											type="text" value="${policylist.getId() }" name="id" id="id"
											class="readonly" readonly></td>
									</tr>

								</table>

							</div>
						</div>
					</div>
				</div>
				<div align="center">
					<button type="submit" class="save" id="save" name="submit"
						value="Save and Next">Save and Next</button>

					<button type="submit" class="back backdata" id="back" name="back"
						formmethod="post" formaction="../SruProcess/backNameChecking">Back</button>

				</div>
			</c:forEach>
		</form>

	</div>
</body>
</html>