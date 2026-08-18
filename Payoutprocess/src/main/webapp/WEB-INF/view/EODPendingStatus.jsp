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
	    <td>
	        <input type="hidden" name="owner" value="IPRU (A)">
	        <b>IPRU (A)</b>
	    </td>

	    <td>
	        <input type="text" id="ipruDay0" name="day0"
	               class="owner-input" value="0"
	               onkeyup="calculateGrandTotal()" onchange="calculateGrandTotal()">
	    </td>

	    <td>
	        <input type="text" id="ipruDay1to3" name="day1to3"
	               class="owner-input" value="0"
	               onkeyup="calculateGrandTotal()" onchange="calculateGrandTotal()">
	    </td>

	    <td>
	        <input type="text" id="ipruDay3plus" name="day3plus"
	               class="owner-input" value="0"
	               onkeyup="calculateGrandTotal()" onchange="calculateGrandTotal()">
	    </td>

	    <td><input type="text" id="ipruTotal" readonly></td>
	</tr>
	<tr id="stopPaymentRow">

	    <td>
	        <input type="text"
	               name="owner"
	               class="reason-input"
	               value="Send for Stop payment / Unclaimed (PENDING)">
	    </td>

	    <td>
	        <input type="text"
	               id="stopDay0"
	               name="day0"
	               class="owner-input"
	               value="0"
	               onkeyup="copyToIPRU(); calculateGrandTotal();"
	               onchange="copyToIPRU(); calculateGrandTotal();">
	    </td>

	    <td>
	        <input type="text"
	               id="stopDay1to3"
	               name="day1to3"
	               class="owner-input"
	               value="0"
	               onkeyup="copyToIPRU(); calculateGrandTotal();"
	               onchange="copyToIPRU(); calculateGrandTotal();">
	    </td>

	    <td>
	        <input type="text"
	               id="stopDay3plus"
	               name="day3plus"
	               class="owner-input"
	               value="0"
	               onkeyup="copyToIPRU(); calculateGrandTotal();"
	               onchange="copyToIPRU(); calculateGrandTotal();">
	    </td>

	    <td>
	        <input type="text" id="stopPaymentTotal" readonly>
	    </td>

	</tr>
	<tr class="yellow-row" id="prodataRow">
		<td>
		    <input type="hidden" name="owner" value="PRODATA (B)">
		    <b>PRODATA (B)</b>
		</td>
	    <td><input type="text" name="day0" class="owner-input" value="0" onkeyup="calculateGrandTotal()" onchange="calculateGrandTotal()"></td>
	    <td><input type="text" name="day1to3" class="owner-input" value="0" onkeyup="calculateGrandTotal()" onchange="calculateGrandTotal()"></td>
	    <td><input type="text" name="day3plus" class="owner-input" value="0" onkeyup="calculateGrandTotal()" onchange="calculateGrandTotal()"></td>
		<td><input type="text" id="prodataTotal" readonly></td>
		</tr>
		<tr id="callClosedRow">
			<td>
			    <input type="text"
			           name="owner"
			           class="reason-input"
			           value="Call Closed">
			</td>

		    <td><input type="text" name="day0" class="owner-input" value="0"
		        onkeyup="calculateGrandTotal()" onchange="calculateGrandTotal()"></td>

		    <td><input type="text" name="day1to3"  class="owner-input" value="0"
		        onkeyup="calculateGrandTotal()" onchange="calculateGrandTotal()"></td>

		    <td><input type="text" name="day3plus"  class="owner-input" value="0"
		        onkeyup="calculateGrandTotal()" onchange="calculateGrandTotal()"></td>

		    <td><input type="text" id="callClosedTotal" readonly></td>
		</tr>
		<tr id="confirmedRow">
			<td>
			    <input type="text"
			           name="owner"
			           class="reason-input"
			           value="Confirmed to Branch">
			</td>

		    <td><input type="text"  name="day0" class="owner-input" value="0"
		        onkeyup="calculateGrandTotal()" onchange="calculateGrandTotal()"></td>

		    <td><input type="text" name="day1to3"  class="owner-input" value="0"
		        onkeyup="calculateGrandTotal()" onchange="calculateGrandTotal()"></td>

		    <td><input type="text" name="day3plus"  class="owner-input" value="0"
		        onkeyup="calculateGrandTotal()" onchange="calculateGrandTotal()"></td>

		    <td><input type="text" id="confirmedTotal" readonly></td>
		</tr>
		<tr class="green-row2" id="underProcessRow">
			<td>
			    <input type="text"
			           name="owner"
			           class="reason-input"
			           value="Under Processing (PENDING)">
			</td>

		    <td><input type="text" name="day0"  class="owner-input" value="0"
		        onkeyup="calculateGrandTotal()" onchange="calculateGrandTotal()"></td>

		    <td><input type="text" name="day1to3"  class="owner-input" value="0"
		        onkeyup="calculateGrandTotal()" onchange="calculateGrandTotal()"></td>

		    <td><input type="text" name="day3plus"  class="owner-input" value="0"
		        onkeyup="calculateGrandTotal()" onchange="calculateGrandTotal()"></td>

		    <td><input type="text" id="underProcessTotal" readonly></td>
		</tr>

		<tr class="blue-total" id="grandTotalRow">
		    <td><b>Grand Total (A+B)</b></td>

		    <td>
		        <input type="text"
		               name="grandDay0"
		               class="owner-input"
		               readonly>
		    </td>

		    <td>
		        <input type="text"
		               name="grandDay1to3"
		               class="owner-input"
		               readonly>
		    </td>

		    <td>
		        <input type="text"
		               name="grandDay3plus"
		               class="owner-input"
		               readonly>
		    </td>

		    <td>
		        <input type="text"
		               name="grandTotal"
		               class="owner-input"
		               readonly>
		    </td>
		</tr>
