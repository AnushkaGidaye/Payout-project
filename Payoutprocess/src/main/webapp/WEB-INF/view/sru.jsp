<%@ page language="java" contentType="text/html; charset=ISO-8859-1"
	pageEncoding="ISO-8859-1"%>
<%@taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>
<%@taglib uri="http://www.springframework.org/tags" prefix="spring"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="ISO-8859-1">
<title>Data Entry Page</title>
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

<spring:url value="../js/sru.js" var="srujs" />
<script src="${ srujs }"></script>

<spring:url value="../js/datePicker.js" var="datepickerjs" />
<script src="${ datepickerjs }"></script>

<link rel="stylesheet" href="../css/dataentry.css">
<link rel="stylesheet" href="../css/Element.css">
<style>
.amount-red {
    border: 2px solid red !important;
    background-color: #ffe6e6;
}
</style>


</head>
<jsp:include page="onlyheader.jsp"></jsp:include>
<body>
	<div class="mainborder"
		style="margin-left: 2%; margin-right: 2%; margin-top: -2%;">

<!--		<form action="/Payoutprocess/SruProcess/saveSruCase" method="post">-->
	
	<form id="policyForm" action="/Payoutprocess/SruProcess/saveSruCase" method="post">

			<input type="hidden" name="status" id="status" value="${ status }">
			<c:forEach var="policylist" items="${ policylist }">
				<div class="panel panel-primary">
					<div class="panel-body" id="border">
						<div class="panel-heading" align="center">
							<b>Sru Case</b>
						</div>
						<div class="row scriteria" id="content">
							<div class="col-sm-6 col-md-6">
								<table class="">

									<tr>
										<td><b>Policy no </b></td>
										<td style="padding-left: 10px;"><input type="text"
											name="policyno" id="policyno" class="readonly" readonly
											value="${policylist.getPolicyno() }"></td>
									</tr>


									<input type="hidden" name="id" id="id" class="readonly"
										readonly value="${policylist.getId() }">

									<tr>
										<td><b>Call Id </b></td>
										<td style="padding-left: 10px;"><input type="text"
											name="callid" value="${policylist.getCallid() }"
											class="readonly" readonly></td>
									</tr>

									<tr>
										<td><b>Received Date </b></td>
										<td style="padding-left: 10px;"><input type="text"
											name="mailredate" id="mailredate" value="${currentdate}"
											class="readonly" readonly></td>
									</tr>

									<tr style="margin-top: 5px;">
										<td><b>Assign By </b></td>
										<td style="padding-left: 10px;"><input type="text"
											name="assignby" id="assignby"
											value="${policylist.getAssignby() }" class="readonly"
											readonly></td>
									</tr>

									<tr>
										<td><b>Client Id </b></td>
										<td style="padding-left: 10px; margin-top: 5px;"><input
											type="text" value="${policylist.getClientid() }"
											name="clientid" id="clientid"></td>
									</tr>

									<tr>
										<td><b>Customer Name </b></td>
										<td style="padding-left: 10px; margin-top: 5px;"><input
											type="text" value="${policylist.getCustname() }"
											name="custname" id="custname" style="width: 308px"></td>
									</tr>


								</table>
							</div>
							<div class="col-sm-6 col-md-6">
								<table class="">

									<tr>
										<td><b>Note By Assignor </b></td>
										<td style="padding-left: 10px;"><textarea
												id="notesbyassignor" name="notesbyassignor" rows="2"
												class="readonly" readonly cols="50">${policylist.getNotesbyassignor() }</textarea>
										</td>
									</tr>

									<tr>
										<td><b>Application No.</b></td>
										<td style="padding-left: 10px;"><input type="text"
											name="applicationno" id="applicationno"
											value="${policylist.getApplicationno() }" class="readonly"
											readonly></td>
									</tr>

									<tr>
										<td><b>Sub Type </b></td>
										<td style="padding-left: 10px;"><input type="text"
											style="width: 308px" name="subtype" id="subtype"
											value="${policylist.getSubtype() }" class="readonly" readonly></td>
									</tr>

									<tr>
										<td><b>Policy Status </b></td>
										<td style="padding-left: 10px;"><input type="text"
											name="policystatus" id="policystatus"
											value="${policylist.getPolicystatus() }"></td>
									</tr>

									<tr>
										<td><b>Suspens Amount<span class="starmark">*</span></b></td>
										<td style="padding-left: 10px;"><input type="text"
											class="readonly" readonly name="suspenseamt" id="suspenseamt"
											value="${policylist.getSuspenseamt() }"
																				><label
											id="radiobtn"><input type="radio" id="yesSusAmt"
												name="susAmt" value="Yes" style="width: 30px"											
												>Yes<input
												style="width: 30px" type="radio" id="noSusAmt" name="susAmt"
												value="No" checked												
												">No
                                                </label></td>
									</tr>

								</table>
							</div>
						</div>
					</div>
				</div>


				<div class="panel panel-primary" id="divHold">
					<div class="panel-body" id="border">
						<div class="panel-heading" align="center">
							<b>Hold Data</b>
						</div>
						<div class="row scriteria" id="content">
							<div class="col-sm-6 col-md-6">
								<table class="">

									<tr>
										<td><b>Hold Call Id </b></td>
										<td style="padding-left: 10px;"><input type="text"
											name="holdCallId" id="holdCallId" class="readonly" readonly
											value="${policylist.getHoldCallId() }"></td>
									</tr>

									<tr>
										<td><b>Hold Policy No </b></td>
										<td style="padding-left: 10px;"><input type="text"
											name="holdPolicyNo" id="holdPolicyNo"
											value="${policylist.getHoldPolicyNo() }" class="readonly"
											readonly></td>
									</tr>

									<tr>
										<td><b>Source </b></td>
										<td style="padding-left: 10px;"><input type="text"
											name="holdSource" id="holdSource"
											value="${policylist.getHoldSource() }" class="readonly"
											readonly></td>
									</tr>


								</table>
							</div>
							<div class="col-sm-6 col-md-6">
								<table class="">

									<tr>
										<td><b>Subtype </b></td>
										<td style="padding-left: 10px;"><input type="text"
											style="width: 308px" name="holdSubtype" id="holdSubtype"
											value="${policylist.getHoldSubtype() }" class="readonly"
											readonly></td>
									</tr>

									<tr>
										<td><b>Ownership</b></td>
										<td style="padding-left: 10px;"><input type="text"
											name="holdOwnerShip" id="holdOwnerShip" style="width: 308px"
											value="${policylist.getHoldOwnerShip() }" class="readonly"
											readonly></td>
									</tr>

									<tr>
										<td><b>Department </b></td>
										<td style="padding-left: 10px;"><input type="text"
											style="width: 308px" name="holdDepartment"
											id="holdDepartment"
											value="${policylist.getHoldDepartment() }" class="readonly"
											readonly></td>
									</tr>


								</table>
							</div>
						</div>
					</div>
				</div>

				<div class="panel panel-primary">
					<div class="panel-body" id="border">
						<div class="panel-heading" align="center">
							<b>Re-Assigned Case</b>
						</div>
						<div class="row scriteria" id="content">
							<div class="col-sm-6 col-md-6">
								<table class="">

									<tr>
										<td><b>Remarks </b></td>
										<td style="padding-left: 10px;"><input type="text"
											style="margin-left: 50px" name="remark" id="remark"
											value="${policylist.getRemark() }"></td>
									</tr>

								</table>
							</div>
							<div class="col-sm-6 col-md-6">
								<table class="">

									<tr>
										<td><b>Reason </b></td>
										<td style="padding-left: 10px;"><textarea id="reason"
												style="margin-left: 60px" name="reason" rows="2"
												class="readonly" readonly cols="50">${policylist.getReason() }</textarea>
										</td>
									</tr>

								</table>
							</div>
						</div>
					</div>
				</div>

				<div class="panel panel-primary">
					<div class="panel-body" id="border">
						<div class="panel-heading" align="center">
							<b>Data Entry</b>
						</div>
						<div class="row scriteria" id="content">
							<div class="col-sm-6 col-md-6">
								<table class="fdetails">

									<tr>
										<td><b>NRE/NRO <span class="starmark">*</span></b></td>
										<td style="padding-left: 10px;"><select name="nrenroind"
											id="nrenroind" onchange="nrenroind()" style="width: 185px">
												<option value="select">---- Select ----</option>
												<option value="NRE" id="nre">NRE</option>
												<option value="NRO" id="nro">NRO</option>
												<option value="webReversal" id="webReversal">Web
													Reversal</option>
												<<option value="without Account" id="withoutAccount">without Account</option>

										</select></td>
										<c:if test="${ currentStatus == 'DE POOL' }">
											<td><button type="button" id="splitPyament"
													name="splitPyament">Split Payment</button></td>
										</c:if>
									</tr>

