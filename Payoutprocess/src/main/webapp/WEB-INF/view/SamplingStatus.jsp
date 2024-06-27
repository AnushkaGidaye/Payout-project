<%@ page language="java" contentType="text/html; charset=ISO-8859-1"
	pageEncoding="ISO-8859-1"%>
<%@taglib uri="http://www.springframework.org/tags/form" prefix="form"%>
<%@taglib uri="http://www.springframework.org/tags" prefix="spring"%>
<%@taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="ISO-8859-1">
<title>Base DashBoard</title>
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

<spring:url value="../css/jquery-ui.min.css" var="jqueryuimincss" />
<link rel="stylesheet" href="${ jqueryuimincss }">

<spring:url value="../css/font-awesome.min.css" var="fontawesome" />
<link rel="stylesheet" href="${ fontawesome }">

<link href="../css/style.css" rel='stylesheet' type='text/css' />
<spring:url value="../js/companyinitiated.js" var="companyinitiatedjs" />
<script src="${ companyinitiatedjs }"></script>

<spring:url value="../js/datePicker.js" var="datepickerjs" />
<script src="${ datepickerjs }"></script>


<jsp:include page="onlyheader.jsp"></jsp:include>


<script>
    function toggleSection(sectionId) {
        var section = document.getElementById(sectionId);
        if (section.style.display === "none") {
            section.style.display = "";
        } else {
            section.style.display = "none";
        }
    }
</script>	

 
<style>
   .spacing-row {
        height: 20px;
    }
    thead {
        padding: 5px 0;
    }
    td {
        padding: 5px 0;
    }
</style>

</head>
<body>
	<div class="container border" style="margin-top: -30px;">
	
	
	<h1 style=" text-align: center; font-weight: 900">Base File Report For The Month Of December 2024</h1>
	<br>
		<div class="row ">
			<div class="col-md-6 col-sm-6">
				<div align="center">
					<form action="/Payoutprocess/basefileprocess/showDashBorad"
						method="post">
						<div align="center">
							<label><b>Select Username : </b> </label><select name="empList"
								id="empList"><option>--------select--------</option>
								<option value="all">All User</option>
								<c:forEach var="empIdList" items="${empIdList }">
									<option value="${empIdList.getUsername()}">${empIdList.getUsername()}</option>
								</c:forEach></select>
						</div>

						<br>
						<div>
							<b>Start Date : </b><input type="text" class="datepicker1"
								placeholder="Select Start Date ..." name="sdate"
								autocomplete="off"> <b>End Date : </b><input type="text"
								placeholder="Select End Date ..." class="datepicker1"
								name="edate" autocomplete="off">
						</div>
						<br>

						<div align="center">
							<button class="button-21" role="button">Submit</button>
						</div>

						<c:set var="error" value="${error }"></c:set>
						<h2 style="color: red" id="error">${error}</h2>

					</form>
				</div>

				<br>

				<table class="responsive-table" id="statusTable">

					<thead>
						<tr>
							<th scope="col" align="center"><b>Username</b></th>
							<th scope="col" align="center"><b>Partial OK</b></th>
							<th scope="col" align="center"><b>Need To Be Check</b></th>
							<th scope="col" align="center"><b>Complete Task</b></th>
						</tr>
					</thead>

					<tbody>
						<c:forEach var="report" items="${ report }">
							<tr>
								<td scope="row" align="center"><b>${report.userName}</b></td>
								<td data-title="Released" align="center">${report.partialOkDone}</td>
								<td data-title="Studio" align="center">${report.needToBeCheckDone}</td>
								<td data-title="Studio" align="center">${report.total}</td>

							</tr>
						</c:forEach>

					</tbody>
				</table>
			</div>
			
			
			
											<!-- 				Dash Board Count
			 -->
			
			
