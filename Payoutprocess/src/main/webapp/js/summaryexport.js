


//console.log("summaryexport.js FILE LOADED");
//
//
//function calculateGrandTotal() {
//	
//	 console.log("calculateGrandTotal CALLED");
//
//    let rows = document.querySelectorAll(".calc-row");
//
//    if (rows.length < 2) {
//        return;
//    }
//
//    let openingInputs = rows[0].querySelectorAll(".tbl-input");
//    let freshInputs = rows[1].querySelectorAll(".tbl-input");
//
//    let grandInputs = document
//        .querySelector(".grand-total-row")
//        .querySelectorAll(".tbl-input");
//
//    let identifiedInputs = document
//        .querySelector(".identified-row")
//        .querySelectorAll(".tbl-input");
//
//    let okInputs = document
//        .querySelector(".ok-row")
//        .querySelectorAll(".tbl-input");
//
//    let notOkInputs = document
//        .querySelector(".notok-row")
//        .querySelectorAll(".tbl-input");
//
//    let closingInputs = document
//        .querySelector(".closing-row")
//        .querySelectorAll(".tbl-input");
//
//    let openingRowTotal = 0;
//    let freshRowTotal = 0;
//    let identifiedRowTotal = 0;
//    let okRowTotal = 0;
//    let notOkRowTotal = 0;
//    let grandRowTotal = 0;
//    let closingRowTotal = 0;
//
//    // 10 data columns
//    for (let i = 0; i < 10; i++) {
//
//        let opening = parseInt(openingInputs[i].value) || 0;
//        let fresh = parseInt(freshInputs[i].value) || 0;
//        let identified = parseInt(identifiedInputs[i].value) || 0;
//        let okVal = parseInt(okInputs[i].value) || 0;
//
//        // Row Totals
//        openingRowTotal += opening;
//        freshRowTotal += fresh;
//        identifiedRowTotal += identified;
//        okRowTotal += okVal;
//
//        // Grand Total = Opening + Fresh
//        let grand = opening + fresh;
//
//        grandInputs[i].value = grand;
//        grandRowTotal += grand;
//
//        // Not Ok = Identified - Ok
//        let notOk = identified - okVal;
//
//        notOkInputs[i].value = notOk;
//        notOkRowTotal += notOk;
//
//        // Closing = Grand - Ok
//        let closing = grand - okVal;
//
//        closingInputs[i].value = closing;
//        closingRowTotal += closing;
//
//        if (notOk < 0) {
//            notOkInputs[i].classList.add("negative-value");
//        } else {
//            notOkInputs[i].classList.remove("negative-value");
//        }
//    }
//
//    // Total column
//    document.getElementsByName("openingTotal")[0].value =
//        openingRowTotal;
//
//    document.getElementsByName("freshTotal")[0].value =
//        freshRowTotal;
//
//    document.getElementsByName("identifiedTotal")[0].value =
//        identifiedRowTotal;
//
//    document.getElementsByName("okTotal")[0].value =
//        okRowTotal;
//
//    document.getElementsByName("notOkTotal")[0].value =
//        notOkRowTotal;
//
//    document.getElementsByName("closingTotal")[0].value =
//        closingRowTotal;
//
//    document.getElementsByName("grandTotal")[0].value =
//        grandRowTotal;
//}
//
//$(document).ready(function () {
//
//    document.querySelectorAll(".tbl-input").forEach(function (input) {
//        input.addEventListener("input", calculateGrandTotal);
//        input.addEventListener("change", calculateGrandTotal);
//    });
//
//    calculateGrandTotal();
//});
//
////window.onload = function () {
////
////    document.querySelectorAll(".tbl-input").forEach(function(input) {
////
////        input.addEventListener("keyup", calculateGrandTotal);
////        input.addEventListener("change", calculateGrandTotal);
////
////    });
////
////    calculateGrandTotal();
////};
//
//



