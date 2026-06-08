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

</style>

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

window.onload = function(){
    calculateTotal();
}

</script>



</head>
<body>

<form action="${pageContext.request.contextPath}/SummaryExport/saveEODPendingStatus"
      method="post">
	  
	  <input type="hidden" name="rddTotal" id="hiddenRddTotal">
	  <input type="hidden" name="pendingEodTotal" id="hiddenPendingEodTotal">
	  
	  
	  

<table class="report-table">

```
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
```

</table>

<div class="btn-section">
    <button type="submit" class="btn-save">
        Save Changes
    </button>
</div>

</form>

</body>
</html>
