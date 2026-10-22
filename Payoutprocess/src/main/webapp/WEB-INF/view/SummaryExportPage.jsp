
<%@ page language="java" contentType="text/html; charset=ISO-8859-1"
	pageEncoding="ISO-8859-1"%>
<%@taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>
<%@taglib uri="http://www.springframework.org/tags" prefix="spring"%>

<%-- <%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%> --%>
<%@ page import="java.text.SimpleDateFormat,java.util.Date"%>
<%
java.util.Calendar cal = java.util.Calendar.getInstance();
cal.add(java.util.Calendar.DATE, -1);
%>

<%@ page import="java.util.List"%>
<%@ page import="java.util.Map"%>
<!DOCTYPE html>
<html>
<head>
<!-- <meta charset="UTF-8"> -->
<meta charset="ISO-8859-1">

<title>Summary Export Dashboard</title>

<spring:url value="/css/bootstrap.min.css" var="bootstrapmincss" />
<link rel="stylesheet" href="${ bootstrapmincss }">

<spring:url value="../js/bootstrap.min.js" var="bootstrapminjs" />
<script src="${ bootstrapminjs }"></script>

<spring:url value="../js/jquery.min.js" var="jqueryminjs" />
<script src="${ jqueryminjs }"></script>

<spring:url value="../js/jquery-confirm.min.js" var="jqueryconfirmmin" />
<script src="${ jqueryconfirmmin }"></script>

<spring:url value="../js/jquery-ui.min.js" var="jqueryuimin" />
<script src="${ jqueryuimin }"></script>

<spring:url value="../css/jquery-confirm.min.css" var="jqueryconfirmcss" />
<link rel="stylesheet" href="${ jqueryconfirmcss }">

<spring:url value="../css/font-awesome.min.css" var="fontawesome" />
<link rel="stylesheet" href="${ fontawesome }">


<spring:url value="../js/summaryexport.js" var="summaryexportjs" />
<script src="${ summaryexportjs }"></script>

<link rel="stylesheet"
	href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.2/dist/css/bootstrap.min.css">


<link rel="stylesheet" href="../css/summaryexport.css">

</head>


<body>

	<form
		action="${pageContext.request.contextPath}/SummaryExport/saveSummaryExport"
		method="post">

		<div class="title-section">
			<h3 class="page-title">SUMMARY EXPORT DASHBOARD</h3>

			<button type="button" class="back-btn"
				onclick="window.location.href='${pageContext.request.contextPath}/user/main';">
				← Back</button>
		</div>


		<div class="table-section">



			<table class="custom-table">

				<tr>
					<th width="4%">Top</th>
					<th width="18%">7 Items</th>
					<th width="8%">Type</th>
<%-- 					<th>Action <%=new SimpleDateFormat("dd-MM-yyyy").format(cal.getTime())%> --%>
<!-- 					</th> -->
				
<th>
    Action
    <input type="text"
           id="actionDate"
           name="actionDate"
           class="action-date"
           value="<%=new SimpleDateFormat("dd-MM-yyyy").format(cal.getTime())%>"
           autocomplete="off">
</th>
	<th width="10%">Action</th>
				</tr>


				<tr>
					<td align="center">1</td>
					<td><b>Tracking of TAT</b></td>
					<td><b>Quantity</b></td>
					<td><input type="text" class="form-control" name="action1"
						value="> 07 days ${sessionScope.grandTotal} cases please refer below summary.">
					</td>
					<td align="center">
<!-- 						<button type="button" class="btn-edit" -->
<%-- 							onclick="window.location.href='${pageContext.request.contextPath}/SummaryExport/EditTable';"> --%>
<!-- 							Edit Table</button> -->

<button type="button" class="btn-edit"
							onclick="openEditTable('${pageContext.request.contextPath}');">
							Edit Table</button>
					</td>
				</tr>
				<tr class="green-row">
					<td align="center">2</td>
					<td>Client level checks</td>
					<td>Quality</td>
					<td><input type="text" name="action2" class="form-control"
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
					<td><input type="text" name="action3" class="form-control"
						value="TOF Control MIS - Total Cases received - ${empty sessionScope.totalCases ? 0 : sessionScope.totalCases} TOF Done ${empty sessionScope.tofDone ? 0 : sessionScope.tofDone} Pending - ${empty sessionScope.pending ? 0 : sessionScope.pending} Call Closed - ${empty sessionScope.callClosed ? 0 : sessionScope.callClosed}">
					</td>
					<td align="center">
