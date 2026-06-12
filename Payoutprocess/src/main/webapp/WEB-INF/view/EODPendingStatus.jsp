<%@ page language="java" contentType="text/html; charset=UTF-8"
pageEncoding="UTF-8"%>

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
	    <td><input type="text" class="owner-input" value="1" onkeyup="calculateGrandTotal()" onchange="calculateGrandTotal()"></td>
	    <td><input type="text" class="owner-input" value="-" onkeyup="calculateGrandTotal()" onchange="calculateGrandTotal()"></td>
	    <td><input type="text" class="owner-input" value="-" onkeyup="calculateGrandTotal()" onchange="calculateGrandTotal()"></td>
	    <td><input type="text" class="owner-input" value="1" onkeyup="calculateGrandTotal()" onchange="calculateGrandTotal()"></td>
	</tr>
    <tr>
        <td>
            <input type="text"
                   class="reason-input"
                   value="Send for Stop payment / Unclaimed (PENDING)">
        </td>
        <td><input type="text" class="owner-input" value="1"></td>
        <td><input type="text" class="owner-input" value="-"></td>
        <td><input type="text" class="owner-input" value="-"></td>
        <td><input type="text" class="owner-input" value="1"></td>
    </tr>

	<tr class="yellow-row" id="prodataRow">
	    <td><b>PRODATA (B)</b></td>
	    <td><input type="text" class="owner-input" value="5" onkeyup="calculateGrandTotal()" onchange="calculateGrandTotal()"></td>
	    <td><input type="text" class="owner-input" value="1" onkeyup="calculateGrandTotal()" onchange="calculateGrandTotal()"></td>
	    <td><input type="text" class="owner-input" value="-" onkeyup="calculateGrandTotal()" onchange="calculateGrandTotal()"></td>
	    <td><input type="text" class="owner-input" value="6" onkeyup="calculateGrandTotal()" onchange="calculateGrandTotal()"></td>
	</tr>

    <tr>
        <td>
            <input type="text"
                   class="reason-input"
                   value="Call Closed">
        </td>
        <td><input type="text" class="owner-input" value=""></td>
        <td><input type="text" class="owner-input" value=""></td>
        <td><input type="text" class="owner-input" value="-"></td>
        <td><input type="text" class="owner-input" value="-"></td>
    </tr>

    <tr>
        <td>
            <input type="text"
                   class="reason-input"
                   value="Confirmed to Branch">
        </td>
        <td><input type="text" class="owner-input" value="5"></td>
        <td><input type="text" class="owner-input" value="1"></td>
        <td><input type="text" class="owner-input" value="-"></td>
        <td><input type="text" class="owner-input" value="6"></td>
    </tr>

    <tr class="green-row2">
        <td>
            <input type="text"
                   class="reason-input"
                   value="Under Processing (PENDING)">
        </td>
        <td><input type="text" class="owner-input" value=""></td>
        <td><input type="text" class="owner-input" value=""></td>
        <td><input type="text" class="owner-input" value=""></td>
        <td><input type="text" class="owner-input" value="-"></td>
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
        EOD PENDING STATUS AS OF 03 Jun, 2026
    </th>
</tr>

<tr>
    <th style="width:40%;">Process Owner</th>
    <th>BOD</th>
    <th>RDD</th>
    <th>Mail Revert</th>
    <th>Pending EOD</th>
</tr>

<tr class="data-row">
    <td><b>IPRU</b></td>

    <td>
        <input type="number"
               class="count-input"
               value="1"
               onkeyup="calculateTotal()"
               onchange="calculateTotal()">
    </td>

    <td>
        <input type="number"
               class="count-input"
               value="0"
               onkeyup="calculateTotal()"
               onchange="calculateTotal()">
    </td>

    <td>
        <input type="number"
               class="count-input"
               value="0"
               onkeyup="calculateTotal()"
               onchange="calculateTotal()">
    </td>

    <td>
        <input type="number"
               class="count-input"
               value="1"
               onkeyup="calculateTotal()"
               onchange="calculateTotal()">
    </td>
</tr>

<tr class="data-row">
    <td><b>PRODATA</b></td>

    <td>
        <input type="number"
               class="count-input"
               value="1"
               onkeyup="calculateTotal()"
               onchange="calculateTotal()">
    </td>

    <td>
        <input type="number"
               class="count-input"
               value="5"
               onkeyup="calculateTotal()"
               onchange="calculateTotal()">
    </td>

    <td>
        <input type="number"
               class="count-input"
               value="6"
               onkeyup="calculateTotal()"
               onchange="calculateTotal()">
    </td>

    <td>
        <input type="number"
               class="count-input"
               value="0"
               onkeyup="calculateTotal()"
               onchange="calculateTotal()">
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

    let rows = document.querySelectorAll(".data-row");

    let bod = 0;
    let rdd = 0;
    let mail = 0;
    let eod = 0;

    rows.forEach(function(row){

        let inputs = row.querySelectorAll(".count-input");

        bod += parseInt(inputs[0].value) || 0;
        rdd += parseInt(inputs[1].value) || 0;
        mail += parseInt(inputs[2].value) || 0;
        eod += parseInt(inputs[3].value) || 0;
    });

    document.getElementById("bodTotal").innerHTML = bod;
    document.getElementById("rddTotal").innerHTML = rdd;
    document.getElementById("mailTotal").innerHTML = mail;
    document.getElementById("eodTotal").innerHTML = eod;

    document.getElementById("hiddenRddTotal").value = rdd;
    document.getElementById("hiddenPendingEodTotal").value = eod;
}

function getValue(val){
    return (val === "-" || val === "") ? 0 : parseInt(val) || 0;
}

function calculateGrandTotal(){

    let ipruInputs = document.querySelectorAll("#ipruRow .owner-input");
    let prodataInputs = document.querySelectorAll("#prodataRow .owner-input");
    let totalInputs = document.querySelectorAll("#grandTotalRow .owner-input");

    for(let i = 0; i < totalInputs.length; i++){

        let a = getValue(ipruInputs[i].value);
        let b = getValue(prodataInputs[i].value);

        let total = a + b;

        totalInputs[i].value = total === 0 ? "-" : total;
    }
}

function getValue(val){
    return (val === "-" || val === "") ? 0 : parseInt(val) || 0;
}

function calculateGrandTotal(){

    let ipruInputs = document.querySelectorAll("#ipruRow .owner-input");
    let prodataInputs = document.querySelectorAll("#prodataRow .owner-input");
    let totalInputs = document.querySelectorAll("#grandTotalRow .owner-input");

    for(let i = 0; i < totalInputs.length; i++){

        let total =
            getValue(ipruInputs[i].value) +
            getValue(prodataInputs[i].value);

        totalInputs[i].value = total === 0 ? "-" : total;
    }
}

window.onload = function(){
    calculateGrandTotal();
}


window.onload = function(){
    calculateTotal();
    calculateGrandTotal();
};
</script>

</body>
</html>
