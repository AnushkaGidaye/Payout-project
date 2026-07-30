<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>

<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>IPRU Follow Up Report</title>

<style>

body{
    font-family: Arial, Helvetica, sans-serif;
    background:#f4f6f9;
    margin:20px;
}

.container{
    width:95%;
    margin:auto;
}

.heading{
    background:#002060;
    color:white;
    padding:12px;
    text-align:center;
    font-size:18px;
    font-weight:bold;
    border-radius:5px 5px 0 0;
}

.report-table{
    width:100%;
    border-collapse:collapse;
    background:white;
    box-shadow:0 2px 10px rgba(0,0,0,0.15);
}

.report-table th{
    background:#003a99;
    color:white;
    border:1px solid #ccc;
    padding:10px;
    text-align:center;
}

.report-table td{
    border:1px solid #ccc;
    padding:8px;
}

.report-table tr:nth-child(even){
    background:#f8f9fc;
}

.count-input{
    width:80px;
    text-align:center;
    border:1px solid #ccc;
    padding:4px;
}

.total-row{
    background:#002060 !important;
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
    border-radius:4px;
    cursor:pointer;
}

.btn-save:hover{
    background:#003a99;
}

.count-input{
    width:70px;
    text-align:center;
    border:1px solid #ccc;
    padding:5px;
    border-radius:3px;
}

</style>

<script>

function calculateTotal() {

    let total0Day = 0;
    let total1to3 = 0;
    let total3plus = 0;

    let rows = document.querySelectorAll(".data-row");

    rows.forEach(function(row){

        let day0 = parseInt(row.querySelector(".day0").value) || 0;
        let day1to3 = parseInt(row.querySelector(".day1to3").value) || 0;
        let day3plus = parseInt(row.querySelector(".day3plus").value) || 0;

        let rowTotal = day0 + day1to3 + day3plus;

        row.querySelector(".rowTotal").innerHTML = rowTotal;

        total0Day += day0;
        total1to3 += day1to3;
        total3plus += day3plus;
    });

    let grandTotal = total0Day + total1to3 + total3plus;

    document.getElementById("total0Day").innerHTML = total0Day;
    document.getElementById("total1to3").innerHTML = total1to3;
    document.getElementById("total3plus").innerHTML = total3plus;
    document.getElementById("grandTotal").innerHTML = grandTotal;

	document.getElementById("sameDayHidden").value = total0Day;
	document.getElementById("lessThan3Hidden").value = total1to3;
	document.getElementById("greaterThan3Hidden").value = total3plus;
}

window.onload = function(){
    calculateTotal();
};

</script>
</head>
<body>

<div class="container">

<div class="heading">
    IPRU Follow Up Report
</div>

<form action="${pageContext.request.contextPath}/SummaryExport/saveIPRUFollowUp"
      method="post">
	  
<input type="hidden" id="sameDayHidden" name="sameDay">

<input type="hidden" id="lessThan3Hidden" name="lessThan3">
<input type="hidden" id="greaterThan3Hidden" name="greaterThan3">



<table class="report-table">

<thead>
<tr>
    <th>Remarks</th>
    <th>0 Day</th>
    <th>1 - 3 Days</th>
    <th>> 3 Days</th>
    <th>Grand Total</th>
</tr>
</thead>

<tbody>

	<tr class="data-row">

<!--	    <td>Follow Up With IPRU</td>-->
		<td>
			Follow Up With IPRU
			        <input type="hidden"
						   name="remark"
			               class="count-input remark"
			               value="Follow Up With IPRU"
			               >
			    </td>


	    <td>
	        <input type="number"
				   name="day0"
	               class="count-input day0"
	               value="0"
	               onkeyup="calculateTotal()"
	               onchange="calculateTotal()">
	    </td>

	    <td>
	        <input type="number"
					name="day1to3"
	               class="count-input day1to3"
	               value="0"
	               onkeyup="calculateTotal()"
	               onchange="calculateTotal()">
	    </td>

	    <td>
	        <input type="number"
			name="day3plus"
	               class="count-input day3plus"
	               value="0"
	               onkeyup="calculateTotal()"
	               onchange="calculateTotal()">
	    </td>

	    <td class="rowTotal">0</td>

	</tr>
	<tr class="data-row">

<!--	    <td>Awaiting Re.1 Response</td>-->

	    <td>
			Awaiting Re.1 Response
	        <input type="hidden" class="count-input remark"
			name="remark"
	               value="Awaiting Re.1 Response"
	               >
	    </td>

	    <td>
	        <input type="number" class="count-input day0"
			name="day0"
	               value="0"
	               onkeyup="calculateTotal()"
				   onchange="calculateTotal()">
	    </td>
		
		<td>
		        <input type="number"
		               name="day1to3"
		               class="count-input day1to3"
		               value="0"
					   onkeyup="calculateTotal()"
					      onchange="calculateTotal()">
		    </td>

	    <td>
	        <input type="number" class="count-input day3plus"
			name="day3plus"
	               value="0"
	               onkeyup="calculateTotal()"
				   onchange="calculateTotal()">
	    </td>

	    <td class="rowTotal">0</td>

	</tr>
	
	
	<tr class="data-row">