<!-- 						<button type="button" class="btn-edit" -->
<%-- 							onclick="window.location.href='${pageContext.request.contextPath}/SummaryExport/TOFControl';"> --%>
<!-- 							Edit Table</button> -->

<button type="button" class="btn-edit" name="actionDate" 
							onclick="openEditTableTof('${pageContext.request.contextPath}');">
							Edit Table</button>
					</td>
				</tr>

				<tr>
					<td align="center">4</td>
					<td><b>D1 & D2 upload control</b></td>
					<td><b>Control</b></td>

					<td><input type="text" name="action4" class="form-control"
						value="${empty sessionScope.totalCount ? 0 : sessionScope.totalCount} Cases actioned at D1 and D2.">
					</td>

					<td align="center">
						<button type="button" class="btn-edit"
							onclick="window.location.href='${pageContext.request.contextPath}/SummaryExport/D1D2Control';">
							Edit Table</button>
					</td>
				</tr>
				<tr>
					<td align="center">5</td>

					<td><b>Items not covered by CNC</b></td>

					<td><b>MIS</b></td>

					<td><input type="text" name="action5" class="form-control"
						value="All &gt; 3 days ${empty sessionScope.greaterThan3 ? 0 : sessionScope.greaterThan3} cases &amp; &lt; 03 days ${ (empty sessionScope.sameDay ? 0 : sessionScope.sameDay) + (empty sessionScope.lessThan3 ? 0 : sessionScope.lessThan3) } cases">
					</td>

					<td align="center">
						<button type="button" name="clientEscalations" class="btn-edit"
							onclick="window.location.href='${pageContext.request.contextPath}/SummaryExport/IPRUFollowUp';">
							Edit Table</button>
					</td>
				</tr>
				<tr class="green-row">
					<td align="center">6</td>
					<td>Client escalations</td>
					<td>Complaints</td>
					<td><input type="text" name="action6" class="form-control"
						value="Today no customer's complaint's / Blank"></td>
					<td align="center">
						<button class="btn-edit">Edit Table</button>
					</td>
				</tr>




				<tr>
					<td align="center">7</td>
					<td><b>Customers Complaints</b></td>
					<td><b>Email</b></td>

					<td><input type="text" name="action7" class="form-control"
						value="Payout Help desk Pending ${empty sessionScope.pendingEodTotal ? 0 : sessionScope.pendingEodTotal} mails and Fresh ${empty sessionScope.rddTotal ? 0 : sessionScope.rddTotal} mails.">
					</td>

					<td align="center">
						<!-- 				        <button type="button" --> <!-- 				                class="btn-edit" -->
						<%-- 				                onclick="window.open('${pageContext.request.contextPath}/SummaryExport/EODPendingStatus','_blank');"> --%>
						<!-- 				            Edit Table --> <!-- 				        </button> -->

						<button type="button" class="btn-edit"
							onclick="window.location.href='${pageContext.request.contextPath}/SummaryExport/EODPendingStatus';">
							Edit Table</button>
					</td>
				</tr>

			</table>

			<div id="tatSummarySection" style="margin-top: 20px;">

				<table class="summary-table">
					<thead>
						<tr>
							<th>Status</th>
							<th>Volume</th>
							<th>Note</th>
						</tr>
					</thead>

					<tbody id="tatSummaryBody">

						<%
						List<Map<String, Object>> tatSummaryList = (List<Map<String, Object>>) session.getAttribute("tatSummaryList");

						int grandTotal = 0;

						if (tatSummaryList != null) {

							for (Map<String, Object> row : tatSummaryList) {

								int volume = Integer.parseInt(row.get("volume").toString());
								grandTotal += volume;
						%>

						<tr>
							<td><%=row.get("status")%></td>
							<td><%=volume%></td>
							<td><%=row.get("note")%></td>
						</tr>

						<%
						}
						%>

						<tr class="total-row">
							<td><b>Grand Total</b></td>
							<td><b><%=grandTotal%></b></td>
							<td></td>
						</tr>

						<%
						}
						%>

					</tbody>
				</table>

			</div>

			<!--		<h3>TOF Control MIS</h3>-->

			<%@ page import="java.util.*"%>

			<%
			List<Map<String, Object>> tofControlList = (List<Map<String, Object>>) session.getAttribute("tofControlList");

			Integer tofGrandTotal = (Integer) session.getAttribute("grandTotal");
			%>

			<table class="summary-table">
				<tr>
					<th>Remark</th>
					<th>Count</th>
				</tr>

				<%
				if (tofControlList != null) {

					for (Map<String, Object> row : tofControlList) {
				%>

				<tr>
					<td><%=row.get("remark")%></td>
					<td><%=row.get("count")%></td>
				</tr>

				<%
				}
				}
				%>



				<tr>
					<td><b>Grand Total</b></td>
					<td><b><%=tofGrandTotal != null ? tofGrandTotal : 0%></b></td>
				</tr>

			</table>

			<%
			List<Map<String, Object>> ipruFollowUpList = (List<Map<String, Object>>) session.getAttribute("ipruList");

			Integer ipruFollowUpTotal = (Integer) session.getAttribute("ipruSameDay");
			%>

			<h3></h3>

			<table class="summary-table">

				<tr>
					<th>Remarks</th>
					<th>0 Day</th>
					<th>1 - 3 Days</th>
					<th>> 3 Days</th>
					<th>Grand Total</th>
				</tr>

				<%
				if (ipruFollowUpList != null) {

					for (Map<String, Object> row : ipruFollowUpList) {
				%>

				<tr>
					<td><%=row.get("remark")%></td>
					<td><%=row.get("day0")%></td>
					<td><%=row.get("day1to3")%></td>
					<td><%=row.get("day3plus")%></td>
					<td><%=row.get("total")%></td>
				</tr>

				<%
				}

				}
				%>

				<tr class="total-row">
					<td colspan="4"><b>Grand Total</b></td>
					<td><b><%=ipruFollowUpTotal != null ? ipruFollowUpTotal : 0%></b></td>
				</tr>

			</table>

			<%
			List<Map<String, Object>> eodDetailList = (List<Map<String, Object>>) session.getAttribute("eodDetailList");

			Integer detailGrand0 = (Integer) session.getAttribute("detailGrand0");

			Integer detailGrand1to3 = (Integer) session.getAttribute("detailGrand1to3");

			Integer detailGrand3Plus = (Integer) session.getAttribute("detailGrand3Plus");

			Integer detailGrandTotal = (Integer) session.getAttribute("detailGrandTotal");
			%>

			<%
			if (eodDetailList != null && !eodDetailList.isEmpty()) {
			%>

			<!-- 		<table class="summary-table"> -->

			<!-- 		<tr> -->
			<!-- 		    <th>Owner / Reason</th> -->
			<!-- 		    <th>0 Day</th> -->
			<!-- 		    <th>1 - 3 Days</th> -->
			<!-- 		    <th>> 3 Days</th> -->
			<!-- 		    <th>Total</th> -->
			<!-- 		</tr> -->

			<%-- 		<% --%>
			<!-- // 		for(Map<String,Object> row : eodDetailList){ -->
			<%-- 		%> --%>

			<!-- 		<tr  class="grand-total-row"> -->
			<%-- 		    <td><%= row.get("owner") %></td> --%>
			<%-- 		    <td><%= row.get("day0") %></td> --%>
			<%-- 		    <td><%= row.get("day1to3") %></td> --%>
			<%-- 		    <td><%= row.get("day3plus") %></td> --%>
			<%-- 		    <td><%= row.get("total") %></td> --%>
			<!-- 		</tr> -->

			<%-- 		<% --%>
			// }
			<%-- 		%> --%>

			<!-- 		<tr class="total-row"> -->
			<!-- 		    <td><b>Grand Total (A+B)</b></td> -->
			<%-- 		    <td><b><%= detailGrand0 %></b></td> --%>
			<%-- 		    <td><b><%= detailGrand1to3 %></b></td> --%>
			<%-- 		    <td><b><%= detailGrand3Plus %></b></td> --%>
			<%-- 		    <td><b><%= detailGrandTotal %></b></td> --%>
			<!-- 		</tr> -->

			<!-- 		</table> -->

			<table class="summary-table">

				<tr>
					<th>Owner / Reason</th>
					<th>0 Day</th>
					<th>1 - 3 Days</th>
					<th>> 3 Days</th>
					<th>Total</th>
				</tr>

				<%
				for (Map<String, Object> row : eodDetailList) {

					String owner = String.valueOf(row.get("owner"));

					String rowClass = "";

					if ("IPRU (A)".equalsIgnoreCase(owner) || "PRODATA (B)".equalsIgnoreCase(owner)) {

						rowClass = "yellow-row";

					} else if ("Under Processing (PENDING)".equalsIgnoreCase(owner)) {

						rowClass = "light-green-row";
					}
				%>

				<tr class="<%=rowClass%>">
					<td><%=row.get("owner")%></td>
					<td><%=row.get("day0")%></td>
					<td><%=row.get("day1to3")%></td>
					<td><%=row.get("day3plus")%></td>
					<td><%=row.get("total")%></td>
				</tr>

				<%
				}
				%>

				<tr class="total-row">
					<td><b>Grand Total (A+B)</b></td>
					<td><b><%=detailGrand0%></b></td>
					<td><b><%=detailGrand1to3%></b></td>
					<td><b><%=detailGrand3Plus%></b></td>
					<td><b><%=detailGrandTotal%></b></td>
				</tr>

			</table>

			<%
			}
			%>

			<%
			List<Map<String, Object>> eodSummaryList = (List<Map<String, Object>>) session.getAttribute("eodSummaryList");

			Integer summaryGrand0 = (Integer) session.getAttribute("summaryGrand0");

			Integer summaryGrand1to3 = (Integer) session.getAttribute("summaryGrand1to3");

			Integer summaryGrand3Plus = (Integer) session.getAttribute("summaryGrand3Plus");

			Integer summaryGrandTotal = (Integer) session.getAttribute("summaryGrandTotal");
			%>

			<%
			if (eodSummaryList != null && !eodSummaryList.isEmpty()) {
			%>

			<table class="summary-table">

				<tr>
					<th colspan="5">EOD PENDING STATUS</th>
				</tr>

				<tr>
					<th>Owner / Reason</th>
					<th>0 Day</th>
					<th>1 - 3 Days</th>
					<th>> 3 Days</th>
					<th>Total</th>
				</tr>



				<%
				for (Map<String, Object> row : eodSummaryList) {
				%>

				<tr class="grand-total-row">
					<td><%=row.get("owner")%></td>
					<td><%=row.get("day0")%></td>
					<td><%=row.get("day1to3")%></td>
					<td><%=row.get("day3plus")%></td>
					<td><%=row.get("total")%></td>
				</tr>

				<%
				}
				%>

				<tr class="total-row">
					<td><b>Grand Total</b></td>
					<td><b><%=summaryGrand0%></b></td>
					<td><b><%=summaryGrand1to3%></b></td>
					<td><b><%=summaryGrand3Plus%></b></td>
					<td><b><%=summaryGrandTotal%></b></td>
				</tr>

			</table>

			<%
			}
			%>

			<table class="summary-table">

				<tr>
					<th>Exceptional Policy</th>
					<th>MWPA</th>
					<th>EFT</th>
					<th>NRE</th>
					<th>ASSN</th>
					<th>TOF</th>
					<th>SD & MED</th>
					<th>TPP</th>
					<th>Legal</th>
					<th>Ombudsman</th>
					<th>Cheque Type 9/A (NRE)</th>
					<th>Total</th>
				</tr>

				<tr class="calc-row">
					<td>Opening Balance</td>

					<td><input type="text" name="openingMwpa"
						value="${empty sessionScope.openingMwpa ? '' : sessionScope.openingMwpa}"
						class="tbl-input" oninput="calculateGrandTotal()"></td>
					<td><input type="text" name="openingEft"
						value="${empty sessionScope.openingEft ? '' : sessionScope.openingEft}"
						class="tbl-input" oninput="calculateGrandTotal()"></td>
					<td><input type="text" name="openingNre"
						value="${empty sessionScope.openingNre ? '' : sessionScope.openingNre}"
						class="tbl-input" oninput="calculateGrandTotal()"></td>
					<td><input type="text" name="openingAssn"
						value="${empty sessionScope.openingAssn ? '' : sessionScope.openingAssn}"
						class="tbl-input" oninput="calculateGrandTotal()"></td>
					<td><input type="text" name="openingTof"
						value="${empty sessionScope.openingTof ? '' : sessionScope.openingTof}"
						class="tbl-input" oninput="calculateGrandTotal()"></td>
					<td><input type="text" name="openingSdMed"
						value="${empty sessionScope.openingSdMed ? '' : sessionScope.openingSdMed}"
						class="tbl-input" oninput="calculateGrandTotal()"></td>
					<td><input type="text" name="openingTpp"
						value="${empty sessionScope.openingTpp ? '' : sessionScope.openingTpp}"
						class="tbl-input" oninput="calculateGrandTotal()"></td>
					<td><input type="text" name="openingLegal"
						value="${empty sessionScope.openingLegal ? '' : sessionScope.openingLegal}"
						class="tbl-input" oninput="calculateGrandTotal()"></td>
					<td><input type="text" name="openingOmbudsman"
						value="${empty sessionScope.openingOmbudsman ? '' : sessionScope.openingOmbudsman}"
						class="tbl-input" oninput="calculateGrandTotal()"></td>
					<td><input type="text" name="openingChequeNre"
						value="${empty sessionScope.openingChequeNre ? '' : sessionScope.openingChequeNre}"
						class="tbl-input" oninput="calculateGrandTotal()"></td>
					<td><input type="text" name="openingTotal"
						value="${empty sessionScope.openingTotal ? '' : sessionScope.openingTotal}"
						class="tbl-input" readonly></td>
				</tr>

				<tr class="calc-row">
					<td>Pre-verified number of Fresh cases (CNC)</td>

					<td><input type="text" name="freshMwpa"
						value="${empty sessionScope.freshMwpa ? '' : sessionScope.freshMwpa}"
						class="tbl-input" oninput="calculateGrandTotal()"></td>
					<td><input type="text" name="freshEft"
						value="${empty sessionScope.freshEft ? '' : sessionScope.freshEft}"
						class="tbl-input" oninput="calculateGrandTotal()"></td>
					<td><input type="text" name="freshNre"
						value="${empty sessionScope.freshNre ? '' : sessionScope.freshNre}"
						class="tbl-input" oninput="calculateGrandTotal()"></td>
					<td><input type="text" name="freshAssn"
						value="${empty sessionScope.freshAssn ? '' : sessionScope.freshAssn}"
						class="tbl-input" oninput="calculateGrandTotal()"></td>
					<td><input type="text" name="freshTof"
						value="${empty sessionScope.freshTof ? '' : sessionScope.freshTof}"
						class="tbl-input" oninput="calculateGrandTotal()"></td>
					<td><input type="text" name="freshSdMed"
						value="${empty sessionScope.freshSdMed ? '' : sessionScope.freshSdMed}"
						class="tbl-input" oninput="calculateGrandTotal()"></td>
					<td><input type="text" name="freshTpp"
						value="${empty sessionScope.freshTpp ? '' : sessionScope.freshTpp}"
						class="tbl-input" oninput="calculateGrandTotal()"></td>
					<td><input type="text" name="freshLegal"
						value="${empty sessionScope.freshLegal ? '' : sessionScope.freshLegal}"
						class="tbl-input" oninput="calculateGrandTotal()"></td>
					<td><input type="text" name="freshOmbudsman"
						value="${empty sessionScope.freshOmbudsman ? '' : sessionScope.freshOmbudsman}"
						class="tbl-input" oninput="calculateGrandTotal()"></td>
					<td><input type="text" name="freshChequeNre"
						value="${empty sessionScope.freshChequeNre ? '' : sessionScope.freshChequeNre}"
						class="tbl-input" oninput="calculateGrandTotal()"></td>

					<td><input type="text" name="freshTotal"
						value="${empty sessionScope.freshTotal ? '' : sessionScope.freshTotal}"
						class="tbl-input" readonly></td>
				</tr>

				<tr class="grand-total-row">
					<td><b>Grand Total</b></td>

					<td><input type="text" name="grandMwpa" class="tbl-input"
						readonly></td>
					<td><input type="text" name="grandEft" class="tbl-input"
						readonly></td>
					<td><input type="text" name="grandNre" class="tbl-input"
						readonly></td>
					<td><input type="text" name="grandAssn" class="tbl-input"
						readonly></td>
					<td><input type="text" name="grandTof" class="tbl-input"
						readonly></td>
					<td><input type="text" name="grandSdMed" class="tbl-input"
						readonly></td>
					<td><input type="text" name="grandTpp" class="tbl-input"
						readonly></td>
					<td><input type="text" name="grandLegal" class="tbl-input"
						readonly></td>
					<td><input type="text" name="grandOmbudsman" class="tbl-input"
						readonly></td>
					<td><input type="text" name="grandChequeNre" class="tbl-input"
						readonly></td>

					<td><input type="text" name="grandTotal" class="tbl-input"
						readonly></td>
				</tr>

				<tr class="identified-row">
					<td>Identified for the day cases</td>

					<td><input type="text" name="identifiedMwpa"
						value="${empty sessionScope.identifiedMwpa ? '' : sessionScope.identifiedMwpa}"
						class="tbl-input identified"></td>
					<td><input type="text" name="identifiedEft"
						value="${empty sessionScope.identifiedEft ? '' : sessionScope.identifiedEft}"
						class="tbl-input identified"></td>
					<td><input type="text" name="identifiedNre"
						value="${empty sessionScope.identifiedNre ? '' : sessionScope.identifiedNre}"
						class="tbl-input identified"></td>
					<td><input type="text" name="identifiedAssn"
						value="${empty sessionScope.identifiedAssn ? '' : sessionScope.identifiedAssn}"
						class="tbl-input identified"></td>
					<td><input type="text" name="identifiedTof"
						value="${empty sessionScope.identifiedTof ? '' : sessionScope.identifiedTof}"
						class="tbl-input identified"></td>
					<td><input type="text" name="identifiedSdMed"
						value="${empty sessionScope.identifiedSdMed ? '' : sessionScope.identifiedSdMed}"
						class="tbl-input identified"></td>
					<td><input type="text" name="identifiedTpp"
						value="${empty sessionScope.identifiedTpp ? '' : sessionScope.identifiedTpp}"
						class="tbl-input identified"></td>
					<td><input type="text" name="identifiedLegal"
						value="${empty sessionScope.identifiedLegal ? '' : sessionScope.identifiedLegal}"
						class="tbl-input identified"></td>
					<td><input type="text" name="identifiedOmbudsman"
						value="${empty sessionScope.identifiedOmbudsman ? '' : sessionScope.identifiedOmbudsman}"
						class="tbl-input identified"></td>
					<td><input type="text" name="identifiedChequeNre"
						value="${empty sessionScope.identifiedChequeNre ? '' : sessionScope.identifiedChequeNre}"
						class="tbl-input identified"></td>
					<td><input type="text" name="identifiedTotal"
						value="${empty sessionScope.identifiedTotal ? '' : sessionScope.identifiedTotal}"
						class="tbl-input identified"></td>
				</tr>

				<tr class="ok-row">
					<td>Ok Case</td>

					<td><input type="text" name="okMwpa"
						value="${empty sessionScope.okMwpa ? '' : sessionScope.okMwpa}"
						class="tbl-input" onkeyup="calculateGrandTotal()"></td>
					<td><input type="text" name="okEft"
						value="${empty sessionScope.okEft ? '' : sessionScope.okEft}"
						class="tbl-input" onkeyup="calculateGrandTotal()"></td>
					<td><input type="text" name="okNre"
						value="${empty sessionScope.okNre ? '' : sessionScope.okNre}"
						class="tbl-input" onkeyup="calculateGrandTotal()"></td>
					<td><input type="text" name="okAssn"
						value="${empty sessionScope.okAssn ? '' : sessionScope.okAssn}"
						class="tbl-input" onkeyup="calculateGrandTotal()"></td>
					<td><input type="text" name="okTof"
						value="${empty sessionScope.okTof ? '' : sessionScope.okTof}"
						class="tbl-input" onkeyup="calculateGrandTotal()"></td>
					<td><input type="text" name="okSdMed"
						value="${empty sessionScope.okSdMed ? '' : sessionScope.okSdMed}"
						class="tbl-input" onkeyup="calculateGrandTotal()"></td>
					<td><input type="text" name="okTpp"
						value="${empty sessionScope.okTpp ? '' : sessionScope.okTpp}"
						class="tbl-input" onkeyup="calculateGrandTotal()"></td>
					<td><input type="text" name="okLegal"
						value="${empty sessionScope.okLegal ? '' : sessionScope.okLegal}"
						class="tbl-input" onkeyup="calculateGrandTotal()"></td>
					<td><input type="text" name="okOmbudsman"
						value="${empty sessionScope.okOmbudsman ? '' : sessionScope.okOmbudsman}"
						class="tbl-input" onkeyup="calculateGrandTotal()"></td>
					<td><input type="text" name="okChequeNre"
						value="${empty sessionScope.okChequeNre ? '' : sessionScope.okChequeNre}"
						class="tbl-input" onkeyup="calculateGrandTotal()"></td>

					<td><input type="text" name="okTotal"
						value="${empty sessionScope.okTotal ? '' : sessionScope.okTotal}"
						class="tbl-input" readonly></td>
				</tr>

				<tr class="notok-row">
					<td>Not Ok Case</td>

					<td><input type="text" name="notOkMwpa"
						value="${empty sessionScope.notOkMwpa ? '' : sessionScope.notOkMwpa}"
						class="tbl-input notok"></td>
					<td><input type="text" name="notOkEft"
						value="${empty sessionScope.notOkEft ? '' : sessionScope.notOkEft}"
						class="tbl-input notok"></td>
					<td><input type="text" name="notOkNre"
						value="${empty sessionScope.notOkNre ? '' : sessionScope.notOkNre}"
						class="tbl-input notok"></td>
					<td><input type="text" name="notOkAssn"
						value="${empty sessionScope.notOkAssn ? '' : sessionScope.notOkAssn}"
						class="tbl-input notok"></td>
					<td><input type="text" name="notOkTof"
						value="${empty sessionScope.notOkTof ? '' : sessionScope.notOkTof}"
						class="tbl-input notok"></td>
					<td><input type="text" name="notOkSdMed"
						value="${empty sessionScope.notOkSdMed ? '' : sessionScope.notOkSdMed}"
						class="tbl-input notok"></td>
					<td><input type="text" name="notOkTpp"
						value="${empty sessionScope.notOkTpp ? '' : sessionScope.notOkTpp}"
						class="tbl-input notok"></td>
					<td><input type="text" name="notOkLegal"
						value="${empty sessionScope.notOkLegal ? '' : sessionScope.notOkLegal}"
						class="tbl-input notok"></td>
					<td><input type="text" name="notOkOmbudsman"
						value="${empty sessionScope.notOkOmbudsman ? '' : sessionScope.notOkOmbudsman}"
						class="tbl-input notok"></td>
					<td><input type="text" name="notOkChequeNre"
						value="${empty sessionScope.notOkChequeNre ? '' : sessionScope.notOkChequeNre}"
						class="tbl-input notok"></td>

					<td><input type="text" name="notOkTotal"
						value="${empty sessionScope.notOkTotal ? '' : sessionScope.notOkTotal}"
						class="tbl-input" readonly></td>
				</tr>
				<tr class="row-yellow closing-row">
					<td>Closing balance</td>

					<td><input type="text" name="closingMwpa" class="tbl-input"
						readonly></td>
					<td><input type="text" name="closingEft" class="tbl-input"
						readonly></td>
					<td><input type="text" name="closingNre" class="tbl-input"
						readonly></td>
					<td><input type="text" name="closingAssn" class="tbl-input"
						readonly></td>
					<td><input type="text" name="closingTof" class="tbl-input"
						readonly></td>
					<td><input type="text" name="closingSdMed" class="tbl-input"
						readonly></td>
					<td><input type="text" name="closingTpp" class="tbl-input"
						readonly></td>
					<td><input type="text" name="closingLegal" class="tbl-input"
						readonly></td>
					<td><input type="text" name="closingOmbudsman"
						class="tbl-input" readonly></td>
					<td><input type="text" name="closingChequeNre"
						class="tbl-input" readonly></td>

					<td><input type="text" name="closingTotal" class="tbl-input"
						readonly></td>
				</tr>
			</table>


			<div class="bottom-buttons">
				<button type="button" class="btn-save"
					onclick="document.forms[0].submit();">Save</button>

				<button type="button" class="btn-export"
					onclick="window.location.href='${pageContext.request.contextPath}/SummaryExport/ExportFile';">
					Export File</button>
			</div>

		</div>

		</div>

	</form>

</body>
</html>