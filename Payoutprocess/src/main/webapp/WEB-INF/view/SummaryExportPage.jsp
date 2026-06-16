<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
	<%@ page import="java.text.SimpleDateFormat,java.util.Date" %>
	<%
	    java.util.Calendar cal = java.util.Calendar.getInstance();
	    cal.add(java.util.Calendar.DATE, -1);
	%>

<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Summary Export Dashboard</title>

<link rel="stylesheet"
href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.2/dist/css/bootstrap.min.css">

<style>

	body{
	    background:#f4f4f4;
	    font-family: Arial, Helvetica, sans-serif;
	}

	.summary-container{
	    padding:20px;
	}

	.page-title{
	    text-align:center;
	    font-weight:bold;
	    color:#002060;
	    margin-bottom:20px;
	}

	.table-section{
	    background:white;
	    padding:15px;
	    border-radius:8px;
	    box-shadow:0px 2px 8px rgba(0,0,0,0.15);
	}

	.custom-table{
	    width:100%;
	    border-collapse:collapse;
	    font-size:14px;
	}

	.custom-table th{
	    background:#002060;
	    color:white;
	    border:1px solid black;
	    padding:8px;
	    text-align:center;
	}

	.custom-table td{
	    border:1px solid black;
	    padding:8px;
	    vertical-align:middle;
	    background:#ffffff;
	    color:#000000;
	}

	/* Green row ko normal row jaisa kar diya */
	.green-row{
	    background:#ffffff !important;
	    color:#000000 !important;
	    font-weight:normal !important;
	}

	.green-row td{
	    background:#ffffff !important;
	    color:#000000 !important;
	    font-weight:normal !important;
	}

	.form-control{
	    border:1px solid #ced4da;
	    font-size:13px;
	}

	.form-control:focus{
	    border-color:#0d6efd;
	    box-shadow:0 0 5px rgba(13,110,253,.4);
	}

	.btn-edit{
	    background:#0d6efd;
	    color:white;
	    border:none;
	    padding:6px 12px;
	    border-radius:4px;
	    cursor:pointer;
	}

	.btn-edit:hover{
	    background:#0b5ed7;
	}
<!--.green-row{-->
<!--    background-color:#d4edda;-->
<!--}-->

<!--.green-row td{-->
<!--    color:#155724;-->
<!--    font-weight:bold;-->
<!--}-->

.action-buttons{
    display:flex;
    gap:10px;
    margin-bottom:15px;
}

.btn-save{
    background:#198754;
    color:white;
    border:none;
    padding:8px 18px;
    border-radius:5px;
    cursor:pointer;
    font-weight:bold;
}

.btn-save:hover{
    background:#157347;
}

.btn-export{
    background:#fd7e14;
    color:white;
    border:none;
    padding:8px 18px;
    border-radius:5px;
    cursor:pointer;
    font-weight:bold;
}

.btn-export:hover{
    background:#e66a00;
}

.bottom-buttons{
    display:flex;
    justify-content:flex-end;
    gap:10px;
    margin-top:15px;
}

.summary-table{
    width:100%;
    border-collapse:collapse;
    margin-top:20px;
    font-size:14px;
}

.summary-table th,
.summary-table td{
    border:1px solid #000;
    text-align:center;
    padding:3px;
}

.summary-table th{
    background:#002060;
    color:#fff;
    font-weight:bold;
}

.row-yellow{
    background:#ffff00;
    font-weight:bold;
}

.row-green{
    background:#00b050;
    color:#fff;
    font-weight:bold;
}

.row-orange{
    background:#ffc000;
    font-weight:bold;
}

.summary-table{
    width:100%;
    border-collapse:collapse;
    margin-top:20px;
}

.summary-table th,
.summary-table td{
    border:1px solid #000;
    text-align:center;
    padding:2px;
}

.summary-table th{
    background:#002060;
    color:#fff;
}

