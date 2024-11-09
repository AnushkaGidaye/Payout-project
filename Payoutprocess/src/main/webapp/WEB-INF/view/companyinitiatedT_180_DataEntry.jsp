<%@ page language="java" contentType="text/html; charset=ISO-8859-1"
	pageEncoding="ISO-8859-1"%>
<%@taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>
<%@taglib uri="http://www.springframework.org/tags" prefix="spring"%>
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
		<c:if test="${getData != null}">

			<div align="center" style="margin: 12px;">
				<b>Policy No : </b><input type="text" name="searchpolicyNo"
					id="searchpolicyNo">
				<button type="submit" class="search searchData" name="search"
					id="search">Search</button>
				<button disabled class="User userCount" style="float: right;">${ countOfuser }</button>
			</div>

			<form action="/Payoutprocess/basefileprocess/save" method="post">
				<input type="hidden" name="status" id="status" value="${ status }">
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
											name="policyno" id="policyno" onDrag="return false"
											onDrop="return false" readonly
											value="${getData.getPolicyno() }" class="readonly"></td>
									</tr>

									<tr>
										<td><b>Client Id</b></td>
										<td style="padding-left: 10px;"><input type="text"
											name="clientId" id="clientId" readonly
											value="${getData.getClientid() }" onDrag="return false"
											onDrop="return false" class="readonly"></td>
									</tr>



									<tr>
										<td><b>Due Date</b></td>
										<td style="padding-left: 10px;"><input type="text"
											name="dueDate" id="dueDate" readonly onDrag="return false"
											onDrop="return false" class="readonly"
											value="${getData.getDeuDate() }"></td>
									</tr>

									<tr>
										<td><b>Payment mode</b></td>
										<td style="padding-left: 10px;"><input type="text"
											value="${getData.getMainPaymentMode() }" id="mainPaymentMode"
											name="mainPaymentMode2" readonly class="readonly"></td>
									</tr>

									<tr>
										<td><b>Application No</b></td>
										<td style="padding-left: 10px;"><input type="text"
											name="applicationno" id="applicationno" readonly
											onDrag="return false" onDrop="return false" class="readonly"
											value="${getData.getApplicationno() }"></td>
									</tr>

									<tr>
										<td><b>Customer Name</b></td>
										<td style="padding-left: 10px;"><input type="text"
											style="width: 308px" name="name" id="name" class="readonly"
											readonly value="${getData.getCustomername() }"></td>
									</tr>



								</table>
							</div>
							<div class="col-sm-6 col-md-6">
								<table class="">

									<tr>
										<td><b>Death Date</b></td>
										<td style="padding-left: 10px;"><input type="text"
											name="deathDate" id="deathDate" readonly tabindex=-1
											onDrag="return false" onDrop="return false" class="readonly"
											value="${getData.getDeathDate() }"></td>
									</tr>

									<tr>
										<td><b>Type</b></td>
										<td style="padding-left: 10px;"><input type="text"
											name="type" id="type" readonly tabindex=-1
											onDrag="return false" onDrop="return false" class="readonly"
											value="${getData.getType() }"></td>
									</tr>

									<tr>
										<td><b>EPM Received Date</b></td>
										<td style="padding-left: 10px;"><input type="text"
											name="epmRecevDate" id="epmRecevDate" readonly
											onDrag="return false" onDrop="return false" class="readonly"
											value="${getData.getEpmRecevDate() }"></td>
									</tr>

									<tr>
										<td><b>EPM Call Desc</b></td>
										<td style="padding-left: 10px;"><textarea
												name="epmCallDesc" id="epmCallDesc" readonly cols="30"
												rows="2" onDrag="return false" onDrop="return false"
												class="readonly">${getData.getEpmCallDesc() }</textarea></td>
									</tr>

									<tr>
										<td><b>EPM Account Number</b></td>
										<td style="padding-left: 10px;"><input type="text"
											name="epmAccNumber" id="epmAccNumber" readonly
											onDrag="return false" onDrop="return false" class="readonly"
											value="${getData.getEpmAccNumber() }"></td>
									</tr>
									<c:if test="${ status == 'discrepancyCase'}">
										<tr>
											<td><b>Discrepancy Reason</b></td>
											<td style="padding-left: 10px;"><input type="text"
												name="discrepancyReason" id="discrepancyReason" readonly
												onDrag="return false" onDrop="return false" class="readonly"
												value="${getData.getDiscrepancyReason() }"></td>
										</tr>
									</c:if>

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

									<!-- 									<tr> -->




									<!-- 									<input type="hidden" -->
									<!-- 												name="mainpaymentmode" id="mainpaymentmode" readonly -->
									<!-- 												onDrag="return false" onDrop="return false" class="readonly" -->
									<%-- 												value="${getData.getMainPaymentMode() }"> --%>


									<!-- 										<td><b>NRE/NRO </b></td>	 -->
									<!-- 										<td style="padding-left: 10px;"><select name="nrenroind" -->
									<!-- 											id="nrenroind"  style="width: 185px" -->
									<!-- 											tabindex=9> -->
									<!-- 												<option value="select">---- Select ----</option> -->
									<!-- 												<option value="NRE" id="nre">NRE</option> -->
									<!-- 												<option value="NRO" id="nro">NRO</option> -->
									<!-- 										</select><input type="radio" id="yesNroNre" name="nreNro" value="Yes" -->
									<!-- 											style="width: 30px">Yes <input style="width: 30px" -->
									<!-- 											type="radio" id="noNroNre" name="nreNro" value="No" checked>No</td> -->
									<!-- 									</tr> -->



									<tr>
										<td><b>NRE/NRO </b></td>
										<td style="padding-left: 10px;"><select name="nrenro"
											id="nrenroind" onchange="nrenroind()" style="width: 185px"
											tabindex=9>
												<option value="select">---- Select ----</option>
												<option value="NRE" id="nre">NRE</option>
												<option value="NRO" id="nro">NRO</option>
										</select>
