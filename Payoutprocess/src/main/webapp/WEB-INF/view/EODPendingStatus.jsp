<%@ page language="java" contentType="text/html; charset=UTF-8"
pageEncoding="UTF-8"%>
<%@ page import="java.time.LocalDate" %>
<%@ page import="java.time.format.DateTimeFormatter" %>

<!DOCTYPE html>

<html>
<head>
<meta charset="UTF-8">
<title>EOD Pending Status</title>

<style>

body{
    font-family: Arial, sans-serif;
    margin:20px;
}

.report-table{
    width:100%;
    border-collapse:collapse;
    table-layout:fixed;
}

.report-table th{
    background:#002060;
    color:white;
    border:1px solid #000;
    padding:8px;
    text-align:center;
    font-weight:bold;
}

.report-table td{
    border:1px solid #000;
    padding:8px;
    text-align:center;
    vertical-align:middle;
}

.data-row td{
    background:#ffff00;
    color:#000;
}

.count-input{
    width:100%;
    border:none;
    outline:none;
    text-align:center;
    font-size:14px;
    background:transparent;
    font-weight:bold;
}

.count-input:focus{
    background:#ffffff;
}

.grand-total td{
    background:#002060;
    color:white;
    font-weight:bold;
}

.btn-section{
    margin-top:15px;
    text-align:right;
}

.btn-save{
    background:#002060;
    color:white;
    border:none;
    padding:10px 20px;
    cursor:pointer;
    border-radius:4px;
    font-weight:bold;
}

.btn-save:hover{
    background:#003a99;
}

.owner-table{
    width:100%;
    border-collapse:collapse;
    margin-top:25px;
}

.owner-table th{
    background:#002060;
    color:white;
    border:1px solid #000;
    padding:5px;
    text-align:center;
}

.owner-table td{
    border:1px solid #000;
    padding:4px;
}

.yellow-row td{
    background:#ffff00;
    font-weight:bold;
}

.green-row2 td{
    background:#a9d08e;
}

.blue-total td{
    background:#002060;
    color:white;
    font-weight:bold;
}

.owner-input{
    width:100%;
    border:none;
    outline:none;
    background:transparent;
    text-align:center;
    font-weight:bold;
    color:black;
}

.blue-total .owner-input{
    color:white;
}
.reason-input{
    width:100%;
    border:none;
    outline:none;
    background:transparent;
}

.report-table{
    width:100%;
    border-collapse:collapse;
    table-layout:fixed;
    margin-top:30px;
}

.owner-table{
    width:100%;
    border-collapse:collapse;
    margin-bottom:30px;
}

</style>


</head>
<body>

<form action="${pageContext.request.contextPath}/SummaryExport/saveEODPendingStatus"
      method="post">
	  
	  <input type="hidden" name="rddTotal" id="hiddenRddTotal">
	  <input type="hidden" name="pendingEodTotal" id="hiddenPendingEodTotal">


