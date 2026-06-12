<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>

<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>TOF Control MIS</title>

<style>

body{
    font-family: Arial, sans-serif;
    margin:20px;
}

.report-table{
    width:100%;
    border-collapse:collapse;
}

.report-table th{
    background:#002060;
    color:white;
    border:1px solid #000;
    padding:8px;
}

.report-table td{
    border:1px solid #000;
    padding:8px;
}

.count-input{
    width:100%;
    border:none;
    text-align:center;
    font-size:14px;
}

.grand-total{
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
}

</style>

<script>

function calculateTotal(){

    let counts = document.querySelectorAll(".count-input");

    let count1 = parseInt(counts[0].value) || 0;
    let count2 = parseInt(counts[1].value) || 0;
    let count3 = parseInt(counts[2].value) || 0;
    let count4 = parseInt(counts[3].value) || 0;
    let count5 = parseInt(counts[4].value) || 0;

    let totalCases = count1 + count2 + count3 + count4 + count5;

    let tofDone = count1 + count2 + count3;

    let pending = count4;

    document.getElementById("grandTotal").innerHTML = totalCases;

    document.getElementById("totalCasesHidden").value = totalCases;
    document.getElementById("tofDoneHidden").value = tofDone;
    document.getElementById("pendingHidden").value = pending;
}

window.onload = function(){
    calculateTotal();
};

</script>
</head>
<body>

<form action="${pageContext.request.contextPath}/SummaryExport/saveTOFControl"
      method="post">
	  
	  <input type="hidden" id="totalCasesHidden" name="totalCases">
	  <input type="hidden" id="tofDoneHidden" name="tofDone">
	  <input type="hidden" id="pendingHidden" name="pending">

<table class="report-table">

    <tr>
        <th colspan="2">
            TOF Control MIS as of 03 Jun,2026
        </th>
    </tr>

    <tr>
        <th>Remark</th>
        <th width="120">Count</th>
    </tr>

    <tr>
        <td>100% Amount Match and TOF done</td>
        <td>
            <input type="number"
                   class="count-input"
                   value="41"
                   onkeyup="calculateTotal()"
                   onchange="calculateTotal()">
        </td>
    </tr>

    <tr>
        <td>TOF Req Amt > Suspense Amt - Matched with suspense account and TOF done</td>
        <td>
            <input type="number"
                   class="count-input"
                   value="10"
                   onkeyup="calculateTotal()"
                   onchange="calculateTotal()">
        </td>
    </tr>

    <tr>
        <td>TOF Req Amt < Suspense Amt - Matched with TOF amount and TOF done</td>
        <td>
            <input type="number"
                   class="count-input"
                   value="2"
                   onkeyup="calculateTotal()"
                   onchange="calculateTotal()">
        </td>
    </tr>

    <tr>
        <td>Discrepancy - TOF Hold / Approval Pending</td>
        <td>
            <input type="number"
                   class="count-input"
                   value="26"
                   onkeyup="calculateTotal()"
                   onchange="calculateTotal()">
        </td>
    </tr>

    <tr>
        <td>Call Closed</td>
        <td>
            <input type="number"
                   class="count-input"
                   value="0"
                   onkeyup="calculateTotal()"
                   onchange="calculateTotal()">
        </td>
    </tr>

    <tr class="grand-total">
        <td>Grand Total</td>
        <td align="center" id="grandTotal">0</td>
    </tr>

</table>

<div class="btn-section">
    <button type="submit" class="btn-save">
        Save Changes
    </button>
</div>

</form>

</body>
</html>