//console.log("summaryexport.js FILE LOADED");
//
//function calculateGrandTotal() {
//
//    console.log("calculateGrandTotal CALLED");
//
//    var rows = document.querySelectorAll(".calc-row");
//
//    if (rows.length < 2) {
//        return;
//    }
//
//    var openingInputs = rows[0].querySelectorAll(".tbl-input");
//    var freshInputs = rows[1].querySelectorAll(".tbl-input");
//
//    var grandRow = document.querySelector(".grand-total-row");
//    var identifiedRow = document.querySelector(".identified-row");
//    var okRow = document.querySelector(".ok-row");
//    var notOkRow = document.querySelector(".notok-row");
//    var closingRow = document.querySelector(".closing-row");
//
//    if (!grandRow || !identifiedRow || !okRow || !notOkRow || !closingRow) {
//        console.log("Required row not found");
//        return;
//    }
//
//    var grandInputs = grandRow.querySelectorAll(".tbl-input");
//    
//    console.log("Opening Inputs:", openingInputs.length);
//console.log("Fresh Inputs:", freshInputs.length);
//console.log("Grand Inputs:", grandInputs.length);
//
//    var identifiedInputs = identifiedRow.querySelectorAll(".tbl-input");
//    var okInputs = okRow.querySelectorAll(".tbl-input");
//    var notOkInputs = notOkRow.querySelectorAll(".tbl-input");
//    var closingInputs = closingRow.querySelectorAll(".tbl-input");
//
//    var openingRowTotal = 0;
//    var freshRowTotal = 0;
//    var identifiedRowTotal = 0;
//    var okRowTotal = 0;
//    var notOkRowTotal = 0;
//    var grandRowTotal = 0;
//    var closingRowTotal = 0;
//
//    /* 10 columns:
//       MWPA
//       EFT
//       NRE
//       ASSN
//       TOF
//       SD & MED
//       TPP
//       Legal
//       Ombudsman
//       Cheque Type 9/A
//    */
//
//    for (var i = 0; i < 10; i++) {
//		
//	
//        var opening = 0;
//        var fresh = 0;
//        var okVal = 0;
//
//        if (openingInputs[i]) {
//            opening = parseInt(openingInputs[i].value) || 0;
//        }
//
//        if (freshInputs[i]) {
//            fresh = parseInt(freshInputs[i].value) || 0;
//        }
//
//        if (okInputs[i]) {
//            okVal = parseInt(okInputs[i].value) || 0;
//        }
//
//        /* Opening + Fresh = Grand Total */
//        var grand = opening + fresh;
//        
//        	console.log(
//    "Column", i,
//    "Opening =", opening,
//    "Fresh =", fresh,
//    "Grand =", grand
//);
//
//
//        if (grandInputs[i]) {
//            grandInputs[i].value = grand;
//        }
//
//        /* Identified = Fresh CNC */
//        var identified = fresh;
//
//        if (identifiedInputs[i]) {
//            identifiedInputs[i].value = identified;
//        }
//
//        /* Not OK = Identified - OK */
//        var notOk = identified - okVal;
//
//        if (notOkInputs[i]) {
//            notOkInputs[i].value = notOk;
//
//            if (notOk < 0) {
//                notOkInputs[i].classList.add("negative-value");
//            } else {
//                notOkInputs[i].classList.remove("negative-value");
//            }
//        }
//
//        /* Closing Balance = Grand Total - Identified */
//        var closing = grand - identified;
//
//        if (closingInputs[i]) {
//            closingInputs[i].value = closing;
//        }
//
//        openingRowTotal = openingRowTotal + opening;
//        freshRowTotal = freshRowTotal + fresh;
//        identifiedRowTotal = identifiedRowTotal + identified;
//        okRowTotal = okRowTotal + okVal;
//        notOkRowTotal = notOkRowTotal + notOk;
//        grandRowTotal = grandRowTotal + grand;
//        closingRowTotal = closingRowTotal + closing;
//    }
//
//    var openingTotal = document.getElementsByName("openingTotal")[0];
//    var freshTotal = document.getElementsByName("freshTotal")[0];
//    var identifiedTotal = document.getElementsByName("identifiedTotal")[0];
//    var okTotal = document.getElementsByName("okTotal")[0];
//    var notOkTotal = document.getElementsByName("notOkTotal")[0];
//    var grandTotal = document.getElementsByName("grandTotal")[0];
//    var closingTotal = document.getElementsByName("closingTotal")[0];
//
//    if (openingTotal) {
//        openingTotal.value = openingRowTotal;
//    }
//
//    if (freshTotal) {
//        freshTotal.value = freshRowTotal;
//    }
//
//    if (identifiedTotal) {
//        identifiedTotal.value = identifiedRowTotal;
//    }
//
//    if (okTotal) {
//        okTotal.value = okRowTotal;
//    }
//
//    if (notOkTotal) {
//        notOkTotal.value = notOkRowTotal;
//    }
//
//    if (grandTotal) {
//        grandTotal.value = grandRowTotal;
//    }
//
//    if (closingTotal) {
//        closingTotal.value = closingRowTotal;
//    }
//}
//
//
//$(document).ready(function () {
//
//    document.querySelectorAll(".tbl-input").forEach(function (input) {
//
//        input.addEventListener("input", function () {
//            calculateGrandTotal();
//        });
//
//        input.addEventListener("change", function () {
//            calculateGrandTotal();
//        });
//
//    });
//
//    calculateGrandTotal();
//
//});
//


