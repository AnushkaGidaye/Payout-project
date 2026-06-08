<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>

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

</style>

</head>
<body>

<div class="container-fluid summary-container">

    <h3 class="page-title">SUMMARY EXPORT DASHBOARD</h3>

    <div class="table-section">
		


        <table class="custom-table">

            <tr>
                <th width="4%">Top</th>
                <th width="18%">7 Items</th>
                <th width="8%">Type</th>
                <th>Action 03-06-2026</th>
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
       value="> 07 days ${grandTotal} cases please refer below summary.">    </td>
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
                    <input type="text" class="form-control"
                    value="MWPA, Assignee and Client level changes checked and closed">
                </td>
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
				           class="form-control"
				           value="TOF Control MIS - Total Cases received - ${empty totalCases ? 79 : totalCases} TOF Done ${empty tofDone ? 41 : tofDone} Pending - ${empty pending ? 26 : pending}">
				</td>				<td align="center">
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
				        <input type="text" class="form-control"
				        value="${empty totalCount ? 2823 : totalCount} Cases actioned at D1 and D2.">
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
				               class="form-control"
				               value="All > 3 days ${empty greaterThan3 ? 147 : greaterThan3} cases & < 03 days ${empty lessThan3 ? 390 : lessThan3} cases.">
				    </td>

				    <td align="center">
				        <button type="button"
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
				        <input type="text" class="form-control"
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
                    <input type="text" class="form-control"
					value="Payout Help desk Pending ${pendingEodTotal} mails and Fresh ${rddTotal} mails."                </td>
				<td align="center">
				    <button class="btn-edit"
				        onclick="window.open('${pageContext.request.contextPath}/SummaryExport/EODPendingStatus','_blank');">
				        Edit Table
				    </button>
				</td>
				</tr>
				
        </table>
		
		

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
		    </button>
		</div>

    </div>

</div>

</body>
</html>