<!--	    <td>Awaiting UTRN Payment</td>-->

	    <td>
			Awaiting UTRN Payment
	        <input type="hidden"
			name="remark"
	               class="count-input remark"
	               value="Awaiting UTRN Payment"
	               >
	    </td>

	    <td>
	        <input type="number"
			name="day0"
	               class="count-input day0"
	               value="0"
	               onkeyup="calculateTotal()"
	               onchange="calculateTotal()">
	    </td>
		
		<td>
			        <input type="number"
					name="day1to3"
			               class="count-input day1to3"
			               value="0"
			               onkeyup="calculateTotal()"
			               onchange="calculateTotal()">
			    </td>
		
		

	    <td>
	        <input type="number"
			name="day3plus"
	               class="count-input day3plus"
	               value="0"
	               onkeyup="calculateTotal()"
	               onchange="calculateTotal()">
	    </td>

	    <td class="rowTotal">0</td>

	</tr>
	<tr class="data-row">

<!--	    <td>Assigned to SRU for Requirement</td>-->
		<td>
			Assigned to SRU for Requirement
			        <input type="hidden"
					name="remark"
			               class="count-input remark"
			               value="Assigned to SRU for Requirement"
			               >
			    </td>
	    <td>
	        <input type="number"
			name="day0"
	               class="count-input day0"
	               value="0"
	               onkeyup="calculateTotal()"
	               onchange="calculateTotal()">
	    </td>

	    <td>
	        <input type="number"
			name="day1to3"
	               class="count-input day1to3"
	               value="0"
	               onkeyup="calculateTotal()"
	               onchange="calculateTotal()">
	    </td>

	    <td>
	        <input type="number"
			name="day3plus"
	               class="count-input day3plus"
	               value="0"
	               onkeyup="calculateTotal()"
	               onchange="calculateTotal()">
	    </td>

	    <td class="rowTotal">0</td>

	</tr>
	<tr class="data-row">

<!--	    <td>Annuity Case</td>-->
		<td>
			Annuity Case
			        <input type="hidden"
					name="remark"
			               class="count-input remark"
			               value="Annuity Case"
			               >
			    </td>

	    <td>
	        <input type="number"
			name="day0"
	               class="count-input day0"
	               value="0"
	               onkeyup="calculateTotal()"
	               onchange="calculateTotal()">
	    </td>

	    <td>
	        <input type="number"
			name="day1to3"
	               class="count-input day1to3"
	               value="0"
	               onkeyup="calculateTotal()"
	               onchange="calculateTotal()">
	    </td>

	    <td>
	        <input type="number"
			name="day3plus"
	               class="count-input day3plus"
	               value="0"
	               onkeyup="calculateTotal()"
	               onchange="calculateTotal()">
	    </td>
	

	    <td class="rowTotal">0</td>
		</tr>

	<tr class="data-row">

<!--	    <td>Matured</td>-->
		
		<td>
			Matured
			        <input type="hidden"
					name="remark"
			               class="count-input remark"
			               value="Matured"
			               >
			    </td>

	    <td>
	        <input type="number"
			name="day0"
	               class="count-input day0"
	               value="0"
	               onkeyup="calculateTotal()"
	               onchange="calculateTotal()">
	    </td>

	    <td>
	        <input type="number"
			name="day1to3"
	               class="count-input day1to3"
	               value="0"
	               onkeyup="calculateTotal()"
	               onchange="calculateTotal()">
	    </td>

	    <td>
	        <input type="number"
			name="day3plus"
	               class="count-input day3plus"
	               value="0"
	               onkeyup="calculateTotal()"
	               onchange="calculateTotal()">
	    </td>

	    <td class="rowTotal">0</td>

	</tr>
	<tr class="data-row">

<!--	    <td>Assigned to SRU for Closure</td>-->
		
		<td>
			Assigned to SRU for Closure
		        <input type="hidden"
				name="remark"
		               class="count-input remark"
		               value="Assigned to SRU for Closure"
		               >
		    </td>

	    <td>
	        <input type="number"
			name="day0"
	               class="count-input day0"
	               value="0"
	               onkeyup="calculateTotal()"
	               onchange="calculateTotal()">
	    </td>

	    <td>
	        <input type="number"
			name="day1to3"
	               class="count-input day1to3"
	               value="0"
	               onkeyup="calculateTotal()"
	               onchange="calculateTotal()">
	    </td>

	    <td>
	        <input type="number"
			name="day3plus"
	               class="count-input day3plus"
	               value="0"
	               onkeyup="calculateTotal()"
	               onchange="calculateTotal()">
	    </td>

	    <td class="rowTotal">0</td>

	</tr>
	<tr class="data-row">