<!-- 										<input type="radio" id="yesNroNre" name="nreNro" value="Yes" -->
<!-- 											style="width: 30px">Yes <input style="width: 30px" -->
<!-- 											type="radio" id="noNroNre" name="nreNro" value="No" checked>No -->
											</td>
									</tr>

									<tr>
										<td><b>Payment mode</b></td>
										<td style="padding-left: 10px;"><input type="text"
											value="${getData.getMainPaymentMode() }" id="mainPaymentMode2"
											name="mainPaymentMode"></td>
									</tr>

<!-- 									<tr> -->
<!-- 										<td><b>Payment Mode </b></td> -->
<!-- 										<td style="padding-left: 10px;"><select -->
<!-- 											name="paymentmode" id="paymentmode" style="width: 185px" -->
<!-- 											tabindex=10> -->
<!-- 												<option value="select">---- Select ----</option> -->
<!-- 										</select></td> -->
<!-- 									</tr> -->

									<tr>
										<td><b>Account No </b></td>
										<td style="padding-left: 10px;"><input type="text"
											id="accountnumber" onblur="getmaccountno(this)"
											onkeypress="return IsAlphaNumeric(event)"
											value="${getData.getAccountnumber() }" name="Accountnumber"
											onDrag="return false" onDrop="return false"
											autocomplete="off" tabindex=12>
<!-- 											<input type="radio" -->
<!-- 											id="yesAcc" name="accNo" value="Yes" style="width: 30px">Yes -->
<!-- 											<input style="width: 30px" type="radio" id="noAcc" -->
<!-- 											name="accNo" value="No" checked>No -->
											</td>
									</tr>

									<tr>
										<td><b>V Account No </b></td>
										<td style="padding-left: 10px;"><input type="text"
											id="Vaccountnumber" name="Vaccountnumber" 
											 value="${getData.getAccountnumber() }"
											onkeypress="return IsAlphaNumeric(event)"
											onDrag="return false" onDrop="return false"
											autocomplete="off" tabindex=13>
