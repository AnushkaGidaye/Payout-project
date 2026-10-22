<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>

<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Edit TAT Summary</title>

<style>
body{
    font-family: Arial, Helvetica, sans-serif;
    background:#ffffff;
    margin:20px;
}

.container{
    width:95%;
    margin:auto;
}

h2{
    color:#002060;
    margin-bottom:15px;
}

table{
    width:100%;
    border-collapse:collapse;
}

th{
    background:#002060;
    color:white;
    border:1px solid #000;
    padding:8px;
    text-align:left;
}

td{
    border:1px solid #000;
    padding:6px;
    background:#f2f2f2;
}

input[type="text"]{
    width:100%;
    border:none;
    background:transparent;
    outline:none;
    font-size:14px;
}

input[type="number"]{
    width:100%;
    border:none;
    background:transparent;
    outline:none;
    font-size:14px;
}

.total-row td{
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

</head>
<body>

<div class="container">

    <h2>TAT Summary Details</h2>

<form action="${pageContext.request.contextPath}/SummaryExport/saveTatSummary" method="post">
	<input type="hidden" id="grandTotalHidden" name="grandTotal">
	
	    <!-- Dashboard varun selected Action Date -->
	
    <input type="hidden"
           id="actionDate"
           name="actionDate"
           value="${param.actionDate}">

	<table>
	    ....
	</table>


        <table>
            <thead>
                <tr>
                    <th width="35%">Status</th>
                    <th width="10%">Volume</th>
                    <th width="55%">Note</th>
                </tr>
            </thead>

            <tbody>

				<tr>
				    <td>
				        <input type="text" name="status"
				               value="Under Processing / WIP">
				    </td>

				    <td>
				        <input type="number" name="volume"
				               class="volume"
				               value=""
				               onkeyup="calculateTotal()"
				               onchange="calculateTotal()">
				    </td>

				    <td>
				        <input type="text" name="note"
				               value="Delay resolutions received">
				    </td>
				</tr>

				<tr>
				    <td>
				        <input type="text" name="status"
				               value="Payments disbursed / No action">
				    </td>

				    <td>
				        <input type="number"
				               name="volume"
				               class="volume"
				               value=""
				               onkeyup="calculateTotal()"
				               onchange="calculateTotal()">
				    </td>

				    <td>
				        <input type="text"
				               name="note"
				               value="Call closed">
				    </td>
				</tr>

				<tr>
				    <td>
				        <input type="text" name="status"
				               value="Payment Processed">
				    </td>

				    <td>
				        <input type="number"
				               name="volume"
				               class="volume"
				               value=""
				               onkeyup="calculateTotal()"
				               onchange="calculateTotal()">
				    </td>

				    <td>
				        <input type="text"
				               name="note"
				               value="Disbursal Pending">
				    </td>
				</tr>
				<tr>
				    <td>
				        <input type="text" name="status"
				               value="Not pertain to us">
				    </td>

				    <td>
				        <input type="number"
				               name="volume"
				               class="volume"
				               value=""
				               onkeyup="calculateTotal()"
				               onchange="calculateTotal()">
				    </td>

				    <td>
				        <input type="text"
				               name="note"
				               value="Not pertain to us">
				    </td>
				</tr>

				<tr>
				    <td>
				        <input type="text" name="status"
				               value="Policy on hold">
				    </td>

				    <td>
				        <input type="number"
				               name="volume"
				               class="volume"
				               value=""
				               onkeyup="calculateTotal()"
				               onchange="calculateTotal()">
				    </td>

				    <td>
				        <input type="text"
				               name="note"
				               value="No actionable from our end">
				    </td>
				</tr>
				
				<tr>
				    <td>
				        <input type="text" name="status"
				               value="Pending with Group Claim Cell">
				    </td>

				    <td>
				        <input type="number"
				               name="volume"
				               class="volume"
				               value=""
				               onkeyup="calculateTotal()"
				               onchange="calculateTotal()">
				    </td>

				    <td>
				        <input type="text"
				               name="note"
				               value="Pending with Group Claim Cell">
				    </td>
				</tr>				
				<tr>
				    <td>
				        <input type="text" name="status"
				               value="Pending with Legal Team">
				    </td>

				    <td>
				        <input type="number"
				               name="volume"
				               class="volume"
				               value=""
				               onkeyup="calculateTotal()"
				               onchange="calculateTotal()">
				    </td>

				    <td>
				        <input type="text"
				               name="note"
				               value="Pending with Legal Team">
				    </td>
					</tr>				
					<tr>
					    <td>
					        <input type="text" name="status"
					               value="Pending with CSU Corres">
					    </td>

					    <td>
					        <input type="number"
					               name="volume"
					               class="volume"
					               value=""
					               onkeyup="calculateTotal()"
					               onchange="calculateTotal()">
					    </td>

					    <td>
					        <input type="text"
					               name="note"
					               value="Pending with CSU Corres">
					    </td>
					</tr>

					
				

				

					<tr>
					    <td>
					        <input type="text" name="status"
					               value="Pending with IPRU SPC">
					    </td>

					    <td>
					        <input type="number"
					               name="volume"
					               class="volume"
					               value=""
					               onkeyup="calculateTotal()"
					               onchange="calculateTotal()">
					    </td>

					    <td>
					        <input type="text"
					               name="note"
					               value="Dependency on IPRU SPC">
					    </td>
					</tr>

					<tr>
					    <td>
					        <input type="text" name="status"
					               value="Pending with Branch">
					    </td>

					    <td>
					        <input type="number"
					               name="volume"
					               class="volume"
					               value=""
					               onkeyup="calculateTotal()"
					               onchange="calculateTotal()">
					    </td>

					    <td>
					        <input type="text"
					               name="note"
					               value="Dependency on CSU Correspondence">
					    </td>
					</tr>				
					<tr>
					    <td>
					        <input type="text" name="status"
					               value="Assigned to CSU-RESOLUTION">
					    </td>

					    <td>
					        <input type="number"
					               name="volume"
					               class="volume"
					               value=""
					               onkeyup="calculateTotal()"
					               onchange="calculateTotal()">
					    </td>

					    <td>
					        <input type="text"
					               name="note"
					               value="Assigned to CSU-RESOLUTION">
					    </td>
					</tr>
										
					<tr>
					    <td>
					        <input type="text" name="status"
					               value="Assigned to CSU Closure">
					    </td>

					    <td>
					        <input type="number"
					               name="volume"
					               class="volume"
					               value=""
					               onkeyup="calculateTotal()"
					               onchange="calculateTotal()">
					    </td>

					    <td>
					        <input type="text"
					               name="note"
					               value="Assigned to CSU Closure">
					    </td>
					</tr>



					<tr>
					    <td>
					        <input type="text" name="status"
					               value="Pending with CSU-CLOSURE">
					    </td>

					    <td>
					        <input type="number"
					               name="volume"
					               class="volume"
					               value=""
					               onkeyup="calculateTotal()"
					               onchange="calculateTotal()">
					    </td>

					    <td>
					        <input type="text"
					               name="note"
					               value="Transaction does not trigger and send for stop payment / unclaimed">
					    </td>
					</tr>

					<tr>
					    <td>
					        <input type="text" name="status"
					               value="Pending with CSU-RESOLUTION">
					    </td>

					    <td>
					        <input type="number"
					               name="volume"
					               class="volume"
					               value=""
					               onkeyup="calculateTotal()"
					               onchange="calculateTotal()">
					    </td>

					    <td>
					        <input type="text"
					               name="note"
					               value="Pending with CSU Resolution">
					    </td>
					</tr>

					<tr>
					    <td>
					        <input type="text" name="status"
					               value="Pending with Payout">
					    </td>

					    <td>
					        <input type="number"
					               name="volume"
					               class="volume"
					               value=""
					               onkeyup="calculateTotal()"
					               onchange="calculateTotal()">
					    </td>

					    <td>
					        <input type="text"
					               name="note"
					               value="Dependency on Freelook Central">
					    </td>
					</tr>
				
					<tr>
					    <td>
					        <input type="text" name="status"
					               value="Pending with Annuity Team">
					    </td>

					    <td>
					        <input type="number"
					               name="volume"
					               class="volume"
					               value=""
					               onkeyup="calculateTotal()"
					               onchange="calculateTotal()">
					    </td>

					    <td>
					        <input type="text"
					               name="note"
					               value="Pending with Annuity Team">
					    </td>
					</tr>
					<tr>
					    <td>
					        <input type="text" name="status"
					               value="Pending with IPRU">
					    </td>

					    <td>
					        <input type="number"
					               name="volume"
					               class="volume"
					               value=""
					               onkeyup="calculateTotal()"
					               onchange="calculateTotal()">
					    </td>

					    <td>
					        <input type="text"
					               name="note"
					               value="Pending with IPRU">
					    </td>
					</tr>
										
					<tr>
					    <td>
					        <input type="text" name="status"
					               value="Pending with I-Risk Team">
					    </td>

					    <td>
					        <input type="number"
					               name="volume"
					               class="volume"
					               value=""
					               onkeyup="calculateTotal()"
					               onchange="calculateTotal()">
					    </td>

					    <td>
					        <input type="text"
					               name="note"
					               value="Pending with I-Risk Team">
					    </td>
					</tr>



					<tr>
					    <td>
					        <input type="text" name="status"
					               value="Pending with SRU-Legal">
					    </td>

					    <td>
					        <input type="number"
					               name="volume"
					               class="volume"
					               value=""
					               onkeyup="calculateTotal()"
					               onchange="calculateTotal()">
					    </td>

					    <td>
					        <input type="text"
					               name="note"
					               value="Dependency on SRU & Legal">
					    </td>
					</tr>
				
					<tr>
					    <td>
					        <input type="text" name="status"
					               value="Pending with Central Misselling">
					    </td>

					    <td>
					        <input type="number"
					               name="volume"
					               class="volume"
					               value=""
					               onkeyup="calculateTotal()"
					               onchange="calculateTotal()">
					    </td>

					    <td>
					        <input type="text"
					               name="note"
					               value="Pending with Central Misselling">
					    </td>
					</tr>				
					<tr>
					    <td>
					        <input type="text" name="status"
					               value="Pending with Claim Team">
					    </td>

					    <td>
					        <input type="number"
					               name="volume"
					               class="volume"
					               value=""
					               onkeyup="calculateTotal()"
					               onchange="calculateTotal()">
					    </td>

					    <td>
					        <input type="text"
					               name="note"
					               value="Pending with Claim Team">
					    </td>
					</tr>



				<tr class="total-row">
				    <td>Grand Total</td>
				    <td id="grandTotal">0</td>
				    <td></td>
				</tr>
            </tbody>
        </table>

        <div class="btn-section">
            <button type="submit" class="btn-save">
                Save Changes
            </button>
        </div>

    </form>

</div>

<script>

	function calculateTotal() {

	    let total = 0;

	    let volumes = document.querySelectorAll(".volume");

	    volumes.forEach(function(input) {

	        let value = parseInt(input.value) || 0;

	        total += value;
	    });

	    document.getElementById("grandTotal").innerHTML = total;

	    // Hidden field me total set hoga
	    document.getElementById("grandTotalHidden").value = total;
	}

	window.onload = function() {
	    calculateTotal();
	};

</script>
</body>
</html>