<!--	    <td>WIP</td>-->
		
		<td>
			WIP
			        <input type="hidden"
					name="remark"
			               class="count-input remark"
			               value="WIP"
			               >
			    </td>

	    <td>
	        <input type="number"
			name="day0"
	               class="count-input day0"
	               value="0"
	               onkeyup="calculateTotal()"
	               onchange="calculateTotal()">
	    </td>

	    <td>
	        <input type="number"
			name="day1to3"
	               class="count-input day1to3"
	               value="0"
	               onkeyup="calculateTotal()"
	               onchange="calculateTotal()">
	    </td>

	    <td>
	        <input type="number"
			name="day3plus"
	               class="count-input day3plus"
	               value="0"
	               onkeyup="calculateTotal()"
	               onchange="calculateTotal()">
	    </td>

	    <td class="rowTotal">0</td>
		</tr>

	<tr class="data-row">

<!--	    <td>Payment process done</td>-->
		
		<td>
			Payment process done
			        <input type="hidden"
					name="remark"
			               class="count-input remark"
			               value="Payment process done"
			              >
			    </td>

	    <td>
	        <input type="number"
			name="day0"
	               class="count-input day0"
	               value="0"
	               onkeyup="calculateTotal()"
	               onchange="calculateTotal()">
	    </td>

	    <td>
	        <input type="number"
			name="day1to3"
	               class="count-input day1to3"
	               value="0"
	               onkeyup="calculateTotal()"
	               onchange="calculateTotal()">
	    </td>

	    <td>
	        <input type="number"
			name="day3plus"
	               class="count-input day3plus"
	               value="0"
	               onkeyup="calculateTotal()"
	               onchange="calculateTotal()">
	    </td>

	    <td class="rowTotal">0</td>
		</tr>

	<tr class="data-row">

<!--	    <td>Foreclosure discontinuance done, PRN creation pending from System</td>-->
		
		<td>
			Foreclosure discontinuance done, PRN creation pending from System
			        <input type="hidden"
					name="remark"
			               class="count-input remark"
			               value="Foreclosure discontinuance done, PRN creation pending from System"
			               >
			    </td>
	    <td>
	        <input type="number"
			name="day0"
	               class="count-input day0"
	               value="0"
	               onkeyup="calculateTotal()"
	               onchange="calculateTotal()">
	    </td>

	    <td>
	        <input type="number"
			name="day1to3"
	               class="count-input day1to3"
	               value="0"
	               onkeyup="calculateTotal()"
	               onchange="calculateTotal()">
	    </td>

	    <td>
	        <input type="number"
			name="day3plus"
	               class="count-input day3plus"
	               value="0"
	               onkeyup="calculateTotal()"
	               onchange="calculateTotal()">
	    </td>

	    <td class="rowTotal">0</td>
		</tr>
		

	<tr class="data-row">

<!--	    <td>WIP-PRN Creation</td>-->
		
		<td>
			WIP-PRN Creation
			        <input type="hidden"
					name="remark"
			               class="count-input remark"
			               value="WIP-PRN Creation"
			               >
			    </td>

	    <td>
	        <input type="number"
			name="day0"
	               class="count-input day0"
	               value="0"
	               onkeyup="calculateTotal()"
	               onchange="calculateTotal()">
	    </td>

	    <td>
	        <input type="number"
			name="day1to3"
	               class="count-input day1to3"
	               value="0"
	               onkeyup="calculateTotal()"
	               onchange="calculateTotal()">
	    </td>

	    <td>
	        <input type="number"
			name="day3plus"
	               class="count-input day3plus"
	               value="0"
	               onkeyup="calculateTotal()"
	               onchange="calculateTotal()">
	    </td>

	    <td class="rowTotal">0</td>
		</tr>

	<tr class="data-row">

<!--	    <td>Follow up with IPRU Name Mismatch</td>-->
		
		<td>
			Follow up with IPRU Name Mismatch
			        <input type="hidden"
					name="remark"
			               class="count-input remark"
			               value="Follow up with IPRU Name Mismatch"
			               >
			    </td>

	    <td>
	        <input type="number"
			name="day0"
	               class="count-input day0"
	               value="0"
	               onkeyup="calculateTotal()"
	               onchange="calculateTotal()">
	    </td>

	    <td>
	        <input type="number"
			name="day1to3"
	               class="count-input day1to3"
	               value="0"
	               onkeyup="calculateTotal()"
	               onchange="calculateTotal()">
	    </td>

	    <td>
	        <input type="number"
			name="day3plus"
	               class="count-input day3plus"
	               value="0"
	               onkeyup="calculateTotal()"
	               onchange="calculateTotal()">
	    </td>

	    <td class="rowTotal">0</td>
		</tr> 

	<tr class="data-row">