<table class="owner-table">

    <tr>
        <th style="width:50%">Owner / Reason's</th>
        <th>0 - Days</th>
        <th>1 - 3 Days</th>
        <th>> 3 Days</th>
        <th>Total</th>
    </tr>

	<tr class="yellow-row" id="ipruRow">
	    <td><b>IPRU (A)</b></td>
	    <td><input type="text" class="owner-input" value="0" onkeyup="calculateGrandTotal()" onchange="calculateGrandTotal()"></td>
	    <td><input type="text" class="owner-input" value="0" onkeyup="calculateGrandTotal()" onchange="calculateGrandTotal()"></td>
	    <td><input type="text" class="owner-input" value="0" onkeyup="calculateGrandTotal()" onchange="calculateGrandTotal()"></td>
		<td><input type="text" id="ipruTotal" readonly></td> 
		</tr>  
		<tr id="stopPaymentRow">
		    <td>
		        <input type="text"
		               class="reason-input"
		               value="Send for Stop payment / Unclaimed (PENDING)">
		    </td>

		    <td><input type="text" class="owner-input" value="0"
		        onkeyup="calculateGrandTotal()" onchange="calculateGrandTotal()"></td>

		    <td><input type="text" class="owner-input" value="0"
		        onkeyup="calculateGrandTotal()" onchange="calculateGrandTotal()"></td>

		    <td><input type="text" class="owner-input" value="0"
		        onkeyup="calculateGrandTotal()" onchange="calculateGrandTotal()"></td>

		    <td><input type="text" id="stopPaymentTotal" readonly></td>
		</tr>
	<tr class="yellow-row" id="prodataRow">
	    <td><b>PRODATA (B)</b></td>
	    <td><input type="text" class="owner-input" value="0" onkeyup="calculateGrandTotal()" onchange="calculateGrandTotal()"></td>
	    <td><input type="text" class="owner-input" value="0" onkeyup="calculateGrandTotal()" onchange="calculateGrandTotal()"></td>
	    <td><input type="text" class="owner-input" value="0" onkeyup="calculateGrandTotal()" onchange="calculateGrandTotal()"></td>
		<td><input type="text" id="prodataTotal" readonly></td>
		</tr>
		<tr id="callClosedRow">
		    <td>
		        <input type="text"
		               class="reason-input"
		               value="Call Closed">
		    </td>

		    <td><input type="text" class="owner-input" value="0"
		        onkeyup="calculateGrandTotal()" onchange="calculateGrandTotal()"></td>

		    <td><input type="text" class="owner-input" value="0"
		        onkeyup="calculateGrandTotal()" onchange="calculateGrandTotal()"></td>

		    <td><input type="text" class="owner-input" value="0"
		        onkeyup="calculateGrandTotal()" onchange="calculateGrandTotal()"></td>

		    <td><input type="text" id="callClosedTotal" readonly></td>
		</tr>
		<tr id="confirmedRow">
		    <td>
		        <input type="text"
		               class="reason-input"
		               value="Confirmed to Branch">
		    </td>

		    <td><input type="text" class="owner-input" value="0"
		        onkeyup="calculateGrandTotal()" onchange="calculateGrandTotal()"></td>

		    <td><input type="text" class="owner-input" value="0"
		        onkeyup="calculateGrandTotal()" onchange="calculateGrandTotal()"></td>

		    <td><input type="text" class="owner-input" value="0"
		        onkeyup="calculateGrandTotal()" onchange="calculateGrandTotal()"></td>

		    <td><input type="text" id="confirmedTotal" readonly></td>
		</tr>
		<tr class="green-row2" id="underProcessRow">
		    <td>
		        <input type="text"
		               class="reason-input"
		               value="Under Processing (PENDING)">
		    </td>

		    <td><input type="text" class="owner-input" value="0"
		        onkeyup="calculateGrandTotal()" onchange="calculateGrandTotal()"></td>

		    <td><input type="text" class="owner-input" value="0"
		        onkeyup="calculateGrandTotal()" onchange="calculateGrandTotal()"></td>

		    <td><input type="text" class="owner-input" value="0"
		        onkeyup="calculateGrandTotal()" onchange="calculateGrandTotal()"></td>

		    <td><input type="text" id="underProcessTotal" readonly></td>
		</tr>

	<tr class="blue-total" id="grandTotalRow">
	    <td><b>Grand Total (A+B)</b></td>
	    <td><input type="text" class="owner-input" readonly></td>
	    <td><input type="text" class="owner-input" readonly></td>
	    <td><input type="text" class="owner-input" readonly></td>
	    <td><input type="text" class="owner-input" readonly></td>
	</tr>
</table>







<table class="report-table">


	<tr>
	    <th colspan="5">
	        EOD PENDING STATUS AS OF
	        <%
	            LocalDate yesterday = LocalDate.now().minusDays(1);
	            DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd MMM, yyyy");
	            out.print(yesterday.format(formatter));
	        %>
	    </th>
	</tr>

	<tr class="data-row" id="ipruDataRow">
	    <td><b>IPRU</b></td>

	    <td><input type="number" class="count-input" value="0"
	        onkeyup="calculateTotal()" onchange="calculateTotal()"></td>

	    <td><input type="number" class="count-input" value="0"
	        onkeyup="calculateTotal()" onchange="calculateTotal()"></td>

	    <td><input type="number" class="count-input" value="0"
	        onkeyup="calculateTotal()" onchange="calculateTotal()"></td>

	    <td>
	        <input type="number" class="count-input" id="ipruEod" readonly>
	    </td>
	</tr>

	<tr class="data-row" id="prodataDataRow">
	    <td><b>PRODATA</b></td>

	    <td><input type="number" class="count-input" value="0"
	        onkeyup="calculateTotal()" onchange="calculateTotal()"></td>

	    <td><input type="number" class="count-input" value="0"
	        onkeyup="calculateTotal()" onchange="calculateTotal()"></td>

	    <td><input type="number" class="count-input" value="0"
	        onkeyup="calculateTotal()" onchange="calculateTotal()"></td>

	    <td>
	        <input type="number" class="count-input" id="prodataEod" readonly>
	    </td>
	</tr>

	<tr class="grand-total">
	    <td>Total Request</td>
	    <td id="bodTotal">0</td>
	    <td id="rddTotal">0</td>
	    <td id="mailTotal">0</td>
	    <td id="eodTotal">0</td>
	</tr>