<!--									<tr>-->
<!--										<td><b>Payment Mode <span class="starmark">*</span></b></td>-->
<!--										<td style="padding-left: 10px;"><select-->
<!--											name="paymentmode" id="paymentmode" style="width: 185px"-->
<!--										>-->
<!--												<option value="select">---- Select ----</option>-->
<!--												 												<option value="NEFT" id="neft">NEFT</option> -->
<!--												 												<option value="Direct Credit" id="directcredit">Direct -->
<!--												 													Credit</option> -->
<!--										</select></td>-->
<!--									</tr>-->

<tr>
    <td><b>Payment Mode <span class="starmark">*</span></b></td>
    <td style="padding-left: 10px;">
        <select name="paymentmode" id="paymentmode"
                onchange="handlePaymentMode()"
                style="width: 185px">

            <option value="select">---- Select ----</option>
<!--            <option value="EFT">EFT</option>-->
<!--            <option value="NEFT">NEFT</option>-->
<!--            <option value="Direct Credit">Direct Credit</option>-->

        </select>
    </td>
</tr>

									<tr>
										<td><b>Account No<span class="starmark">*</span></b></td>
										<td style="padding-left: 10px;"><input type="text"
											class="readonly" readonly id="accountnumber"
											onblur="getmaccountno(this)"
											onkeypress="return IsAlphaNumeric(event)"
											name="Accountnumber"
											value="${policylist.getAccountnumber() }" autocomplete="off"
											> <label id="radiobtnacc"> <input
												type="radio" id="yesAcc" name="accNo" value="Yes"
												style="width: 30px">Yes <input style="width: 30px"
												type="radio" id="noAcc" name="accNo" value="No" checked />No
										</label></td>
									</tr>

									<tr>
										<td><b>V Account No<span class="starmark">*</span></b></td>
										<td style="padding-left: 10px;"><input type="text"
											class="readonly" readonly id="Vaccountnumber"
											name="Vaccountnumber"
											value="${policylist.getAccountnumber() }"
											onkeypress="return IsAlphaNumeric(event)" autocomplete="off"
										    ><label id="radiobtnVacc"><input
												type="radio" id="yesVAcc" name="accVNo" value="Yes"
												style="width: 30px">Yes <input style="width: 30px"
												type="radio" id="noVAcc" name="accVNo" value="No" checked>No</label></td>
									</tr>

									<tr>
										<td><b>IFSC code<span class="starmark">*</span></b></td>
										<td style="padding-left: 10px;"><input type="text"
											class="readonly" readonly name="ifsccode" id="ifscCode"
											onblur="getIfscDetails(this)"
											oninput="this.value=this.value.toUpperCase()"
											onkeypress="getIfscDetails(this)"
											value="${policylist.getIfsccode() }" autocomplete="off"
											><label id="radiobtnifsc"><input
												type="radio" id="yesifsc" name="ifsc" value="Yes"
												style="width: 30px">Yes <input style="width: 30px"
												type="radio" id="noifsc" name="ifsc" value="No" checked>No</label></td>
									</tr>

									<tr>


										<td>Cheque Type :<span class="starmark"></span></td>
										<td style="padding-left: 10px;"><input type="text"
											name="chequeType" value="" id="chequeType"
											onblur="getchequeDetails(this)"
											onkeypress="getchequeDetails(this)" onDrag="return false"
											onDrop="return false" autocomplete="off"></td>
									</tr>

									<tr>
										<td><b>MICR Code </b></td>
										<td style="padding-left: 10px;"><input type="text"
											name="micrcode" id="mmicrCode" onblur="getMicrDetails(this)"
											onkeypress="getMicrDetails(this)" readonly
											value="${policylist.getMicrcode() }" autocomplete="off"
											
											class="readonly"></td>
									</tr>

									<tr>
										<td><b>Merge IFSC code </b></td>
										<td style="padding-left: 10px;"><input type="text"
											name="mergeifsc" id="mergeifsc"
											value="${policylist.getMergeifsc() }" readonly
										
											autocomplete="off" class="readonly"></td>
									</tr>

									<tr>
										<td><b>Bank Name </b></td>
										<td style="padding-left: 10px;"><input type="text"
											name="bankname"  id="bankname" readonly 
											value="${policylist.getBankname() }" class="readonly"></td>
									</tr>

									<tr>
										<td><b>NM Code </b></td>
										<td style="padding-left: 10px;"><input type="text"
											name="nmcode" id="nmcode" 
											value="${policylist.getNmcode() }" class="readonly"><label
											id="radiobtnnm"><input type="radio" id="yesNm"
												name="nmCode" value="Yes" style="width: 30px">Yes <input
												style="width: 30px" type="radio" id="noNm" name="nmCode"
												value="No" checked>No</label></td>
									</tr>

									<tr>
										<td><b>Branch Name </b></td>
										<td style="padding-left: 10px;"><input type="text"
											name="branchname" style="width: 308px" id="branchname"
											readonly  value="${policylist.getBranchname() }"
											class="readonly"></td>
									</tr>

								</table>
							</div>                
							<div class="col-sm-6 col-md-6"> 
								<table class="fdetails">

									<tr>
										<td><b>Assignee Id </b></td>
										<td style="padding-left: 10px;"><input type="text"
											 name="assigneeId" id="assigneeId"
											value="${policylist.getAssigneeId() }"></td>
										<td id="tdnoc">NOC <input type="radio" id="nocyes"
											name="noc" value="Yesnoc">&nbsp;Yes <br> NOC <input
											type="radio" id="nocno" name="noc" value="nonoc">&nbsp;No
										</td>
									</tr>

									<tr id="trloandate">
										<td><b>NOC Date : </b></td>
										<td style="padding-left: 10px;"><input type="text"
											name="landate" class="datepicker1" autocomplete="off"></td>
									</tr>
									<tr id="trlanno">
										<td><b>LAN No </b></td>
										<td style="padding-left: 10px;"><input type="text"
											name="loanno" id="loanno"></td>
									</tr>
									<tr>
										<td><b>Assignee Name </b></td>
										<td style="padding-left: 10px;"><input type="text"
											 style="width: 308px" name="assignname"
											id="assignname" onblur="getAssigneeId(this)"
											value="${policylist.getAssignname() }" autocomplete="off"></td>
									</tr>

									<tr>
										<td><b>Final Amount<span class="starmark">*</span>
										</b></td>
										<td style="padding-left: 10px;"><input type="text"
											value="${policylist.getFinalamt() }" name="finalamt"
											class="readonly" readonly id="finalamt" 
											autocomplete="off"
											
											onblur="checkAmountMismatch()"><label id="radiobtnamt"><input
												type="radio" id="yesAmt" name="finalA" value="Yes"
												style="width: 30px"												
												">Yes<input style="width: 30px"
												type="radio" id="noAmt" name="finalA" value="No" checked												
												">No</label></td>
									</tr>