<!--	    <td>Follow up with IPRU - Assignee Case</td>-->
		
		<td>
			Follow up with IPRU - Assignee Case
			        <input type="hidden"
					name="remark"
			               class="count-input remark"
			               value="Follow up with IPRU - Assignee Case"
			               >
			    </td>

	    <td>
	        <input type="number"
			name="day0"
	               class="count-input day0"
	               value="0"
	               onkeyup="calculateTotal()"
	               onchange="calculateTotal()">
	    </td>

	    <td>
	        <input type="number"
			name="day1to3"
	               class="count-input day1to3"
	               value="0"
	               onkeyup="calculateTotal()"
	               onchange="calculateTotal()">
	    </td>

	    <td>
	        <input type="number"
			name="day3plus"
	               class="count-input day3plus"
	               value="0"
	               onkeyup="calculateTotal()"
	               onchange="calculateTotal()">
	    </td>

	    <td class="rowTotal">0</td>
		</tr>

	<tr class="data-row">

<!--	    <td>Follow up with IPRU - Do not reinstate</td>-->
		
		<td>
			Follow up with IPRU - Do not reinstate
			        <input type="hidden"
					name="remark"
			               class="count-input remark"
			               value="Follow up with IPRU - Do not reinstate"
			              >
			    </td>
	    <td>
	        <input type="number"
			name="day0"
	               class="count-input day0"
	               value="0"
	               onkeyup="calculateTotal()"
	               onchange="calculateTotal()">
	    </td>

	    <td>
	        <input type="number"
			name="day1to3"
	               class="count-input day1to3"
	               value="0"
	               onkeyup="calculateTotal()"
	               onchange="calculateTotal()">
	    </td>

	    <td>
	        <input type="number"
			name="day3plus"
	               class="count-input day3plus"
	               value="0"
	               onkeyup="calculateTotal()"
	               onchange="calculateTotal()">
	    </td>

	    <td class="rowTotal">0</td>

	</tr>
	
	<tr class="data-row">

<!--	    <td>Follow up with IPRU - For Payment Reason</td>-->
		
		<td>
			Follow up with IPRU - For Payment Reason
			        <input type="hidden"
					name="remark"
			               class="count-input remark"
			               value="Follow up with IPRU - For Payment Reason"
			               >
			    </td>
	    <td>
	        <input type="number"
			name="day0"
	               class="count-input day0"
	               value="0"
	               onkeyup="calculateTotal()"
	               onchange="calculateTotal()">
	    </td>

	    <td>
	        <input type="number"
			name="day1to3"
	               class="count-input day1to3"
	               value="0"
	               onkeyup="calculateTotal()"
	               onchange="calculateTotal()">
	    </td>

	    <td>
	        <input type="number"
			name="day3plus"
	               class="count-input day3plus"
	               value="0"
	               onkeyup="calculateTotal()"
	               onchange="calculateTotal()">
	    </td>

	    <td class="rowTotal">0</td>

	</tr>
	
	<tr class="data-row">

<!--	    <td>Follow up with IPRU - For Cheque confirmation</td>-->
		
		<td>
			Follow up with IPRU - For Cheque confirmation
			        <input type="hidden"
					name="remark"
			               class="count-input remark"
			               value="Follow up with IPRU - For Cheque confirmation"
			               >
			    </td>
	    <td>
	        <input type="number"
			name="day0"
	               class="count-input day0"
	               value="0"
	               onkeyup="calculateTotal()"
	               onchange="calculateTotal()">
	    </td>

	    <td>
	        <input type="number"
			name="day1to3"
	               class="count-input day1to3"
	               value="0"
	               onkeyup="calculateTotal()"
	               onchange="calculateTotal()">
	    </td>

	    <td>
	        <input type="number"
			name="day3plus"
	               class="count-input day3plus"
	               value="0"
	               onkeyup="calculateTotal()"
	               onchange="calculateTotal()">
	    </td>

	    <td class="rowTotal">0</td>

	</tr>
	
	<tr class="data-row">

<!--	    <td>Follow up with IPRU- TDS Call Closure</td>-->
		
		<td>
			Follow up with IPRU- TDS Call Closure
			        <input type="hidden"
					name="remark"
			               class="count-input remark"
			               value="Follow up with IPRU- TDS Call Closure"
			               >
			    </td>

	    <td>
	        <input type="number"
			name="day0"
	               class="count-input day0"
	               value="0"
	               onkeyup="calculateTotal()"
	               onchange="calculateTotal()">
	    </td>

	    <td>
	        <input type="number"
			name="day1to3"
	               class="count-input day1to3"
	               value="0"
	               onkeyup="calculateTotal()"
	               onchange="calculateTotal()">
	    </td>

	    <td>
	        <input type="number"
			name="day3plus"
	               class="count-input day3plus"
	               value="0"
	               onkeyup="calculateTotal()"
	               onchange="calculateTotal()">
	    </td>

	    <td class="rowTotal">0</td>

	</tr>
	
	<tr class="data-row">

