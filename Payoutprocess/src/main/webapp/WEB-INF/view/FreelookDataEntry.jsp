<%@ page language="java" contentType="text/html; charset=ISO-8859-1"
	pageEncoding="ISO-8859-1"%>
<%@taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>
<%@taglib uri="http://www.springframework.org/tags" prefix="spring"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="ISO-8859-1">
<title> Freelook Refund Data Entry Page</title>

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

<spring:url value="../js/validation.js" var="validationjs" />
<script src="${ validationjs }"></script>

<spring:url value="../js/cheque.js" var="chequejs" />
<script src="${ chequejs }"></script>


<link rel="stylesheet" href="../css/dataentry.css">
<jsp:include page="onlyheader.jsp"></jsp:include>
</head>
<body>

<%-- 	<c:set var="user" scope="session" value="${ user }" /> --%>

	<c:forEach var="policylist" items="${ policylist }">
 	<div class="panel panel-primary">
			<div class="panel-mainheading" id="refont" align="center">
				<b>:: Reassign Task ::</b>
			</div>

			<div class="panel-body" id="border">
				<div class="panel-heading" align="center">
					<b>CNC</b>
				</div>
				<div class="row scriteria" id="content">
					<div class="col-sm-6 col-md-6">
						<table class="">

							<tr>
								<td><b>Customer Name</b></td>
								<td><input type="text" style="width: 308px" name="name"
									class="readonly" readonly tabindex=-1
									value=" "></td>
							</tr>

							<tr>
								<td><b>Client Id</b></td>
								<td><input type="text" name="clientId" readonly tabindex=-1
									value="${policylist.getCallid() }" 
									onDrag="return false"
									onDrop="return false" class="readonly"></td>
							</tr>

							<tr>
								<td><b>Policy No</b></td>
								<td><input type="text" name="rpolicyno" id="rpolicyno"
									onDrag="return false" onDrop="return false" readonly
									tabindex=-1 
									value="${policylist.getPolicyno() }"
									class="readonly"></td>
							</tr>

							<tr>
								<td><b>GMID</b></td>
								<td><input type="text" name="gmId" readonly tabindex=-1
<%-- 									value="${policylist.getCallid() }"  --%>
									onDrag="return false"
									onDrop="return false" class="readonly"></td>
							</tr>

							<tr>
								<td><b>Cross Ref. Policy</b></td>
								<td><input type="text" name="crossRefPolicy" readonly
									tabindex=-1 value="" onDrag="return false"
									onDrop="return false" class="readonly"></td>
							</tr>

							<tr>
								<td><b>Cross Application No.</b></td>
								<td><input type="text" name="capplicationNo" value="${policylist.getApplicationno() }"
									readonly tabindex=-1   onDrag="return false"
									onDrop="return false" class="readonly"></td>
							</tr>


						</table>
					</div>
					<div class="col-sm-6 col-md-6">
						<table class="">
							<tr>
								<td><b>Date</b></td>
								<td><input type="text" name="date" readonly tabindex=-1
									value="" onDrag="return false" onDrop="return false"
									class="readonly"></td>
							</tr>


							<tr>
								<td><b>PRN No</b></td>
								<td><input type="text" name="prnNo" readonly tabindex=-1
									onDrag="return false" onDrop="return false" class="readonly"></td>
							</tr>

							<tr>
								<td><b>Payment mode</b></td>
								<td><input type="text" readonly tabindex=-1
									onDrag="return false" onDrop="return false" class="readonly"></td>
							</tr>

							<tr>
								<td><b>Payment reason</b></td>
								<td><input type="text" name="paymentReason" readonly
									tabindex=-1 onDrag="return false" onDrop="return false"
									class="readonly"></td>
							</tr>

							<tr>
								<td><b>Bank name</b></td>
								<td><input type="text" name="bankName1" value="" readonly
									tabindex=-1 onDrag="return false" onDrop="return false"
									class="readonly"></td>
							</tr>

							<tr>
								<td><b>Bank code</b></td>
								<td><input type="text" name="bankCode" readonly tabindex=-1
									onDrag="return false" onDrop="return false" class="readonly"></td>
							</tr>

							<tr>
								<td><b>Funding By</b></td>
								<td><input type="text" name="fundingBy" readonly
									tabindex=-1 value="" onDrag="return false"
									onDrop="return false" class="readonly"></td>
							</tr>
						</table>
					</div>
				</div>
			</div>
		</div>


