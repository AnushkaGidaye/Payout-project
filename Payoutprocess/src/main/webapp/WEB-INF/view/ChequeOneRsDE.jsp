<%@ page language="java" contentType="text/html; charset=ISO-8859-1"
	pageEncoding="ISO-8859-1"%>
<%@taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>
<%@taglib uri="http://www.springframework.org/tags" prefix="spring"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="ISO-8859-1">
<title>Cheque One Rs Dashboard</title>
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

<spring:url value="../js/companyinitiated.js" var="companyinitiatedjs" />
<script src="${ companyinitiatedjs }"></script>

<spring:url value="../js/datePicker.js" var="datepickerjs" />
<script src="${ datepickerjs }"></script>

<link href="../css/dataentry.css" rel='stylesheet' type='text/css' />

<jsp:include page="onlyheader.jsp"></jsp:include>
</head>
<body>
	<div class="mainborder"
		style="margin-top: -30px; margin-left: 20px; margin-right: 20px;">
		<%-- 		<c:if test="${getData != null}"> --%>

		<div align="center" style="margin: 12px;">
			<b>Policy No : </b><input type="text" name="searchpolicyNo"
				id="searchpolicyNo">
			<button type="submit" class="search searchData" name="search"
				id="search">Search</button>
			<%-- 				<button disabled class="User userCount" style="float: right;">${ countOfuser }</button> --%>
		</div>

		<form action="/Payoutprocess/Cheque/reconsileDE" method="get">
			<c:forEach var="oneRslist" items="${ oneRslist }">
				<div class="panel panel-primary">

					<div class="panel-body" id="border">
						<div class="panel-heading" align="center">
							<b>Data Entry</b>
						</div>
						<div class="row scriteria" id="content">
							<div class="col-sm-6 col-md-6">

								<table class="">
									<tr>
										<td><b>Policy No</b></td>
										<td style="padding-left: 10px;"><input type="text"
											name="policyNo" id="policyNo" onDrag="return false"
											onDrop="return false" readonly
											value="${oneRslist.getPolicyNo() }"
											 class="readonly"></td>
									</tr>

									<tr>
										<td><b>Call ID</b></td>
										<td style="padding-left: 10px;"><input type="text"
											name="callId" id="clientId" readonly
											value="${oneRslist.getCallId() }" 
											onDrag="return false"
											onDrop="return false" class="readonly"></td>
									</tr>



										


									<tr>
														<td><b>Re1 Account Number :</b></td>
														<td style="padding-left: 10px;"><input type="text" id="onersAccountNumber"
															readonly 
<%-- 															value="${ oneRslist.getmAccountNumber()}" --%>
															name="onersAccountNumber" onCopy="return false"
															onDrag="return false" onDrop="return false"
															onPaste="return false" autocomplete="off"></td>
													</tr>


<tr>
														<td><b>DE Account Number :</b></td>
														<td style="padding-left: 10px;"><input type="text" id="onersAccountNumber"
															readonly 
<%-- 															value="${ oneRslist.getmAccountNumber()}" --%>
															name="onersAccountNumber" onCopy="return false"
															onDrag="return false" onDrop="return false"
															onPaste="return false" autocomplete="off"></td>
													</tr>



	<tr>
														<td><b>Re1 IFSC code :</b></td>
														<td style="padding-left: 10px;"><input type="text" name="onersifscCode"
															id="onersifscCode" readonly
<%-- 															value="${oneRslist.getIfscCode()}"  --%>
															onCopy="return false"
															onDrag="return false" onDrop="return false"
															onPaste="return false" autocomplete="off"></td>
													</tr>
													
											

									



								</table>
							</div>
							<div class="col-sm-6 col-md-6">
								<table class="">
								
								
														<td><b>Customer Name :</b></td>
														<td style="padding-left: 10px;"><input type="text" name="name1" readonly
															tabindex=-1 
															value="${oneRslist.getCustFullName()}"
															onCopy="return false" onPaste="return false"
															style="width: 380px"></td>
													</tr>

									<tr>
														<td><b>Re1 Customer Name :</b></td>
														<td style="padding-left: 10px;"><input type="text"
															name="oneRsName" readonly tabindex=-1
<%-- 															value="${oneRslist.getOneRsName()}"  --%>
															onCopy="return false"
															onPaste="return false" style="width: 380px"></td>
													</tr>
													
													
												<tr>
										<td><b>Bank Status </b></td>
										<td style="padding-left: 10px;"><input type="text"
											id="bankStatus" readonly value="${getData.getBankStatus() }"
											name="bankStatus" onDrag="return false" onDrop="return false"
											autocomplete="off" class="readonly"></td>
									</tr>

									<tr>
										<td><b>Bank Remark </b></td>
										<td style="padding-left: 10px;"><input type="text"
											style="width: 360px" id="bankRemark" readonly
											value="${getData.getBankRemarks() }" name="bankRemarks"
											onDrag="return false" onDrop="return false"
											autocomplete="off" class="readonly"></td>
									</tr>
													