</table>

<div class="btn-section">
    <button type="submit" class="btn-save">
        Save Changes
    </button>
</div>

</form>

<script>
	function calculateTotal(){

	    // IPRU
	    let ipruInputs =
	        document.querySelectorAll("#ipruDataRow .count-input");

	    let ipruBod  = parseInt(ipruInputs[0].value) || 0;
	    let ipruRdd  = parseInt(ipruInputs[1].value) || 0;
	    let ipruMail = parseInt(ipruInputs[2].value) || 0;

	    let ipruEod = ipruBod + ipruRdd - ipruMail;

	    document.getElementById("ipruEod").value = ipruEod;


	    // PRODATA
	    let prodataInputs =
	        document.querySelectorAll("#prodataDataRow .count-input");

	    let prodataBod  = parseInt(prodataInputs[0].value) || 0;
	    let prodataRdd  = parseInt(prodataInputs[1].value) || 0;
	    let prodataMail = parseInt(prodataInputs[2].value) || 0;

	    let prodataEod = prodataBod + prodataRdd - prodataMail;

	    document.getElementById("prodataEod").value = prodataEod;


	    // Grand Total Row
	    document.getElementById("bodTotal").innerHTML =
	        ipruBod + prodataBod;

	    document.getElementById("rddTotal").innerHTML =
	        ipruRdd + prodataRdd;

	    document.getElementById("mailTotal").innerHTML =
	        ipruMail + prodataMail;

	    document.getElementById("eodTotal").innerHTML =
	        ipruEod + prodataEod;


	    document.getElementById("hiddenRddTotal").value =
	        ipruRdd + prodataRdd;

	    document.getElementById("hiddenPendingEodTotal").value =
	        ipruEod + prodataEod;
	}


function calculateGrandTotal(){

    let ipruInputs = document.querySelectorAll("#ipruRow .owner-input");
    let prodataInputs = document.querySelectorAll("#prodataRow .owner-input");
    let totalInputs = document.querySelectorAll("#grandTotalRow .owner-input");

    // IPRU Total
    let ipruTotal =
        getValue(ipruInputs[0].value) +
        getValue(ipruInputs[1].value) +
        getValue(ipruInputs[2].value);

    document.getElementById("ipruTotal").value = ipruTotal;

    // PRODATA Total
    let prodataTotal =
        getValue(prodataInputs[0].value) +
        getValue(prodataInputs[1].value) +
        getValue(prodataInputs[2].value);

    document.getElementById("prodataTotal").value = prodataTotal;

    // Grand Total (A+B)
    totalInputs[0].value =
        getValue(ipruInputs[0].value) +
        getValue(prodataInputs[0].value);

    totalInputs[1].value =
        getValue(ipruInputs[1].value) +
        getValue(prodataInputs[1].value);

    totalInputs[2].value =
        getValue(ipruInputs[2].value) +
        getValue(prodataInputs[2].value);

    totalInputs[3].value = ipruTotal + prodataTotal;
	
	let stopInputs =
	    document.querySelectorAll("#stopPaymentRow .owner-input");

	let stopTotal =
	    getValue(stopInputs[0].value) +
	    getValue(stopInputs[1].value) +
	    getValue(stopInputs[2].value);

	document.getElementById("stopPaymentTotal").value = stopTotal;
	
	let callClosedInputs =
	    document.querySelectorAll("#callClosedRow .owner-input");

	let callClosedTotal =
	    getValue(callClosedInputs[0].value) +
	    getValue(callClosedInputs[1].value) +
	    getValue(callClosedInputs[2].value);

	document.getElementById("callClosedTotal").value = callClosedTotal;
	
	let confirmedInputs =
	    document.querySelectorAll("#confirmedRow .owner-input");

	let confirmedTotal =
	    getValue(confirmedInputs[0].value) +
	    getValue(confirmedInputs[1].value) +
	    getValue(confirmedInputs[2].value);

	document.getElementById("confirmedTotal").value = confirmedTotal;
	
	let underProcessInputs =
	    document.querySelectorAll("#underProcessRow .owner-input");

	let underProcessTotal =
	    getValue(underProcessInputs[0].value) +
	    getValue(underProcessInputs[1].value) +
	    getValue(underProcessInputs[2].value);

	document.getElementById("underProcessTotal").value = underProcessTotal;
}
function getValue(val){
    return (val === "-" || val === "") ? 0 : parseInt(val) || 0;
}






window.onload = function(){
    calculateTotal();
    calculateGrandTotal();
};
</script>

</body>
</html>
