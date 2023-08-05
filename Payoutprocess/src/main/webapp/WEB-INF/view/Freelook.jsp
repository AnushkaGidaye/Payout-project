<%@ page language="java" contentType="text/html; charset=ISO-8859-1"
    pageEncoding="ISO-8859-1"%>
   <%@taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>
<%@taglib uri="http://www.springframework.org/tags" prefix="spring"%>
    
<!DOCTYPE html>
<html>
<head>

  <meta charset="UTF-8">
  <meta http-equiv="X-UA-Compatible" content="IE=edge">
  <meta name="viewport" content="width=device-width, initial-scale=1.0">
  <link rel="stylesheet" href="https://cdnjs.cloudflare.com/ajax/libs/font-awesome/6.3.0/css/all.min.css">
 <%-- <jsp:include page="onlyheader.jsp"></jsp:include> --%>
<link href="../css/leftnav.css" rel='stylesheet' type='text/css' />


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


<spring:url value="../js/companyinitiated.js" var="companyinitiatedjs" />
<script src="${ companyinitiatedjs }"></script>
  <jsp:include page="onlyheader.jsp"></jsp:include>
<link href="../css/style.css" rel='stylesheet' type='text/css' />
  
</head>
<body> 


<div class="navigationn" id="left">
    <ul>
      <li>
        <a href="../freelook/FreelookCases">
          <span class="icon"><i class="fa-solid fa-desktop"></i></span>
          <span class="title" id = "lef">Data Entry</span>
        </a>
      </li>

      <li>
        <a href="#">
          <span class="icon"><i class="fa-solid fa-rupee-sign"></i></span>
          <span class="title"id = "lef" >1rs Authentication</span>
        </a >
      </li>
      <li>
        <a href="../freelook/FreelookDiscCases">
          <span class="icon"><i class="fa-solid fa-window-close "></i></span>
          <span class="title" id = "lef">Discrepancy Cases</span>
        </a>
      </li>
      <li>
        <a href="#">
          <span class="icon"><i class="fa-solid fa-handshake-o"></i></span>
          <span class="title" id = "lef">Assignment Resolved</span>
        </a>
      </li>
      <li>
        <a href="#">
          <span class="icon"><i class="fa-solid fa-globe"></i></span>
          <span class="title" id = "lef">WEB-EFT</span>
        </a>
      </li>
      <li>
        <a href="#">
          <span class="icon"><i class="fa-solid fa-external-link"></i></span>
          <span class="title"id = "lef" >TPP Cases</span>
        </a>
      </li>
      
       <li>
        <a href="../freelook/FreelookMedicalTab">
          <span class="icon"><i class="fa-solid fa-external-link"></i></span>
          <span class="title"id = "lef" >Medical TAB</span>
        </a>
      </li>
      
     <!--  <li>
        <a href="#">
          <span class="icon"><i class="fa-solid fa-right-from-bracket"></i></span>
          <span class="title" id = "lef">SignOut</span>
        </a>
      </li> -->
    </ul>
  </div>













<div class="container border" style="width: 1000px">
 		
		
	<!-- 	<ul class="menu">
		
		<li><a href="../freelook/FreelookCases">DataEntry
		<ul class="sub-menu">
						<li style="height: 60px" ><a href="#">1rs Authentication</a></li>
						<li style="height: 60px" ><a href="../freelook/FreelookDiscCases">Discrepancy Cases</a></li>
					    <li style="height: 60px" ><a href="#">Assignment Resolved</a></li>
						<li style="height: 60px" ><a href="#">WEB-EFT</a></li>
						</ul>
		</a></li> -->
<!-- 		<li><a href="#">1rs Authentication</a></li> -->
<!-- 		<li><a href="../freelook/FreelookDiscCases">Discrepancy Cases</a></li> -->
<!-- 		<li><a href="#">Assignment Resolve</a></li> -->
		
<!-- 				<li ><a href="#">TPP Cases -->
<!-- 					<ul class="sub-menu"> -->
<!-- 						<li style="height: 90px" ><a href="#">TPP Assignment Resolved</a></li> -->
						 
<!-- 					</ul> -->
<!-- 				</li> -->
<!-- 				<li><a href="#">WEB-EFT -->
<!-- 					<ul class="sub-menu"> -->
<!-- 						<li style="height: 90px"><a href="#">EFT Assignment Resolved</a></li> -->
						 
<!-- 					</ul> -->
<!-- 				</li> -->
 
<!-- 			</ul> -->
		
<!-- 			<ul class="menu"> -->
<!-- 				<li><a href="../freelook/FreelookCases">DataEntry</a></li> -->
<!-- 				<li><a href="#">1rs Authentication</a></li> -->
<!-- 				<li><a href="../freelook/FreelookDiscCases">Discrepancy Cases</a></li> -->
<!-- 				<li><a href="#">Assignment Resolve</a></li> -->
<!-- 				<li><a href="#">TPP Cases</a></li> -->
<!-- 				<ul class="sub-menu"> -->
<!-- 				<li><a href="#">TPP Assignment Resolved</a></li> -->
<!-- 				</ul> -->
<!-- 				<li><a href="#">WEB-EFT</a></li> -->
<!-- 				<ul class="sub-menu"> -->
<!-- 				<li><a href="#">EFT Assignment Resolved</a></li> -->
<!-- 				</ul> -->
<!-- 			</ul> -->
		
		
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
					<br>
					<br>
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