</table>







<table class="report-table">

    <tr>
        <th colspan="5">
            EOD PENDING STATUS AS OF
            <%
                java.time.LocalDate yesterday =
                    java.time.LocalDate.now().minusDays(1);

                java.time.format.DateTimeFormatter formatter =
                    java.time.format.DateTimeFormatter.ofPattern("dd MMM, yyyy");

                out.print(yesterday.format(formatter));
            %>
        </th>
    </tr>

    <tr>
        <th>Process   Owner</th>
        <th>BOD</th>
        <th>Received during the day</th>
        <th>closed</th>
        <th>Pending EOD</th>
    </tr>

    <!-- IPRU -->

	<tr class="data-row">

	    <td>
	        <input type="hidden" name="eodOwner" value="IPRU (A)">
	        IPRU (A)
	    </td>

	    <td>
	        <input type="number"
	               name="eodDay0"
	               class="count-input day0"
	               value="0"
	               onkeyup="calculateTotal()"
	               onchange="calculateTotal()">
	    </td>

	    <td>
	        <input type="number"
	               name="eodDay1to3"
	               class="count-input day1to3"
	               value="0"
	               onkeyup="calculateTotal()"
	               onchange="calculateTotal()">
	    </td>

	    <td>
	        <input type="number"
	               name="eodDay3plus"
	               class="count-input day3plus"
	               value="0"
	               onkeyup="calculateTotal()"
	               onchange="calculateTotal()">
	    </td>

	    <td>
	        <input type="number"
	               class="count-input total"
	               value="0"
	               readonly>
	    </td>

	</tr>

	<tr class="data-row">

	    <td>
	        <input type="hidden" name="eodOwner" value="PRODATA (B)">
	        PRODATA (B)
	    </td>

	    <td>
	        <input type="number"
	               name="eodDay0"
	               class="count-input day0"
	               value="0"
	               onkeyup="calculateTotal()"
	               onchange="calculateTotal()">
	    </td>

	    <td>
	        <input type="number"
	               name="eodDay1to3"
	               class="count-input day1to3"
	               value="0"
	               onkeyup="calculateTotal()"
	               onchange="calculateTotal()">
	    </td>

	    <td>
	        <input type="number"
	               name="eodDay3plus"
	               class="count-input day3plus"
	               value="0"
	               onkeyup="calculateTotal()"
	               onchange="calculateTotal()">
	    </td>

	    <td>
	        <input type="number"
	               class="count-input total"
	               value="0"
	               readonly>
	    </td>

	</tr>

    <!-- GRAND TOTAL -->

    <tr class="grand-total">

        <td><b>Grand Total</b></td>

        <td id="grand0Day">0</td>

        <td id="grand1to3">0</td>

        <td id="grand3plus">0</td>

        <td id="grandTotal">0</td>

    </tr>

</table>

<div class="btn-section">
    <button type="submit" class="btn-save">
        Save Changes
    </button>
</div>




</form>

<!-- <a class="nav-link scroll" href="../SummaryExport/saveSummaryExport"> -->
<!-- 									<button type="button" class="btn btn-outline-primary">&#127969; -->
<!-- 										Back</button> -->
<!-- 								</a> -->