.tbl-input{
    width:100%;
    border:none;
    text-align:center;
    background:transparent;
    outline:none;
    font-size:14px;
}

.row-yellow{
    background:#ffff00;
}

.row-green{
    background:#00b050;
}

.row-orange{
    background:#ffc000;
}

.negative-value {
    color: red;
    font-weight: bold;
}

.title-section{
    display:flex;
    justify-content:space-between;
    align-items:center;
    margin-bottom:20px;
}

.page-title{
    margin:0;
}

.back-btn{
    background:#007bff;
    color:white;
    border:none;
    padding:8px 15px;
    border-radius:5px;
    cursor:pointer;
    font-size:14px;
    font-weight:bold;
}

.back-btn:hover{
    background:#0056b3;
}

.grand-total-row td{
    background:#ffff00;
    color:black;
    font-weight:bold;
}

.ok-row td{
    background:#92d050;   /* Green */
    font-weight:bold;
}

</style>

</head>

<form action="${pageContext.request.contextPath}/SummaryExport/saveSummaryExport"
      method="post">
<body>

	<div class="title-section">
	    <h3 class="page-title">SUMMARY EXPORT DASHBOARD</h3>

	    <button type="button"
	            class="back-btn"
	            onclick="window.location.href='${pageContext.request.contextPath}/SummaryExport/SummaryExportPage';">
	        ← Back
	    </button>
	</div>
	
	
	    <div class="table-section">
		


        <table class="custom-table">

			<tr>
			    <th width="4%">Top</th>
			    <th width="18%">7 Items</th>
			    <th width="8%">Type</th>
				<th>
				    Action <%= new SimpleDateFormat("dd-MM-yyyy").format(cal.getTime()) %>
				</th>
			    <th width="10%">Action</th>
			</tr>
<!--            <tr>-->
<!--                <td align="center">1</td>-->
<!--                <td><b>Tracking of TAT</b></td>-->
<!--                <td><b>Quantity</b></td>-->
<!--                <td>-->
<!--                    <input type="text" class="form-control"-->
<!--                    value="> 07 days 189 cases please refer below summary.">-->
<!--                </td>-->
<!--                <td align="center">-->
<!--                    <button class="btn-edit">Edit Table</button>-->
<!--                </td>-->
<!--            </tr>-->

<tr>
    <td align="center">1</td>
    <td><b>Tracking of TAT</b></td>
    <td><b>Quantity</b></td>
    <td>
        <input type="text" class="form-control"
		name="action1"
value="> 07 days ${sessionScope.grandTotal} cases please refer below summary."	   </td>
	<td align="center">
	    <button type="button"
	            class="btn-edit"
	            onclick="window.location.href='${pageContext.request.contextPath}/SummaryExport/EditTable';">
	        Edit Table
	    </button>
	</td></tr>
            <tr class="green-row">
                <td align="center">2</td>
                <td>Client level checks</td>
                <td>Quality</td>
                <td>
					<input type="text"
					       name="action2"
					       class="form-control"
					       value="MWPA, Assignee and Client level changes checked and closed">                </td>
                <td align="center">
                    <button class="btn-edit">Edit Table</button>
                </td>
            </tr>

            <tr>
                <td align="center">3</td>
                <td><b>TOF control</b></td>
                <td><b>Control</b></td>
				<td>
				    <input type="text"
					name="action3"
				           class="form-control"