<!-- 											<input type="radio" -->
<!-- 											id="yesVAcc" name="vAccNO" value="Yes" style="width: 30px">Yes -->
<!-- 											<input style="width: 30px" type="radio" id="noVAcc" -->
<!-- 											name="vAccNO" value="No" checked>No -->
											</td>
									</tr>

									<tr>
										<td><b>IFSC code </b></td>
										<td style="padding-left: 10px;"><input type="text"
											name="ifsccode" id="ifscCode" onblur="getIfscDetails(this)"
											value="${getData.getIfsccode() }"
											onkeypress="getIfscDetails(this)" onDrag="return false"
											onDrop="return false" autocomplete="off" tabindex=14>
<!-- 											<input -->
<!-- 											type="radio" id="yesIfsc" name="ifsc" value="Yes" -->
<!-- 											style="width: 30px">Yes <input style="width: 30px" -->
<!-- 											type="radio" id="noIfsc" name="ifsc" value="No" checked>No -->
									</tr>

									<tr>
										<td><b>NM Code </b></td>
										<td style="padding-left: 10px;"><input type="text"
											name="nmcode" id="nmcode" value="${getData.getNmcode() }"
											readonly tabindex=-1 value="" onDrag="return false"
											onDrop="return false" class="readonly">
<!-- 											<input -->
<!-- 											type="radio" id="yesNmCode" name="nmCode" value="Yes" -->
<!-- 											style="width: 30px">Yes <input style="width: 30px" -->
<!-- 											type="radio" id="noNmCode" name="nmCode" value="No" checked>No -->
											</td>
									</tr>

								</table>
							</div>
							<div class="col-sm-6 col-md-6">
								<table class="fdetails">
									<tr>
										<td><b>Assignee Id </b></td>
										<td style="padding-left: 10px;"><input type="text"
											class="readonly" readonly name="assigneeId" id="assigneeId"
											onblur="getAssigneeId(this)" onDrag="return false"
											onDrop="return false" value="${getData.getAssignedid() }"></td>
										<td id="tdnoc">NOC 
