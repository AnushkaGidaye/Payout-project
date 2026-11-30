<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>

<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>

<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Activity Tracker - Admin Dashboard</title>

<style>
* {
    box-sizing: border-box;
}

body {
    margin: 0;
    padding: 30px 18px;
    font-family: Arial, sans-serif;
    background: linear-gradient(135deg, #d7eee9, #b9ded5, #0f5268);
    min-height: 100vh;
    color: #263b38;
}


.container {
    width: calc(100% - 40px);
    max-width: 1450px;
    margin: 15px auto;
    padding: 30px 38px;
    background: #ffffff;
    border-radius: 16px;
    box-shadow: 0 10px 35px rgba(0, 45, 55, 0.16);
}


/* Header */
.header {
    display: flex;
    justify-content: space-between;
    align-items: center;
    border-bottom: 1px solid #e3eeeb;
    padding-bottom: 20px;
    margin-bottom: 25px;
}

.header h2 {
    color: #0d6b5e;
    margin: 0;
    font-size: 25px;
}

.header p {
    margin: 6px 0 0;
    font-size: 13px;
    color: #71827e;
}

.logout-btn {
    color: #0d6b5e;
    text-decoration: none;
    font-size: 13px;
    font-weight: bold;
    padding: 9px 16px;
    border: 1px solid #b8d8d0;
    border-radius: 6px;
}

.logout-btn:hover {
    background: #edf7f4;
}

/* Messages */
.message {
    padding: 12px 15px;
    margin: 15px 0;
    border-radius: 7px;
    font-size: 14px;
}

.error {
    color: #a61b1b;
    background: #fff0f0;
}

.success {
    color: #176b37;
    background: #eaf8ee;
}

/* Section heading */
.section-heading {
    text-align: center;
    color: #0d6b5e;
    font-size: 19px;
    margin: 28px 0 18px;
}

/* Add Employee button */
.add-employee-area {
    text-align: center;
    margin: 25px 0;
}

.add-employee-btn {
    background: #0d6b5e;
    color: white;
    border: none;
    border-radius: 7px;
    padding: 12px 25px;
    font-size: 14px;
    font-weight: bold;
    cursor: pointer;
    transition: 0.2s;
}

.add-employee-btn:hover {
    background: #095449;
    box-shadow: 0 4px 12px rgba(13, 107, 94, 0.2);
}

/* Employee form card */
.employee-form {
    display: none;
    max-width: 750px;
    margin: 20px auto 30px;
    padding: 25px;
    background: #f7fbfa;
    border: 1px solid #dcebe6;
    border-radius: 10px;
}

.employee-form.show {
    display: block;
}

.employee-form h3 {
    color: #0d6b5e;
    margin: 0 0 20px;
    text-align: center;
    font-size: 18px;
}

.form-grid {
    display: grid;
    grid-template-columns: repeat(2, minmax(0, 1fr));
    gap: 17px;
}

.field label {
    display: block;
    font-weight: bold;
    margin-bottom: 7px;
    font-size: 13px;
    color: #425c56;
}

.field input,
.field select {
    width: 100%;
    padding: 11px;
    border: 1px solid #c9ddd6;
    border-radius: 6px;
    background: white;
    font-size: 14px;
}

.field input:focus,
.field select:focus {
    outline: none;
    border-color: #0d6b5e;
    box-shadow: 0 0 0 2px rgba(13, 107, 94, 0.09);
}

.note {
    color: #71827e;
    font-size: 11px;
    margin-top: 5px;
}

.form-actions {
    text-align: center;
    margin-top: 22px;
}

.submit-btn {
    padding: 11px 28px;
    border: none;
    border-radius: 6px;
    background: #0d6b5e;
    color: white;
    font-weight: bold;
    cursor: pointer;
}

.submit-btn:hover {
    background: #095449;
}


.process-wrapper {
    width: 100%;
    max-width: 100%;
    margin: 0 auto;
}


.process-item {
    margin: 10px 0;
    border: 1px solid #dcebe6;
    border-radius: 8px;
    overflow: hidden;
    background: #ffffff;
    transition: box-shadow 0.2s;
}

.process-item:hover {
    box-shadow: 0 3px 12px rgba(13, 107, 94, 0.10);
}

.process-tab {
    width: 100%;
    min-height: 43px;
    padding: 11px 18px;
    border: none;
    background: #f3f9f7;
    color: #0d6b5e;
    font-size: 14px;
    font-weight: bold;
    text-align: center;
    cursor: pointer;
    position: relative;
}

.process-tab:hover,
.process-tab.active {
    background: #0d6b5e;
    color: white;
}

.arrow {
    position: absolute;
    right: 18px;
    top: 50%;
    transform: translateY(-50%);
    transition: transform 0.2s;
}

.process-tab.active .arrow {
    transform: translateY(-50%) rotate(180deg);
}

.process-content {
    display: none;
    padding: 20px;
    background: #ffffff;
    border-top: 1px solid #e3eeeb;
    font-size: 13px;
    color: #62756f;
    text-align: center;
}

.process-content.active {
    display: block;
}


/* SRU Tracker */

.sru-toolbar {
    display: flex;
    justify-content: space-between;
    align-items: end;
    flex-wrap: wrap;
    gap: 12px;
    margin-bottom: 18px;
    text-align: left;
}

.sru-date {
    display: flex;
    align-items: end;
    flex-wrap: wrap;
    gap: 9px;
}

.sru-date label {
    display: block;
    color: #0d6b5e;
    font-weight: bold;
    font-size: 12px;
}

.sru-date input {
    padding: 8px;
    border: 1px solid #c9ddd6;
    border-radius: 5px;
}

.sru-date button,
.sru-actions button,
.sru-save-btn {
    padding: 9px 15px;
    background: #0d6b5e;
    color: white;
    border: none;
    border-radius: 5px;
    cursor: pointer;
    font-size: 12px;
    font-weight: bold;
}

.sru-date button:hover,
.sru-actions button:hover,
.sru-save-btn:hover {
    background: #095449;
}

.sru-table-area {
    width: 100%;
    overflow-x: auto;
    margin-top: 15px;
    text-align: left;
}

.sru-table {
    width: 100%;
    min-width: 1100px;
    border-collapse: collapse;
    font-size: 11px;
    color: #263b38;
}

.sru-table th,
.sru-table td {
    border: 1px solid #dcebe6;
    padding: 7px;
    text-align: center;
}

.sru-table th {
    background: #0d6b5e;
    color: white;
    white-space: nowrap;
}

.sru-table td.activity-name {
    text-align: left;
    min-width: 230px;
}

.sru-table input {
    width: 95px;
    padding: 6px;
    border: 1px solid #c9ddd6;
    border-radius: 4px;
    font-size: 11px;
}

.sru-table input:focus {
    outline: none;
    border-color: #0d6b5e;
}

.sru-table .employee-heading {
    background: #176f64;
}

.sru-table .activity-time {
    font-weight: bold;
    color: #0d6b5e;
    min-width: 85px;
}

.sru-table .total-row {
    background: #eaf5f1;
    font-weight: bold;
}

.sru-save-area {
    text-align: center;
    margin-top: 18px;
}

#sruMessage {
    margin: 10px 0;
    font-size: 12px;
    font-weight: bold;
    text-align: left;
}

.sru-hours-table {
    width: 100%;
    border-collapse: collapse;
    margin: 12px 0;
    font-size: 12px;
}

.sru-hours-table th,
.sru-hours-table td {
    border: 1px solid #dcebe6;
    padding: 9px;
    text-align: center;
}

.sru-hours-table th {
    background: #0d6b5e;
    color: white;
}

.sru-hours-heading {
    color: #0d6b5e;
    font-size: 15px;
    text-align: left;
    margin-top: 20px;
}


/* Responsive */
@media (max-width: 650px) {
    body {
        padding: 12px;
    }

    .container {
        padding: 20px 15px;
    }

    .header h2 {
        font-size: 19px;
    }

    .form-grid {
        grid-template-columns: 1fr;
    }

    .employee-form {
        padding: 18px;
    }

    .process-wrapper {
        width: 100%;
    }
}

.sru-table input:disabled {
    background: #f1f5f3;
    color: #52645e;
    cursor: not-allowed;
}

.sru-save-btn {
    margin: 0 5px;
}

.sru-table .manual-time {
    background: #fff;
}

.sru-table .sru-time-value {
    display: inline-block;
    min-width: 45px;
}