<!--									<tr>-->
<!--										<td><b>Product Code </b></td>-->
<!--										<td style="padding-left: 10px;"><input type="text"-->
<!--											name="productcode" id="productcode" -->
<!--											class="readonly" readonly-->
<!--											value="${policylist.getProductcode() }" autocomplete="off">-->
<!--											 											<label   											id="radiobtncode"><input type="radio" -->
<!--											 												id="yesproductCode" name="radioProductCode" value="Yes" -->
<!--											 												style="width: 30px">Yes <input style="width: 30px" -->
<!--											 												type="radio" id="noproductCode" name="radioProductCode" -->
<!--											 												value="No" checked>No</label> </td>-->
<!--									</tr>-->

<tr>
    <td><b>Product Code </b></td>
    <td style="padding-left: 10px;">
        <input type="text"
               name="productcode"
               id="productcode"
               value="${policylist.getProductcode()}"
               autocomplete="off">
    </td>
</tr>



<!--									<tr>-->
<!--										<td><b>Payment Reason </b></td>-->
<!--										<td style="padding-left: 10px;"><select-->
<!--											name="paymentreason"  id="paymentreason" style="width: 185px">-->
<!--												<c:forEach var="mode" items="${paymentmode}">-->
<!--													<option value="${mode}">${mode}</option>-->
<!--												</c:forEach>-->


<!--										</select></td>-->
<!--									</tr>-->

<!--<tr>-->
<!--    <td><b>Payment Reason </b></td>-->
<!--    <td style="padding-left: 10px;">-->
<!--        <select name="paymentreason" id="paymentreason" style="width: 185px">-->
<!--            <option value="">Select</option>-->

<!--            <c:forEach var="mode" items="${paymentmode}">-->
<!--                <option value="${mode}">${mode}</option>-->
<!--            </c:forEach>-->
<!--        </select>-->
<!--    </td>-->
<!--</tr>-->
<!--<tr>-->
<!--    <td><b>Payment Reason </b></td>-->
<!--    <td style="padding-left: 10px;">-->

<!--        <select name="paymentreason"-->
<!--                id="paymentreason"-->
<!--                style="width:185px"-->
<!--                onchange="setPaymentReasonValue()">-->

<!--            <option value="">Select</option>-->

<!--            <c:forEach var="mode" items="${paymentmode}">-->
<!--                <option value="${mode}">${mode}</option>-->
<!--            </c:forEach>-->

<!--            <option value="CUSTOM">Type Manually</option>-->

<!--        </select>-->

<!--        <input type="text"-->
<!--               id="paymentreason_input"-->
<!--               name="paymentreason_input"-->
<!--               placeholder="Enter Payment Reason"-->
<!--               style="width:185px; display:none; margin-top:5px;">-->

<!--    </td>-->
<!--</tr>-->

<tr>
    <td><b>Payment Type </b></td>
    <td style="padding-left: 10px;">
        <select name="paymenttype"
                id="paymenttype"
                style="width:185px"
                onchange="handleCustom(this)">

            <option value="select">---- Select ----</option>
            <option value="LP S">LP S</option>
            <option value="LP PS">LP PS</option>
            <option value="LP EO">LP EO</option>
            <option value="LP MU">LP MU</option>
            <option value="LC FR">LC FR</option>
            <option value="LE PL">LE PL</option>
            <option value="LP BR">LP BR</option>
            <option value="CUSTOM">Type Manually</option>
        </select>
    </td>
</tr>