<!-- 										<input type="radio" id="nocyes" -->
<!-- 											name="noc" value="Yesnoc">&nbsp;Yes <br> NOC <input -->
<!-- 											type="radio" id="nocno" name="noc" value="nonoc">&nbsp;No -->
										</td>
									</tr>

									<tr id="trloandate">
										<td><b>NOC Date : </b></td>
										<td style="padding-left: 10px;"><input type="text"
											name="landate" class="datepicker1" autocomplete="off"></td>
									</tr>

									<tr id="trlanno">
										<td><b>LAN No : </b></td>
										<td style="padding-left: 10px;"><input type="text"
											name="loanno" id="loanno" onDrag="return false"
											onDrop="return false"></td>
									</tr>

									<tr>
										<td><b>Assignee Name </b></td>
										<td style="padding-left: 10px;"><input type="text"
											class="readonly" readonly style="width: 308px"
											name="assignname" id="assignname"
											onblur="getAssigneeId(this)" onDrag="return false"
											onDrop="return false" value="${getData.getAssignedname() }"></td>
									</tr>

									<tr>
										<td><b>MICR Code </b></td>
										<td style="padding-left: 10px;"><input type="text"
											name="micrcode" id="mmicrCode"
											value="${getData.getMicrcode() }"
											onblur="getMicrDetails(this)"
											onkeypress="getMicrDetails(this)" readonly
											onDrag="return false" autocomplete="off"
											onDrop="return false" class="readonly"></td>
									</tr>

									<tr>
										<td><b>Merge IFSC code </b></td>
										<td style="padding-left: 10px;"><input type="text"
											name="mergeifsc" id="mergeifsc"
											value="${getData.getMergeifsc() }" onDrag="return false"
											onDrop="return false" readonly autocomplete="off"
											class="readonly"></td>
									</tr>

									<tr>
										<td><b>Bank Name </b></td>
										<td style="padding-left: 10px;"><input type="text"
											name="bankname" id="bankname" readonly tabindex=-1
											value="${getData.getBankname() }" onDrag="return false"
											onDrop="return false" class="readonly"></td>
									</tr>



									<tr>
										<td><b>Branch Name </b></td>
										<td style="padding-left: 10px;"><input type="text"
											name="branchname" style="width: 308px" id="branchname"
											readonly tabindex=-1 value="${getData.getBranchname() }"
											onDrag="return false" onDrop="return false" class="readonly"></td>
									</tr>

								</table>
							</div>
						</div>
					</div>
				</div>

				<div class="panel panel-primary">
					<div class="panel-body" id="border">
						<div class="panel-heading" align="center">
							<b>One Rupee Credit</b>
						</div>
						<div class="row scriteria" id="content">
							<div class="col-sm-6 col-md-6">
								<table class="fdetails">
									<!-- 									<tr> -->
									<!-- 										<td><b>Re1 Customer Name </b></td> -->
									<!-- 										<td style="padding-left: 10px;"><input type="text" -->
									<!-- 											name="onersname" id="onersname" readonly tabindex=-1 -->
									<%-- 											value="${getData.getOnersname() }" style="width: 360px" --%>
									<!-- 											class="readonly"></td> -->
									<!-- 									</tr> -->
									<tr>
										<td><b>Customer Name </b></td>
										<td style="padding-left: 10px;"><input type="text"
											name="customername" id="customername" tabindex=-1
											value="${getData.getCustomername() }" class="readonly"
											style="width: 380px"></td>
									</tr>

									<tr>
										<td><b>Re1 Account Number </b></td>
										<td style="padding-left: 10px;"><input type="text"
											id="onersaccno" readonly value="${getData.getOnersaccno() }"
											name="onersaccno" onDrag="return false" onDrop="return false"
											autocomplete="off" class="readonly"></td>
									</tr>

									<tr>
										<td><b>Re1 IFSC code </b></td>
										<td style="padding-left: 10px;"><input type="text"
											name="onersifsc" id="onersifsc" readonly
											value="${getData.getOnersifsc() }" onDrag="return false"
											onDrop="return false" autocomplete="off" class="readonly"></td>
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

								</table>
							</div>
							<div class="col-sm-6 col-md-6">
								<table class="fdetails">
									<tr>
										<td><b>Re1 Customer Name </b></td>
										<td style="padding-left: 10px;"><input type="text"
											name="onersname" id="onersname" readonly tabindex=-1
											value="${getData.getOnersname() }" style="width: 360px"
											class="readonly"></td>
									</tr>

									<!-- 									<tr> -->
									<!-- 										<td><b>Customer Name </b></td> -->
									<!-- 										<td style="padding-left: 10px;"><input type="text" -->
									<!-- 											name="customername" id="customername" tabindex=-1 -->
									<%-- 											value="${getData.getCustomername() }" class="readonly" --%>
									<!-- 											style="width: 380px"></td> -->
									<!-- 									</tr> -->


									<tr>
										<td><b>Name matched</b>&nbsp;&nbsp;&nbsp;&nbsp;<input
											type="radio" name="checkName" id="Namechecked"
											class="fakeradio" value="Name matched"></td>

									</tr>

								<!-- 	<tr>
										<td><b>Name Mismatch</b>&nbsp;<input type="radio"
											name="checkedName" id="namenotmatch" class="fakeradio"></td>
										<td style="padding-left: 10px;"><select name="checkName"
											id="newadddiscr" onchange="reasonName()" style="width: 185px">
												<option value="select">---- Select ----</option>
												<option value="Partial Ok" id="partialok">Partial Ok</option>
												<option value="Need To Check" id="needtocheck">Need To Be Check</option>
												<option value="Discripancy Case" id="discripancyCase">Discripancy
													Case</option>
										</select></td>
									</tr> -->
									
										<tr>
										<td><b>Name Mismatch</b>&nbsp;<input type="radio"
											name="checkedName" id="namenotmatch" class="fakeradio"></td>
										<td style="padding-left: 10px;"><select name="checkName"
											id="newadddiscr" onchange="reasonName()" style="width: 185px">
												<option value="select">---- Select ----</option>
												<option value="Partial Ok" id="partialok">Partial Ok</option>
												<option value="Need To Check" id="needtocheck">Need To Be Check</option>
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

									<tr>
										<td><b>Bank Proof <span class="starmark">*</span></b></td>
										<td style="padding-left: 10px;"><select name="bankproof"
											id="bankproof" style="width: 185px" tabindex=1>
												<option value="select">---- Select ----</option>
												<option value="Cheque Copy" id="cheqcopy">Cheque
													Copy</option>
												<option value="Passbook" id="passbook">Passbook</option>
												<option value="Bank Statement" id="bankstatement">Bank
													Statement</option>
										</select></td>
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
                     <div class="">
                        <label for="bankRemark"><b>Discrepancy Reason</b></label>
                        <input type="text" id="disreason" readonly value="${getData.getDiscripancyreason()}" name="disreason" 
                        onDrag="return false" onDrop="return false" autocomplete="off" class="readonly">
                    </div>
                    <br> 
