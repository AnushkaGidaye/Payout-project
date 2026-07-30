<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>

<%@ page import="java.util.Calendar,java.text.SimpleDateFormat" %>

<%
    Calendar cal = Calendar.getInstance();
    cal.add(Calendar.DATE, -1);
%>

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

.btn-save:hover{
    background:#003a99;
}

</style>

<script>

function calculateTotal(){

    let total = 0;

    let inputs = document.querySelectorAll(".count-input");

    inputs.forEach(function(input){

        let value = parseInt(input.value) || 0;

        total += value;

    });

    document.getElementById("grandTotal").innerHTML = total;

    document.getElementById("grandTotalHidden").value = total;
}

window.onload = function(){
    calculateTotal();
};

</script>

</head>
<body>

<form action="${pageContext.request.contextPath}/SummaryExport/saveTOFControl"
      method="post">

    <input type="hidden"
           id="grandTotalHidden"
           name="grandTotal">

    <input type="hidden" name="remark"
           value="100% Amount Match and TOF done">

    <input type="hidden" name="remark"
           value="TOF Req Amt > Suspense Amt - Matched with suspense account and TOF done">

    <input type="hidden" name="remark"
           value="TOF Req Amt < Suspense Amt - Matched with TOF amount and TOF done">

    <input type="hidden" name="remark"
           value="Discrepancy - TOF Hold / Approval Pending">

    <input type="hidden" name="remark"
           value="Call Closed">

    <table class="report-table">

        <tr>
            <th colspan="2">
                TOF Control MIS as of
                <%= new SimpleDateFormat("dd MMM, yyyy").format(cal.getTime()) %>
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
                       name="count"
                       class="count-input"
                       value="0"
                       onkeyup="calculateTotal()"
                       onchange="calculateTotal()">
            </td>
        </tr>

        <tr>
            <td>
                TOF Req Amt > Suspense Amt - Matched with suspense account and TOF done
            </td>
            <td>
                <input type="number"
                       name="count"
                       class="count-input"
                       value="0"
                       onkeyup="calculateTotal()"
                       onchange="calculateTotal()">
            </td>
        </tr>

        <tr>
            <td>
                TOF Req Amt &lt; Suspense Amt - Matched with TOF amount and TOF done
            </td>
            <td>
                <input type="number"
                       name="count"
                       class="count-input"
                       value="0"
                       onkeyup="calculateTotal()"
                       onchange="calculateTotal()">
            </td>
        </tr>

        <tr>
            <td>
                Discrepancy - TOF Hold / Approval Pending
            </td>
            <td>
                <input type="number"
                       name="count"
                       class="count-input"
                       value="0"
                       onkeyup="calculateTotal()"
                       onchange="calculateTotal()">
            </td>
        </tr>

        <tr>
            <td>Call Closed</td>
            <td>
                <input type="number"
                       name="count"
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