<!--		    <td>Follow up with IPRU- TDS Confirmation</td>-->
			
			
			<td>
				Follow up with IPRU- TDS Confirmation
					        <input type="hidden"
							name="remark"
					               class="count-input remark"
					               value="Follow up with IPRU- TDS Confirmation"
					               >
					    </td>
		    <td>
		        <input type="number"
				name="day0"
		               class="count-input day0"
		               value="0"
		               onkeyup="calculateTotal()"
		               onchange="calculateTotal()">
		    </td>

		    <td>
		        <input type="number"
				name="day1to3"
		               class="count-input day1to3"
		               value="0"
		               onkeyup="calculateTotal()"
		               onchange="calculateTotal()">
		    </td>

		    <td>
		        <input type="number"
				name="day3plus"
		               class="count-input day3plus"
		               value="0"
		               onkeyup="calculateTotal()"
		               onchange="calculateTotal()">
		    </td>

		    <td class="rowTotal">0</td>

		</tr>
		
		<tr class="data-row">

<!--			    <td>Follow up with IPRU- Death Certificate name different</td>-->
				
				<td>
					Follow up with IPRU- Death Certificate name different
							        <input type="hidden"
									name="remark"
							               class="count-input remark"
							               value="Follow up with IPRU- Death Certificate name different"
							               >
							    </td>

			    <td>
			        <input type="number"
					name="day0"
			               class="count-input day0"
			               value="0"
			               onkeyup="calculateTotal()"
			               onchange="calculateTotal()">
			    </td>

			    <td>
			        <input type="number"
					name="day1to3"
			               class="count-input day1to3"
			               value="0"
			               onkeyup="calculateTotal()"
			               onchange="calculateTotal()">
			    </td>

			    <td>
			        <input type="number"
					name="day3plus"
			               class="count-input day3plus"
			               value="0"
			               onkeyup="calculateTotal()"
			               onchange="calculateTotal()">
			    </td>

			    <td class="rowTotal">0</td>

		</tr>
			
		<tr class="data-row">

<!--				<td>Follow up with IPRU- No Amount</td>-->
				
				<td>
					Follow up with IPRU- No Amount
								<input type="hidden"
								name="remark"
									     	class="count-input remark"
									        value="Follow up with IPRU- No Amount"
									        >
								</td>
				<td>
				<input type="number"
				name="day0"
					     	class="count-input day0"
					        value="0"
					        onkeyup="calculateTotal()"
					        onchange="calculateTotal()">
				</td>

				<td>
					<input type="number"
					name="day1to3"
					        class="count-input day1to3"
					        value="0"
					        onkeyup="calculateTotal()"
					        onchange="calculateTotal()">
				</td>

					    <td>
					        <input type="number"
							name="day3plus"
					               class="count-input day3plus"
					               value="0"
					               onkeyup="calculateTotal()"
					               onchange="calculateTotal()">
					    </td>

					    <td class="rowTotal">0</td>

					</tr>
					
					
					<tr class="data-row">

<!--										    <td>Follow up with IPRU- NPS Case</td>-->
											
											<td>
												Follow up with IPRU- NPS Case
																					        <input type="hidden"
																							name="remark"
																					               class="count-input remark"
																					               value="Follow up with IPRU- NPS Case"
																					               >
																					    </td>

										    <td>
										        <input type="number"
												name="day0"
										               class="count-input day0"
										               value="0"
										               onkeyup="calculateTotal()"
										               onchange="calculateTotal()">
										    </td>

										    <td>
										        <input type="number"
												name="day1to3"
										               class="count-input day1to3"
										               value="0"
										               onkeyup="calculateTotal()"
										               onchange="calculateTotal()">
										    </td>

										    <td>
										        <input type="number"
												name="day3plus"
										               class="count-input day3plus"
										               value="0"
										               onkeyup="calculateTotal()"
										               onchange="calculateTotal()">
										    </td>

										    <td class="rowTotal">0</td>

					</tr>
					<tr class="data-row">

<!--															    <td>Follow up with Cops Team for NPS confirmation</td>-->
																
																
																<td>
																	Follow up with Cops Team for NPS confirmation
																														        <input type="hidden"
																																name="remark"
																														               class="count-input remark"
																														               value="Follow up with Cops Team for NPS confirmation"
																														               >
																														    </td>

															    <td>
															        <input type="number"
																	name="day0"
															               class="count-input day0"
															               value="0"
															               onkeyup="calculateTotal()"
															               onchange="calculateTotal()">
															    </td>

															    <td>
															        <input type="number"
																	name="day1to3"
															               class="count-input day1to3"
															               value="0"
															               onkeyup="calculateTotal()"
															               onchange="calculateTotal()">
															    </td>

															    <td>
															        <input type="number"
																	name="day3plus"
															               class="count-input day3plus"
															               value="0"
															               onkeyup="calculateTotal()"
															               onchange="calculateTotal()">
															    </td>

															    <td class="rowTotal">0</td>

															</tr>
					<tr class="data-row">