console.log("summaryexport.js FILE LOADED");

function calculateGrandTotal() {

    console.log("calculateGrandTotal CALLED");

    var rows = document.querySelectorAll(".calc-row");

    console.log("calc-row count:", rows.length);

    if (rows.length < 2) {
        console.log("Opening/Fresh rows not found");
        return;
    }

    var openingInputs = rows[0].querySelectorAll("input.tbl-input");
    var freshInputs = rows[1].querySelectorAll("input.tbl-input");

//    var grandRow = document.querySelector(".grand-total-row");
    var identifiedRow = document.querySelector(".identified-row");
    var okRow = document.querySelector(".ok-row");
    var notOkRow = document.querySelector(".notok-row");
    var closingRow = document.querySelector(".closing-row");

    if (!identifiedRow || !okRow || !notOkRow || !closingRow) {
        console.log("Required row not found");
        return;
    }

//    var grandInputs = grandRow.querySelectorAll("input.tbl-input");
    var identifiedInputs = identifiedRow.querySelectorAll("input.tbl-input");
    var okInputs = okRow.querySelectorAll("input.tbl-input");
    var notOkInputs = notOkRow.querySelectorAll("input.tbl-input");
    var closingInputs = closingRow.querySelectorAll("input.tbl-input");

    console.log("Opening Inputs:", openingInputs.length);
    console.log("Fresh Inputs:", freshInputs.length);

    var openingRowTotal = 0;
    var freshRowTotal = 0;
    var identifiedRowTotal = 0;
    var okRowTotal = 0;
    var notOkRowTotal = 0;
    var grandRowTotal = 0;
    var closingRowTotal = 0;
    
    var grandFields = [
    "grandMwpa",
    "grandEft",
    "grandNre",
    "grandAssn",
    "grandTof",
    "grandSdMed",
    "grandTpp",
    "grandLegal",
    "grandOmbudsman",
    "grandChequeNre"
];

    // 10 actual columns
    for (var i = 0; i < 10; i++) {

        var opening = 0;
        var fresh = 0;
        var okVal = 0;

        if (openingInputs[i]) {
            opening = parseInt(openingInputs[i].value, 10) || 0;
        }

        if (freshInputs[i]) {
            fresh = parseInt(freshInputs[i].value, 10) || 0;
        }

        if (okInputs[i]) {
            okVal = parseInt(okInputs[i].value, 10) || 0;
        }

        // Opening + Fresh
        var grand = opening + fresh;

        console.log(
            "Column", i,
            "Opening =", opening,
            "Fresh =", fresh,
            "Grand =", grand
        );
        
          // DIRECT GRAND FIELD MAPPING
    var grandField = document.getElementsByName(grandFields[i])[0];
    
      if (grandField) {
        grandField.value = grand;
    } else {
        console.log("Grand field not found:", grandFields[i]);
    }


//        if (grandInputs[i]) {
//            grandInputs[i].value = grand;
//        }

        // Identified = Fresh
        var identified = fresh;

        if (identifiedInputs[i]) {
            identifiedInputs[i].value = identified;
        }

        // Not OK = Identified - OK
        var notOk = identified - okVal;

        if (notOkInputs[i]) {

            notOkInputs[i].value = notOk;

            if (notOk < 0) {
                notOkInputs[i].classList.add("negative-value");
            } else {
                notOkInputs[i].classList.remove("negative-value");
            }
        }

        // Closing = Grand - Identified
        var closing = grand - identified;

        if (closingInputs[i]) {
            closingInputs[i].value = closing;
        }

        openingRowTotal += opening;
        freshRowTotal += fresh;
        identifiedRowTotal += identified;
        okRowTotal += okVal;
        notOkRowTotal += notOk;
        grandRowTotal += grand;
        closingRowTotal += closing;
    }

    // TOTAL column

    var openingTotal = document.getElementsByName("openingTotal")[0];
    var freshTotal = document.getElementsByName("freshTotal")[0];
    var identifiedTotal = document.getElementsByName("identifiedTotal")[0];
    var okTotal = document.getElementsByName("okTotal")[0];
    var notOkTotal = document.getElementsByName("notOkTotal")[0];
    var grandTotal = document.getElementsByName("grandTotal")[0];
    var closingTotal = document.getElementsByName("closingTotal")[0];

    if (openingTotal) {
        openingTotal.value = openingRowTotal;
    }

    if (freshTotal) {
        freshTotal.value = freshRowTotal;
    }

    if (identifiedTotal) {
        identifiedTotal.value = identifiedRowTotal;
    }

    if (okTotal) {
        okTotal.value = okRowTotal;
    }

    if (notOkTotal) {
        notOkTotal.value = notOkRowTotal;
    }

    if (grandTotal) {
        grandTotal.value = grandRowTotal;
    }

    if (closingTotal) {
        closingTotal.value = closingRowTotal;
    }

    console.log("TOTALS:",
        "Opening =", openingRowTotal,
        "Fresh =", freshRowTotal,
        "Identified =", identifiedRowTotal,
        "OK =", okRowTotal,
        "NotOK =", notOkRowTotal,
        "Grand =", grandRowTotal,
        "Closing =", closingRowTotal
    );
}


$(document).ready(function () {

//    console.log("Document Ready");

    // JSP already has oninput/onkeyup,
    // so no addEventListener needed here.

    calculateGrandTotal();
    
       $("#actionDate").datepicker({
        dateFormat: "dd-mm-yy",
        changeMonth: true,
        changeYear: true
    });




});

function openEditTable(contextPath) {

    var actionDate = $("#actionDate").val();

    if (!actionDate) {
        alert("Please select Action Date.");
        return;
    }

    window.location.href =
        contextPath + "/SummaryExport/EditTable?actionDate="
        + encodeURIComponent(actionDate);
}

function openEditTableTof(contextPath) {

    var actionDate = $("#actionDate").val();

    if (!actionDate) {
        alert("Please select Action Date.");
        return;
    }

    window.location.href =
        contextPath + "/SummaryExport/TOFControl?actionDate="
        + encodeURIComponent(actionDate);
}