<div class="panel panel-primary">
			<div class="panel-body" id="border">
				<div class="panel-heading" align="center">
					<b>Validation to EPM details</b>
				</div>
				<div class="row scriteria" id="content">
					<div class="col-sm-6 col-md-6">
						<table class="fdetails">
							<tr>
								<td><b>Client Type</b></td>
								<td><input type="text" name="clientType" value=""
									onDrag="return false" onDrop="return false"></td>
							</tr>

							<tr>
								<td><b>NRE/NRO Indication</b></td>
								<td><select name="nrenroind" id="nrenroind"
									onchange="nrenroind()" style="width: 185px">
										<option value="select">---- Select ----</option>
										<option value="NRE" id="nre">NRE</option>
										<option value="NRO" id="nro">NRO</option>

								</select></td>
							</tr>

							<tr>
								<td><b>Payment Mode</b></td>
								<td><select name="paymentMode" id="paymentMode"
									style="width: 185px">
										<option value="select">---- Select ----</option>
										<option value="NEFT" id="neft">NEFT</option>
										<option value="Direct Credit" id="directcredit">Direct
											Credit</option>
								</select></td>
							</tr>

							<tr>
								<td><b>Account No.</b></td>
								<td><input type="text" id="mAccountNumber"
									onblur="getmaccountno(this)"
									onkeypress="return IsAlphaNumeric(event)" value=""
									name="mAccountNumber" onDrag="return false"
									onDrop="return false" autocomplete="off"></td>
							</tr>

							<tr>
								<td><b>V Account No.</b></td>
								<td><input type="text" id="vAccountNumber"
									name="vAccountNumber" onkeypress="return IsAlphaNumeric(event)"
									value="" onDrag="return false" onDrop="return false"
									autocomplete="off"></td>
							</tr>

							<tr>
								<td><b>IFSC code</b></td>
								<td><input type="text" name="mifscCode" id="mifscCode"
									value="" onblur="getIfscDetails(this)"
									onkeypress="getIfscDetails(this)" onDrag="return false"
									onDrop="return false" autocomplete="off"></td>
							</tr>

							<tr>
								<td><b>V Policy No.</b></td>
								<td><input type="text" name="vPolicyNo" id="vPolicyNo"
									onDrag="return false" onDrop="return false" autocomplete="off" /></td>
							</tr>

							<tr>
								<td><b>Dispatched By</b></td>
								<td><input type="text" name="dispatchedBy" readonly
									tabindex=-1 value="" onDrag="return false"
									onDrop="return false" class="readonly"></td>
							</tr>

							<tr>
								<td><b>Instructions</b></td>
								<td colspan=2><input type="text" name="instructions"
									id="instructions" onDrag="return false" onDrop="return false"></td>
							</tr>
						</table>
					</div>
					<div class="col-sm-6 col-md-6">
						<table class="fdetails">
							<tr>
								<td><b>Assignee Id </b></td>
								<td><input type="text" name="assigneeId" id="assigneeId"
									onblur="getAssigneeId(this)" onDrag="return false"
									onDrop="return false" 
<%-- 									value="${policylist.getAssignedid()}" --%>
									class="readonly"></td>
								<td id="tdnoc">NOC <input type="radio" id="nocyes"
									name="noc" value="Yesnoc">&nbsp;Yes <br> NOC <input
									type="radio" id="nocno" name="noc" value="nonoc">&nbsp;No
								</td>
							</tr>
							<tr id="trloandate">
								<td><b>NOC Date </b></td>
								<td><input type="date" name="loandate" autocomplete="off"></td>
							</tr>
							<tr id="trloanno">
								<td><b>LAN No </b></td>
								<td><input type="text" name="loanno" id="loanno"
									onDrag="return false" onDrop="return false"></td>
							</tr>
							<tr>
								<td><b>Assignee Name</b></td>
								<td><input type="text" style="width: 308px"
									name="assignname" id="assignname" onblur="getAssigneeId(this)"
									onDrag="return false" onDrop="return false" class="readonly"
									