<label id="discrepancyraised"><b>Discrepancy  
 										Raised</b></label> <select id="selectchoice"> 
 									<option value="yes">Yes</option>  
 									<option value="no" selected>No</option>  
 								</select> <br> <br> <label id="lablediscripancy"><b>Discrepancy  
 										Reason</b></label> <select name="discripancytag" id="discripancytag">  
 									<option value="">----select Discrepancy----</option>  
 									<c:forEach var="displaydata" items="${displaydata }">  
 										<option value="${displaydata}">${displaydata}</option>  
 									</c:forEach>  
 								</select> <br> <br>  

 								<lable id="othersreason"> <b>Other Reason</b></lable> 
  								&nbsp;&nbsp;<input type="checkbox" id="others" name="others"  
  									class="largerCheckbox">&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;<input  
  									type="text" name="adddiscr" id="adddiscr" autocomplete="off" 
  									style="width: 650px;">
             </div>
        </div>
    </div>
</div>


<!-- 				<div class="panel panel-primary" id="box"> -->
<!-- 					<div class="panel-body" id="border"> -->
<!-- 						<div class="panel-heading" align="center"> -->
<!-- 							<b>Discrepancy Details</b> -->
<!-- 						</div> -->
<!-- 						<div class="row scriteria" id="content"> -->
<!-- 							<div class="col-sm-8 col-md-8"> -->
<!-- 								<br> -->
								
<!-- 									<tr> -->
<!-- 										<td><b>Bank Remark </b></td> -->
<!-- 										<td style="padding-left: 10px;"><input type="text" -->
<!-- 											style="width: 360px" id="bankRemark" readonly -->
<%-- 											value="${getData.getBankRemarks() }" name="bankRemarks" --%>
<!-- 											onDrag="return false" onDrop="return false" -->
<!-- 											autocomplete="off" class="readonly"></td> -->
<!-- 									</tr> -->
<!-- 									<br> -->
<!-- 										<br> -->
<!-- 								<tr> -->
<!-- 								 <label id="discrepancyraised"><b>Discrepancy -->
<!-- 										Raised</b></label> <select id="selectchoice"> -->
<!-- 									<option value="yes">Yes</option> -->
<!-- 									<option value="no" selected>No</option> -->
<!-- 								</select> <br> <br> <label id="lablediscripancy"><b>Discrepancy -->
<!-- 										Reason</b></label> <select name="discripancytag" id="discripancytag"> -->
<!-- 									<option value="">----select Discrepancy----</option> -->
<%-- 									<c:forEach var="displaydata" items="${displaydata }"> --%>
<%-- 										<option value="${displaydata}">${displaydata}</option> --%>
<%-- 									</c:forEach> --%>
<!-- 								</select> <br> <br> -->