<!--						<td>Follow up with IPRU- TDS Reversal</td>-->
						<td>
							Follow up with IPRU- TDS Reversal
														<input type="hidden"
														name="remark"
															class="count-input remark"
															value="Follow up with IPRU- TDS Reversal"
															>
													</td>


								<td>
									<input type="number"
									name="day0"
										class="count-input day0"
										value="0"
										onkeyup="calculateTotal()"
										onchange="calculateTotal()">
								</td>

								<td>
									<input type="number"
									name="day1to3"
										class="count-input day1to3"
										value="0"
										onkeyup="calculateTotal()"
										onchange="calculateTotal()">
								</td>

								<td>
									 <input type="number"
									 name="day3plus"
										class="count-input day3plus"
										value="0"
										onkeyup="calculateTotal()"
										onchange="calculateTotal()">
								</td>

							<td class="rowTotal">0</td>

					</tr>
					<tr class="data-row">

<!--										<td>Follow up with IPRU for Closure</td>-->
										
										<td>
											Follow up with IPRU for Closure
																							<input type="hidden"
																							name="remark"
																								class="count-input remark"
																								value="Follow up with IPRU for Closure"
																								>
																						</td>

												<td>
													<input type="number"
													name="day0"
														class="count-input day0"
														value="0"
														onkeyup="calculateTotal()"
														onchange="calculateTotal()">
												</td>

												<td>
													<input type="number"
													name="day1to3"
														class="count-input day1to3"
														value="0"
														onkeyup="calculateTotal()"
														onchange="calculateTotal()">
												</td>

												<td>
													 <input type="number"
													 name="day3plus"
														class="count-input day3plus"
														value="0"
														onkeyup="calculateTotal()"
														onchange="calculateTotal()">
												</td>

											<td class="rowTotal">0</td>

									</tr>
									
									<tr class="data-row">

<!--														<td>Fresh Cases</td>-->
														
														<td>
															Fresh Cases
																															<input type="hidden"
																															name="remark"
																																class="count-input remark"
																																value="Fresh Cases"
																																>
																														</td>

																<td>
																	<input type="number"
																	name="day0"
																		class="count-input day0"
																		value="0"
																		onkeyup="calculateTotal()"
																		onchange="calculateTotal()">
																</td>

																<td>
																	<input type="number"
																	name="day1to3"
																		class="count-input day1to3"
																		value="0"
																		onkeyup="calculateTotal()"
																		onchange="calculateTotal()">
																</td>

																<td>
																	 <input type="number"
																	 name="day3plus"
																		class="count-input day3plus"
																		value="0"
																		onkeyup="calculateTotal()"
																		onchange="calculateTotal()">
																</td>

															<td class="rowTotal">0</td>

													</tr>
													
													
													<tr class="data-row">

<!--																		<td>Fresh call logged - Assignment Closed</td>-->
																		
																		<td>
																			Fresh call logged - Assignment Closed
																																							<input type="hidden"
																																							name="remark"
																																								class="count-input remark"
																																								value="Fresh call logged - Assignment Closed"
																																								>
																																						</td>

																				<td>
																					<input type="number"
																					name="day0"
																						class="count-input day0"
																						value="0"
																						onkeyup="calculateTotal()"
																						onchange="calculateTotal()">
																				</td>

																				<td>
																					<input type="number"
																					name="day1to3"
																						class="count-input day1to3"
																						value="0"
																						onkeyup="calculateTotal()"
																						onchange="calculateTotal()">
																				</td>

																				<td>
																					 <input type="number"
																					 name="day3plus"
																						class="count-input day3plus"
																						value="0"
																						onkeyup="calculateTotal()"
																						onchange="calculateTotal()">
																				</td>

																			<td class="rowTotal">0</td>

																	</tr>





	

																	<tr class="data-row">

<!--																	    <td>Sent to Stop Payment (02-06-2026)</td>-->
																		
																		<td>
																			Sent to Stop Payment (02-06-2026)
																																			        <input type="hidden"
																																					name="remark"
																																			               class="count-input remark"
																																			               value="Sent to Stop Payment (02-06-2026)"
																																			               >
																																			    </td>

																	    <td>
																	        <input type="number"
																			name="day0"
																	               class="count-input day0"
																	               value="0"
																	               onkeyup="calculateTotal()"
																	               onchange="calculateTotal()">
																	    </td>

																	    <td>
																	        <input type="number"
																			name="day1to3"
																	               class="count-input day1to3"
																	               value="0"
																	               onkeyup="calculateTotal()"
																	               onchange="calculateTotal()">
																	    </td>

																	    <td>
																	        <input type="number"
																			name="day3plus"
																	               class="count-input day3plus"
																	               value="0"
																	               onkeyup="calculateTotal()"
																	               onchange="calculateTotal()">
																	    </td>

																	    <td class="rowTotal">0</td>

																	</tr>