<div class="col-md-6 col-sm-6">
    <table class="responsive-table" id="statusTable">
        <br>
        <tbody>
            <c:forEach var="marqueCount" items="${ marqueCount }">
                <!-- Total Basefile Count -->
                <thead>
                    <tr>
                        <th colspan="3" style="background-color: #29c3a4; font-size: larger;">
                              <p align="left" style="padding-left: 60px;">Total Basefile Count <b style=" padding-left: 170px;"> ${ marqueCount.getConsoCount() }</b> </p> 
                        </th>
                    </tr>
                </thead>
                <tr>
                    <td scope="row" align="left" style="font-weight: 900"><b>BASEFILE COUNT ${MonthName} 2024</b></td>
                    <td data-title="Released" align="center">${ marqueCount.getConsoCount() }</td>
                    <td data-title="Studio" align="center"><a id="" href="../statusExportBaseFile/ConsoReport">Download</a></td>
                </tr>

                <!-- OK TO PROCESS -->
                <thead onclick="toggleSection('okToProcessSection')" style="cursor: pointer; padding: 10px 0;">
                    <tr>
                        <th colspan="3" align="center" style="background-color: #29c3a4; font-size: larger;">
                           <p align="left" style="padding-left: 60px;">OK TO PROCESS Total Count  <b style=" padding-left: 85px;">  ${ marqueCount.getOkToProcessOneRs() }</b></p>
                        </th>
                    </tr>
                </thead>
                <tbody id="okToProcessSection" style="display: none;">
                    <tr>
                        <td scope="row" align="left" ><b>OK TO PROCESS</b></td>
                        <td data-title="Released" align="center" style="padding: 10px 0;">${ marqueCount.getOkToProcessOneRs() }</td>
                        <td data-title="Studio" align="center" style="padding: 10px 0;"><a id="" href="../statusExportBaseFile/okToProcessExport">Download</a></td>
                    </tr>
                </tbody>
                <tr class="spacing-row"></tr>

                <!-- Action Required -->
                <thead onclick="toggleSection('actionRequiredSection')" style="cursor: pointer; padding: 10px 0;">
                    <tr>
                        <th colspan="3" align="center" style="background-color: #29c3a4; font-size: larger;">
                            <p align="left" style="padding-left: 60px;">Action Required Total Count   <b style=" padding-left: 100px;">  ${ 
                                marqueCount.getPartialOkPending() + 
                                marqueCount.getNeedToBeCheckPending() + 
                                marqueCount.getOneRsNotFound() + 
                                marqueCount.getDiscrepancyCases() + 
                                marqueCount.getDataEntryPending() 
                            }</b></p> 
                        </th>
                    </tr>
                </thead>
                <tbody id="actionRequiredSection" style="display: none;">

								 <tr  id="PartialOkPending">
        <td scope="row" align="left"><b>PARTIAL PENDING</b></td>
        <td data-title="Released" align="center" id="PartialPendingCount" style="padding: 10px 0;">
            ${ marqueCount.getPartialOkPending() }
        </td>
        <td data-title="Studio" align="center" style="padding: 10px 0;">
            <a href="../statusExportBaseFile/partialOKPending">Download</a>
        </td>
    </tr>
								<tr id="needtobecheckpending">
                        <td scope="row" align="left"  ><b>NEED TO BE CHECK PENDING</b></td>
                        <td data-title="Released" align="center" style="padding: 10px 0;">${ marqueCount.getNeedToBeCheckPending() }</td>
                        <td data-title="Studio" align="center" style="padding: 10px 0;"><a id="" href="../statusExportBaseFile/needToBeCheckPending">Download</a></td>
                    </tr>
                    <tr>
                        <td scope="row" align="left" ><b>ONE RS NOT DONE</b></td>
                        <td data-title="Released" align="center" style="padding: 10px 0;">${ marqueCount.getOneRsNotFound() }</td>
                        <td data-title="Studio" align="center" style="padding: 10px 0;"><a id="" href="../statusExportBaseFile/oneRsNotDone">Download</a></td>
                    </tr>
                    <tr>
                        <td scope="row" align="left" ><b>DISCREPANCY PENDING</b></td>
                        <td data-title="Released" align="center" style="padding: 10px 0;">${ marqueCount.getDiscrepancyCases() }</td>
                        <td data-title="Studio" align="center" style="padding: 10px 0;"><a id="" href="../statusExportBaseFile/discrepancyCase">Download</a></td>
                    </tr>
                     <tr>
                        <td scope="row" align="left" ><b>DETACHMENT PENDING</b></td>
                        <td data-title="Released" align="center" style="padding: 10px 0;">${ marqueCount.getDetachmentPending() }</td>
                        <td data-title="Studio" align="center" style="padding: 10px 0;"><a id="" href="../statusExportBaseFile/discrepancyCase">Download</a></td>
                    </tr>
                    
                    <tr>
                        <td scope="row" align="left" ><b>DATA ENTRY PENDING</b></td>
                        <td data-title="Released" align="center" style="padding: 10px 0;">${ marqueCount.getDataEntryPending() }</td>
                        <td data-title="Studio" align="center" style="padding: 10px 0;"><a id="" href="../statusExportBaseFile/dataEntryPending">Download</a></td>
                    </tr>
                </tbody>
                <tr class="spacing-row"></tr>

                <!-- No Action -->
                <thead onclick="toggleSection('noActionSection')" style="cursor: pointer; padding: 10px 0;">
                    <tr>
                        <th colspan="3" align="center" style="background-color: #29c3a4; font-size: larger;">
                            <p align="left" style="padding-left: 60px;">No Action Total Count   <b style=" padding-left: 160px;">    ${ 
                                marqueCount.getNoMandate() + 
                                marqueCount.getDetachmentDone()}</b></p>
                        </th>
                    </tr>
                </thead>
                <tbody id="noActionSection" style="display: none;">
                    <tr>
                        <td scope="row" align="left" ><b>NO MANDATE</b></td>
                        <td data-title="Released" align="center" style="padding: 10px 0;">${ marqueCount.getNoMandate() }</td>
                        <td data-title="Studio" align="center" style="padding: 10px 0;"><a id="" href="../statusExportBaseFile/noMandate">Download</a></td>
                    </tr>
                    <tr>
                        <td scope="row" align="left" ><b>DETACHMENT DONE</b></td>
                        <td data-title="Released" align="center" style="padding: 10px 0;">${ marqueCount.getDetachmentDone() }</td>
                        <td data-title="Studio" align="center" style="padding: 10px 0;"><a id="" href="../statusExportBaseFile/noMandate">Download</a></td>
                    </tr>
                </tbody>
                <tr class="spacing-row"></tr>
            </c:forEach>
        </tbody>
    </table>
</div>







</div>
 			.
		 </div>
</body>
</html>