<!-- 								<lable id="othersreason"> <b>Other Reason</b></lable> -->
<!-- 								&nbsp;&nbsp;<input type="checkbox" id="others" name="others" -->
<!-- 									class="largerCheckbox">&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;<input -->
<!-- 									type="text" name="adddiscr" id="adddiscr" autocomplete="off" -->
<!-- 									style="width: 650px;"> <br> <br> -->

<!-- </tr> -->
<!-- 							</div> -->
<!-- 						</div> -->
<!-- 					</div> -->
<!-- 				</div> -->


				<div class="panel panel-primary">
					<div class="panel-body" id="border">
						<div class="panel-heading" align="center">
							<b>Other Remarks</b>
						</div>
						<div class="row scriteria" id="content">
							<div class="col-sm-6 col-md-6">
								<table class="">
									<tr>
										<td><b>Employee ID</b></td>
										<td style="padding-left: 10px;"><input type="text"
											readonly tabindex=-1 value="${user.getEmpid() }"
											name="remarkby" onDrag="return false" onDrop="return false"
											class="readonly"></td>
									</tr>

									<tr>
										<td><b>Remarks</b></td>
										<td style="padding-left: 10px;"><input type="text"
											readonly tabindex=-1 name="remarks" id="remarks"
											value="Process" onDrag="return false" onDrop="return false"
											class="readonly"></td>
									</tr>

									<tr id="trUserName">
										<td><b>Username</b></td>
										<td style="padding-left: 10px;"><input type="hidden"
											readonly tabindex=-1 name="Username" id="Username"
											value="${ userName }" class="readonly"></td>
									</tr>

								</table>
							</div>
							<div class="col-sm-6 col-md-6">
								<table class="">
									<tr>
										<td><b>Current Date</b></td>
										<td style="padding-left: 10px;"><input type="text"
											readonly value="${currentdate}" name="remarkdate"
											id="remarkDate" onDrag="return false" onDrop="return false"
											class="readonly"></td>
									</tr>

									<tr>
										<td><b>Reference</b></td>
										<td style="padding-left: 10px;"><input type="text"
											name="reference" autocomplete="off" onDrag="return false"
											onDrop="return false"></td>
									</tr>

									<tr>
										<td style="padding-left: 10px;"><input type="hidden"
											name="remark" autocomplete="off" onDrag="return false"
											onDrop="return false"></td>
									</tr>

									<!-- 									<tr> -->
									<!-- 										<td style="padding-left: 10px;"><input type="text" -->
									<!-- 											name="finalRemarks" autocomplete="off" onDrag="return false" -->
									<%-- 											value="${getData.getFinalRemarks() }" onDrop="return false"></td> --%>
									<!-- 									</tr> -->

								</table>
							</div>
						</div>
					</div>
				</div>

				<div align="center">
					<button type="submit" class="save savedata" id="save" name="submit"
						value="Save and Next">Save and Next</button>

					<button type="submit" class="back backdata" id="back" name="back"
						formaction="../basefileprocess/Back" formmethod="post">Back</button>

				</div>


			</form>
		</c:if>
		<div align="center">
			<c:if test="${getData == null}">
				<h2 id="noData">No Data Available</h2>
				<form action="../basefileprocess/Back" method="post">
					<button type="submit" class="back backdata" id="back" name="back">Back</button>
				</form>
			</c:if>
		</div>
	</div>

</body>
</html>