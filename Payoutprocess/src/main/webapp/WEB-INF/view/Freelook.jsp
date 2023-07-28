<%@ page language="java" contentType="text/html; charset=ISO-8859-1"
    pageEncoding="ISO-8859-1"%>
   <%@taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>
<%@taglib uri="http://www.springframework.org/tags" prefix="spring"%>
    
<!DOCTYPE html>
<html>
<head>
<meta charset="ISO-8859-1">
<title>Freelook Refund</title>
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

<jsp:include page="onlyheader.jsp"></jsp:include>
<link href="../css/style.css" rel='stylesheet' type='text/css' />
</head>
<div class="container border">
		<nav class="navigation">
			<ul class="menu">
				<li><a href="../freelook/FreelookCases">DataEntry</a></li>
				<li><a href="#">Discrepancy Cases</a></li>
				<li><a href="#">Assignment Resolve Pool </a></li>
				<li><a href="#">TPP Cases</a></li>
			</ul>
		</nav>
		<br> <br> <br> <br> <br>
		<div class="row ">
			<div class="col-md-6 col-sm-6">
				<h2 class="successmsg">${validationMessage }</h2>
				<h2 class="notsuccessmsg">${notvalidationMessage }</h2>

<!-- 				<form action="../UploadChequeFile/uploadFile" name="excel" -->
<!-- 					enctype="multipart/form-data"> -->
<!-- 					<b>Select File:</b> <select name="dropdownfiles" id="dropdownfiles" -->
<!-- 						class="selectpicker show-menu-arrow"> -->
<!-- 						<option>--------select--------</option> -->
<%-- 						<c:forEach var="uploadList" items="${uploadList }"> --%>
<%-- 							<option value="${uploadList}">${uploadList}</option> --%>
<%-- 						</c:forEach> --%>
<!-- 					</select> <input type="submit" id="reUpload" class="upload" -->
<!-- 						formaction="../UploadChequeFile/reUpload" value="Re Upload"> -->
<!-- 					<table> -->
<!-- 						<tr> -->
<!-- 							<td><b><input type="file" name="file" class="file" /></b></td> -->
<!-- 							<td class="mytest"><b> <input type="submit" id="upload" -->
<!-- 									class="upload" formmethod="post" value="Upload File"></b></td> -->
<!-- 						</tr> -->




	               <form action="../UploadfreelookFile/uploadFile" name="excel"
					enctype="multipart/form-data" method="get">
					<b>Select File:</b> <select name="dropdownfiles" id="dropdownfiles"
						class="selectpicker show-menu-arrow">
						
						<option>--------select--------</option>
						<c:forEach var="uploadList" items="${uploadList}">
							<option value="${uploadList}">${uploadList}</option>
						</c:forEach>
					</select> <input type="submit" id="reUpload" class="upload"
						formaction="../freelook/reUpload" value="Re Upload" >
					<table>
						<tr>
							<td><b><input type="file" name="file" class="file" /></b></td>
							<td class="mytest"><b> <input type="submit" id="upload"
									class="upload" formmethod="post" value="Upload File"></b></td>
						</tr>
					</table>
				</form>
			
				
			</div>
			<br> <br>
			<div class="col-md-6 col-sm-6">
				<form action="../exportcheque/exportfile" method="post">
					<div style="margin-left: 71px">
						<b>Select File:</b> <select name="chequeddropdown"
							class="selectpicker show-menu-arrow">
							<option>---- Select File ----</option>
							<option>Unclaim Reinstatement</option>
							<option>Stale Reversal</option>
							<option>1Rs Authentication</option>
							<option>5k SCWF</option>
							<option>Stop_payment_01072023_New ac</option>
							<option>Stop_payment_01072023_New ac</option>
							<option>Payment Authourization</option>
							<option>Payment Creation</option>
							
						</select>
					</div>
					<br> <b>Start Date :</b> <input type="date" name="startdate">
					<b>End Date :</b> <input type="date" name="enddate"> <br>
					<br> <input type="submit" class="mybutton2"
						style="margin-left: 160px" formmethod="post"
						value="Download Report">
				</form>
			</div>
		</div>
	</div>
</body>
</html>