<tr>
    <td><b>Payment Reason </b></td>
    <td style="padding-left: 10px;">
        <select name="paymentreason"
                id="paymentreason"
                style="width:185px"
                onchange="handleCustom(this)">

            <option value="">Select</option>

            <c:forEach var="mode" items="${paymentmode}">
                <option value="${mode}">${mode}</option>
            </c:forEach>

            <option value="CUSTOM">Type Manually</option>
        </select>
    </td>
</tr>

<script>
function handleCustom(selectElement) {
    if(selectElement.value === "CUSTOM") {

        const input = document.createElement("input");
        input.type = "text";
        input.value = "";
        input.style.width = selectElement.style.width;
        input.placeholder = "Type here...";

        // IMPORTANT
        input.name = selectElement.name;

        selectElement.parentNode.replaceChild(input, selectElement);
        input.focus();
    }
}
</script>



<!--									<tr>-->
<!--										<td><b>Payment Type </b></td>-->
<!--										<td style="padding-left: 10px;"><select-->
<!--											name="paymenttype" id="paymenttype" style="width: 185px">-->
<!--												<option value="select">---- Select ----</option>-->
<!--												<option value="LP S" id="lps">LP S</option>-->
<!--												<option value="LP PS" id="lpps">LP PS</option>-->
<!--												<option value="LP EO" id="lpfr">LP EO</option>-->
<!--												<option value="LP MU" id="lpmu">LP MU</option>-->
<!--												<option value="LC FR" id="lccw">LC FR</option>-->
<!--												<option value="LE PL" id="lpfr">LE PL</option>-->
<!--												<option value="LP BR" id="lppl">LP BR</option>-->

<!--										</select></td>-->
<!--									</tr>-->
<!--									<tr>-->
	
<!--	<tr>-->
<!--	    <td><b>Payment Type </b></td>-->
<!--	    <td style="padding-left: 10px;">-->

<!--	        <select name="paymenttype"-->
<!--	                id="paymenttype"-->
<!--	                style="width:185px"-->
<!--	                onchange="setPaymentTypeValue()">-->

<!--	            <option value="select">---- Select ----</option>-->
<!--	            <option value="LP S">LP S</option>-->
<!--	            <option value="LP PS">LP PS</option>-->
<!--	            <option value="LP EO">LP EO</option>-->
<!--	            <option value="LP MU">LP MU</option>-->
<!--	            <option value="LC FR">LC FR</option>-->
<!--	            <option value="LE PL">LE PL</option>-->
<!--	            <option value="LP BR">LP BR</option>-->

<!--	             👇 editable option -->
<!--	            <option value="CUSTOM">Type Manually</option>-->

<!--	        </select>-->

<!--	         👇 hidden textbox -->
<!--	        <input type="text"-->
<!--	               id="paymenttype_input"-->
<!--	               name="paymenttype_input"-->
<!--	               placeholder="Enter Payment Type"-->
<!--	               style="width:185px; display:none; margin-top:5px;">-->

<!--	    </td>-->
<!--	</tr>-->

<!--<tr>-->
<!--    <td><b>Payment Type </b></td>-->
<!--    <td style="padding-left: 10px;">-->
<!--        <select name="paymenttype"-->
<!--                id="paymenttype"-->
<!--                style="width:185px"-->
<!--                onchange="setPaymentTypeValue()">-->

<!--            <option value="select">---- Select ----</option>-->
<!--            <option value="LP S">LP S</option>-->
<!--            <option value="LP PS">LP PS</option>-->
<!--            <option value="LP EO">LP EO</option>-->
<!--            <option value="LP MU">LP MU</option>-->
<!--            <option value="LC FR">LC FR</option>-->
<!--            <option value="LE PL">LE PL</option>-->
<!--            <option value="LP BR">LP BR</option>-->
<!--            <option value="CUSTOM">Type Manually</option>-->
<!--        </select>-->

<!--         hidden textbox -->
<!--        <input type="text"-->
<!--               id="paymenttype_input"-->
<!--               name="paymenttype_input"-->
<!--               placeholder="Enter Payment Type"-->
<!--               style="width:185px; display:none; margin-top:5px;">-->
<!--    </td>-->
<!--</tr>-->