<%-- 									value="${policylist.getAssignedname() }" --%>
									></td>
							</tr>
							<tr>
								<td><b>Customer Name</b></td>
								<td><input type="text" style="width: 308px" name="custName"
									readonly tabindex=-1
<%-- 									 value="${policylist.getCustomername() }" --%>
									onDrag="return false" onDrop="return false" class="readonly"></td>
							</tr>

							<tr>
								<td><b>Client Id</b></td>
								<td><input type="text" name="clientId1" readonly
									tabindex=-1 
<%-- 									value="${policylist.getCustid() }" --%>
									onDrag="return false" onDrop="return false" class="readonly"></td>
							</tr>

							<tr>
								<td><b>MICR Code</b></td>
								<td><input type="text" name="mmicrCode" id="mmicrCode"
									value="" onblur="getMicrDetails(this)"
									onkeypress="getMicrDetails(this)" readonly value=""
									onDrag="return false" autocomplete="off" onDrop="return false"
									class="readonly"></td>
							</tr>

							<tr>
								<td><b>M-IFSC code</b></td>
								<td><input type="text" name="mergeifsc" id="mergeifsc"
									value="" onDrag="return false" onDrop="return false"
									autocomplete="off" class="readonly"></td>
							</tr>

							<tr>
								<td><b>Bank Name</b></td>
								<td><input type="text" name="bankname" id="bankname"
									readonly tabindex=-1 value="" onDrag="return false"
									onDrop="return false" class="readonly"></td>
							</tr>

							<tr>
								<td><b>NM Code</b></td>
								<td><input type="text" name="nmcode" id="nmcode" value=""
									readonly tabindex=-1 value="" onDrag="return false"
									onDrop="return false" class="readonly"></td>
							</tr>

							<tr>
								<td><b>Branch Name</b></td>
								<td><input type="text" name="branchname"
									style="width: 308px" id="branchname" readonly tabindex=-1
									value="" onDrag="return false" onDrop="return false"
									class="readonly"></td>
							</tr>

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
							<div class="col-sm-8 col-md-8">
								<br>
								 <label id="discrepancyraised"><b>Discrepancy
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


							</div>
							<div class="col-sm-4 col-md-4">
								<table class="fdetails">
									<tr id="trlocation">
										<td><b>Location</b></td>
										<td style="padding-left: 10px;"><input type="text"
											name="location" style="width: 308px" id="location"
											tabindex=-1 onblur="fetchlocation()" autocomplete="off"></td>
									</tr>
									<tr id="trgrpname">
										<td><b>Assignee Group</b></td>
										<td style="padding-left: 10px;"><input type="text"
											name="groupname" style="width: 308px" id="groupname" readonly
											tabindex=-1 class="readonly"></td>
									</tr>
									<tr id="trassignee">
										<td><b>Assignee</b></td>
										<td style="padding-left: 10px;"><input type="text"
											name="assignee" style="width: 308px" id="assigne" readonly
											tabindex=-1 class="readonly"></td>
									</tr>
									<tr id="trsubgrp">
										<td><b>Sub Group</b></td>
										<td style="padding-left: 10px;"><input type="text"
											name="subgroup" style="width: 308px" id="subgroup" readonly
											tabindex=-1 class="readonly"></td>
									</tr>
								</table>
							</div>
						</div>
					</div>
				</div>
				
				

