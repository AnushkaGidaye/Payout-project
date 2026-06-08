<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>

<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>D1 & D2 Upload Control</title>

<style>

body{
    font-family: Arial, sans-serif;
    background:#f4f6f9;
    margin:30px;
}

.container{
    width:700px;
    margin:auto;
}

.header{
    background:#002060;
    color:white;
    padding:12px;
    text-align:center;
    font-size:18px;
    font-weight:bold;
    border-radius:5px 5px 0 0;
}

.summary-table{
    width:100%;
    border-collapse:collapse;
    background:white;
    box-shadow:0 2px 10px rgba(0,0,0,0.15);
}

.summary-table th{
    background:#003a99;
    color:white;
    padding:12px;
    border:1px solid #d9d9d9;
}

.summary-table td{
    padding:12px;
    border:1px solid #d9d9d9;
    text-align:center;
}

.summary-table td:first-child{
    text-align:left;
    font-weight:bold;
}

input[type="number"]{
    width:80px;
    text-align:center;
    padding:5px;
}

.total-row{
    background:#e8f0ff;
    font-weight:bold;
}

.btn-section{
    margin-top:20px;
    text-align:right;
}

.btn-save{
    background:#002060;
    color:white;
    border:none;
    padding:10px 20px;
    border-radius:4px;
    cursor:pointer;
}

.btn-save:hover{
    background:#003a99;
}

</style>

<script>

function calculateTotal(){

    let d1 = parseInt(document.getElementById("d1").value) || 0;
    let d2 = parseInt(document.getElementById("d2").value) || 0;

    document.getElementById("total").innerHTML = d1 + d2;
    document.getElementById("totalHidden").value = d1 + d2;
}

window.onload = function(){
    calculateTotal();
};

</script>

</head>
<body>

<div class="container">

<div class="header">
    D1 & D2 Upload Control Summary
</div>

<form action="${pageContext.request.contextPath}/SummaryExport/saveD1D2Control"
      method="post">

<input type="hidden" id="totalHidden" name="totalCount">

<table class="summary-table">

<tr>
    <th>Action</th>
    <th>D1</th>
    <th>D2</th>
    <th>Total</th>
</tr>

<tr>
    <td>Total Number</td>

    <td>
        <input type="number"
               id="d1"
               name="d1Count"
               value="1400"
               onkeyup="calculateTotal()"
               onchange="calculateTotal()">
    </td>

    <td>
        <input type="number"
               id="d2"
               name="d2Count"
               value="1423"
               onkeyup="calculateTotal()"
               onchange="calculateTotal()">
    </td>

    <td id="total">2823</td>
</tr>

<tr class="total-row">
    <td colspan="3">Grand Total</td>
    <td id="grandTotal">2823</td>
</tr>

</table>

<div class="btn-section">
    <button type="submit" class="btn-save">
        Save Changes
    </button>
</div>

</form>

</div>

</body>
</html>