<!--<script>-->
<!--function setPaymentTypeValue() {-->
<!--    const select = document.getElementById("paymenttype");-->
<!--    const input = document.getElementById("paymenttype_input");-->

<!--    if(select.value === "CUSTOM") {-->
<!--        input.style.display = "block";  // textbox show ho jaye-->
<!--        input.focus();                   // cursor textbox me aa jaye-->
<!--    } else {-->
<!--        input.style.display = "none";   // baki options me hide ho jaye-->
<!--    }-->
<!--}-->
<!--</script>-->
										<td><b>Remark </b></td>
										<td style="padding-left: 10px;"><select 
											style="width: 185px" name="remarks" id="remarks"
											onchange="onChangeDisc()">

												<c:if test="${ currentStatus != 'OTHERS POOL'}">
													<option value="Assigne To SRU">---- Select ----</option>
													<option value="Assigned to SRU for requirement"
														id="assignedToSruForRequirement">Assigned to SRU
														for requirement</option>
													<option value="Sent for Re.1 authentication"
														id="sentForRe1Authentication">Sent for Re.1
														authentication</option>
													<option value="Stop Payment" id="stopPayment">Stop
														Payment</option>
													<option value="Unclaim" id="unclaim">Unclaim
														reversal</option>
													<option value="Stale Reversal" id="staleReversal">Stale
														Reversal</option>
													<option value="Assigned to SRU for closure"
														id="assignedToSruForClosure">Assigned to SRU for
														closure</option>

													<option value="sent to stop payment" id="sentToStopPayment">Sent
														to stop payment</option>
													<option value="sent to unclaimed reinstatement"
														id="sentToUnclaimedReinstatement">Sent to
														unclaimed reinstatement</option>
													<option value="Follow up with IPRU" id="followUpWithIpru">Follow
														up with IPRU</option>

													<option value="eft" id="eft">EFT</option>
													<option value="wip" id="wip">WIP</option>
													<option value="sendtorepat" id="sendtorepat">Send
														to repat</option>

													<option value="otherRemarks" id="otherRemarks">Others</option>

												</c:if>

												<c:if test="${ currentStatus == 'OTHERS POOL' }">
													<option value="Assigne To SRU">---- Select ----</option>
													<option value="Assigne To SRU" id="process">Process</option>
												</c:if>

										</select></td>
									</tr>

									<tr>
										<td><b>Bank Proof <span class="starmark">*</span></b></td>
										<td style="padding-left: 10px;"><select name="bankproof"
											id="bankproof" style="width: 185px" >
												<option value="select">---- Select ----</option>
												<option value="Cheque Copy" id="cheqcopy">Cheque
													Copy</option>
												<option value="Passbook" id="passbook">Passbook</option>
												<option value="Bank Statement" id="bankstatement">Bank
													Statement</option>
												<option value="Pay in Account" id="bankstatement">Pay
													in Account</option>
												<option value="Pay out Account" id="bankstatement">Pay
													out Account</option>
										</select></td>
									</tr>

									<!-- 										<tr> -->
									<!-- 										<td><b>Notes by Assignee </b></td> -->
									<!-- 										<td style="padding-left: 10px;"><input type="text" -->
									<!-- 											name="notesbyAssignee" id="notesbyAssignee" readonly -->
									<%-- 											value="${policylist.getNotesbyAssignee() }" autocomplete="off" --%>
									<!-- 											class="readonly"></td> -->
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
<!--							<div class="col-sm-4 col-md-4">-->
<!--								<table class="fdetails">-->
<!--									<tr id="trlocation">-->
<!--										<td><b>Location</b></td>-->
<!--										<td style="padding-left: 10px;"><input type="text"-->
<!--											name="location" style="width: 308px" id="location"-->
<!--											tabindex=-1 onblur="fetchlocation()" autocomplete="off"></td>-->
<!--									</tr>-->
<!--									<tr id="trgrpname">-->
<!--										<td><b>Assignee Group</b></td>-->
<!--										<td style="padding-left: 10px;"><input type="text"-->
<!--											name="groupname" style="width: 308px" id="groupname" readonly-->
<!--											tabindex=-1 class="readonly"></td>-->
<!--									</tr>-->
<!--									<tr id="trassignee">-->
<!--										<td><b>Assignee</b></td>-->
<!--										<td style="padding-left: 10px;"><input type="text"-->
<!--											name="assignee" style="width: 308px" id="assigne" readonly-->
<!--											tabindex=-1 class="readonly"></td>-->
<!--									</tr>-->
<!--									<tr id="trsubgrp">-->
<!--										<td><b>Sub Group</b></td>-->
<!--										<td style="padding-left: 10px;"><input type="text"-->
<!--											name="subgroup" style="width: 308px" id="subgroup" readonly-->
<!--											tabindex=-1 class="readonly"></td>-->
<!--									</tr>-->
<!--								</table>-->
<!--							</div>-->
						</div>
					</div>
				</div>

				<div class="panel panel-primary" id="divOtherRemarks">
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
											name="remarkby" class="readonly"></td>
									</tr>

									<tr>
										<td><b>Remarks </b></td>
										<td class="oremark" style="padding-left: 10px;"><input
											type="text" readonly name="remarkstatus" id="statusCase"
											value="Process" class="readonly"></td>
									</tr>

								</table>
							</div>
							<div class="col-sm-6 col-md-6">
								<table class="">
									<tr>
										<td><b>Remark Date </b></td>
										<td class="oremark" style="padding-left: 10px;"><input
											type="text" readonly name="remarkdate" id="remarkDate"
											class="readonly" value="${currentdate}"></td>
									</tr>

									<tr>
										<td><b>Reference </b></td>
										<td class="oremark" style="padding-left: 10px;"><input
											type="text" name="reference" autocomplete="off"></td>
									</tr>

									<tr id="trId">
										<td style="padding-left: 10px; margin-top: 5px;"><input
											type="hidden" value="${policylist.getId() }" name="trid"
											id="id" class="readonly" readonly></td>
									</tr>

								</table>

							</div>
						</div>
					</div>
				</div>

				<div id="show1">
					<dialog id="myFirstDialog1"> <img id="close"
						src="../image/3.png" onclick="dialogbox1_hide()"> <label><b>Transaction
							No.</b></label> <input type="text" id="transactionno" name="transactionno"
						autocomplete="off"> </dialog>

				</div>


				<div id="show2">
					<dialog id="myFirstDialog2"> <img id="close"
						src="../image/3.png" onclick="dialogbox2_hide()"> <label><b>PRN
							No.</b></label> <input type="text" id="prnno" name="prnno" autocomplete="off">
					</dialog>

				</div>

				<div id="show3">
					<dialog id="myFirstDialog3"> <img id="close"
						src="../image/3.png" onclick="dialogbox3_hide()"> <label><b>Other
							Remarks :</b></label> <input type="text" id="otherRemarks"
						name="otherRemarks" autocomplete="off"> </dialog>

				</div>


				<div align="center">
					<button type="submit" class="save savedata" id="save" name="submit"
						value="Save and Next">Save and Next</button>

					<button type="submit" class="back backdata" id="back" name="back"
						formmethod="post" formaction="../SruProcess/backSru">Back</button>

					<button type="submit" class="back backdata" id="back" name="backh"
						formmethod="post" formaction="../SruProcess/backSruhome">Home</button>

				</div>
			</c:forEach>
		</form>



		<div id="xyz">
			<div id="popupContact1">
				<!-- 				<form id="cvform" name="form"> -->
				<form action="../SruProcess/savesplitpooja" id="cvform"
					method="post" name="form">
					<input type="hidden" name="status" id="status" value="${ status }">

					<img id="close1" src="../image/3.png" onclick="div_hide()">
					<c:forEach var="policylist" items="${ policylist }">
						<h2>Split Payment</h2>
						<hr>
						<div class="panel panel-primary">

							<input type="hidden" name="id" id="id" class="readonly"
								value="${policylist.getId() }">


							<div class="panel-body" id="border">
								<div class="panel-heading" align="center">
									<b>Data Entry</b>
								</div>
								<div class="row scriteria" id="content">
									<div class="col-sm-6 col-md-6">
										<table>

											<tr>
												<td><b>Policy no </b></td>
												<td style="padding-left: 10px;"><input type="text"
													name="policyno" id="policyno" class="readonly"
													value="${policylist.getPolicyno() }" readonly></td>
											</tr>


											<tr>
												<td><b>NRE/NRO <span class="starmark">*</span></b></td>
												<td style="padding-left: 10px;"><select
													name="splitNreNro" id="splitNreNro" onchange="nrenroind()"
													style="width: 200px; height: 35px">
														<option value="select">---- Select ----</option>
														<option value="NRE" id="nre">NRE</option>
														<option value="NRO" id="nro">NRO</option>
														<option value="webReversal" id="webReversal">Web
															Reversal</option>
														<option value="without Account" id="without Account">without Account</option>
	
												</select></td>
											</tr>

											<tr>
												<td><b>Payment Mode <span class="starmark">*</span></b></td>
												<td style="padding-left: 10px;"><select
													name="splitPaymentMode" id="splitPaymentMode"
													style="width: 200px; height: 35px">
														<option value="select">---- Select ----</option>
												</select></td>
											</tr>

											<tr>
												<td><b>Account No<span class="starmark">*</span></b></td>
												<td style="padding-left: 10px;"><input type="text"
													id="splitAccNo" name="accountnumber" onDrag="return false"
													onDrop="return false" autocomplete="off">
													<label id="radiobtnacc"> <input type="radio"
														id="yesAccSplit" name="accNo" value="Yes"
														style="width: 30px">Yes <input style="width: 30px"
														type="radio" id="noAccSplit" name="accNo" value="No"
														checked />No
												</label></td>
											</tr>

											<tr>
												<td><b>V Account No<span class="starmark">*</span></b></td>
												<td style="padding-left: 10px;"><input type="text"
													id="splitVAccNo" name="splitVAccNo"
													onkeypress="return IsAlphaNumeric(event)"
													onDrag="return false" onDrop="return false"
													autocomplete="off"></td>
											</tr>

											<tr>
												<td><b>IFSC code<span class="starmark">*</span></b></td>
												<td style="padding-left: 10px;"><input type="text"
													name="splitIfscCode" id="splitIfscCode"
													onblur="getsplitIfscCode(this)"
													onkeypress="getIfscDetails(this)" onDrag="return false"
													onDrop="return false" autocomplete="off"></td>
											</tr>

											<tr>