.sru-download-btn {
    padding: 9px 15px;
    background: linear-gradient(135deg, #2f7d32, #4c9a4f);
    color: white;
    border: none;
    border-radius: 5px;
    cursor: pointer;
    font-size: 12px;
    font-weight: bold;
}

.view-btn {
    display: inline-block;
    padding: 9px 16px;
    background: #0f6872;
    color: white;
    text-decoration: none;
    border-radius: 6px;
    font-size: 13px;
    font-weight: bold;
    margin: 8px 0;
}

.view-btn:hover {
    background: #29965b;
    color: white;
}

input[type="number"]::-webkit-inner-spin-button,
input[type="number"]::-webkit-outer-spin-button {
    -webkit-appearance: none;
    margin: 0;
}

input[type="number"] {
    -moz-appearance: textfield;
    appearance: textfield;
}

</style>
</head>

<body>

 <div class="container">

    <!-- HEADER -->
    <div class="header">
        <div>
            <h2>Activity Tracker</h2>
            <p>Admin Dashboard</p>
        </div>

        <a class="logout-btn"
           href="${pageContext.request.contextPath}/activityTracker/logout">
            Logout
        </a>
    </div>

    <!-- SUCCESS / ERROR MESSAGE -->
    <c:if test="${not empty error}">
        <div class="message error">
            <c:out value="${error}"/>
        </div>
    </c:if>

    <c:if test="${not empty success}">
        <div class="message success">
            <c:out value="${success}"/>
        </div>
    </c:if>

    <!-- ADD EMPLOYEE BUTTON -->
    <div class="add-employee-area">
        <button type="button"
                class="add-employee-btn"
                onclick="toggleEmployeeForm()">
            + Add Employee
        </button>
    </div>

    <!-- ADD EMPLOYEE FORM -->
    <div id="employeeForm" class="employee-form">

        <h3>Add New Employee</h3>

        <form action="${pageContext.request.contextPath}/activityTracker/admin/employee/add"
              method="post">

            <div class="form-grid">

                <div class="field">
                    <label for="actualEmployeeId">Employee ID</label>
                    <input type="text"
                           id="actualEmployeeId"
                           name="actualEmployeeId"
                           maxlength="50"
                           required>
                    <div class="note">
                        This will also be the login username.
                    </div>
                </div>

                <div class="field">
                    <label for="employeeName">Employee Name</label>
                    <input type="text"
                           id="employeeName"
                           name="employeeName"
                           maxlength="100"
                           required>
                </div>

                <div class="field">
                    <label for="password">Initial Password</label>
                    <input type="password"
                           id="password"
                           name="password"
                           maxlength="255"
                           autocomplete="new-password"
                           required>
                </div>

                <div class="field">
                    <label for="role">Role</label>
                    <select id="role" name="role" required>
                        <option value="USER" selected>USER</option>
                        <option value="ADMIN">ADMIN</option>
                    </select>
                </div>

                <div class="field">
                    <label for="processName">Assigned Process</label>
                    <select name="processName" id="processName">
                        <option value="">-- Select Process --</option>
                        <c:forEach items="${processes}" var="process">
                            <option value="${process}">
                                <c:out value="${process}"/>
                            </option>
                        </c:forEach>
                    </select>
                </div>

            </div>

            <div class="form-actions">
                <button type="submit" class="submit-btn">
                    Save Employee
                </button>
            </div>

        </form>
   </div>

   <!-- PROCESS SECTIONS -->
    <h3 class="section-heading">Process Management</h3>

    <div class="process-wrapper">

         <div class="process-item">
             <button type="button" class="process-tab"
                    onclick="toggleProcess(this, 'sruContent')">
                SRU <span class="arrow">&#9662;</span>
            </button>

			 <div id="sruContent" class="process-content">

			    <div class="sru-toolbar">
					<div class="sru-date">
					    <label for="sruDate">Select Date</label>
					    <input type="date" id="sruDate">

					    <button type="button" onclick="loadSRUTracker()">
					        View Tracker
					    </button>

					    <button type="button"
					            class="sru-download-btn"
					            onclick="downloadSRUExcel()">
					        Download Excel
					    </button>
					</div>

			        <div class="sru-actions">
			            <button type="button" onclick="loadSRUUserHours()">User Hours</button>
			        </div>
			    </div>

			    <div id="sruMessage"></div>

			    <div id="sruUserHours" style="display:none;"></div>

			    <div id="sruTableArea" class="sru-table-area">
			        Select a date and click View Tracker.
			    </div>


				<div class="sru-save-area" id="sruSaveArea" style="display:none;">

				    <button type="button"
				            id="sruEditBtn"
				            onclick="enableSRUEdit()"
				            class="sru-save-btn">
				        Edit
				    </button>

				    <button type="button"
				            id="sruUpdateBtn"
				            onclick="saveSRUEntries()"
				            class="sru-save-btn"
				            style="display:none;">
				        Save Changes
				    </button>

				</div>

			 </div>

       </div>



	   <div class="process-item">
	       <button type="button" class="process-tab"
	               onclick="toggleProcess(this, 'surrenderContent')">
	           Surrender <span class="arrow">&#9662;</span>
	       </button>

	       <div id="surrenderContent" class="process-content">

	           <div class="sru-toolbar">
	               <div class="sru-date">
	                   <label for="surrenderDate">Select Date</label>
	                   <input type="date" id="surrenderDate">

	                   <button type="button" onclick="loadSurrenderTracker()">
	                       View Tracker
	                   </button>

	                   <button type="button"
	                           class="sru-download-btn"
	                           onclick="downloadSurrenderExcel()">
	                       Download Excel
	                   </button>
	               </div>

	               <div class="sru-actions">
	                   <button type="button" onclick="loadSurrenderUserHours()">
	                       User Hours
	                   </button>
	               </div>
	           </div>

	           <div id="surrenderMessage"></div>

	           <div id="surrenderUserHours" style="display:none;"></div>

	           <div id="surrenderTableArea" class="sru-table-area">
	               Select a date and click View Tracker.
	           </div>

	           <div class="sru-save-area" id="surrenderSaveArea"
	                style="display:none;">

	               <button type="button"
	                       id="surrenderEditBtn"
	                       onclick="enableSurrenderEdit()"
	                       class="sru-save-btn">
	                   Edit
	               </button>

	               <button type="button"
	                       id="surrenderUpdateBtn"
	                       onclick="saveSurrenderEntries()"
	                       class="sru-save-btn"
	                       style="display:none;">
	                   Save Changes
	               </button>

	           </div>

	        </div>
	    </div>


        <div class="process-item">
			<button type="button" class="process-tab"
			onclick="toggleProcess(this, 'newBusinessContent'); setNBCurrentDate(); loadNBAdminTracker();">
			   New Business <span class="arrow">&#9662;</span>
			</button>
			<div id="newBusinessContent" class="process-content">

			    <div class="sru-toolbar">

			        <div class="sru-date">
			            <label>Activity Date</label>
			            <input type="date" id="nbDate">

			            <button type="button" onclick="loadNBAdminTracker()">
			                View Tracker
			            </button>

			            <button type="button" class="sru-download-btn"
			                    onclick="downloadNBExcel()">
			                Download Excel
			            </button>
			        </div>

			        <div class="sru-actions">
			            <button type="button" onclick="loadNBUserHours()">
			                User Hours
			            </button>
			        </div>

			    </div>

			    <div id="nbMessage"></div>

			    <div id="nbUserHours" style="display:none;"></div>

				<div id="nbTableArea" class="sru-table-area">
				    Loading New Business Tracker...
				</div>

			    <div class="sru-save-area" id="nbSaveArea" style="display:none;">

			        <button type="button" id="nbEditBtn"
			                onclick="enableNBEdit()" class="sru-save-btn">
			            Edit
			        </button>

			        <button type="button" id="nbUpdateBtn"
			                onclick="saveNBEntries()" class="sru-save-btn"
			                style="display:none;">
			            Save Changes
			        </button>

			    </div>

			</div>
         </div>

         <div class="process-item">
            <button type="button" class="process-tab"
                    onclick="toggleProcess(this, 'freelookContent')">
                Freelook <span class="arrow">&#9662;</span>
            </button>
            <div id="freelookContent" class="process-content">
                Freelook activity details will be displayed here.
            </div>
         </div>

         <div class="process-item">
            <button type="button" class="process-tab"
                    onclick="toggleProcess(this, 'chequeContent')">
                Cheque Reprocessing <span class="arrow">&#9662;</span>
            </button>
            <div id="chequeContent" class="process-content">
                Cheque Reprocessing activity details will be displayed here.
            </div>
          </div>



		  <div class="process-item">

		      <button type="button" class="process-tab"
		              onclick="toggleProcess(this, 'unclaimContent')">
		          Unclaim <span class="arrow">&#9662;</span>
		      </button>

		      <div id="unclaimContent" class="process-content">

		          <div class="sru-toolbar">

		              <div class="sru-date">
		                  <label for="unclaimDate">Select Date</label>
		                  <input type="date" id="unclaimDate">

		                  <button type="button" onclick="loadUnclaimTracker()">
		                      View Tracker
		                  </button>

		                  <button type="button" class="sru-download-btn"
		                          onclick="downloadUnclaimExcel()">
		                      Download Excel
		                  </button>
		              </div>

		              <div class="sru-actions">
		                  <button type="button" onclick="loadUnclaimUserHours()">
		                      User Hours
		                  </button>
		              </div>

		          </div>

		          <div id="unclaimMessage"></div>

		          <div id="unclaimUserHours" style="display:none;"></div>

		          <div id="unclaimTableArea" class="sru-table-area">
		              Select a date and click View Tracker.
		          </div>

		          <div class="sru-save-area" id="unclaimSaveArea"
		               style="display:none;">

		              <button type="button" id="unclaimEditBtn"
		                      onclick="enableUnclaimEdit()"
		                      class="sru-save-btn">
		                  Edit
		              </button>

		              <button type="button" id="unclaimUpdateBtn"
		                      onclick="saveUnclaimEntries()"
		                      class="sru-save-btn"
		                      style="display:none;">
		                  Save Changes
		              </button>

		          </div>

		      </div>
		  </div>

		  <div class="process-item">

		      <button type="button" class="process-tab"
		              onclick="toggleProcess(this, 'repatContent')">
		          Repat <span class="arrow">&#9662;</span>
		      </button>

		      <div id="repatContent" class="process-content">

		          <div class="sru-toolbar">

		              <div class="sru-date">
		                  <label for="repatDate">Select Date</label>
		                  <input type="date" id="repatDate">

		                  <button type="button" onclick="loadRepatTracker()">
		                      View Tracker
		                  </button>

		                  <button type="button" class="sru-download-btn"
		                          onclick="downloadRepatExcel()">
		                      Download Excel
		                  </button>
		              </div>

		              <div class="sru-actions">
		                  <button type="button" onclick="loadRepatUserHours()">
		                      User Hours
		                  </button>
		              </div>

		          </div>

		          <div id="repatMessage"></div>

		          <div id="repatUserHours" style="display:none;"></div>

		          <div id="repatTableArea" class="sru-table-area">
		              Select a date and click View Tracker.
		          </div>

		          <div class="sru-save-area" id="repatSaveArea"
		               style="display:none;">

		              <button type="button" id="repatEditBtn"
		                      onclick="enableRepatEdit()"
		                      class="sru-save-btn">
		                  Edit
		              </button>

		              <button type="button" id="repatUpdateBtn"
		                      onclick="saveRepatEntries()"
		                      class="sru-save-btn"
		                      style="display:none;">
		                  Save Changes
		              </button>

		          </div>

		      </div>
		  </div>


  </div>

  <script>

// ADD EMPLOYEE FORM OPEN / CLOSE

// PROCESS ACCORDION OPEN / CLOSE

function toggleProcess(button, contentId) {

    var selectedContent = document.getElementById(contentId);
    var allContents = document.querySelectorAll(".process-content");
    var allButtons = document.querySelectorAll(".process-tab");

    // Close other process sections
    allContents.forEach(function(content) {
        if (content.id !== contentId) {
            content.classList.remove("active");
        }
    });

    allButtons.forEach(function(tab) {
        if (tab !== button) {
            tab.classList.remove("active");
        }
    });

    // Open or close selected section
    selectedContent.classList.toggle("active");
    button.classList.toggle("active");

    // Automatically load today's tracker when SRU opens
    if (contentId === "sruContent" &&
        selectedContent.classList.contains("active")) {

        var dateInput = document.getElementById("sruDate");

        if (dateInput && !dateInput.value) {

            var today = new Date();

            var localDate = today.getFullYear() + "-" +
                String(today.getMonth() + 1).padStart(2, "0") + "-" +
                String(today.getDate()).padStart(2, "0");

            dateInput.value = localDate;
        }

        loadSRUTracker();
    }
	
	// Automatically load today's tracker when Surrender opens
	if (contentId === "surrenderContent" &&
	    selectedContent.classList.contains("active")) {

	    var dateInput = document.getElementById("surrenderDate");

	    if (dateInput && !dateInput.value) {
	        var today = new Date();

	        var localDate = today.getFullYear() + "-" +
	            String(today.getMonth() + 1).padStart(2, "0") + "-" +
	            String(today.getDate()).padStart(2, "0");

	        dateInput.value = localDate;
	    }

	    loadSurrenderTracker();
	}
	

	// Automatically load Unclaim tracker
	if (contentId === "unclaimContent" &&
	    selectedContent.classList.contains("active")) {

	    if (!document.getElementById("unclaimDate").value) {
	        setAdminProcessCurrentDate("unclaim");
	    }

	    loadUnclaimTracker();
	}

	// Automatically load Repat tracker
	if (contentId === "repatContent" &&
	    selectedContent.classList.contains("active")) {

	    if (!document.getElementById("repatDate").value) {
	        setAdminProcessCurrentDate("repat");
	    }

	    loadRepatTracker();
	}

}


// ROLE BASED PROCESS FIELD
document.addEventListener("DOMContentLoaded", function() {

    var roleDropdown = document.getElementById("role");
    var processDropdown = document.getElementById("processName");

    function updateProcessField() {

        if (roleDropdown.value.toUpperCase() === "ADMIN") {
            processDropdown.value = "";
            processDropdown.disabled = true;
            processDropdown.required = false;
        } else {
            processDropdown.disabled = false;
            processDropdown.required = true;
        }
    }

    roleDropdown.addEventListener("change", updateProcessField);
    updateProcessField();

});


// ===============================
// SRU TRACKER
// ===============================

var sruActivities = [];
var sruEmployees = [];
var sruEntries = [];
var sruEditMode = false;

document.addEventListener("DOMContentLoaded", function () {
    var dateInput = document.getElementById("sruDate");

    if (dateInput) {
        var today = new Date();
        var localDate = today.getFullYear() + "-" +
            String(today.getMonth() + 1).padStart(2, "0") + "-" +
            String(today.getDate()).padStart(2, "0");

        dateInput.value = localDate;
    }
});

function sruValue(obj, key) {
    if (!obj) return null;

    if (obj[key] !== undefined) return obj[key];

    var foundKey = Object.keys(obj).find(function (k) {
        return k.toLowerCase() === key.toLowerCase();
    });

    return foundKey ? obj[foundKey] : null;
}

function sruEscape(value) {
    return String(value == null ? "" : value)
        .replace(/&/g, "&amp;")
        .replace(/</g, "&lt;")
        .replace(/>/g, "&gt;")
        .replace(/"/g, "&quot;")
        .replace(/'/g, "&#39;");
}

function sruNumber(value) {
    if (value === null || value === undefined || value === "") {
        return NaN;
    }
    return parseFloat(value);
}

function showSRUMessage(message, isError) {
    var element = document.getElementById("sruMessage");

    element.style.color = isError ? "#a61b1b" : "#176b37";
    element.textContent = message;
 }

function loadSRUTracker() {

    var date = document.getElementById("sruDate").value;

    if (!date) {
        showSRUMessage("Please select a date.", true);
        return;
    }

    showSRUMessage("Loading SRU tracker...", false);

    var url = "${pageContext.request.contextPath}/activityTracker/admin/sru/data?date="
        + encodeURIComponent(date);

    fetch(url)
        .then(function(response) {
            if (!response.ok) {
                throw new Error("Unable to load SRU data. Status: " + response.status);
            }
            return response.json();
        })
        .then(function(data) {

            sruActivities = data.activities || [];
            sruEmployees = data.employees || [];
            sruEntries = data.entries || [];

            sruEditMode = false;

            renderSRUTable();

            document.getElementById("sruSaveArea").style.display = "block";
            document.getElementById("sruEditBtn").style.display = "inline-block";
            document.getElementById("sruUpdateBtn").style.display = "none";

            document.getElementById("sruUserHours").style.display = "none";

            showSRUMessage("SRU tracker loaded successfully.", false);
        })
        .catch(function(error) {
            showSRUMessage(error.message, true);
        });
    }

function getSRUEntry(activityId, employeeId) {

    return sruEntries.find(function (entry) {
        return String(sruValue(entry, "activity_id")) === String(activityId) &&
               String(sruValue(entry, "actual_employee_id")) === String(employeeId);
    });
 }


function renderSRUTable() {

    var area = document.getElementById("sruTableArea");

    if (sruActivities.length === 0) {
        area.innerHTML = "No active SRU activities found.";
        return;
    }

    if (sruEmployees.length === 0) {
        area.innerHTML = "No active employees are assigned to SRU.";
        return;
    }

    var html = '<table class="sru-table"><thead><tr>';

    html += '<th rowspan="2">Sr. No.</th>';
    html += '<th rowspan="2">Activities</th>';
    html += '<th rowspan="2">Productivity</th>';
    html += '<th rowspan="2">Avg Volume</th>';
    html += '<th rowspan="2">Actual Processing Time (Min)</th>';
    html += '<th rowspan="2">Automation</th>';

    sruEmployees.forEach(function(employee) {
        html += '<th class="employee-heading">' +
            sruEscape(sruValue(employee, "employee_name")) + '</th>';
        html += '<th class="employee-heading">Activity Time</th>';
    });

    html += '</tr></thead><tbody>';

    sruActivities.forEach(function(activity) {

        var activityId = sruValue(activity, "activity_id");
        var srNo = sruValue(activity, "source_sr_no");
        var activityName = sruValue(activity, "activity_name");
        var activityType = sruValue(activity, "activity_type");
        var automation = sruValue(activity, "automation");
        var averageVolume = sruValue(activity, "average_volume");
        var standardTime = sruValue(activity, "standard_time_minutes");

		var isRow17 = false;
		var isOther =
		    String(activityName).trim().toLowerCase() === "other activity";

        html += '<tr data-activity-id="' + sruEscape(activityId) + '" ' +
            'data-sr-no="' + sruEscape(srNo) + '" ' +
            'data-activity-name="' + sruEscape(activityName) + '" ' +
            'data-activity-type="' + sruEscape(activityType) + '" ' +
            'data-average-volume="' + sruEscape(averageVolume) + '" ' +
            'data-standard-time="' + sruEscape(standardTime) + '">';

        html += '<td>' + sruEscape(srNo) + '</td>';
        html += '<td class="activity-name">' + sruEscape(activityName) + '</td>';
        html += '<td>' + sruEscape(activityType) + '</td>';
        html += '<td>' + sruEscape(averageVolume) + '</td>';
        html += '<td>' + sruEscape(standardTime) + '</td>';
        html += '<td>' + sruEscape(automation) + '</td>';

        sruEmployees.forEach(function(employee) {

            var employeeId = String(sruValue(employee, "actual_employee_id"));
            var employeeKey = sruEscape(employeeId);
            var entry = getSRUEntry(activityId, employeeId);

            var savedValue = entry ? sruValue(entry, "completed_volume") : "";
            var savedTime = entry ? sruValue(entry, "actual_time_minutes") : "";
            var savedRemarks = entry ? sruValue(entry, "remarks") : "";

            var disabled = sruEditMode ? "" : "disabled";

            if (isRow17) {

                // Row 17: Employee Value nahi, sirf manual Activity Time
                html += '<td>-</td>';

                html += '<td><input type="text" inputmode="decimal" ' +
                    'class="sru-row17-time manual-time" ' +
                    'data-employee="' + employeeKey + '" ' +
                    'value="' + sruEscape(savedTime) + '" ' +
                    disabled + ' ' +
                    'oninput="calculateSRUTotals(\'' + employeeKey + '\')"></td>';

            } else if (isOther) {

                // Row 19: Description optional
                html += '<td><input type="text" ' +
                    'class="sru-other-description" ' +
                    'data-employee="' + employeeKey + '" ' +
                    'placeholder="Description" ' +
                    'value="' + sruEscape(savedRemarks) + '" ' +
                    disabled + '></td>';

                // Row 19: Activity Time optional and manual
                html += '<td><input type="text" inputmode="decimal" ' +
                    'class="sru-other-time manual-time" ' +
                    'data-employee="' + employeeKey + '" ' +
                    'value="' + sruEscape(savedTime) + '" ' +
                    disabled + ' ' +
                    'oninput="calculateSRUTotals(\'' + employeeKey + '\')"></td>';

            } else {

                // Normal activity: Employee Value
                html += '<td><input type="text" inputmode="decimal" ' +
                    'class="sru-employee-value" ' +
                    'data-employee="' + employeeKey + '" ' +
                    'value="' + sruEscape(savedValue) + '" ' +
                    disabled + ' ' +
                    'oninput="calculateSRUActivity(this)"></td>';

                // Calculated Activity Time
                html += '<td class="activity-time">' +
                    '<span class="sru-time-value" data-employee="' +
                    employeeKey + '">' +
                    sruEscape(savedTime) +
                    '</span></td>';
            }
        });

        html += '</tr>';
    });

    // Total Minutes
    html += '<tr class="total-row">';
    html += '<td colspan="6">Total Minutes</td>';

    sruEmployees.forEach(function(employee) {
        var employeeId = sruEscape(sruValue(employee, "actual_employee_id"));

        html += '<td>-</td>';
        html += '<td><span class="sru-total-min" data-employee="' +
            employeeId + '">0</span></td>';
    });

    html += '</tr>';

    // Total Hours
    html += '<tr class="total-row">';
    html += '<td colspan="6">Total Hours</td>';

    sruEmployees.forEach(function(employee) {
        var employeeId = sruEscape(sruValue(employee, "actual_employee_id"));

        html += '<td>-</td>';
        html += '<td><span class="sru-total-hrs" data-employee="' +
            employeeId + '">0</span></td>';
    });

    html += '</tr>';

    html += '</tbody></table>';

    area.innerHTML = html;

    // Saved values se normal activity time calculate karein
    sruEmployees.forEach(function(employee) {

        var employeeId = String(sruValue(employee, "actual_employee_id"));

        document.querySelectorAll(
            ".sru-table tbody tr[data-activity-id]"
        ).forEach(function(row) {

            var input = row.querySelector(
                '.sru-employee-value[data-employee="' + employeeId + '"]'
            );

            if (input) {
                calculateSRUActivity(input);
            }
        });

        calculateSRUTotals(employeeId);
    });
 }


// COI Tracker Individual / Bulk formula

function calculateSRUActivity(input) {

    var row = input.closest("tr");
    var employeeId = input.getAttribute("data-employee");

    var activityType = row.getAttribute("data-activity-type") || "";
    var averageVolume = parseFloat(row.getAttribute("data-average-volume"));
    var standardTime = parseFloat(row.getAttribute("data-standard-time"));

    var employeeValue = parseFloat(input.value);

    var timeElement = row.querySelector(
        '.sru-time-value[data-employee="' + employeeId + '"]'
    );

    if (!timeElement) {
        return;
    }

    if (input.value.trim() === "" || isNaN(employeeValue) || employeeValue < 0) {
        timeElement.textContent = "";
        calculateSRUTotals(employeeId);
        return;
    }

    var activityTime = 0;

    if (activityType.trim().toLowerCase() === "bulk") {

        if (!isNaN(standardTime)) {
            activityTime = standardTime;
        }

    } else if (activityType.trim().toLowerCase() === "individual") {

        if (!isNaN(standardTime) &&
            !isNaN(averageVolume) &&
            averageVolume > 0) {

            activityTime = (standardTime / averageVolume) * employeeValue;
        }
    }

    timeElement.textContent = Number(activityTime.toFixed(2));
    calculateSRUTotals(employeeId);
 }

 function calculateSRUTotals(employeeId) {

     var totalMinutes = 0;

     document.querySelectorAll(
         ".sru-table tbody tr[data-activity-id]"
     ).forEach(function(row) {

         var activityName = String(
             row.getAttribute("data-activity-name") || ""
         ).trim().toLowerCase();

         var timeValue = 0;

         if (activityName === "other activity") {

             var otherTime = row.querySelector(
                 '.sru-other-time[data-employee="' + employeeId + '"]'
             );

             if (otherTime && otherTime.value.trim() !== "") {
                 timeValue = parseFloat(otherTime.value);
             }

         } else {

             var timeElement = row.querySelector(
                 '.sru-time-value[data-employee="' + employeeId + '"]'
             );

             if (timeElement && timeElement.textContent.trim() !== "") {
                 timeValue = parseFloat(timeElement.textContent);
             }
         }

         if (!isNaN(timeValue) && timeValue >= 0) {
             totalMinutes += timeValue;
         }
     });

     var totalMinElement = document.querySelector(
         '.sru-total-min[data-employee="' + employeeId + '"]'
     );

     var totalHrsElement = document.querySelector(
         '.sru-total-hrs[data-employee="' + employeeId + '"]'
     );

     if (totalMinElement) {
         totalMinElement.textContent = Number(totalMinutes.toFixed(2));
     }

     if (totalHrsElement) {
         totalHrsElement.textContent = Math.ceil(totalMinutes / 60);
     }
 }

// Save all SRU entries
function saveSRUEntries() {

    var date = document.getElementById("sruDate").value;

    if (!date) {
        showSRUMessage("Please select a date.", true);
        return;
    }

    var rows = document.querySelectorAll(
        ".sru-table tbody tr[data-activity-id]"
    );

    var requests = [];

    rows.forEach(function(row) {

        var activityId = row.getAttribute("data-activity-id");
        var srNo = String(row.getAttribute("data-sr-no") || "").trim();
        var activityName = String(row.getAttribute("data-activity-name") || "")
            .trim().toLowerCase();

			var isRow17 = false;
			var isOther = activityName === "other activity";

        sruEmployees.forEach(function(employee) {

            var employeeId = String(sruValue(employee, "actual_employee_id"));

            var employeeValue = null;
            var activityTime = null;
            var remarks = null;

            if (isRow17) {

                var timeInput = row.querySelector(
                    '.sru-row17-time[data-employee="' + employeeId + '"]'
                );

                activityTime = timeInput && timeInput.value.trim() !== ""
                    ? timeInput.value.trim() : null;

            } else if (isOther) {

                var descriptionInput = row.querySelector(
                    '.sru-other-description[data-employee="' + employeeId + '"]'
                );

                var otherTimeInput = row.querySelector(
                    '.sru-other-time[data-employee="' + employeeId + '"]'
                );

                remarks = descriptionInput ? descriptionInput.value.trim() : null;

                activityTime = otherTimeInput && otherTimeInput.value.trim() !== ""
                    ? otherTimeInput.value.trim() : null;

            } else {

                var valueInput = row.querySelector(
                    '.sru-employee-value[data-employee="' + employeeId + '"]'
                );

                var timeDisplay = row.querySelector(
                    '.sru-time-value[data-employee="' + employeeId + '"]'
                );

                employeeValue = valueInput && valueInput.value.trim() !== ""
                    ? valueInput.value.trim() : null;

                activityTime = timeDisplay && timeDisplay.textContent.trim() !== ""
                    ? timeDisplay.textContent.trim() : null;
            }

            // Empty records save nahi karne
            if (employeeValue !== null ||
                activityTime !== null ||
                (remarks !== null && remarks !== "")) {

                var payload = {
                    activityId: activityId,
                    employeeId: employeeId,
                    activityDate: date,
                    employeeValue: employeeValue,
                    activityTime: activityTime,
                    remarks: remarks
                };

                requests.push(
                    fetch("${pageContext.request.contextPath}/activityTracker/admin/sru/save", {
                        method: "POST",
                        headers: {
                            "Content-Type": "application/json"
                        },
                        body: JSON.stringify(payload)
                    }).then(function(response) {

                        if (!response.ok) {
                            return response.text().then(function(message) {
                                throw new Error(message);
                            });
                        }

                        return response.json();
                    })
                );
            }
        });
    });

    if (requests.length === 0) {
        showSRUMessage("No entries available to save.", true);
        return;
    }

    showSRUMessage("Saving SRU entries...", false);

    Promise.all(requests)
        .then(function() {

            showSRUMessage("SRU entries updated successfully.", false);

            // Reload saved data and disable fields again
            loadSRUTracker();
        })
        .catch(function(error) {
            showSRUMessage("Save failed: " + error.message, true);
        });
 }

// User Hours for selected date


// User Hours for selected date
function loadSRUUserHours() {

    var panel = document.getElementById("sruUserHours");

    if (panel.style.display === "block") {
        panel.style.display = "none";
        return;
    }

    var date = document.getElementById("sruDate").value;

    if (!date) {
        showSRUMessage("Please select a date.", true);
        return;
    }

    var today = new Date();
    var todayString = today.getFullYear() + "-" +
        String(today.getMonth() + 1).padStart(2, "0") + "-" +
        String(today.getDate()).padStart(2, "0");

    var isHistoricalDate = date < todayString;

    var url = "${pageContext.request.contextPath}/activityTracker/admin/sru/user-hours?date="
        + encodeURIComponent(date);

    fetch(url)
        .then(function(response) {
            if (!response.ok) {
                throw new Error("Unable to load User Hours.");
            }
            return response.json();
        })
        .then(function(employees) {

            var html = '<h4 class="sru-hours-heading">SRU User Hours - ' +
                sruEscape(date) + '</h4>';

            html += '<table class="sru-hours-table"><thead><tr>' +
                '<th>Employee Name</th>' +
                '<th>Total Hours</th>' +
                '</tr></thead><tbody>';

            employees.forEach(function(employee) {

                var employeeId = sruValue(employee, "actual_employee_id");
                var employeeName = sruValue(employee, "employee_name");
                var totalHours = sruValue(employee, "total_hours");

                var nameHtml;

                if (isHistoricalDate) {
                    var viewUrl =
                        "${pageContext.request.contextPath}/activityTracker/admin/sru/employee-view" +
                        "?employeeId=" + encodeURIComponent(employeeId) +
                        "&date=" + encodeURIComponent(date);

                    nameHtml = '<a href="' + viewUrl + '">' +
                        sruEscape(employeeName) + '</a>';
                } else {
                    nameHtml = sruEscape(employeeName);
                }

                html += '<tr>' +
                    '<td>' + nameHtml + '</td>' +
                    '<td>' + sruEscape(totalHours) + '</td>' +
                    '</tr>';
            });

            html += '</tbody></table>';

            panel.innerHTML = html;
            panel.style.display = "block";

            showSRUMessage("User Hours loaded successfully.", false);
        })
        .catch(function(error) {
            showSRUMessage(error.message, true);
        });
 }

function toggleEmployeeForm() {
    var form = document.getElementById("employeeForm");

    if (form) {
        form.classList.toggle("show");
    }
 }

function enableSRUEdit() {

    sruEditMode = true;

    document.querySelectorAll(
        "#sruTableArea .sru-table input"
    ).forEach(function(input) {
        input.disabled = false;
    });

    document.getElementById("sruEditBtn").style.display = "none";
    document.getElementById("sruUpdateBtn").style.display = "inline-block";

    showSRUMessage("Edit mode enabled. Make your changes and click Save Changes.", false);
 }

function downloadSRUExcel() {

    var date = document.getElementById("sruDate").value;

    if (!date) {
        showSRUMessage("Please select a date.", true);
        return;
    }

    window.location.href =
        "${pageContext.request.contextPath}/activityTracker/admin/sru/download?date="
        + encodeURIComponent(date);
 }


// =======================================
// SURRENDER TRACKER
// =======================================

var surrenderActivities = [];
var surrenderEmployees = [];
var surrenderEntries = [];
var surrenderEditMode = false;


// Surrender message
function showSurrenderMessage(message, isError) {
    var element = document.getElementById("surrenderMessage");

    element.style.color = isError ? "#a61b1b" : "#176b37";
    element.style.fontSize = "12px";
    element.style.fontWeight = "bold";
    element.style.textAlign = "left";
    element.textContent = message;
 }


// Get saved entry
function getSurrenderEntry(activityId, employeeId) {

    return surrenderEntries.find(function(entry) {
        return String(sruValue(entry, "activity_id")) === String(activityId) &&
               String(sruValue(entry, "actual_employee_id")) === String(employeeId);
    });
 }


// Load Surrender tracker
function loadSurrenderTracker() {

    var date = document.getElementById("surrenderDate").value;

    if (!date) {
        showSurrenderMessage("Please select a date.", true);
        return;
    }

    showSurrenderMessage("Loading Surrender tracker...", false);

    var url = "${pageContext.request.contextPath}/activityTracker/admin/surrender/data?date="
        + encodeURIComponent(date);

    fetch(url)
        .then(function(response) {
            if (!response.ok) {
                throw new Error("Unable to load Surrender tracker. Status: " + response.status);
            }
            return response.json();
        })
        .then(function(data) {

            surrenderActivities = data.activities || [];
            surrenderEmployees = data.employees || [];
            surrenderEntries = data.entries || [];

            surrenderEditMode = false;

            renderSurrenderTable();

            document.getElementById("surrenderSaveArea").style.display = "block";
            document.getElementById("surrenderEditBtn").style.display = "inline-block";
            document.getElementById("surrenderUpdateBtn").style.display = "none";
            document.getElementById("surrenderUserHours").style.display = "none";

            showSurrenderMessage("Surrender tracker loaded successfully.", false);
        })
        .catch(function(error) {
            document.getElementById("surrenderTableArea").innerHTML = "";
            document.getElementById("surrenderSaveArea").style.display = "none";
            showSurrenderMessage(error.message, true);
        });
 }


// Render Surrender table
function renderSurrenderTable() {

    var area = document.getElementById("surrenderTableArea");

    if (surrenderActivities.length === 0) {
        area.innerHTML = "No active Surrender activities found.";
        document.getElementById("surrenderSaveArea").style.display = "none";
        return;
    }

    if (surrenderEmployees.length === 0) {
        area.innerHTML = "No active employees are assigned to Surrender.";
        document.getElementById("surrenderSaveArea").style.display = "none";
        return;
    }

    var html = '<table class="sru-table"><thead><tr>';

    html += '<th rowspan="2">Sr. No.</th>';
    html += '<th rowspan="2">Activities</th>';
    html += '<th rowspan="2">Productivity</th>';
    html += '<th rowspan="2">Avg Volume</th>';
    html += '<th rowspan="2">Actual Processing Time (Min)</th>';
    html += '<th rowspan="2">Automation</th>';

    surrenderEmployees.forEach(function(employee) {

        html += '<th class="employee-heading">' +
            sruEscape(sruValue(employee, "employee_name")) + '</th>';

        html += '<th class="employee-heading">Activity Time</th>';
    });

    html += '</tr></thead><tbody>';

    surrenderActivities.forEach(function(activity) {

        var activityId = sruValue(activity, "activity_id");
        var srNo = sruValue(activity, "source_sr_no");
        var activityName = sruValue(activity, "activity_name");
        var activityType = sruValue(activity, "activity_type");
        var automation = sruValue(activity, "automation");
        var averageVolume = sruValue(activity, "average_volume");
        var standardTime = sruValue(activity, "standard_time_minutes");

		var isManualRow =
		    String(activityType || "").trim() === "-";

        // Other Activity is a separate row
        var isOtherActivity =
            String(activityName || "").trim().toLowerCase() === "other activity";

        html += '<tr data-activity-id="' + sruEscape(activityId) + '" ' +
            'data-sr-no="' + sruEscape(srNo) + '" ' +
            'data-activity-name="' + sruEscape(activityName) + '" ' +
            'data-activity-type="' + sruEscape(activityType) + '" ' +
            'data-average-volume="' + sruEscape(averageVolume) + '" ' +
            'data-standard-time="' + sruEscape(standardTime) + '">';

        html += '<td>' + sruEscape(srNo) + '</td>';
        html += '<td class="activity-name">' + sruEscape(activityName) + '</td>';
        html += '<td>' + sruEscape(activityType) + '</td>';
        html += '<td>' + sruEscape(averageVolume) + '</td>';
        html += '<td>' + sruEscape(standardTime) + '</td>';
        html += '<td>' + sruEscape(automation) + '</td>';

        surrenderEmployees.forEach(function(employee) {

            var employeeId = String(sruValue(employee, "actual_employee_id"));
            var employeeKey = sruEscape(employeeId);

            var entry = getSurrenderEntry(activityId, employeeId);

            var savedValue = entry ? sruValue(entry, "completed_volume") : "";
            var savedTime = entry ? sruValue(entry, "actual_time_minutes") : "";
            var savedRemarks = entry ? sruValue(entry, "remarks") : "";

            var disabled = surrenderEditMode ? "" : "disabled";

            if (isManualRow) {

                // Sr. No. 19: Only manual Activity Time
                html += '<td>-</td>';

                html += '<td><input type="text" inputmode="decimal" ' +
                    'class="surrender-manual-time manual-time" ' +
                    'data-employee="' + employeeKey + '" ' +
                    'value="' + sruEscape(savedTime) + '" ' +
                    disabled + ' ' +
                    'oninput="calculateSurrenderTotals(\'' + employeeKey + '\')"></td>';

            } else if (isOtherActivity) {

                // Other Activity: Description
                html += '<td><input type="text" ' +
                    'class="surrender-other-description" ' +
                    'data-employee="' + employeeKey + '" ' +
                    'placeholder="Description" ' +
                    'value="' + sruEscape(savedRemarks) + '" ' +
                    disabled + '></td>';

                // Other Activity: Manual time
                html += '<td><input type="text" inputmode="decimal" ' +
                    'class="surrender-other-time manual-time" ' +
                    'data-employee="' + employeeKey + '" ' +
                    'value="' + sruEscape(savedTime) + '" ' +
                    disabled + ' ' +
                    'oninput="calculateSurrenderTotals(\'' + employeeKey + '\')"></td>';

            } else {

                // Normal activity: Employee Value
                html += '<td><input type="text" inputmode="decimal" ' +
                    'class="surrender-employee-value" ' +
                    'data-employee="' + employeeKey + '" ' +
                    'value="' + sruEscape(savedValue) + '" ' +
                    disabled + ' ' +
                    'oninput="calculateSurrenderActivity(this)"></td>';

                // Calculated Activity Time
                html += '<td class="activity-time">' +
                    '<span class="surrender-time-value" data-employee="' +
                    employeeKey + '">' +
                    sruEscape(savedTime) +
                    '</span></td>';
            }
        });

        html += '</tr>';
    });


    // Total Minutes
    html += '<tr class="total-row">';
    html += '<td colspan="6">Total Minutes</td>';

    surrenderEmployees.forEach(function(employee) {

        var employeeId = sruEscape(sruValue(employee, "actual_employee_id"));

        html += '<td>-</td>';
        html += '<td><span class="surrender-total-min" data-employee="' +
            employeeId + '">0</span></td>';
    });

    html += '</tr>';


    // Total Hours
    html += '<tr class="total-row">';
    html += '<td colspan="6">Total Hours</td>';

    surrenderEmployees.forEach(function(employee) {

        var employeeId = sruEscape(sruValue(employee, "actual_employee_id"));

        html += '<td>-</td>';
        html += '<td><span class="surrender-total-hrs" data-employee="' +
            employeeId + '">0</span></td>';
    });

    html += '</tr>';

    html += '</tbody></table>';

    area.innerHTML = html;


    // Calculate existing saved values
    surrenderEmployees.forEach(function(employee) {

        var employeeId = String(sruValue(employee, "actual_employee_id"));

        document.querySelectorAll(
            "#surrenderTableArea tr[data-activity-id]"
        ).forEach(function(row) {

            var input = row.querySelector(
                '.surrender-employee-value[data-employee="' + employeeId + '"]'
            );

            if (input) {
                calculateSurrenderActivity(input);
            }
        });

        calculateSurrenderTotals(employeeId);
    });
 }


// Bulk / Individual calculation
function calculateSurrenderActivity(input) {

    var row = input.closest("tr");

    var employeeId = input.getAttribute("data-employee");

    var activityType = row.getAttribute("data-activity-type") || "";

    var averageVolume = parseFloat(row.getAttribute("data-average-volume"));
    var standardTime = parseFloat(row.getAttribute("data-standard-time"));

    var employeeValue = parseFloat(input.value);

    var timeElement = row.querySelector(
        '.surrender-time-value[data-employee="' + employeeId + '"]'
    );

    if (!timeElement) {
        return;
    }

    if (input.value.trim() === "" ||
        isNaN(employeeValue) ||
        employeeValue < 0) {

        timeElement.textContent = "";
        calculateSurrenderTotals(employeeId);
        return;
    }

    var activityTime = 0;

    if (activityType.trim().toLowerCase() === "bulk") {

        if (!isNaN(standardTime)) {
            activityTime = standardTime;
        }

    } else if (activityType.trim().toLowerCase() === "individual") {

        if (!isNaN(standardTime) &&
            !isNaN(averageVolume) &&
            averageVolume > 0) {

            activityTime = (standardTime / averageVolume) * employeeValue;
        }
    }

    timeElement.textContent = Number(activityTime.toFixed(2));

    calculateSurrenderTotals(employeeId);
 }


// Total Minutes and Total Hours
function calculateSurrenderTotals(employeeId) {

    var totalMinutes = 0;

    document.querySelectorAll(
        "#surrenderTableArea tr[data-activity-id]"
    ).forEach(function(row) {

        var srNo = String(row.getAttribute("data-sr-no") || "").trim();

        var activityName = String(
            row.getAttribute("data-activity-name") || ""
        ).trim().toLowerCase();

        var timeValue = 0;

       if (String(row.getAttribute("data-activity-type") || "").trim() === "-") {

            var manualInput = row.querySelector(
                '.surrender-manual-time[data-employee="' + employeeId + '"]'
            );

            if (manualInput && manualInput.value.trim() !== "") {
                timeValue = parseFloat(manualInput.value);
            }

        } else if (activityName === "other activity") {

            var otherInput = row.querySelector(
                '.surrender-other-time[data-employee="' + employeeId + '"]'
            );

            if (otherInput && otherInput.value.trim() !== "") {
                timeValue = parseFloat(otherInput.value);
            }

        } else {

            var timeElement = row.querySelector(
                '.surrender-time-value[data-employee="' + employeeId + '"]'
            );

            if (timeElement && timeElement.textContent.trim() !== "") {
                timeValue = parseFloat(timeElement.textContent);
            }
        }

        if (!isNaN(timeValue) && timeValue >= 0) {
            totalMinutes += timeValue;
        }
    });

    var totalMinElement = document.querySelector(
        '.surrender-total-min[data-employee="' + employeeId + '"]'
    );

    var totalHrsElement = document.querySelector(
        '.surrender-total-hrs[data-employee="' + employeeId + '"]'
    );

    if (totalMinElement) {
        totalMinElement.textContent = Number(totalMinutes.toFixed(2));
    }

    if (totalHrsElement) {
        totalHrsElement.textContent = Math.ceil(totalMinutes / 60);
    }
 }


// Enable Surrender Edit
function enableSurrenderEdit() {

    surrenderEditMode = true;

    document.querySelectorAll(
        "#surrenderTableArea .sru-table input"
    ).forEach(function(input) {
        input.disabled = false;
    });

    document.getElementById("surrenderEditBtn").style.display = "none";

    document.getElementById("surrenderUpdateBtn").style.display = "inline-block";

    showSurrenderMessage(
        "Edit mode enabled. Make your changes and click Save Changes.",
        false
    );
 }


// Save Surrender entries
function saveSurrenderEntries() {

    var date = document.getElementById("surrenderDate").value;

    if (!date) {
        showSurrenderMessage("Please select a date.", true);
        return;
    }

    var rows = document.querySelectorAll(
        "#surrenderTableArea tr[data-activity-id]"
    );

    var requests = [];

    rows.forEach(function(row) {

        var activityId = row.getAttribute("data-activity-id");

        var srNo = String(row.getAttribute("data-sr-no") || "").trim();

        var activityName = String(
            row.getAttribute("data-activity-name") || ""
        ).trim().toLowerCase();

		var isManualRow =
		    String(row.getAttribute("data-activity-type") || "").trim() === "-";

        var isOtherActivity = activityName === "other activity";

        surrenderEmployees.forEach(function(employee) {

            var employeeId = String(
                sruValue(employee, "actual_employee_id")
            );

            var employeeValue = null;
            var activityTime = null;
            var remarks = null;

            if (isManualRow) {

                var manualInput = row.querySelector(
                    '.surrender-manual-time[data-employee="' + employeeId + '"]'
                );

                activityTime = manualInput && manualInput.value.trim() !== ""
                    ? manualInput.value.trim() : null;

            } else if (isOtherActivity) {

                var descriptionInput = row.querySelector(
                    '.surrender-other-description[data-employee="' + employeeId + '"]'
                );

                var otherTimeInput = row.querySelector(
                    '.surrender-other-time[data-employee="' + employeeId + '"]'
                );

                remarks = descriptionInput
                    ? descriptionInput.value.trim() : null;

                activityTime = otherTimeInput &&
                    otherTimeInput.value.trim() !== ""
                    ? otherTimeInput.value.trim() : null;

            } else {

                var valueInput = row.querySelector(
                    '.surrender-employee-value[data-employee="' + employeeId + '"]'
                );

                var timeDisplay = row.querySelector(
                    '.surrender-time-value[data-employee="' + employeeId + '"]'
                );

                employeeValue = valueInput &&
                    valueInput.value.trim() !== ""
                    ? valueInput.value.trim() : null;

                activityTime = timeDisplay &&
                    timeDisplay.textContent.trim() !== ""
                    ? timeDisplay.textContent.trim() : null;
            }

            if (employeeValue !== null ||
                activityTime !== null ||
                (remarks !== null && remarks !== "")) {

                var payload = {
                    activityId: activityId,
                    employeeId: employeeId,
                    activityDate: date,
                    employeeValue: employeeValue,
                    activityTime: activityTime,
                    remarks: remarks
                };

                requests.push(
                    fetch("${pageContext.request.contextPath}/activityTracker/admin/surrender/save", {
                        method: "POST",
                        headers: {
                            "Content-Type": "application/json"
                        },
                        body: JSON.stringify(payload)
                    }).then(function(response) {

                        if (!response.ok) {
                            return response.text().then(function(message) {
                                throw new Error(message || "Unable to save Surrender entry.");
                            });
                        }

                        return response.text();
                    })
                );
            }
        });
    });

    if (requests.length === 0) {
        showSurrenderMessage("No entries available to save.", true);
        return;
    }

    showSurrenderMessage("Saving Surrender entries...", false);

    Promise.all(requests)
        .then(function() {
            showSurrenderMessage("Surrender entries updated successfully.", false);
            loadSurrenderTracker();
        })
        .catch(function(error) {
            showSurrenderMessage("Save failed: " + error.message, true);
        });
 }


// Surrender User Hours
function loadSurrenderUserHours() {

    var panel = document.getElementById("surrenderUserHours");

    if (panel.style.display === "block") {
        panel.style.display = "none";
        return;
    }

    var date = document.getElementById("surrenderDate").value;

    if (!date) {
        showSurrenderMessage("Please select a date.", true);
        return;
    }

    var today = new Date();

    var todayString = today.getFullYear() + "-" +
        String(today.getMonth() + 1).padStart(2, "0") + "-" +
        String(today.getDate()).padStart(2, "0");

    var isHistoricalDate = date < todayString;

    var url = "${pageContext.request.contextPath}/activityTracker/admin/surrender/user-hours?date="
        + encodeURIComponent(date);

    fetch(url)
        .then(function(response) {
            if (!response.ok) {
                throw new Error("Unable to load Surrender User Hours.");
            }
            return response.json();
        })
        .then(function(employees) {

            var html = '<h4 class="sru-hours-heading">Surrender User Hours - ' +
                sruEscape(date) + '</h4>';

            html += '<table class="sru-hours-table"><thead><tr>' +
                '<th>Employee Name</th>' +
                '<th>Total Hours</th>' +
                '</tr></thead><tbody>';

            employees.forEach(function(employee) {

                var employeeId = sruValue(employee, "actual_employee_id");

                var employeeName = sruValue(employee, "employee_name");

                var totalHours = sruValue(employee, "total_hours");

                var nameHtml;

                if (isHistoricalDate) {

                    var viewUrl =
                        "${pageContext.request.contextPath}/activityTracker/admin/surrender/employee-view" +
                        "?employeeId=" + encodeURIComponent(employeeId) +
                        "&date=" + encodeURIComponent(date);

                    nameHtml = '<a href="' + viewUrl + '">' +
                        sruEscape(employeeName) + '</a>';

                } else {
                    nameHtml = sruEscape(employeeName);
                }

                html += '<tr>' +
                    '<td>' + nameHtml + '</td>' +
                    '<td>' + sruEscape(totalHours) + '</td>' +
                    '</tr>';
            });

            html += '</tbody></table>';

            panel.innerHTML = html;
            panel.style.display = "block";

            showSurrenderMessage("Surrender User Hours loaded successfully.", false);
        })
        .catch(function(error) {
            showSurrenderMessage(error.message, true);
        });
 }

 function downloadSurrenderExcel() {

     var date = document.getElementById("surrenderDate").value;

     if (!date) {
         alert("Please select date.");
         return;
     }

     window.location.href =
         "${pageContext.request.contextPath}/activityTracker/admin/surrender/download?date=" +
         encodeURIComponent(date);
 }
 
 
 // =======================================
 // NEW BUSINESS ADMIN TRACKER
 // =======================================

 var nbActivities = [];
 var nbEmployees = [];
 var nbEntries = [];
 var nbEditMode = false;

 function nbValue(obj, key) {
     return obj && obj[key] != null ? obj[key] : "";
 }

 function nbEscape(value) {
     if (value == null) return "";

     return String(value)
         .replace(/&/g, "&amp;")
         .replace(/</g, "&lt;")
         .replace(/>/g, "&gt;")
         .replace(/"/g, "&quot;")
         .replace(/'/g, "&#039;");
 }

 function showNBMessage(message, isError) {
     var el = document.getElementById("nbMessage");

     el.style.color = isError ? "#a61b1b" : "#176b37";
     el.style.fontSize = "12px";
     el.style.fontWeight = "bold";
     el.style.textAlign = "left";
     el.textContent = message;
 }

 function getNBEntry(activityId, employeeId) {
     return nbEntries.find(function(entry) {
         return String(nbValue(entry, "activity_id")) === String(activityId)
             && String(nbValue(entry, "actual_employee_id")) === String(employeeId);
     }) || null;
 }

 function loadNBAdminTracker() {

     var date = document.getElementById("nbDate").value;

     if (!date) {
         showNBMessage("Please select a date.", true);
         return;
     }

     showNBMessage("Loading New Business tracker...", false);

     var url = "${pageContext.request.contextPath}/activityTracker/admin/nb/data?date="
         + encodeURIComponent(date);

     fetch(url)
         .then(function(response) {
             if (!response.ok) {
                 throw new Error("Unable to load New Business tracker.");
             }
             return response.json();
         })
         .then(function(data) {

             nbActivities = data.activities || [];
             nbEmployees = data.employees || [];
             nbEntries = data.entries || [];

             nbEditMode = false;

             renderNBAdminTable();

             document.getElementById("nbSaveArea").style.display = "block";
             document.getElementById("nbEditBtn").style.display = "inline-block";
             document.getElementById("nbUpdateBtn").style.display = "none";
             document.getElementById("nbUserHours").style.display = "none";

             showNBMessage("New Business tracker loaded successfully.", false);
         })
         .catch(function(error) {
             document.getElementById("nbTableArea").innerHTML = "";
             document.getElementById("nbSaveArea").style.display = "none";
             showNBMessage(error.message, true);
         });
 }

 function calculateNBAdminTime(activity, employeeValue) {

     if (employeeValue === "" || !isFinite(Number(employeeValue))) {
         return "";
     }

     var type = String(activity.activity_type || "").trim().toLowerCase();
     var value = Number(employeeValue);
     var standard = Number(activity.standard_time_minutes || 0);
     var average = Number(activity.average_volume || 0);

     if (type === "bulk") {
         return standard.toFixed(2);
     }

     if (type === "individual") {
         if (average <= 0) return "";
         return ((standard / average) * value).toFixed(2);
     }

     return "";
 }


 function renderNBAdminTable() {

     var area = document.getElementById("nbTableArea");

     if (nbActivities.length === 0) {
         area.innerHTML = "No active New Business activities found.";
         document.getElementById("nbSaveArea").style.display = "none";
         return;
     }

     if (nbEmployees.length === 0) {
         area.innerHTML = "No active employees are assigned to New Business.";
         document.getElementById("nbSaveArea").style.display = "none";
         return;
     }

     // Har employee ka total minutes
     var employeeTotals = {};

     nbEmployees.forEach(function(employee) {
         var id = String(nbValue(employee, "actual_employee_id"));
         employeeTotals[id] = 0;
     });

     var html = '<table class="sru-table"><thead><tr>';

     html += '<th rowspan="2">Sr. No.</th>';
     html += '<th rowspan="2">Activities</th>';
     html += '<th rowspan="2">Productivity</th>';
     html += '<th rowspan="2">Avg Volume</th>';
     html += '<th rowspan="2">Actual Processing Time (Min)</th>';
     html += '<th rowspan="2">Automation</th>';

     nbEmployees.forEach(function(employee) {
         html += '<th class="employee-heading">' +
             nbEscape(nbValue(employee, "employee_name")) + '</th>';
         html += '<th class="employee-heading">Activity Time</th>';
     });

     html += '</tr></thead><tbody>';

     nbActivities.forEach(function(activity) {

         var activityId = nbValue(activity, "activity_id");
         var activityName = nbValue(activity, "activity_name");
         var activityType = nbValue(activity, "activity_type");

         var isOther =
             String(activityName).trim().toLowerCase() === "other activity";

         html += '<tr data-nb-activity="' + nbEscape(activityId) + '">';

         html += '<td>' + nbEscape(nbValue(activity, "source_sr_no")) + '</td>';
         html += '<td class="activity-name">' + nbEscape(activityName) + '</td>';
         html += '<td>' + nbEscape(activityType) + '</td>';
         html += '<td>' + nbEscape(nbValue(activity, "average_volume")) + '</td>';
         html += '<td>' + nbEscape(nbValue(activity, "standard_time_minutes")) + '</td>';
         html += '<td>' + nbEscape(nbValue(activity, "automation")) + '</td>';

         nbEmployees.forEach(function(employee) {

             var employeeId = String(nbValue(employee, "actual_employee_id"));
             var entry = getNBEntry(activityId, employeeId);

             var oldValue = entry ? nbValue(entry, "completed_volume") : "";
             var oldTime = entry ? nbValue(entry, "actual_time_minutes") : "";
             var oldRemarks = entry ? nbValue(entry, "remarks") : "";

             var employeeInput;
             var timeInput;
             var calculatedTime = "";

             if (isOther) {

                 employeeInput =
                     '<input type="text" class="nb-remarks" ' +
                     'data-employee="' + nbEscape(employeeId) + '" ' +
                     'value="' + nbEscape(oldRemarks) + '" disabled>';

                 timeInput =
                     '<input type="number" step="0.01" class="nb-time" ' +
                     'data-employee="' + nbEscape(employeeId) + '" ' +
                     'value="' + nbEscape(oldTime) + '" disabled>';

                 if (oldTime !== "" && isFinite(Number(oldTime))) {
                     calculatedTime = Number(oldTime);
                 }

             } else {

                 employeeInput =
                     '<input type="number" step="0.01" class="nb-value" ' +
                     'data-employee="' + nbEscape(employeeId) + '" ' +
                     'value="' + nbEscape(oldValue) + '" disabled ' +
                     'oninput="updateNBAdminTime(this)">';

                 calculatedTime = oldValue !== ""
                     ? calculateNBAdminTime(activity, oldValue)
                     : "";

                 timeInput =
                     '<input type="text" class="nb-time" ' +
                     'data-employee="' + nbEscape(employeeId) + '" ' +
                     'value="' + nbEscape(calculatedTime) + '" readonly>';
             }

             if (calculatedTime !== "" && isFinite(Number(calculatedTime))) {
                 employeeTotals[employeeId] += Number(calculatedTime);
             }

             html += '<td>' + employeeInput + '</td>';
             html += '<td class="activity-time">' + timeInput + '</td>';
         });

         html += '</tr>';
     });

     // TOTAL MINUTES ROW
     html += '<tr class="total-row">';
     html += '<td colspan="6">Total Minutes</td>';

     nbEmployees.forEach(function(employee) {
         var id = String(nbValue(employee, "actual_employee_id"));
         var minutes = employeeTotals[id] || 0;

         html += '<td>-</td>';
         html += '<td>' + minutes.toFixed(2) + '</td>';
     });

     html += '</tr>';

     // TOTAL HOURS ROW
     html += '<tr class="total-row">';
     html += '<td colspan="6">Total Hours</td>';

     nbEmployees.forEach(function(employee) {
         var id = String(nbValue(employee, "actual_employee_id"));
         var minutes = employeeTotals[id] || 0;
         var hours = Math.ceil(minutes / 60);

         html += '<td>-</td>';
         html += '<td>' + hours + '</td>';
     });

     html += '</tr>';

     html += '</tbody></table>';

     area.innerHTML = html;
 }


 function updateNBAdminTime(input) {

     var row = input.closest("tr");
     var activityId = row.getAttribute("data-nb-activity");

     var activity = nbActivities.find(function(item) {
         return String(item.activity_id) === String(activityId);
     });

     if (!activity) return;

     var employeeId = input.getAttribute("data-employee");
     var timeInput = row.querySelector(
         '.nb-time[data-employee="' + employeeId + '"]'
     );

     timeInput.value = calculateNBAdminTime(activity, input.value);
 }

 function enableNBEdit() {

     nbEditMode = true;

     document.querySelectorAll(
         "#nbTableArea .nb-value, #nbTableArea .nb-remarks, #nbTableArea .nb-time"
     ).forEach(function(input) {
         if (!input.hasAttribute("readonly")) {
             input.disabled = false;
         }
     });

     document.getElementById("nbEditBtn").style.display = "none";
     document.getElementById("nbUpdateBtn").style.display = "inline-block";

     showNBMessage("Edit mode enabled. Make changes and click Save Changes.", false);
 }

 function saveNBEntries() {

     var date = document.getElementById("nbDate").value;

     if (!date) {
         showNBMessage("Please select a date.", true);
         return;
     }

     var requests = [];

     nbActivities.forEach(function(activity) {

         var activityId = activity.activity_id;
         var name = String(activity.activity_name || "");
         var isOther = name.trim().toLowerCase() === "other activity";

         nbEmployees.forEach(function(employee) {

             var employeeId = employee.actual_employee_id;

             var row = document.querySelector(
                 '#nbTableArea tr[data-nb-activity="' + activityId + '"]'
             );

             if (!row) return;

             var valueInput = row.querySelector(
                 '.nb-value[data-employee="' + employeeId + '"]'
             );

             var remarksInput = row.querySelector(
                 '.nb-remarks[data-employee="' + employeeId + '"]'
             );

             var timeInput = row.querySelector(
                 '.nb-time[data-employee="' + employeeId + '"]'
             );

             var employeeValue = valueInput ? valueInput.value.trim() : "";
             var activityTime = timeInput ? timeInput.value.trim() : "";
             var remarks = remarksInput ? remarksInput.value.trim() : "";

             if (employeeValue === "" && activityTime === "" && remarks === "") {
                 return;
             }

             requests.push({
                 activityId: activityId,
                 employeeId: employeeId,
                 activityDate: date,
                 employeeValue: employeeValue,
                 activityTime: activityTime,
                 remarks: remarks
             });
         });
     });

     var saveButton = document.getElementById("nbUpdateBtn");
     saveButton.disabled = true;

     var chain = Promise.resolve();

     requests.forEach(function(request) {
         chain = chain.then(function() {
             return fetch(
                 "${pageContext.request.contextPath}/activityTracker/admin/nb/save",
                 {
                     method: "POST",
                     headers: { "Content-Type": "application/json" },
                     body: JSON.stringify(request)
                 }
             ).then(function(response) {
                 if (!response.ok) {
                     return response.text().then(function(message) {
                         throw new Error(message);
                     });
                 }
             });
         });
     });

     chain.then(function() {
         showNBMessage("New Business changes saved successfully.", false);
         loadNBAdminTracker();
     }).catch(function(error) {
         showNBMessage(error.message, true);
         saveButton.disabled = false;
     });
 }

 function loadNBUserHours() {

     var panel = document.getElementById("nbUserHours");

     if (panel.style.display === "block") {
         panel.style.display = "none";
         return;
     }

     var date = document.getElementById("nbDate").value;

     if (!date) {
         showNBMessage("Please select a date.", true);
         return;
     }

     var url = "${pageContext.request.contextPath}/activityTracker/admin/nb/user-hours?date="
         + encodeURIComponent(date);

     fetch(url)
         .then(function(response) {
             if (!response.ok) throw new Error("Unable to load NB User Hours.");
             return response.json();
         })
         .then(function(employees) {

             var today = new Date();
             var todayString = today.getFullYear() + "-" +
                 String(today.getMonth() + 1).padStart(2, "0") + "-" +
                 String(today.getDate()).padStart(2, "0");

             var historical = date < todayString;

             var html = '<h4 class="sru-hours-heading">New Business User Hours - '
                 + nbEscape(date) + '</h4>';

				 html += '<table class="sru-hours-table"><thead><tr>' +
				     '<th>Employee Name</th>' +
				     '<th>Total Minutes</th>' +
				     '<th>Total Hours</th>' +
				     '</tr></thead><tbody>';

             employees.forEach(function(employee) {

                 var name = nbValue(employee, "employee_name");
                 var id = nbValue(employee, "actual_employee_id");
				 var minutes = nbValue(employee, "total_minutes");
				 var hours = nbValue(employee, "total_hours");

                 if (historical) {
                     var viewUrl =
                         "${pageContext.request.contextPath}/activityTracker/admin/nb/employee-view"
                         + "?employeeId=" + encodeURIComponent(id)
                         + "&date=" + encodeURIComponent(date);

                     name = '<a href="' + viewUrl + '">' + nbEscape(name) + '</a>';
                 } else {
                     name = nbEscape(name);
                 }

				 html += '<tr>' +
				     '<td>' + name + '</td>' +
				     '<td>' + nbEscape(minutes) + '</td>' +
				     '<td>' + nbEscape(hours) + '</td>' +
				     '</tr>';
             });

             html += '</tbody></table>';

             panel.innerHTML = html;
             panel.style.display = "block";

             showNBMessage("New Business User Hours loaded successfully.", false);
         })
         .catch(function(error) {
             showNBMessage(error.message, true);
         });
 }

 function downloadNBExcel() {

     var date = document.getElementById("nbDate").value;

     if (!date) {
         showNBMessage("Please select a date.", true);
         return;
     }

     window.location.href =
         "${pageContext.request.contextPath}/activityTracker/admin/nb/download?date="
         + encodeURIComponent(date);
 }

 function setNBCurrentDate() {

     var dateInput = document.getElementById("nbDate");

     if (!dateInput) return;

     var today = new Date();

     var year = today.getFullYear();
     var month = String(today.getMonth() + 1).padStart(2, "0");
     var day = String(today.getDate()).padStart(2, "0");

     dateInput.value = year + "-" + month + "-" + day;
 }
 


 // =======================================
 // UNCLAIM AND REPAT ADMIN TRACKERS
 // =======================================

 var adminProcessState = {
     unclaim: {
         activities: [],
         employees: [],
         entries: [],
         editMode: false
     },
     repat: {
         activities: [],
         employees: [],
         entries: [],
         editMode: false
     }
 };


 // Process configuration
 function getAdminProcessConfig(process) {

     if (process === "unclaim") {
         return {
             name: "Unclaim",
             prefix: "unclaim",
             baseUrl: "${pageContext.request.contextPath}/activityTracker/admin/unclaim"
         };
     }

     return {
         name: "Repat",
         prefix: "repat",
         baseUrl: "${pageContext.request.contextPath}/activityTracker/admin/repat"
     };
 }


 // Get process data
 function getAdminProcessData(process) {
     return adminProcessState[process];
 }


 // Update process data
 function setAdminProcessData(process, data) {
     adminProcessState[process] = data;
 }


 // Display message
 function showAdminProcessMessage(process, message, isError) {

     var config = getAdminProcessConfig(process);

     var element = document.getElementById(
         config.prefix + "Message"
     );

     element.style.color = isError ? "#a61b1b" : "#176b37";
     element.style.fontSize = "12px";
     element.style.fontWeight = "bold";
     element.textContent = message;
 }


 // Get saved entry
 function getAdminProcessEntry(process, activityId, employeeId) {

     var entries = getAdminProcessData(process).entries;

     return entries.find(function(entry) {

         return String(sruValue(entry, "activity_id")) === String(activityId) &&
                String(sruValue(entry, "actual_employee_id")) === String(employeeId);

     }) || null;
 }


 // Set today's date
 function setAdminProcessCurrentDate(process) {

     var config = getAdminProcessConfig(process);

     var dateInput = document.getElementById(
         config.prefix + "Date"
     );

     if (!dateInput) return;

     var today = new Date();

     var localDate = today.getFullYear() + "-" +
         String(today.getMonth() + 1).padStart(2, "0") + "-" +
         String(today.getDate()).padStart(2, "0");

     dateInput.value = localDate;
 }


 // Load tracker data
 function loadAdminProcessTracker(process) {

     var config = getAdminProcessConfig(process);

     var date = document.getElementById(
         config.prefix + "Date"
     ).value;

     if (!date) {
         showAdminProcessMessage(
             process,
             "Please select a date.",
             true
         );
         return;
     }

     showAdminProcessMessage(
         process,
         "Loading " + config.name + " tracker...",
         false
     );

     fetch(config.baseUrl + "/data?date=" + encodeURIComponent(date))
         .then(function(response) {

             if (!response.ok) {
                 throw new Error(
                     "Unable to load " + config.name +
                     " tracker. Status: " + response.status
                 );
             }

             return response.json();
         })
         .then(function(data) {

             setAdminProcessData(process, {
                 activities: data.activities || [],
                 employees: data.employees || [],
                 entries: data.entries || [],
                 editMode: false
             });

             renderAdminProcessTable(process);

             document.getElementById(
                 config.prefix + "UserHours"
             ).style.display = "none";

             showAdminProcessMessage(
                 process,
                 config.name + " tracker loaded successfully.",
                 false
             );
         })
         .catch(function(error) {

             document.getElementById(
                 config.prefix + "TableArea"
             ).innerHTML = "";

             document.getElementById(
                 config.prefix + "SaveArea"
             ).style.display = "none";

             showAdminProcessMessage(
                 process,
                 error.message,
                 true
             );
         });
 }


 // Render tracker table
 function renderAdminProcessTable(process) {

     var config = getAdminProcessConfig(process);
     var data = getAdminProcessData(process);

     var activities = data.activities;
     var employees = data.employees;

     var area = document.getElementById(
         config.prefix + "TableArea"
     );

     if (activities.length === 0) {
         area.innerHTML = "No active " + config.name +
             " activities found.";

         document.getElementById(
             config.prefix + "SaveArea"
         ).style.display = "none";

         return;
     }

     if (employees.length === 0) {
         area.innerHTML = "No active employees are assigned to " +
             config.name + ".";

         document.getElementById(
             config.prefix + "SaveArea"
         ).style.display = "none";

         return;
     }

     var html = '<table class="sru-table"><thead><tr>';

     html += '<th rowspan="2">Sr. No.</th>';
     html += '<th rowspan="2">Activities</th>';
     html += '<th rowspan="2">Productivity</th>';
     html += '<th rowspan="2">Avg Volume</th>';
     html += '<th rowspan="2">Actual Processing Time (Min)</th>';
     html += '<th rowspan="2">Automation</th>';

     employees.forEach(function(employee) {

         html += '<th class="employee-heading">' +
             sruEscape(sruValue(employee, "employee_name")) +
             '</th>';

         html += '<th class="employee-heading">Activity Time</th>';
     });

     html += '</tr></thead><tbody>';

     activities.forEach(function(activity) {

         var activityId = sruValue(activity, "activity_id");
         var srNo = sruValue(activity, "source_sr_no");
         var activityName = sruValue(activity, "activity_name");
         var activityType = sruValue(activity, "activity_type");
         var averageVolume = sruValue(activity, "average_volume");
         var standardTime = sruValue(activity, "standard_time_minutes");
         var automation = sruValue(activity, "automation");

         var isManual =
             String(activityType || "").trim() === "-";

         var isOther =
             String(activityName || "").trim().toLowerCase() ===
             "other activity";

         html += '<tr data-activity-id="' +
             sruEscape(activityId) + '" ' +
             'data-sr-no="' + sruEscape(srNo) + '" ' +
             'data-activity-name="' + sruEscape(activityName) + '" ' +
             'data-activity-type="' + sruEscape(activityType) + '" ' +
             'data-average-volume="' + sruEscape(averageVolume) + '" ' +
             'data-standard-time="' + sruEscape(standardTime) + '">';

         html += '<td>' + sruEscape(srNo) + '</td>';
         html += '<td class="activity-name">' +
             sruEscape(activityName) + '</td>';
         html += '<td>' + sruEscape(activityType) + '</td>';
         html += '<td>' + sruEscape(averageVolume) + '</td>';
         html += '<td>' + sruEscape(standardTime) + '</td>';
         html += '<td>' + sruEscape(automation) + '</td>';

         employees.forEach(function(employee) {

             var employeeId = String(
                 sruValue(employee, "actual_employee_id")
             );

             var employeeKey = sruEscape(employeeId);

             var entry = getAdminProcessEntry(
                 process,
                 activityId,
                 employeeId
             );

             var savedValue = entry
                 ? sruValue(entry, "completed_volume") : "";

             var savedTime = entry
                 ? sruValue(entry, "actual_time_minutes") : "";

             var savedRemarks = entry
                 ? sruValue(entry, "remarks") : "";

             var disabled = data.editMode ? "" : "disabled";

			 if (isManual) {

			     // Manual activity: only Activity Time
			     html += '<td>-</td>';

			     html += '<td><input type="number" min="0" step="0.01" ' +
			         'class="admin-manual-time" ' +
			         'data-employee="' + employeeKey + '" ' +
			         'value="' + sruEscape(savedTime) + '" ' +
			         disabled + ' ' +
			         'oninput="calculateAdminProcessTotals(\'' +
			         process + '\', \'' + employeeKey + '\')"></td>';

				 } else if (isOther) {

				     // Other Activity: Description + manual time
				     html += '<td><input type="text" ' +
				         'class="admin-other-description" ' +
				         'data-employee="' + employeeKey + '" ' +
				         'placeholder="Description" ' +
				         'value="' + sruEscape(savedRemarks) + '" ' +
				         disabled + '></td>';

				     html += '<td><input type="number" min="0" step="0.01" ' +
				         'class="admin-other-time" ' +
				         'data-employee="' + employeeKey + '" ' +
				         'value="' + sruEscape(savedTime) + '" ' +
				         disabled + ' ' +
				         'oninput="calculateAdminProcessTotals(\'' +
				         process + '\', \'' + employeeKey + '\')"></td>';

					 } else {

					     // Normal activity: Employee Value (without arrows)
					     html += '<td><input type="text" inputmode="decimal" ' +
					         'class="admin-employee-value" ' +
					         'data-employee="' + employeeKey + '" ' +
					         'value="' + sruEscape(savedValue) + '" ' +
					         disabled + ' ' +
					         'oninput="calculateAdminProcessActivity(this, \'' +
					         process + '\')"></td>';

					     // Calculated Activity Time
					     html += '<td class="activity-time">' +
					         '<span class="admin-time-value" data-employee="' +
					         employeeKey + '">' +
					         sruEscape(savedTime) +
					         '</span></td>';
					 }
         });

         html += '</tr>';
     });


     // Total Minutes
     html += '<tr class="total-row">';
     html += '<td colspan="6">Total Minutes</td>';

     employees.forEach(function(employee) {

         var id = sruEscape(
             sruValue(employee, "actual_employee_id")
         );

         html += '<td>-</td>';
         html += '<td><span class="admin-total-min" data-employee="' +
             id + '">0</span></td>';
     });

     html += '</tr>';


     // Total Hours
     html += '<tr class="total-row">';
     html += '<td colspan="6">Total Hours</td>';

     employees.forEach(function(employee) {

         var id = sruEscape(
             sruValue(employee, "actual_employee_id")
         );

         html += '<td>-</td>';
         html += '<td><span class="admin-total-hrs" data-employee="' +
             id + '">0</span></td>';
     });

     html += '</tr>';

     html += '</tbody></table>';

     area.innerHTML = html;


     // Calculate saved values and totals
     employees.forEach(function(employee) {

         var employeeId = String(
             sruValue(employee, "actual_employee_id")
         );

         area.querySelectorAll(
             "tr[data-activity-id]"
         ).forEach(function(row) {

             var input = row.querySelector(
                 '.admin-employee-value[data-employee="' +
                 employeeId + '"]'
             );

             if (input) {
                 calculateAdminProcessActivity(input, process);
             }
         });

         calculateAdminProcessTotals(process, employeeId);
     });

     document.getElementById(
         config.prefix + "SaveArea"
     ).style.display = "block";

     document.getElementById(
         config.prefix + "EditBtn"
     ).style.display = "inline-block";

     document.getElementById(
         config.prefix + "UpdateBtn"
     ).style.display = "none";
 }


 // Calculate Bulk / Individual activity time
 function calculateAdminProcessActivity(input, process) {

     var row = input.closest("tr");

     var employeeId = input.getAttribute("data-employee");

     var activityType = String(
         row.getAttribute("data-activity-type") || ""
     ).trim().toLowerCase();

     var averageVolume = parseFloat(
         row.getAttribute("data-average-volume")
     );

     var standardTime = parseFloat(
         row.getAttribute("data-standard-time")
     );

     var employeeValue = parseFloat(input.value);

     var timeElement = row.querySelector(
         '.admin-time-value[data-employee="' + employeeId + '"]'
     );

     if (!timeElement) return;

     if (input.value.trim() === "" ||
         isNaN(employeeValue) ||
         employeeValue < 0) {

         timeElement.textContent = "";

         calculateAdminProcessTotals(process, employeeId);
         return;
     }

     var activityTime = 0;

     if (activityType === "bulk" ||
         activityType === "bulk/individual") {

         // Unclaim Bulk/Individual also follows Bulk calculation
         if (!isNaN(standardTime)) {
             activityTime = standardTime;
         }

     } else if (activityType === "individual") {

         if (!isNaN(standardTime) &&
             !isNaN(averageVolume) &&
             averageVolume > 0) {

             activityTime =
                 (standardTime / averageVolume) * employeeValue;
         }
     }

     timeElement.textContent = Number(
         activityTime.toFixed(2)
     );

     calculateAdminProcessTotals(process, employeeId);
 }


 // Calculate total minutes and hours
 function calculateAdminProcessTotals(process, employeeId) {

     var config = getAdminProcessConfig(process);

     var totalMinutes = 0;

     document.querySelectorAll(
         "#" + config.prefix + "TableArea tr[data-activity-id]"
     ).forEach(function(row) {

         var activityName = String(
             row.getAttribute("data-activity-name") || ""
         ).trim().toLowerCase();

         var activityType = String(
             row.getAttribute("data-activity-type") || ""
         ).trim();

         var timeValue = 0;

         if (activityType === "-") {

             var manualInput = row.querySelector(
                 '.admin-manual-time[data-employee="' +
                 employeeId + '"]'
             );

             if (manualInput && manualInput.value.trim() !== "") {
                 timeValue = parseFloat(manualInput.value);
             }

         } else if (activityName === "other activity") {

             var otherInput = row.querySelector(
                 '.admin-other-time[data-employee="' +
                 employeeId + '"]'
             );

             if (otherInput && otherInput.value.trim() !== "") {
                 timeValue = parseFloat(otherInput.value);
             }

         } else {

             var timeElement = row.querySelector(
                 '.admin-time-value[data-employee="' +
                 employeeId + '"]'
             );

             if (timeElement &&
                 timeElement.textContent.trim() !== "") {

                 timeValue = parseFloat(timeElement.textContent);
             }
         }

         if (!isNaN(timeValue) && timeValue >= 0) {
             totalMinutes += timeValue;
         }
     });

     var minElement = document.querySelector(
         "#" + config.prefix +
         'TableArea .admin-total-min[data-employee="' +
         employeeId + '"]'
     );

     var hrsElement = document.querySelector(
         "#" + config.prefix +
         'TableArea .admin-total-hrs[data-employee="' +
         employeeId + '"]'
     );

     if (minElement) {
         minElement.textContent = Number(totalMinutes.toFixed(2));
     }

     if (hrsElement) {
         hrsElement.textContent = Math.ceil(totalMinutes / 60);
     }
 }


 // Enable Edit mode
 function enableAdminProcessEdit(process) {

     var config = getAdminProcessConfig(process);
     var data = getAdminProcessData(process);

     data.editMode = true;

     document.querySelectorAll(
         "#" + config.prefix + "TableArea .sru-table input"
     ).forEach(function(input) {
         input.disabled = false;
     });

     document.getElementById(
         config.prefix + "EditBtn"
     ).style.display = "none";

     var updateButton = document.getElementById(
         config.prefix + "UpdateBtn"
     );

     updateButton.disabled = false;
     updateButton.style.display = "inline-block";

     showAdminProcessMessage(
         process,
         "Edit mode enabled. Make your changes and click Save Changes.",
         false
     );
 }


 // Save entries
 function saveAdminProcessEntries(process) {

     var config = getAdminProcessConfig(process);
     var data = getAdminProcessData(process);

     var date = document.getElementById(
         config.prefix + "Date"
     ).value;

     if (!date) {
         showAdminProcessMessage(
             process,
             "Please select a date.",
             true
         );
         return;
     }

     var rows = document.querySelectorAll(
         "#" + config.prefix + "TableArea tr[data-activity-id]"
     );

     var requests = [];

     rows.forEach(function(row) {

         var activityId = row.getAttribute("data-activity-id");

         var activityName = String(
             row.getAttribute("data-activity-name") || ""
         ).trim().toLowerCase();

         var activityType = String(
             row.getAttribute("data-activity-type") || ""
         ).trim();

         var isManual = activityType === "-";
         var isOther = activityName === "other activity";

         data.employees.forEach(function(employee) {

             var employeeId = String(
                 sruValue(employee, "actual_employee_id")
             );

             var employeeValue = null;
             var activityTime = null;
             var remarks = null;

             if (isManual) {

                 var manualInput = row.querySelector(
                     '.admin-manual-time[data-employee="' +
                     employeeId + '"]'
                 );

                 activityTime = manualInput &&
                     manualInput.value.trim() !== ""
                     ? manualInput.value.trim() : null;

             } else if (isOther) {

                 var descriptionInput = row.querySelector(
                     '.admin-other-description[data-employee="' +
                     employeeId + '"]'
                 );

                 var otherTimeInput = row.querySelector(
                     '.admin-other-time[data-employee="' +
                     employeeId + '"]'
                 );

                 remarks = descriptionInput
                     ? descriptionInput.value.trim() : null;

                 activityTime = otherTimeInput &&
                     otherTimeInput.value.trim() !== ""
                     ? otherTimeInput.value.trim() : null;

             } else {

                 var valueInput = row.querySelector(
                     '.admin-employee-value[data-employee="' +
                     employeeId + '"]'
                 );

                 var timeDisplay = row.querySelector(
                     '.admin-time-value[data-employee="' +
                     employeeId + '"]'
                 );

                 employeeValue = valueInput &&
                     valueInput.value.trim() !== ""
                     ? valueInput.value.trim() : null;

                 activityTime = timeDisplay &&
                     timeDisplay.textContent.trim() !== ""
                     ? timeDisplay.textContent.trim() : null;
             }

             // Empty records are not saved
             if (employeeValue !== null ||
                 activityTime !== null ||
                 (remarks !== null && remarks !== "")) {

                 requests.push({
                     activityId: activityId,
                     employeeId: employeeId,
                     activityDate: date,
                     employeeValue: employeeValue,
                     activityTime: activityTime,
                     remarks: remarks
                 });
             }
         });
     });

     if (requests.length === 0) {
         showAdminProcessMessage(
             process,
             "No entries available to save.",
             true
         );
         return;
     }

     var updateButton = document.getElementById(
         config.prefix + "UpdateBtn"
     );

     updateButton.disabled = true;

     showAdminProcessMessage(
         process,
         "Saving " + config.name + " entries...",
         false
     );

     // Save sequentially
     var chain = Promise.resolve();

     requests.forEach(function(payload) {

         chain = chain.then(function() {

             return fetch(config.baseUrl + "/save", {
                 method: "POST",
                 headers: {
                     "Content-Type": "application/json"
                 },
                 body: JSON.stringify(payload)
             }).then(function(response) {

                 if (!response.ok) {
                     return response.text().then(function(message) {
                         throw new Error(
                             message || "Unable to save entry."
                         );
                     });
                 }

                 return response.text();
             });
         });
     });

     chain.then(function() {

         showAdminProcessMessage(
             process,
             config.name + " entries saved successfully.",
             false
         );

         loadAdminProcessTracker(process);

     }).catch(function(error) {

         updateButton.disabled = false;

         showAdminProcessMessage(
             process,
             "Save failed: " + error.message,
             true
         );
     });
 }


 // Load User Hours
 function loadAdminProcessUserHours(process) {

     var config = getAdminProcessConfig(process);

     var panel = document.getElementById(
         config.prefix + "UserHours"
     );

     if (panel.style.display === "block") {
         panel.style.display = "none";
         return;
     }

     var date = document.getElementById(
         config.prefix + "Date"
     ).value;

     if (!date) {
         showAdminProcessMessage(
             process,
             "Please select a date.",
             true
         );
         return;
     }

     var today = new Date();

     var todayString = today.getFullYear() + "-" +
         String(today.getMonth() + 1).padStart(2, "0") + "-" +
         String(today.getDate()).padStart(2, "0");

     var historical = date < todayString;

     fetch(
         config.baseUrl + "/user-hours?date=" +
         encodeURIComponent(date)
     )
         .then(function(response) {

             if (!response.ok) {
                 throw new Error(
                     "Unable to load " + config.name + " User Hours."
                 );
             }

             return response.json();
         })
         .then(function(employees) {

             var html = '<h4 class="sru-hours-heading">' +
                 config.name + ' User Hours - ' +
                 sruEscape(date) + '</h4>';

             html += '<table class="sru-hours-table"><thead><tr>' +
                 '<th>Employee Name</th>' +
                 '<th>Total Hours</th>' +
                 '</tr></thead><tbody>';

             employees.forEach(function(employee) {

                 var employeeId = sruValue(
                     employee,
                     "actual_employee_id"
                 );

                 var employeeName = sruValue(
                     employee,
                     "employee_name"
                 );

                 var totalHours = sruValue(
                     employee,
                     "total_hours"
                 );

                 var nameHtml;

                 if (historical) {

                     var viewUrl = config.baseUrl +
                         "/employee-view?employeeId=" +
                         encodeURIComponent(employeeId) +
                         "&date=" + encodeURIComponent(date);

                     nameHtml = '<a href="' + viewUrl + '">' +
                         sruEscape(employeeName) + '</a>';

                 } else {
                     nameHtml = sruEscape(employeeName);
                 }

                 html += '<tr>' +
                     '<td>' + nameHtml + '</td>' +
                     '<td>' + sruEscape(totalHours) + '</td>' +
                     '</tr>';
             });

             html += '</tbody></table>';

             panel.innerHTML = html;
             panel.style.display = "block";

             showAdminProcessMessage(
                 process,
                 config.name + " User Hours loaded successfully.",
                 false
             );
         })
         .catch(function(error) {

             showAdminProcessMessage(
                 process,
                 error.message,
                 true
             );
         });
 }


 // Download Excel
 function downloadAdminProcessExcel(process) {

     var config = getAdminProcessConfig(process);

     var date = document.getElementById(
         config.prefix + "Date"
     ).value;

     if (!date) {
         showAdminProcessMessage(
             process,
             "Please select a date.",
             true
         );
         return;
     }

     window.location.href =
         config.baseUrl + "/download?date=" +
         encodeURIComponent(date);
 }


 // Unclaim functions
 function loadUnclaimTracker() {
     loadAdminProcessTracker("unclaim");
 }

 function enableUnclaimEdit() {
     enableAdminProcessEdit("unclaim");
 }

 function saveUnclaimEntries() {
     saveAdminProcessEntries("unclaim");
 }

 function loadUnclaimUserHours() {
     loadAdminProcessUserHours("unclaim");
 }

 function downloadUnclaimExcel() {
     downloadAdminProcessExcel("unclaim");
 }


 // Repat functions
 function loadRepatTracker() {
     loadAdminProcessTracker("repat");
 }

 function enableRepatEdit() {
     enableAdminProcessEdit("repat");
 }

 function saveRepatEntries() {
     saveAdminProcessEntries("repat");
 }

 function loadRepatUserHours() {
     loadAdminProcessUserHours("repat");
 }

 function downloadRepatExcel() {
     downloadAdminProcessExcel("repat");
 }


 // Set initial dates when page loads
 document.addEventListener("DOMContentLoaded", function() {

     setAdminProcessCurrentDate("unclaim");
     setAdminProcessCurrentDate("repat");

 });

</script>

</body>
</html>