<%-- 
		<div class="panel panel-primary" id="box">
			<div class="panel-body" id="border">
				<div class="panel-heading" align="center">
					<b>Discrepancy Details</b>
				</div>
				<div class="row scriteria" id="content">
				
				
				<div class="col-sm-8 col-md-8">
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


							</div>
				
				
					<div class="col-sm-8 col-md-8">
						<br> <label><b>Discrepancy Raised Ind </b></label> <select
							id="selectchoice">
							<option value="yes">Yes</option>
							<option value="no" selected>No</option>
						</select> <br> <br> <br> <label><b>Discrepancy
								Tag :</b></label> <select name="discripancytag" id="discripancytag">
							<option>----select----</option>
							<c:forEach var="displaydata" items="${displaydata }">
								<option value="${displaydata}">${displaydata}</option>
							</c:forEach>
						</select> <br> <br> <span id="other"><b>OTHER :</b></span> <input
							type="text" name="adddiscr" id="adddiscr" autocomplete="off"
							style="width: 400px;">
					</div>
					<div class="col-sm-4 col-md-4">
						<table class="table righttable">
							<tr>
								<td><b>Cheque Copy</b><span class="starmark"></span></td>
								<td><input type="radio" id="Cheque" name="Cheque"
									value="Yes">&nbsp;Yes <br> <input type="radio"
									id="Cheque" name="Cheque" value="Yes Discripant">&nbsp;Yes
									Discripant</td>
							</tr>

							<tr>
								<td><b>Passbook</b><span class="starmark"></span></td>
								<td><input type="radio" id="Passbook" name="Passbook"
									value="Yes">&nbsp;Yes <br> <input type="radio"
									id="Passbook" name="Passbook" value="Yes Discripant">&nbsp;Yes
									Discripant</td>
							</tr>

							<tr>
								<td><b>Bank Statement</b><span class="starmark"></span></td>
								<td><input type="radio" id="Bank" name="Bank" value="Yes">&nbsp;Yes
									<br> <input type="radio" id="Bank" name="Bank"
									value="Yes Discripant">&nbsp;Yes Discripant</td>
							</tr>

						</table>
					</div>
				</div>
			</div>
		</div> --%>


		<div class="panel panel-primary">
			<div class="panel-body" id="border">
				<div class="panel-heading" align="center">
					<b>Other Remarks</b>
				</div>
				<div class="row scriteria" id="content">
					<div class="col-sm-6 col-md-6">
						<table class="">
							<tr>
								<td><b>Remarks By</b></td>
								<td class="oremark"><input type="text" readonly tabindex=-1
									value="${user.username }" name="remarksBy"
									onDrag="return false" onDrop="return false" class="readonly"></td>
							</tr>

							<tr>
								<td><b>Remarks</b></td>
								<td class="oremark"><input type="text" readonly tabindex=-1
									name="remarks" id="remarks" value="Process"
									onDrag="return false" onDrop="return false" class="readonly"></td>
							</tr>

						</table>
					</div>
					<div class="col-sm-6 col-md-6">
						<table class="">
							<tr>
								<td><b>Remark Date</b></td>
								<td class="oremark"><input type="text" readonly
<%-- 									value="${policylist. getTodaydate()}"  --%>
									name="remarkDate"
									id="remarkDate" onDrag="return false" onDrop="return false"
									class="readonly"></td>
							</tr>

							<tr>
								<td><b>Reference</b></td>
								<td class="oremark"><input type="text" name="reference"
									autocomplete="off" onDrag="return false" onDrop="return false"></td>
							</tr>
						</table>
					</div>
				</div>
			</div>
		</div>
 	</c:forEach>
 
	<div align="center">
		<button type="submit" class="save" id="save" name="submit"
			value="Save and Next">Save</button>
		<form action="/Payoutprocess/datapage/backdata" method="post">
<%--  			<c:if test="${status == 'validation' }"> 
 --%>				<button type="submit" class="back backdata" id="allocate"
					name="allocate" value="validation">Back</button>
<%-- 			</c:if>  
 --%>			</form>
	</div>
<%-- 			<c:if test="${status == 'internal' }"> --%>
<!-- 				<button type="submit" class="back backdata" id="allocate" -->
<!-- 					name="allocate" value="internal">Back</button> -->
<%-- 			</c:if> --%>
		





</body>
</html>