<!--												<td>Cheque Type :<span class="starmark"></span></td>-->
<!--												<td><input type="text" name="chequetype" value=""-->
<!--													id="chequeType" onblur="getchequeDetails(this)"-->
<!--													onkeypress="getchequeDetails(this)" onDrag="return false"-->
<!--													onDrop="return false" autocomplete="off"></td>-->
<!--											</tr>-->
<td>Cheque Type :<span class="starmark"></span></td>
<td>
<!--    <input type="text"-->
<!--           name="chequetype"-->
<!--		   id="splitChequeType"-->
<!--           autocomplete="off"-->
<!--           onblur="getNmCodeByChequeType(this.value);"-->
<!--           onkeypress="getchequeDetails(this)"-->
<!--           onDrag="return false"-->
<!--           onDrop="return false">-->
<!--<input type="text"-->
<!--       id="chequeType"-->
<!--       onblur="getNmCode(this.value)">-->

<input type="text"
       id="splitChequeType"
       name="chequeType"
       autocomplete="off"
       onkeyup="getNmCode(this.value)"
       onDrag="return false"
       onDrop="return false">



</td>


												



											<tr>
												<td><b>Merge IFSC code </b></td>
												<td style="padding-left: 10px;"><input type="text"
													name="splitMergeIfsc" id="splitMergeIfsc"
													onDrag="return false" onDrop="return false" readonly
													autocomplete="off" class="readonly"></td>
											</tr>

											<tr>
												<td><b>NM Code </b></td>
												<td style="padding-left: 10px;"><input type="text"
													name="splitNmCode" id="splitNmCode" readonly 
													onDrag="return false" onDrop="return false"
													class="readonly"></td>
											</tr>

											<tr>
												<td><b>MICR Code </b></td>
												<td style="padding-left: 10px;"><input type="text"
													name="splitMicrCode" id="splitMicrCode"
													onblur="getMicrDetails(this)"
													onkeypress="getMicrDetails(this)" readonly
													onDrag="return false" autocomplete="off"
													onDrop="return false" class="readonly"></td>
											</tr>

										</table>
									</div>
									<div class="col-sm-6 col-md-6">
										<table>

											<tr>
												<td><b>Call Id </b></td>
												<td style="padding-left: 10px;"><input type="text"
													name="callid" id="callid"
													value="${policylist.getCallid() }" class="readonly"
													readonly></td>
											</tr>


											<tr>
												<td><b>Bank Name </b></td>
												<td style="padding-left: 10px;"><input type="text"
													name="splitBankName" id="splitBankName" readonly
													 onDrag="return false" onDrop="return false"
													class="readonly"></td>
											</tr>

											<tr>
												<td><b>Branch Name </b></td>
												<td style="padding-left: 10px;"><input type="text"
													name="splitBranchName" style="width: 308px"
													id="splitBranchName" readonly 
													onDrag="return false" onDrop="return false"
													class="readonly"></td>
											</tr>

											<tr>
												<td><b>Final Amount<span class="starmark">*</span>
												</b></td>
												<td style="padding-left: 10px;"><input type="text"
													name="splitFinalAmt" id="splitFinalAmt" 
													onDrag="return false" onDrop="return false"
													autocomplete="off"></td>
											</tr>

											<tr>
												<td><b>Product Code<span class="starmark">*</span>
												</b></td>
												<td style="padding-left: 10px;"><input type="text"
													value="${policylist.getProductcode() }"
													name="splitProductCode" id="splitProductCode"
													onDrag="return false" onDrop="return false"
													autocomplete="off"></td>
											</tr>

<!--											<tr>-->
<!--												<td><b>Payment Reason<span class="starmark">*</span>-->
<!--												</b></td>-->
<!--												<td style="padding-left: 10px;"><input type="text"-->
<!--													name="splitPaymentReason" id="splitPaymentReason"-->
<!--													 onDrag="return false" onDrop="return false"-->
<!--													autocomplete="off"></td>-->
<!--											</tr>-->

<tr>
    <td>
        <b>Payment Reason <span class="starmark">*</span></b>
    </td>

    <td style="padding-left: 10px;">
        <select name="splitPaymentReason"
                id="splitPaymentReason"
                style="width:320px; height:40px; font-size:16px; padding:5px;">

            <option value="">Select</option>

            <c:forEach var="mode" items="${paymentmode}">
                <option value="${mode}">${mode}</option>
            </c:forEach>

        </select>
    </td>
</tr>