<tr class="data-row">

<!--					<td>TOF Cases</td>-->
					
					<td>
						TOF Cases
													<input type="hidden"
													name="remark"
														class="count-input remark"
														value="TOF Cases"
														>
												</td>

							<td>
								<input type="number"
								name="day0"
									class="count-input day0"
									value="0"
									onkeyup="calculateTotal()"
									onchange="calculateTotal()">
							</td>

							<td>
								<input type="number"
								name="day1to3"
									class="count-input day1to3"
									value="0"
									onkeyup="calculateTotal()"
									onchange="calculateTotal()">
							</td>

							<td>
								 <input type="number"
								 name="day3plus"
									class="count-input day3plus"
									value="0"
									onkeyup="calculateTotal()"
									onchange="calculateTotal()">
							</td>

						<td class="rowTotal">0</td>

				</tr>
<tr class="data-row">

<!--					<td>EFT</td>-->
					
					<td>
						EFT
													<input type="hidden"
													name="remark"
														class="count-input remark"
														value="EFT"
														>
												</td>

							<td>
								<input type="number"
								name="day0"
									class="count-input day0"
									value="0"
									onkeyup="calculateTotal()"
									onchange="calculateTotal()">
							</td>

							<td>
								<input type="number"
								name="day1to3"
									class="count-input day1to3"
									value="0"
									onkeyup="calculateTotal()"
									onchange="calculateTotal()">
							</td>

							<td>
								 <input type="number"
								 name="day3plus"
									class="count-input day3plus"
									value="0"
									onkeyup="calculateTotal()"
									onchange="calculateTotal()">
							</td>

						<td class="rowTotal">0</td>

				</tr>

<tr class="data-row">

<!--					<td>Sent to TOF</td>-->
					
					<td>
						Sent to TOF
													<input type="hidden"
													name="remark"
														class="count-input remark"
														value="Sent to TOF"
														>
												</td>

							<td>
								<input type="number"
								name="day0"
									class="count-input day0"
									value="0"
									onkeyup="calculateTotal()"
									onchange="calculateTotal()">
							</td>

							<td>
								<input type="number"
								name="day1to3"
									class="count-input day1to3"
									value="0"
									onkeyup="calculateTotal()"
									onchange="calculateTotal()">
							</td>

							<td>
								 <input type="number"
								 name="day3plus"
									class="count-input day3plus"
									value="0"
									onkeyup="calculateTotal()"
									onchange="calculateTotal()">
							</td>

						<td class="rowTotal">0</td>

				</tr>

<tr class="data-row">

<!--					<td>Sent to REPAT</td>-->
					
					<td>
						Sent to REPAT
													<input type="hidden"
													name="remark"
														class="count-input remark"
														value="Sent to REPAT"
														>
												</td>

							<td>
								<input type="number"
								name="day0"
									class="count-input day0"
									value="0"
									onkeyup="calculateTotal()"
									onchange="calculateTotal()">
							</td>

							<td>
								<input type="number"
								name="day1to3"
									class="count-input day1to3"
									value="0"
									onkeyup="calculateTotal()"
									onchange="calculateTotal()">
							</td>

							<td>
								 <input type="number"
								 name="day3plus"
									class="count-input day3plus"
									value="0"
									onkeyup="calculateTotal()"
									onchange="calculateTotal()">
							</td>

						<td class="rowTotal">0</td>

				</tr>

<tr class="data-row">

<!--					<td>Sent to Stale Reversal</td>-->
					
					<td>
						Sent to Stale Reversal
													<input type="hidden"
													name="remark"
														class="count-input remark"
														value="Sent to Stale Reversal"
														>
												</td>

							<td>
								<input type="number"
								name="day0"
									class="count-input day0"
									value="0"
									onkeyup="calculateTotal()"
									onchange="calculateTotal()">
							</td>

							<td>
								<input type="number"
								name="day1to3"
									class="count-input day1to3"
									value="0"
									onkeyup="calculateTotal()"
									onchange="calculateTotal()">
							</td>

							<td>
								 <input type="number"
								 name="day3plus"
									class="count-input day3plus"
									value="0"
									onkeyup="calculateTotal()"
									onchange="calculateTotal()">
							</td>

						<td class="rowTotal">0</td>

				</tr>


<tr class="data-row">

<!--					<td>Not Actionable</td>-->
					<td>
						Not Actionable
													<input type="hidden"
													name="remark"
														class="count-input remark"
														value="Not Actionable"
														>
												</td>
							<td>
								<input type="number"
								name="day0"
									class="count-input day0"
									value="0"
									onkeyup="calculateTotal()"
									onchange="calculateTotal()">
							</td>

							<td>
								<input type="number"
								name="day1to3"
									class="count-input day1to3"
									value="0"
									onkeyup="calculateTotal()"
									onchange="calculateTotal()">
							</td>

							<td>
								 <input type="number"
								 name="day3plus"
									class="count-input day3plus"
									value="0"
									onkeyup="calculateTotal()"
									onchange="calculateTotal()">
							</td>

						<td class="rowTotal">0</td>

				</tr>


