<%@ page language="java" contentType="text/html; charset=ISO-8859-1"
	pageEncoding="ISO-8859-1"%>
<%@taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>
<%@taglib uri="http://www.springframework.org/tags" prefix="spring"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="ISO-8859-1">
<title>TOF Page</title>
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


<spring:url value="../js/Tof.js" var="tofjs" />
<script src="${ tofjs }"></script>

<jsp:include page="onlyheader.jsp"></jsp:include>
<link href="../css/style.css" rel='stylesheet' type='text/css' />
</head>
<body>

	<div class="timeline1">



<!-- 		</marquee> -->

<marquee behavior="scroll" direction="left" onmouseover="this.stop();" onmouseout="this.start();">
    <span style="display: inline-block; margin-right: 40px;">
        <h2 style="display:inline; margin-right:20px;">Upload Files Count :</h2>
        <h2 style="display:inline; margin-right:20px;">CNC File = "${cnc}"</h2>
        <h2 style="display:inline; margin-right:20px;">TIO Report = "${tioreport}"</h2>
        <h2 style="display:inline; margin-right:20px;">Source BO = "${sourcebo}"</h2>
        <h2 style="display:inline; margin-right:20px;">Target BO = "${targetbo}"</h2>
        <h2 style="display:inline; margin-right:20px;">Nastie Output = "${nastieoutput}"</h2>
        <h2 style="display:inline; margin-right:20px;">LPPS File = "${lpps}"</h2>
    </span>
</marquee>

	</div>
	<div class="container border">
		<h1 align="center" class="title">TOF Process File Upload and
			Download</h1>
		<nav class="navigation">
			<ul class="menu">
				<li>Tof Cases
					<ul class="sub-menu">
						<li><a href="../tofprocess/tofcases">TOF Cases Pool</a></li>
						<li><a href="../tofprocess/approvalcases">Approval
								Checking Pool</a></li>
						<li><a href="../tofprocess/tofdiscrepancycases">Discrepancy
								Pool</a></li>
						<li><a href="../tofprocess/assignee">Assignee Cases</a></li>
						<li><a href="../tofprocess/mwpa">MWPA Cases</a></li>
						<!-- 						<li><a href="../tofprocess/scwf">SCWF Cases</a></li> -->
						<!-- 						<li><a href="../tofprocess/assignee">Unclaim Amount</a></li> -->
						<!-- 						<li><a href="../tofprocess/assignee">Stop Payment</a></li> -->
						<!-- 						<li><a href="../tofprocess/assignee">Stale PRN Entry</a></li> -->

						<li><a href="../tofprocess/managerqueuecases">Manager
								Queue</a></li>

					</ul>
				</li>
				<li><a href="#">Auto Email</a></li>
				<li><a href="#">DashBoard</a></li>
			</ul>
		</nav>
		<br> <br> <br>
		<div class="row">
			<div class="col-sm-6 col-md-6">
				<h2 class="successmsg">${validationMessage }</h2>
				<h2 class="notsuccessmsg">${notvalidationMessage }</h2>
				<form action="../uploadtoffile/uploadfile" name="excel"
					enctype="multipart/form-data">
					Select File: <select name="dropdownfiles">
						<option>select</option>
						<c:forEach var="filename" items="${filename }">
							<option value="${filename}">${filename}</option>
						</c:forEach>
					</select>
<!-- 					<input type="submit" value="ReUpload" id="upl" class="upload" -->
<!-- 						formaction="../tofprocess/reupload" formmethod="post"> -->
					<table>
						<tr>
							<td><b><input type="file" name="file" class="file" /></b></td>
							<td class="mytest"><b> <input type="submit" id="upload"
									class="upload" formmethod="post" value="Upload File"></b></td>
						</tr>
						

					</table>

				<div class="col-md-6 mb-4">
    <div class="form-outline">
        <input type="submit"
               id="reUpload"
               class="mybutton2"
               formaction="../tofprocess/reupload"
                formmethod="post"
               value="Reupload File">
    </div>
</div>

				</form>

				
				<br> <br>
			</div>


		
		
			

			<div class="col-sm-6 col-md-6">
				<form action="../exporttof/exportfile" method="post">
					<div style="margin-left: 71px">
						<b>Select File:</b> <select name="tofdropdown">
							<option>--Select File--</option>
							<option>Payment Creation FC24 File</option>
							<option>Payment Authorization File</option>
							<option>TOF Receipting File</option>
							<option>Contract TOF Receipting File</option>
							<option>Bulk Assignment Closure</option>
							<option>Bulk Assignment Creation</option>
							<option>Bulk Call Closure</option>
							<option>TOF Stop Payment</option>
							<option>Stale PRN Entry</option>
							<option>Unclaim Amount</option>
							<option>Payment Reversal</option>
							<option>SCWF</option>
							<option>MWPA</option>
							<option>TOF Output</option>
							<option>Master File Export</option>
							<option>TOF Hold</option>
							
							

						</select>
					</div>
					<br> <b>Start Date :</b> <input type="date" name="startdate">
					<b>End Date :</b> <input type="date" name="enddate"> <br>
					<br> <input type="submit" class="mybutton2"
						style="margin-left: 160px" formmethod="post"
						value="Download Report">
					
						<div class="row">
						<div class="col-md-6 mb-6">
											<div class="form-outline">
												<input type="submit" class="mybutton2"
													style="background-color: dodgerblue; margin-top: 45px;"
													formaction="../tofprocess/excuteQuery" formmethod="get"
													value="Execute Report">
											</div>

										</div>	
										
										</div>
						
				</form>
			</div>
	
	
	


<!-- 			<div class="col-sm-6 col-md-6"> -->

<!-- 				<table class="table niya"> -->
<!-- 					<thead> -->
<!-- 						<tr class="clr" align="center"> -->
<!-- 							<th><b>File Name</b></th> -->
<!-- 							<th><b>Total Count</b></th> -->
<!-- 							<th><b>Matched Count</b></th> -->
<!-- 							<th><b>Unmatched Count</b></th> -->

<!-- 						</tr> -->
<!-- 					</thead> -->
<!-- 					<tbody id="print"> -->
<%-- 						<c:forEach var="listcount" items="${listcount}"> --%>
<!-- 							<tr align="center" id="myUL"> -->
<%-- 								<td align="left">${listcount.getFilename() }</td> --%>
<%-- 								<td>${listcount.getTotalcount() }</td> --%>
<%-- 								<td>${listcount.getMatchcount() }</td> --%>
<%-- 								<c:if test="${listcount.getFilename()  != 'Target Bo Output'}"> --%>
<%-- 									<td>${listcount.getUnmatchcount() }</td> --%>
<%-- 								</c:if> --%>
<%-- 								<c:if test="${listcount.getFilename()  == 'Target Bo Output'}"> --%>
<%-- 									<td style="padding-left: 60px;">${listcount.getUnmatchcount() } --%>
<!-- 										<a class="done" href="../exporttof/exportbounmatch"><i -->
<!-- 											class="fa fa-update"></i> Export</a> -->
<!-- 									</td> -->
<%-- 								</c:if> --%>

<!-- 							</tr> -->
<%-- 						</c:forEach> --%>
<!-- 					</tbody> -->
<!-- 				</table> -->
<!-- 			</div> -->


		</div>
	</div>




</body>
</html>