<!--											<tr>-->
<!--												<td><b>Payment Type<span class="starmark">*</span>-->
<!--												</b></td>-->
<!--												<td style="padding-left: 10px;"><input type="text"-->
<!--													name="splitPaymentType" id="splitPaymentType" -->
<!--													onDrag="return false" onDrop="return false"-->
<!--													autocomplete="off"></td>-->
<!--											</tr>-->

<tr>
    <td>
        <b>Payment Type <span class="starmark">*</span></b>
    </td>

    <td style="padding-left: 10px;">
        <select name="splitPaymentType" id="splitPaymentType"
                style="width:250px; height:30px; font-size:14px;">
            <option value="select">---- Select ----</option>
            <option value="LP S">LP S</option>
            <option value="LP PS">LP PS</option>
            <option value="LP EO">LP EO</option>
            <option value="LP MU">LP MU</option>
            <option value="LC FR">LC FR</option>
            <option value="LE PL">LE PL</option>
            <option value="LP BR">LP BR</option>
        </select>
    </td>
</tr>

											<tr>
												<td><b>Remark </b></td>
												<td style="padding-left: 10px;"><select
													style="width: 200px; height: 35px" name="splitRemarks"
													id="splitRemarks" onchange="onChangeSplitDisc()">
														<option value="Assigne To SRU">---- Select ----</option>

														<option value="Assigned to SRU for requirement"
															id="assignedToSruForRequirement">Assigned to SRU
															for requirement</option>

														<option value="Sent for Re.1 authentication"
															id="sentForRe1Authentication">Sent for Re.1
															authentication</option>
														<option value="Stop Payment" id="stopPayment">Stop
															Payment</option>
														<option value="Unclaim" id="unclaim">Unclaim
															reversal</option>
														<option value="Stale Reversal" id="staleReversal">Stale
															Reversal</option>
														<option value="Assigned to SRU for closure"
															id="assignedToSruForClosure">Assigned to SRU for
															closure</option>

														<option value="sent to stop payment"
															id="sentToStopPayment">Sent to stop payment</option>
														<option value="sent to unclaimed reinstatement"
															id="sentToUnclaimedReinstatement">Sent to
															unclaimed reinstatement</option>
														<option value="Follow up with IPRU" id="followUpWithIpru">Follow
															up with IPRU</option>

														<option value="eft" id="eft">EFT</option>
														<option value="wip" id="wip">WIP</option>
														<option value="sendtorepat" id="sendtorepat">Send
															to repat</option>

														<option value="splitotherRemarks" id="splitotherRemarks">Others</option>


												</select></td>
											</tr>

											<tr>
												<td><b>Bank Proof </b></td>
												<td style="padding-left: 10px;"><select
													name="splitBankProof" id="splitBankProof"
													style="width: 200px; height: 35px">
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
										<br> <label id="discrepancyraised"><b>Discrepancy
												Raised</b></label> <select id="splitSelectChoice">
											<option value="yes">Yes</option>
											<option value="no" selected>No</option>
										</select> <br> <br> <label id="splitlablediscripancy"><b>Discrepancy
												Reason</b></label> <select name="splitdiscripancytag"
											id="splitdiscripancytag" style="width: 250px; height: 25px">
											<option value="">----select Discrepancy----</option>
											<c:forEach var="displaydata" items="${displaydata }">
												<option value="${displaydata}">${displaydata}</option>
											</c:forEach>
										</select> <br> <br>

										<lable id="splitothersreason"> <b>Other Reason</b></lable>
										&nbsp;&nbsp;<input type="checkbox" id="splitothers"
											name="splitothers" class="largerCheckbox">&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;
										<input type="text" name="splitadddiscr" id="splitadddiscr"
											autocomplete="off" style="width: 650px;"> <br> <br>


									</div>
									<div class="col-sm-4 col-md-4">
										<table class="fdetails">
											<tr id="splitTrlocation">
												<td><b>Location</b></td>
												<td style="padding-left: 10px;"><input type="text"
													name="splitlocation" style="width: 308px"
													id="splitlocation" tabindex=-1 onblur="fetchlocation1()"
													autocomplete="off"></td>
											</tr>
											<tr id="splitTrgrpname">
												<td><b>Assignee Group</b></td>
												<td style="padding-left: 10px;"><input type="text"
													name="splitgroupname" style="width: 308px"
													id="splitgroupname" readonly tabindex=-1 class="readonly"></td>
											</tr>
											<tr id="splitTrassignee">
												<td><b>Assignee</b></td>
												<td style="padding-left: 10px;"><input type="text"
													name="splitassignee" style="width: 308px"
													id="splitassignee" readonly tabindex=-1 class="readonly"></td>
											</tr>
											<tr id="splitTrsubgrp">
												<td><b>Sub Group</b></td>
												<td style="padding-left: 10px;"><input type="text"
													name="splitsubgroup" style="width: 308px"
													id="splitsubgroup" readonly tabindex=-1 class="readonly"></td>
											</tr>
										</table>
									</div>
								</div>
							</div>
						</div>
						<div id="show4">
							<dialog id="myFirstDialog4"> <img id="close"
								src="../image/3.png" onclick="dialogbox4_hide()"> <label><b>Transaction
									No.</b></label> <input type="text" id="splitTransactionNo"
								name="splitTransactionNo" autocomplete="off"> </dialog>

						</div>


						<div id="show5">
							<dialog id="myFirstDialog5"> <img id="close"
								src="../image/3.png" onclick="dialogbox5_hide()"> <label><b>PRN
									No.</b></label> <input type="text" id="splitPrnNO" name="splitPrnNO"
								autocomplete="off"> </dialog>

						</div>

						<div id="show6">
							<dialog id="myFirstDialog6"> <img id="close"
								src="../image/3.png" onclick="dialogbox6_hide()"> <label><b>Other
									Remarks :</b></label> <input type="text" id="SplitotherRemarks"
								name="SplitotherRemarks" autocomplete="off"> </dialog>

						</div>
						<hr>


						<center>
							<button class="buttonclass" id="vsavebtn" name="submit"
								value="Save">Save</button>
						</center>
					</c:forEach>
				</form>
			</div>
		</div>


	</div>
	<script>
		
		$(document).ready(function () {

		    // 🔒 Split popup account no hide
		    $("#splitAccNo").attr("type", "password");
<!--		    $("#splitVAccNo").attr("type", "password");-->

		});
		
		
	function checkAmountMismatch() {

	    var suspenseAmt = $("#suspenseamt").val();
	    var finalAmt    = $("#finalamt").val();

	    if (suspenseAmt === "" || finalAmt === "") {
	        return;
	    }

	    suspenseAmt = parseFloat(suspenseAmt);
	    finalAmt    = parseFloat(finalAmt);

	    if (suspenseAmt !== finalAmt) {
			
			$("#suspenseamt").addClass("amount-red");
			$("#finalamt").addClass("amount-red");			
			
	        $.confirm({
	            title: 'Error!',
	            content: 'Suspense Amount and Final Amount mismatch',
	            buttons: {
	                OK: function () {}
	            }
	        });
	    }
	}
	

	   
	
	var paymentReason = $("#paymentreason").val();

	if (paymentReason === "") {
	    $.confirm({
	        title: 'Error!',
	        content: 'Please select Payment Reason',
	        buttons: {
	            OK: function () {
	                $("#paymentreason").focus();
	            }
	        }
	    });
	    return false;
	}
	
	if ($("#remarks").val() === "Assigne To SRU") {
	       $.confirm({
	           title: 'Error!',
	           content: 'Please select Remark',
	           buttons: {
	               OK: function () {
	                   $("#remarks").focus();
	               }
	           }
	       });
	       return false;
	   }
	   
	   // 🔥 Bank Proof validation