<tr>
										<td><b>Name matched</b>&nbsp;&nbsp;&nbsp;&nbsp;<input
											type="radio" name="checkName" id="Namechecked"
											class="fakeradio" value="Name matched"></td>

									</tr>

									<tr>
										<td><b>Name Mismatch</b>&nbsp;<input type="radio"
											name="checkName" id="namenotmatch" class="fakeradio"></td>
										<td style="padding-left: 10px;"><select name="reason"
											id="newadddiscr" onchange="reasonName()" style="width: 185px">
												<option value="select">---- Select ----</option>
												<option value="Refer To Ipru" id="referToIpru">Refer
													To IPRU</option>
												<option value="Discripancy Case" id="discripancyCase">Discripancy
													Case</option>
										</select></td>
									</tr>

									<tr id="tr_KycName">
										<td><b>KYC Name </b></td>
										<td style="padding-left: 10px;"><input type="text"
											name="kycName" id="kycName" onDrag="return false"
											onDrop="return false" autocomplete="off"></td>
									</tr>

									<tr id="tr_BankProofName">
										<td><b>Bank Proof Name </b></td>
										<td style="padding-left: 10px;"><input type="text"
											name="bankProofName" id="bankProofName" onDrag="return false"
											onDrop="return false" autocomplete="off"></td>
									</tr>

<!-- 									<tr> -->
<!-- 										<td><b>Bank Proof <span class="starmark">*</span></b></td> -->
<!-- 										<td style="padding-left: 10px;"><select name="bankproof" -->
<!-- 											id="bankproof" style="width: 185px" tabindex=1> -->
<!-- 												<option value="select">---- Select ----</option> -->
<!-- 												<option value="Cheque Copy" id="cheqcopy">Cheque -->
<!-- 													Copy</option> -->
<!-- 												<option value="Passbook" id="passbook">Passbook</option> -->
<!-- 												<option value="Bank Statement" id="bankstatement">Bank -->
<!-- 													Statement</option> -->
<!-- 										</select></td> -->
<!-- 									</tr> -->

								




								</table>
							</div>
						</div>
					</div>
				</div>




		<div class="panel panel-primary" id="box">
					<div class="panel-body" id="border">
						<div class="panel-heading" align="center">
							<b>Discrepancy Details</b>
						</div>
						<div class="row scriteria" id="content">
							<div class="col-sm-6 col-md-6">
								<br> <label id="discrepancyraised"><b>Discrepancy
										Raised</b></label> <select id="selectchoice">
									<option value="yes">Yes</option>
									<option value="no" selected>No</option>
								</select> <br> <br> <label id="lablediscripancy"><b>Discrepancy
										Reason</b></label> <select name="discripancytag" id="discripancytag"
									id="discripancytag">
									<option value="">----select Discrepancy----</option>
									<c:forEach var="displaydata" items="${displaydata }">
										<option value="${displaydata}">${displaydata}</option>
									</c:forEach>
								</select> <br> <br>

								<lable id="othersreason"> <b>Other Reason</b></lable>
								&nbsp;&nbsp;<input type="checkbox" id="others" name="others"
									class="largerCheckbox">&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;<input
									type="text" name="adddiscr" id="adddiscr" autocomplete="off"
									style="width: 650px;"> <br> <br>
									
											<tr>
										<td><b>Remarks By</b></td>
										<td style="padding-left: 10px;" class="oremark"><input type="text" name="reconsiledRemarkBy"
										 readonly
											tabindex=-1 value="${user.getEmpid() }" 
											 class="readonly"></td>
									</tr>
									
</div>

                              <div class="col-sm-6 col-md-6">
                              
                              
                           
												<table class="">
													<tr>
														<td>Cheque Copy :<span class="starmark"></span></td>
														<td><input type="radio" id="Cheque" name="chequeCopy"
															value="Yes">Yes <br> <input type="radio"
															id="Cheque" name="chequeCopy" value="Yes Discripant">Yes
															Discripant</td>
													</tr>
													<tr>
														<td>Passbook :<span class="starmark"></span></td>
														<td><input type="radio" id="Passbook" name="passbook"
															value="Yes">Yes <br> <input type="radio"
															id="Passbook" name="passbook" value="Yes Discripant">Yes
															Discripant</td>
													</tr>
													<tr>
														<td>Bank Statement :<span class="starmark"></span></td>
														<td><input type="radio" id="Bank" name="bankStatement"
															value="Yes">Yes <br> <input type="radio"
															id="Bank" name="bankStatement" value="Yes Discripant">Yes
															Discripant</td>
													</tr>
												
										
                              
                              
                           
							
								
									<tr>
										<td><b>Remark Date</b></td>
										<td style="padding-left: 10px;" class="oremark"><input type="text" readonly
											value="${currentdate}" name="reconsiledRemarkDate" id="remarkDate"
											onDrag="return false" onDrop="return false" class="readonly"></td>
									</tr>

							</table>
										
				</div>
		</div>

			</c:forEach>



			<div align="center">
				<button type="submit" class="save savedata" id="save" name="submit"
					formaction="../Cheque/saveReconsile" formmethod="post"
					value="Save and Next">Save and Next</button>

				<button type="submit" class="back backdata" id="back" name="back"
					formaction="../Cheque/backReconsile" formmethod="post">Back</button>

			</div>


		</form>
		<%-- 		</c:if> --%>
		<!-- 		<div align="center"> -->
		<%-- 			<c:if test="${getData == null}"> --%>
		<!-- 				<h2 id="noData">No Data Available</h2> -->
		<!-- 				<form action="../Cheque/back" method="post"> -->
		<!-- 					<button type="submit" class="back backdata" id="back" name="back">Back</button> -->
		<!-- 				</form> -->
		<%-- 			</c:if> --%>
	</div>


</body>
</html>