<script>
	function calculateTotal() {

	    let rows = document.querySelectorAll(".report-table .data-row");

	    let grandDay0 = 0;
	    let grandDay1to3 = 0;
	    let grandDay3plus = 0;
	    let grandTotal = 0;

	    rows.forEach(function(row){

	        let day0 = parseInt(row.querySelector(".day0").value) || 0;
	        let day1to3 = parseInt(row.querySelector(".day1to3").value) || 0;
	        let day3plus = parseInt(row.querySelector(".day3plus").value) || 0;

	        // Formula
	        let total = day0 + day1to3 - day3plus;

	        row.querySelector(".total").value = total;

	        grandDay0 += day0;
	        grandDay1to3 += day1to3;
	        grandDay3plus += day3plus;
	        grandTotal += total;
	    });

	    document.getElementById("grand0Day").innerHTML = grandDay0;
	    document.getElementById("grand1to3").innerHTML = grandDay1to3;
	    document.getElementById("grand3plus").innerHTML = grandDay3plus;
	    document.getElementById("grandTotal").innerHTML = grandTotal;

	    // Hidden fields
	    document.getElementById("hiddenRddTotal").value = grandDay1to3;
	    document.getElementById("hiddenPendingEodTotal").value = grandTotal;
	}
	function calculateGrandTotal(){

	    // Stop Payment Total
	    let stop0 = parseInt(document.getElementById("stopDay0").value) || 0;
	    let stop13 = parseInt(document.getElementById("stopDay1to3").value) || 0;
	    let stop3 = parseInt(document.getElementById("stopDay3plus").value) || 0;

	    document.getElementById("stopPaymentTotal").value =
	        stop0 + stop13 + stop3;

	    // Call Closed
	    let call = document.querySelectorAll("#callClosedRow .owner-input");

	    let call0 = parseInt(call[0].value) || 0;
	    let call13 = parseInt(call[1].value) || 0;
	    let call3 = parseInt(call[2].value) || 0;

	    document.getElementById("callClosedTotal").value =
	        call0 + call13 + call3;

	    // Confirmed
	    let confirm = document.querySelectorAll("#confirmedRow .owner-input");

	    let confirm0 = parseInt(confirm[0].value) || 0;
	    let confirm13 = parseInt(confirm[1].value) || 0;
	    let confirm3 = parseInt(confirm[2].value) || 0;

	    document.getElementById("confirmedTotal").value =
	        confirm0 + confirm13 + confirm3;

	    // Under Process
	    let under = document.querySelectorAll("#underProcessRow .owner-input");

	    let under0 = parseInt(under[0].value) || 0;
	    let under13 = parseInt(under[1].value) || 0;
	    let under3 = parseInt(under[2].value) || 0;

	    document.getElementById("underProcessTotal").value =
	        under0 + under13 + under3;

	    // ====================
	    // PRODATA AUTO FILL
	    // ====================

	    let pro = document.querySelectorAll("#prodataRow .owner-input");

	    pro[0].value = call0 + confirm0 + under0;
	    pro[1].value = call13 + confirm13 + under13;
	    pro[2].value = call3 + confirm3 + under3;

	    document.getElementById("prodataTotal").value =
	        (parseInt(pro[0].value) || 0) +
	        (parseInt(pro[1].value) || 0) +
	        (parseInt(pro[2].value) || 0);

	    // ====================
	    // GRAND TOTAL
	    // ====================
	    	
	    	

	    let ipru = document.querySelectorAll("#ipruRow .owner-input");
	    

	    let ipru0 = parseInt(ipru[0].value) || 0;
	    let ipru13 = parseInt(ipru[1].value) || 0;
	    let ipru3 = parseInt(ipru[2].value) || 0;

	    let ipruTotal = ipru0 + ipru13 + ipru3;

	    document.getElementById("ipruTotal").value = ipruTotal;

	    let grand = document.querySelectorAll("#grandTotalRow .owner-input");

	    grand[0].value =
	        (parseInt(ipru[0].value) || 0) +
	        (parseInt(pro[0].value) || 0);

	    grand[1].value =
	        (parseInt(ipru[1].value) || 0) +
	        (parseInt(pro[1].value) || 0);

	    grand[2].value =
	        (parseInt(ipru[2].value) || 0) +
	        (parseInt(pro[2].value) || 0);

	    grand[3].value =
	        (parseInt(document.getElementById("ipruTotal").value) || 0) +
	        (parseInt(document.getElementById("prodataTotal").value) || 0);
	}
function getValue(val){
    return (val === "-" || val === "") ? 0 : parseInt(val) || 0;
}


function copyToIPRU() {
    document.getElementById("ipruDay0").value =
        document.getElementById("stopDay0").value;

    document.getElementById("ipruDay1to3").value =
        document.getElementById("stopDay1to3").value;

    document.getElementById("ipruDay3plus").value =
        document.getElementById("stopDay3plus").value;

    calculateGrandTotal();
}






window.onload = function(){
    calculateTotal();
    copyToIPRU();
};
</script>

</body>
</html>