<!--	   	   // ✅ Bank Proof validation (EFT ke liye skip)
	   if ($("#statusCase").val() == 'Process' &&
	       $("#paymentmode").val() !== "A" &&   // A = EFT (tumhare code me)
	       $("#bankproof").val() == "select") {

	       $.confirm({
	           title: 'Error !',
	           content: 'Please Select Bank Proof',
	           buttons: {
	               OK: function () { return true; }
	           }
	       });  

	       return false;
	   }
function getNmCode(chequeType) {

    if (chequeType == "") return;

    $.ajax({
        url: "getNmCodeByChequeType",
        type: "GET",
        data: { chequeType: chequeType },
        success: function (res) {
            $("#splitNmCode").val(res);
        },
        error: function () {
            alert("NM Code nahi mila");
        }
    });
}



</script>
<script>
function setPaymentReasonValue() {

    var dropdown = document.getElementById("paymentreason");
    var input = document.getElementById("paymentreason_input");

    if (dropdown.value === "CUSTOM") {
        dropdown.style.display = "none";
        input.style.display = "block";
        input.focus();
    }
}
</script>

<script>
function setPaymentTypeValue() {

    var dropdown = document.getElementById("paymenttype");
    var input = document.getElementById("paymenttype_input");

    if (dropdown.value === "CUSTOM") {
        dropdown.style.display = "none";
        input.style.display = "block";
        input.focus();
    }
}


<!--function nrenroind() {-->

<!--    // normal dropdown value-->
<!--    var mainVal = $("#nrenroind").val();-->

<!--    // split dropdown value (agar page me hai to hi)-->
<!--    var splitVal = $("#splitNreNro").val();-->

<!--    // agar kisi me bhi "without Account"-->
<!--    if (mainVal === "without Account" || splitVal === "without Account") {-->

<!--        // MAIN form fields-->
<!--        $("#accountnumber").val("").prop("readonly", true);-->
<!--        $("#Vaccountnumber").val("").prop("readonly", true);-->
<!--        $("#ifscCode").val("").prop("readonly", true);-->

<!--        // SPLIT form fields (agar exist kare)-->
<!--        $("#splitAccNo").val("").prop("readonly", true);-->
<!--        $("#splitVAccNo").val("").prop("readonly", true);-->
<!--        $("#splitIfscCode").val("").prop("readonly", true);-->

<!--        // radio auto NO-->
<!--        $("#noAcc").prop("checked", true);-->
<!--        $("#noVAcc").prop("checked", true);-->
<!--        $("#noifsc").prop("checked", true);-->
<!--        $("#noAccSplit").prop("checked", true);-->

<!--        // validation skip flag-->
<!--        $("#accountnumber").attr("data-skip", "true");-->

<!--    } -->
<!--    else {-->

<!--        // enable again-->
<!--        $("#accountnumber").prop("readonly", false);-->
<!--        $("#Vaccountnumber").prop("readonly", false);-->
<!--        $("#ifscCode").prop("readonly", false);-->

<!--        $("#splitAccNo").prop("readonly", false);-->
<!--        $("#splitVAccNo").prop("readonly", false);-->
<!--        $("#splitIfscCode").prop("readonly", false);-->

<!--        // remove skip flag-->
<!--        $("#accountnumber").removeAttr("data-skip");-->
<!--    }-->
<!--}-->




// NRE / NRO change function
function nrenroind() {

    var val = $("#nrenroind").val();

    if (val === "without Account") {

        // sab fields disable
        $("#policyForm").find("input, select, textarea").prop("disabled", true);

        // NRE dropdown enable rehna chahiye
        $("#nrenroind").prop("disabled", false);

    } else {

        // sab wapas enable
        $("#policyForm").find("input, select, textarea").prop("disabled", false);
    }
}
$("#policyForm").submit(function () {

    var nrenro = $("#nrenroind").val();

    // 🔴 Agar WITHOUT ACCOUNT select hai to koi validation nahi
    if (nrenro === "without Account") {
        return true;
    }

    // Product Code validation
    var productCode = $("#productcode").val().trim();

    if (productCode === "") {
        $.confirm({
            title: 'Error!',
            content: 'Please fill Product Code',
            buttons: {
                OK: function () {
                    $("#productcode").focus();
                }
            }
        });
        return false;
    }

    // Payment Reason validation
    var paymentReason = $("#paymentreason").val();

    if (paymentReason === "") {
        $.confirm({
            title: 'Error!',
            content: 'Please select Payment Reason',
            buttons: {
                OK: function () {
                    $("#paymentreason").focus();
                }
            }
        });
        return false;
    }

    // Remark validation
    if ($("#remarks").val() === "Assigne To SRU") {
        $.confirm({
            title: 'Error!',
            content: 'Please select Remark',
            buttons: {
                OK: function () {
                    $("#remarks").focus();
                }
            }
        });
        return false;
    }

    // Bank Proof validation
    if ($("#statusCase").val() == 'Process' &&
        $("#paymentmode").val() !== "A" &&
        $("#bankproof").val() == "select") {

        $.confirm({
            title: 'Error!',
            content: 'Please Select Bank Proof'
        });

        return false;
    }

});

</script>
</script>

</body>
</html>


</body>
</html>