<tr class="data-row">

<!--					<td>Sent to PRN Reversal</td>-->
					
					<td>
						Sent to PRN Reversal
												<input type="hidden"
												name="remark"
													class="count-input remark"
													value="Sent to PRN Reversal"
													>
											</td>


							<td>
								<input type="number"
								name="day0"
									class="count-input day0"
									value="0"
									onkeyup="calculateTotal()"
									onchange="calculateTotal()">
							</td>

							<td>
								<input type="number"
								name="day1to3"
									class="count-input day1to3"
									value="0"
									onkeyup="calculateTotal()"
									onchange="calculateTotal()">
							</td>

							<td>
								 <input type="number"
								 name="day3plus"
									class="count-input day3plus"
									value="0"
									onkeyup="calculateTotal()"
									onchange="calculateTotal()">
							</td>

						<td class="rowTotal">0</td>

				</tr>


<tr class="data-row">

<!--					<td>Transaction not triggered</td>-->
					
					<td>
						Transaction not triggered
													<input type="hidden"
													name="remark"
														class="count-input remark"
														value="Transaction not triggered"
														>
												</td>

							<td>
								<input type="number"
								name="day0"
									class="count-input day0"
									value="0"
									onkeyup="calculateTotal()"
									onchange="calculateTotal()">
							</td>

							<td>
								<input type="number"
								name="day1to3"
									class="count-input day1to3"
									value="0"
									onkeyup="calculateTotal()"
									onchange="calculateTotal()">
							</td>

							<td>
								 <input type="number"
								 name="day3plus"
									class="count-input day3plus"
									value="0"
									onkeyup="calculateTotal()"
									onchange="calculateTotal()">
							</td>

						<td class="rowTotal">0</td>

				</tr>


<tr class="data-row">

<!--					<td>Assigned to SPC</td>-->
					
					<td>
						Assigned to SPC
													<input type="hidden"
													name="remark"
														class="count-input remark"
														value="Assigned to SPC"
														>
												</td>

							<td>
								<input type="number"
								name="day0"
									class="count-input day0"
									value="0"
									onkeyup="calculateTotal()"
									onchange="calculateTotal()">
							</td>

							<td>
								<input type="number"
								name="day1to3"
									class="count-input day1to3"
									value="0"
									onkeyup="calculateTotal()"
									onchange="calculateTotal()">
							</td>

							<td>
								 <input type="number"
								 name="day3plus"
									class="count-input day3plus"
									value="0"
									onkeyup="calculateTotal()"
									onchange="calculateTotal()">
							</td>

						<td class="rowTotal">0</td>

				</tr>

<tr class="data-row">

<!--					<td>Outbound case</td>-->
					
					<td>
						Outbound case
												<input type="hidden"
												name="remark"
													class="count-input remark"
													value="Outbound case"
													>
											</td>


							<td>
								<input type="number"
								name="day0"
									class="count-input day0"
									value="0"
									onkeyup="calculateTotal()"
									onchange="calculateTotal()">
							</td>

							<td>
								<input type="number"
								name="day1to3"
									class="count-input day1to3"
									value="0"
									onkeyup="calculateTotal()"
									onchange="calculateTotal()">
							</td>

							<td>
								 <input type="number"
								 name="day3plus"
									class="count-input day3plus"
									value="0"
									onkeyup="calculateTotal()"
									onchange="calculateTotal()">
							</td>

						<td class="rowTotal">0</td>

				</tr>




<tr class="data-row">

<!--																    <td>Call closed</td>-->
																	
																	<td>
																		Call closed
																																        <input type="hidden"
																																		name="remark"
																																               class="count-input remark"
																																               value="Call closed"
																																              >
																																    </td>


																    <td>
																        <input type="number"
																		name="day0"
																               class="count-input day0"
																               value="0"
																               onkeyup="calculateTotal()"
																               onchange="calculateTotal()">
																    </td>

																    <td>
																        <input type="number"
																		name="day1to3"
																               class="count-input day1to3"
																               value="0"
																               onkeyup="calculateTotal()"
																               onchange="calculateTotal()">
																    </td>

																    <td>
																        <input type="number"
																		name="day3plus"
																               class="count-input day3plus"
																               value="0"
																               onkeyup="calculateTotal()"
																               onchange="calculateTotal()">
																    </td>

																    <td class="rowTotal">0</td>

																</tr>



<tr class="total-row">

    <td>Grand Total</td>

    <td id="total0Day">0</td>

    <td id="total1to3">0</td>

    <td id="total3plus">0</td>

    <td id="grandTotal">0</td>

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

</body>
</html>