value="TOF Control MIS - Total Cases received - ${empty sessionScope.totalCases ? 0 : sessionScope.totalCases} TOF Done ${empty sessionScope.tofDone ? 0 : sessionScope.tofDone} Pending - ${empty sessionScope.pending ? 0 : sessionScope.pending} Call Closed - ${empty sessionScope.callClosed ? 0 : sessionScope.callClosed}"				</td>				<td align="center">
				    <button type="button"
				            class="btn-edit"
				            onclick="window.location.href='${pageContext.request.contextPath}/SummaryExport/TOFControl';">
				        Edit Table
				    </button>
				</td>            </tr>

				<tr>
				    <td align="center">4</td>
				    <td><b>D1 & D2 upload control</b></td>
				    <td><b>Control</b></td>

				    <td>
				        <input type="text"
				               name="action4"
				               class="form-control"
				               value="${empty sessionScope.totalCount ? 0 : sessionScope.totalCount} Cases actioned at D1 and D2.">
				    </td>

				    <td align="center">
				        <button type="button"
				                class="btn-edit"
				                onclick="window.location.href='${pageContext.request.contextPath}/SummaryExport/D1D2Control';">
				            Edit Table
				        </button>
				    </td>
				</tr>
				<tr>
				    <td align="center">5</td>

				    <td><b>Items not covered by CNC</b></td>

				    <td><b>MIS</b></td>

				    <td>
						<input type="text"
						       name="action5"
						       class="form-control"
						       value="All &gt; 3 days ${empty sessionScope.greaterThan3 ? 0 : sessionScope.greaterThan3} cases &amp; &lt; 03 days ${ (empty sessionScope.sameDay ? 0 : sessionScope.sameDay) + (empty sessionScope.lessThan3 ? 0 : sessionScope.lessThan3) } cases">
				    </td>

				    <td align="center">
				        <button type="button"
				                name="clientEscalations"
				                class="btn-edit"
				                onclick="window.location.href='${pageContext.request.contextPath}/SummaryExport/IPRUFollowUp';">
				            Edit Table
				        </button>
				    </td>
				</tr>
				<tr class="green-row">
				    <td align="center">6</td>
				    <td>Client escalations</td>
				    <td>Complaints</td>
				    <td>
				        <input type="text"
						name="action6"
							 class="form-control"
				               value="Today no customer's complaint's / Blank">
				    </td>
				    <td align="center">
				        <button class="btn-edit">Edit Table</button>
				    </td>
				</tr>            
				
			
                
					
				<tr>
				    <td align="center">7</td>
				    <td><b>Customers Complaints</b></td>
				    <td><b>Email</b></td>

				    <td>
				        <input type="text"
				               name="action7"
				               class="form-control"
				               value="Payout Help desk Pending ${empty sessionScope.pendingEodTotal ? 0 : sessionScope.pendingEodTotal} mails and Fresh ${empty sessionScope.rddTotal ? 0 : sessionScope.rddTotal} mails.">
				    </td>

				    <td align="center">
				        <button type="button"
				                class="btn-edit"
				                onclick="window.open('${pageContext.request.contextPath}/SummaryExport/EODPendingStatus','_blank');">
				            Edit Table
				        </button>
				    </td>
				</tr>				
				
        </table>
		
		<table class="summary-table">

		    <tr>
		        <th>Exceptional Policy</th>
		        <th>mwpa</th>
		        <th>eft</th>
		        <th>nre</th>
		        <th>assn</th>
		        <th>tof</th>
		        <th>sdMed</th>
		        <th>tpp</th>
		        <th>legal</th>
		        <th>ombudsman</th>
		        <th>chequeNre</th>
		        <th>Total</th>
		    </tr>

			<tr class="calc-row">
			    <td>Opening Balance</td>

			    <td><input type="text" name ="openingMwpa" value="0" class="tbl-input" oninput="calculateGrandTotal()"></td>
			    <td><input type="text" name ="openingEft" value="0" class="tbl-input" oninput="calculateGrandTotal()"></td>
			    <td><input type="text" name ="openingNre" value="0" class="tbl-input" oninput="calculateGrandTotal()"></td>
			    <td><input type="text" name ="openingAssn" value="0" class="tbl-input" oninput="calculateGrandTotal()"></td>
			    <td><input type="text" name ="openingTof" value="0" class="tbl-input" oninput="calculateGrandTotal()"></td>
			    <td><input type="text" name ="openingSdMed" value="0" class="tbl-input" oninput="calculateGrandTotal()"></td>
			    <td><input type="text" name ="openingTpp" value="0" class="tbl-input" oninput="calculateGrandTotal()"></td>
			    <td><input type="text" name ="openingLegal" value="0" class="tbl-input" oninput="calculateGrandTotal()"></td>
			    <td><input type="text" name ="openingOmbudsman" value="0" class="tbl-input" oninput="calculateGrandTotal()"></td>
			    <td><input type="text" name ="openingChequeNre" value="0" class="tbl-input" oninput="calculateGrandTotal()"></td>
			    <td><input type="text" name ="openingTotal" value="0" class="tbl-input" readonly></td>
			</tr>

			<tr class="calc-row">
			    <td>Pre-verified number of Fresh cases (CNC)</td>

			    <td><input type="text" name="freshMwpa" value="0" class="tbl-input" oninput="calculateGrandTotal()"></td>
			    <td><input type="text" name="freshEft" value="0" class="tbl-input" oninput="calculateGrandTotal()"></td>
			    <td><input type="text" name="freshNre" value="0" class="tbl-input" oninput="calculateGrandTotal()"></td>
			    <td><input type="text" name="freshAssn" value="0" class="tbl-input" oninput="calculateGrandTotal()"></td>
			    <td><input type="text" name="freshTof" value="0" class="tbl-input" oninput="calculateGrandTotal()"></td>
			    <td><input type="text" name="freshSdMed" value="0" class="tbl-input" oninput="calculateGrandTotal()"></td>
			    <td><input type="text" name="freshTpp" value="0" class="tbl-input" oninput="calculateGrandTotal()"></td>
			    <td><input type="text" name="freshLegal" value="0" class="tbl-input" oninput="calculateGrandTotal()"></td>
			    <td><input type="text" name="freshOmbudsman" value="0" class="tbl-input" oninput="calculateGrandTotal()"></td>
			    <td><input type="text" name="freshChequeNre" value="0" class="tbl-input" oninput="calculateGrandTotal()"></td>

			    <td><input type="text" name="freshTotal" value="0" class="tbl-input" readonly></td>
			</tr>
		    
			<tr class="grand-total-row">
			    <td><b>Grand Total</b></td>

			    <td><input type="text" name="grandMwpa" class="tbl-input" readonly></td>
			    <td><input type="text" name="grandEft" class="tbl-input" readonly></td>
			    <td><input type="text" name="grandNre" class="tbl-input" readonly></td>
			    <td><input type="text" name="grandAssn" class="tbl-input" readonly></td>
			    <td><input type="text" name="grandTof" class="tbl-input" readonly></td>
			    <td><input type="text" name="grandSdMed" class="tbl-input" readonly></td>
			    <td><input type="text" name="grandTpp" class="tbl-input" readonly></td>
			    <td><input type="text" name="grandLegal" class="tbl-input" readonly></td>
			    <td><input type="text" name="grandOmbudsman" class="tbl-input" readonly></td>
			    <td><input type="text" name="grandChequeNre" class="tbl-input" readonly></td>

			    <td><input type="text" name="grandTotal" class="tbl-input" readonly></td>
			</tr>
		
			<tr class="identified-row">
			    <td>Identified for the day cases</td>

			    <td><input type="text" name="identifiedMwpa" value="0" class="tbl-input identified"></td>
			    <td><input type="text" name="identifiedEft" value="0" class="tbl-input identified"></td>
			    <td><input type="text" name="identifiedNre" value="0" class="tbl-input identified"></td>
			    <td><input type="text" name="identifiedAssn" value="0" class="tbl-input identified"></td>
			    <td><input type="text" name="identifiedTof" value="0" class="tbl-input identified"></td>
			    <td><input type="text" name="identifiedSdMed" value="0" class="tbl-input identified"></td>
			    <td><input type="text" name="identifiedTpp" value="0" class="tbl-input identified"></td>
			    <td><input type="text" name="identifiedLegal" value="0" class="tbl-input identified"></td>
			    <td><input type="text" name="identifiedOmbudsman" value="0" class="tbl-input identified"></td>
			    <td><input type="text" name="identifiedChequeNre" value="0" class="tbl-input identified"></td>
			    <td><input type="text" name="identifiedTotal" value="0" class="tbl-input identified"></td>
			</tr>			
			
			<tr class="ok-row">
			    <td>Ok Case</td>

			    <td><input type="text" name="okMwpa" value="0" class="tbl-input" onkeyup="calculateGrandTotal()"></td>
			    <td><input type="text" name="okEft" value="0" class="tbl-input" onkeyup="calculateGrandTotal()"></td>
			    <td><input type="text" name="okNre" value="0" class="tbl-input" onkeyup="calculateGrandTotal()"></td>
			    <td><input type="text" name="okAssn" value="0" class="tbl-input" onkeyup="calculateGrandTotal()"></td>
			    <td><input type="text" name="okTof" value="0" class="tbl-input" onkeyup="calculateGrandTotal()"></td>
			    <td><input type="text" name="okSdMed" value="0" class="tbl-input" onkeyup="calculateGrandTotal()"></td>
			    <td><input type="text" name="okTpp" value="0" class="tbl-input" onkeyup="calculateGrandTotal()"></td>
			    <td><input type="text" name="okLegal" value="0" class="tbl-input" onkeyup="calculateGrandTotal()"></td>
			    <td><input type="text" name="okOmbudsman" value="0" class="tbl-input" onkeyup="calculateGrandTotal()"></td>
			    <td><input type="text" name="okChequeNre" value="0" class="tbl-input" onkeyup="calculateGrandTotal()"></td>

			    <td><input type="text" name="okTotal" value="0" class="tbl-input" readonly></td>
			</tr>
			
			<tr class="notok-row">
			    <td>Not Ok Case</td>

			    <td><input type="text" name="notOkMwpa" value="0" class="tbl-input notok"></td>
			    <td><input type="text" name="notOkEft" value="0" class="tbl-input notok"></td>
			    <td><input type="text" name="notOkNre" value="0" class="tbl-input notok"></td>
			    <td><input type="text" name="notOkAssn" value="0" class="tbl-input notok"></td>
			    <td><input type="text" name="notOkTof" value="0" class="tbl-input notok"></td>
			    <td><input type="text" name="notOkSdMed" value="0" class="tbl-input notok"></td>
			    <td><input type="text" name="notOkTpp" value="0" class="tbl-input notok"></td>
			    <td><input type="text" name="notOkLegal" value="0" class="tbl-input notok"></td>
			    <td><input type="text" name="notOkOmbudsman" value="0" class="tbl-input notok"></td>
			    <td><input type="text" name="notOkChequeNre" value="0" class="tbl-input notok"></td>

			    <td><input type="text" name="notOkTotal" value="0" class="tbl-input" readonly></td>
			</tr>			
			<tr class="row-yellow closing-row">
			    <td>Closing balance</td>

			    <td><input type="text" name="closingMwpa" class="tbl-input" readonly></td>
			    <td><input type="text" name="closingEft" class="tbl-input" readonly></td>
			    <td><input type="text" name="closingNre" class="tbl-input" readonly></td>
			    <td><input type="text" name="closingAssn" class="tbl-input" readonly></td>
			    <td><input type="text" name="closingTof" class="tbl-input" readonly></td>
			    <td><input type="text" name="closingSdMed" class="tbl-input" readonly></td>
			    <td><input type="text" name="closingTpp" class="tbl-input" readonly></td>
			    <td><input type="text" name="closingLegal" class="tbl-input" readonly></td>
			    <td><input type="text" name="closingOmbudsman" class="tbl-input" readonly></td>
			    <td><input type="text" name="closingChequeNre" class="tbl-input" readonly></td>

			    <td><input type="text" name="closingTotal" class="tbl-input" readonly></td>
			</tr>
		</table>
		
		<script>
		
			function calculateGrandTotal() {

			    let rows = document.querySelectorAll(".calc-row");

			    if(rows.length < 2){
			        return;
			    }

			    let openingInputs = rows[0].querySelectorAll(".tbl-input");
			    let freshInputs = rows[1].querySelectorAll(".tbl-input");

			    let grandInputs =
			        document.querySelector(".grand-total-row")
			                .querySelectorAll(".tbl-input");

			    let identifiedInputs =
			        document.querySelector(".identified-row")
			                .querySelectorAll(".tbl-input");

			    let okInputs =
			        document.querySelector(".ok-row")
			                .querySelectorAll(".tbl-input");

			    let notOkInputs =
			        document.querySelector(".notok-row")
			                .querySelectorAll(".tbl-input");

			    let closingInputs =
			        document.querySelector(".closing-row")
			                .querySelectorAll(".tbl-input");

			    let openingRowTotal = 0;
			    let freshRowTotal = 0;
			    let identifiedRowTotal = 0;
			    let okRowTotal = 0;
			    let notOkRowTotal = 0;
			    let grandRowTotal = 0;
			    let closingRowTotal = 0;

			    // 10 data columns only
			    for(let i = 0; i < 10; i++) {

			        let opening = parseInt(openingInputs[i].value) || 0;
			        let fresh = parseInt(freshInputs[i].value) || 0;
			        let identified = parseInt(identifiedInputs[i].value) || 0;
			        let okVal = parseInt(okInputs[i].value) || 0;

			        // Row Totals
			        openingRowTotal += opening;
			        freshRowTotal += fresh;
			        identifiedRowTotal += identified;
			        okRowTotal += okVal;

			        // Grand Total = Opening + Fresh
			        let grand = opening + fresh;
			        grandInputs[i].value = grand;
			        grandRowTotal += grand;

			        // Not Ok = Identified - Ok
			        let notOk = identified - okVal;
			        notOkInputs[i].value = notOk;
			        notOkRowTotal += notOk;

			        // Closing = Grand - Ok
			        let closing = grand - okVal;
			        closingInputs[i].value = closing;
			        closingRowTotal += closing;

			        if(notOk < 0){
			            notOkInputs[i].classList.add("negative-value");
			        } else {
			            notOkInputs[i].classList.remove("negative-value");
			        }
			    }

			    // Last Total Column

			    document.getElementsByName("openingTotal")[0].value =
			        openingRowTotal;

			    document.getElementsByName("freshTotal")[0].value =
			        freshRowTotal;

			    document.getElementsByName("identifiedTotal")[0].value =
			        identifiedRowTotal;

			    document.getElementsByName("okTotal")[0].value =
			        okRowTotal;

			    document.getElementsByName("notOkTotal")[0].value =
			        notOkRowTotal;

			    document.getElementsByName("closingTotal")[0].value =
			        closingRowTotal;

			    document.getElementsByName("grandTotal")[0].value =
			        grandRowTotal;
			}

			window.onload = function () {

			    document.querySelectorAll(".tbl-input").forEach(function(input){
			        input.addEventListener("keyup", calculateGrandTotal);
			        input.addEventListener("change", calculateGrandTotal);
			    });

			    calculateGrandTotal();
			};		
		</script>
		
				<div class="bottom-buttons">
		    <button type="button"
		            class="btn-save"
		            onclick="document.forms[0].submit();">
		        Save
		    </button>

			<button type="button"
			        class="btn-export"
			        onclick="window.location.href='${pageContext.request.contextPath}/SummaryExport/ExportFile';">
			    Export File
			</button>		</div>

    </div>

</div>

</form>

</body>
</html>