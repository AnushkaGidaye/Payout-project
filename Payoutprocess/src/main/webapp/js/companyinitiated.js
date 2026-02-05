$(document).ready(function() {
	
	               function toggleSection(sectionId) {
        $('#' + sectionId).toggle();
    }
    
       $('#okToProcessSection').hide();
        $('#actionRequiredSection').hide();
        $('#noActionSection').hide();
        
//	$("#executebtn").hide();
//
//        if ($("#dropdownfiles option").length === 2) {
//            $("#executebtn").show();
//        }
	
// 	var Ifsc  = $("#ifscCode").val()
//         if (Ifsc.substring(0, 5) === "ICICI") {
//			  $("#paymentmode").val('5');
//			  $("#nrenroind").val('NRE');
//          
//          } else {
//			   $("#paymentmode").val('B');
//			  $("#nrenroind").val('NRO');
//			  
//         }

 
//    var optionsToHide = [
////		"MandateVerificationFile",
////        "PaymentCreationFile",
////        "Re1AuthenticationFile",
////        "IBankManualFile",
////        "HoldBifurcationFile",
////        "BulkCallCreationFile",
////        "DiscrepancyCheckingStatus",
//        "180SummaryFile",
//        "BaseFileReport",
//        "180DailyStatus",
//        "180ConsoReport",
//        "CoinitiatedPayoutfile",
//        "CoinitiatedEpmPayoutfile",
//        "MandateAttach",
////        "MandateAttachT180Cases",
//        "MandateDetach"
////        "BulkCallCreationFormat",
////        "CoinitiatedMisSummery"
//    ];
//
//    var optionsToShowT180 = ["180SummaryFile", "180ConsoReport", "180DailyStatus"];
//    var optionsToShowT04 = ["CoinitiatedPayoutfile", "CoinitiatedEpmPayoutfile", "MandateAttach","MandateDetach"];
//	var optionsToShowT01 = ["CoinitiatedEpmPayoutfile"];
//
//    function updateDropdown() {
//		var T180options = $("#dropdownfilesupl option");
//		var optionsValues = [];
//
//		T180options.each(function() {
//			optionsValues.push($(this).val()); // Add each option's value to the array
//		});
//		    var fourthOptionValue = optionsValues[4];
//
//        var selectedValue = $("#dropdownfilesupl").val();
//
//        if (fourthOptionValue == 'Epm File-180') {
//            $('#dropdownfiles option').each(function() {
//                if (optionsToShowT180.includes($(this).val())) {
//                    $(this).show();
//                } else {
//                    $(this).hide();
//                }
//            });
//            
//        } 
// 
//		else if (fourthOptionValue == 'Epm File-04') {
//			$('#dropdownfiles option').each(function() {
//				if (optionsToShowT04.includes($(this).val())) {
//					$(this).show();
//				} else {
//					$(this).hide();
//				}
//			});
//
//		} 
//		else if (fourthOptionValue == 'Epm File-01') {
//			$('#dropdownfiles option').each(function() {
//				if (optionsToShowT01.includes($(this).val())) {
//					$(this).show();
//				} else {
//					$(this).hide();
//				}
//			});
//
//		} 
//        else {
//            $('#dropdownfiles option').each(function() {
//                $(this).hide();
//            });
//        }
//        
//      
//       
//    }
//    
// 
//
//    // Initial update on page load
//    updateDropdown();
//
//    // Update on change
//    $('#dropdownfilesupl').change(function() {
//        updateDropdown();
//    });
    
    function getValue(id) {
        var text = $("#" + id).text();
        var num = parseFloat(text.replace(/,/g, '')); // Remove commas and convert to float
        return isNaN(num) ? 0 : num;
    }
  
    var first = getValue("1P");
    var sec = getValue("2P");
    var third = getValue("3P");
    var fourth = getValue("4P");
    var fifth = getValue("5P");
    var six = getValue("6P");
    var seven = getValue("7P");
    var eight = getValue("8P");
    var nine = getValue("9P");

    var total = first + sec + third + fourth + fifth + six + seven + eight + nine;

    $("#total").text(total.toLocaleString());
    
     var firstok = getValue("ok1");
    var secok = getValue("ok2");
    var thirdok = getValue("ok3");
    var fourthok = getValue("ok4");
    var fifthok = getValue("ok5");
    var sixok = getValue("ok6");
    var sevenok = getValue("ok7");
    var eightok = getValue("ok8");
    var nineok = getValue("ok9");
    
     var totalok = firstok + secok + thirdok + fourthok + fifthok + sixok + sevenok + eightok + nineok;

    $("#totalok").text(totalok.toLocaleString());

  var firstnoman = getValue("noman1");
    var secnoman = getValue("noman2");
    var thirdnoman = getValue("noman3");
    var fourthnoman = getValue("noman4");
    var fifthnoman = getValue("noman5");
    var sixnoman = getValue("noman6");
    var sevennoman = getValue("noman7");
    var eightnoman = getValue("noman8");
    var ninenoman = getValue("noman9");
    
     var totalnoman = firstnoman + secnoman + thirdnoman + fourthnoman + fifthnoman + sixnoman + sevennoman + eightnoman + ninenoman;

    $("#totalnoman").text(totalnoman.toLocaleString());

  var firstde = getValue("detach1");
    var secde = getValue("detach2");
    var thirdde = getValue("detach3");
    var fourthde = getValue("detach4");
    var fifthde = getValue("detach5");
    var sixde = getValue("detach6");
    var sevende = getValue("detach7");
    var eightde = getValue("detach8");
    var ninede = getValue("detach9");
    
     var totalde = firstde + secde + thirdde + fourthde + fifthde + sixde + sevende + eightde + ninede;

    $("#totaldetach").text(totalde.toLocaleString());
    
	var firstepm = getValue("epm1");
	var secepm = getValue("epm2");
	var thirdepm = getValue("epm3");
	var fourthepm = getValue("epm4");
	var fifthepm = getValue("epm5");
	var sixepm = getValue("epm6");
	var sevenepm = getValue("epm7");
	var eightepm = getValue("epm8");
	var nineepm = getValue("epm9");
    
     var totalepm = firstepm + secepm + thirdepm + fourthepm + fifthepm + sixepm + sevenepm + eightepm + nineepm;

    $("#totalepmpen").text(totalepm.toLocaleString());
    
    var firstdetpen = getValue("detpen1");
	var secdetpen = getValue("detpen2");
	var thirddetpen = getValue("detpen3");
	var fourthdetpen = getValue("detpen4");
	var fifthdetpen = getValue("detpen5");
	var sixdetpen = getValue("detpen6");
	var sevendetpen = getValue("detpen7");
	var eightdetpen = getValue("detpen8");
	var ninedetpen = getValue("detpen9");
    
     var totaldetpen = firstdetpen + secdetpen + thirddetpen + fourthdetpen + fifthdetpen + sixdetpen + sevendetpen + eightdetpen + ninedetpen;

    $("#totaldetpen").text(totaldetpen.toLocaleString());


    var firstrep = getValue("rep1");
	var secrep = getValue("rep2");
	var thirdrep = getValue("rep3");
	var fourthrep = getValue("rep4");
	var fifthrep = getValue("rep5");
	var sixrep = getValue("rep6");
	var sevenrep = getValue("rep7");
	var eightrep = getValue("rep8");
	var ninerep = getValue("rep9");
    
     var totalrep = firstrep + secrep + thirdrep + fourthrep + fifthrep + sixrep + sevenrep + eightrep + ninerep;

    $("#totalreppen").text(totalrep.toLocaleString());
    
    var firstrec = getValue("rec1");
	var secrec = getValue("rec2");
	var thirdrec = getValue("rec3");
	var fourthrec = getValue("rec4");
	var fifthrec = getValue("rec5");
	var sixrec = getValue("rec6");
	var sevenrec = getValue("rec7");
	var eightrec = getValue("rec8");
	var ninerec = getValue("rec9");
    
     var totalrec = firstrec + secrec + thirdrec + fourthrec + fifthrec + sixrec + sevenrec + eightrec + ninerec;

    $("#totalrecpen").text(totalrec.toLocaleString());
  
    
    var firstrsone = getValue("rsone1");
	var secrsone = getValue("rsone2");
	var thirdrsone = getValue("rsone3");
	var fourthrsone = getValue("rsone4");
	var fifthrsone = getValue("rsone5");
	var sixrsone = getValue("rsone6");
	var sevenrsone = getValue("rsone7");
	var eightrsone = getValue("rsone8");
	var ninersone = getValue("rsone9");
    
     var totalrsone = firstrsone + secrsone + thirdrsone + fourthrsone + fifthrsone + sixrsone + sevenrsone + eightrsone + ninersone;

    $("#totalrsone").text(totalrsone.toLocaleString());
    
    
	var firstipru = getValue("ipru1");
	var secipru = getValue("ipru2");
	var thirdipru = getValue("ipru3");
	var fourthipru = getValue("ipru4");
	var fifthipru = getValue("ipru5");
	var sixipru = getValue("ipru6");
	var sevenipru = getValue("ipru7");
	var eightipru = getValue("ipru8");
	var nineipru = getValue("ipru9");

	var totalipru = firstipru + secipru + thirdipru + fourthipru + fifthipru + sixipru + sevenipru + eightipru + nineipru;

	$("#totalIpru").text(totalipru.toLocaleString());
	
		var firstnamemis = getValue("namemis1");
	var secnamemis = getValue("namemis2");
	var thirdnamemis = getValue("namemis3");
	var fourthnamemis = getValue("namemis4");
	var fifthnamemis = getValue("namemis5");
	var sixnamemis = getValue("namemis6");
	var sevennamemis = getValue("namemis7");
	var eightnamemis = getValue("namemis8");
	var ninenamemis = getValue("namemis9");

	var totalnamemis = firstnamemis + secnamemis + thirdnamemis + fourthnamemis + fifthnamemis + sixnamemis + sevennamemis + eightnamemis + ninenamemis;

	$("#totalNameMis").text(totalnamemis.toLocaleString());
  
  
  	var firstgt = getValue("GT1");
	var secgt = getValue("GT2");
	var thirdgt = getValue("GT3");
	var fourthgt = getValue("GT4");
	var fifthgt = getValue("GT5");
	var sixgt = getValue("GT6");
	var sevengt = getValue("GT7");
	var eightgt = getValue("GT8");
	var ninegt = getValue("GT9");

	var totalgt = firstgt + secgt + thirdgt + fourthgt + fifthgt + sixgt + sevengt + eightgt + ninegt;

	$("#totalGT").text(totalgt.toLocaleString());
	
	
	var firstdis = getValue("dis1");
	var secdis = getValue("dis2");
	var thirddis = getValue("dis3");
	var fourthdis = getValue("dis4");
	var fifthdis = getValue("dis5");
	var sixdis = getValue("dis6");
	var sevendis = getValue("dis7");
	var eightdis = getValue("dis8");
	var ninedis = getValue("dis9");

	var totaldis = firstdis + secdis + thirddis + fourthdis + fifthdis + sixdis + sevendis + eightdis + ninedis;

	$("#totaldis").text(totaldis.toLocaleString());
	
/* var total = first + sec + third + fourth + fifth + six + seven + eight + nine;
  $("#total").val() == total;*/
         
	$("#coinidisbtn").hide();
	$("#dropdownfiles").change(function() {
		var selectedValue = $("#dropdownfiles").val();
          
          if (selectedValue == 'SamplingStatus') {
			$("#choose, #upload").hide();
			$("#coinidisbtn").show();

	}
   
		
});


//	var PartialPending = $("#PartialPendingCount").val();
//	if (PartialPending == '0') {
//		$("#PartialOkPending").hide();
//	}
//	else
//		$("#PartialOkPending").show();
//
//
//	var NeedToBeCheckPending = $("#NeedToBeCheckPending").val();
//	if (NeedToBeCheckPending == '0') {
//		$("#needtobecheckpending").hide();
//	}
//	else
//		$("#needtobecheckpending").show();
//
//
//	var OneRsNotFound = $("#OneRsNotFound").val();
//	if (OneRsNotFound == '0') {
//		$("#oneRsNotDone").hide();
//	}
//	else
//		$("#oneRsNotDone").show();
//
//
//	var DEPending = $("#DEPending").val();
//	if (DEPending == '0') {
//		$("#dataEntryPending").hide();
//	}
//	else
//		$("#dataEntryPending").show();
//		
//		
//		var DEDone = $("#DEDone").val();
//	if (DEDone == '0') {
//		$("#DataEntryDone").hide();
//	}
//	else
//		$("#DataEntryDone").show();
		

 // Define an array of objects containing information about each item
 
 
 
 var items = [
    { id: "#PartialPendingCount", target: "#PartialOkPending" },
    { id: "#NeedToBeCheckPending", target: "#needtobecheckpending" },
    { id: "#OneRsNotFound", target: "#oneRsNotDone" },
    { id: "#DEPending", target: "#dataEntryPending" },
    { id: "#DEDone", target: "#DataEntryDone" }
];

// Loop through each item and apply the logic
items.forEach(function(item) {
    var value = $(item.id).text().trim(); // Change .val() to .text() for td elements
    if (value === '0') {
        $(item.target).fadeOut();
    } else {
        $(item.target).fadeIn();
    }
});

/*var items = [
    { id: "#PartialPendingCount", target: "#PartialOkPending" },
    { id: "#NeedToBeCheckPending", target: "#needtobecheckpending" },
    { id: "#OneRsNotFound", target: "#oneRsNotDone" },
    { id: "#DEPending", target: "#dataEntryPending" },
    { id: "#DEDone", target: "#DataEntryDone" }
];

// Loop through each item and apply the logic
items.forEach(function(item) {
    var value = $(item.id).val();
    if (value === '0') {
        $(item.target).fadeOut();
    } else {
        $(item.target).fadeIn();
    }
});*/


//$("#ifscCode").blur(function()
//	 {
//		  let text = data[i].ifscCode;
//				let ifsc = text.substring(0,4);	
//				
//				if (ifsc = "ICICI") {
//					$("#mainPaymentMode").val("5");
//					$("#nrenroind").val("NRO");
//
//				} else {
//					
//				}
//   
//	});
	

//
//var iffsc = $("#ifscCode").blur(function() {
//	
//	for (var i = 0; i < iffsc.length; i++) {
//						
//			 
//				$("#ifscCode").val(iffsc[i].ifsccode)													
//			  	let text = iffsc[i].ifscCode;
//				let ifsc = text.substring(0,4);					
//			    alert(ifsc)
//				if (ifsc === "ICIC") {
//					$("#mainPaymentMode").val("5");
//					$("#nrenroind").val("NRO");
//				} else {
//					 alert("Invalid");
//				}
//				
//				}	
//	 
//});

  
	var mainpaymentmode = $("#mainPaymentMode").val();

	if (mainpaymentmode == "5") {
	    $("#yesNroNre").prop('checked', true);
	    $("#nrenroind").val('NRO');
	    
	    
	    
	    if($("#nrenroind").val() == 'NRE') {
			
			$("#paymentmode option[value='1']").remove();
			$("#paymentmode option[value='B']").remove();
			$("#paymentmode option[value='5']").remove();
			$("#paymentmode option[value='E']").remove();
			$("#paymentmode option[value='9']").remove();
			$("#paymentmode option[value='F']").remove();
			$("#paymentmode option[value='G']").remove();
			$("#paymentmode option[value='select']").remove();
			$('#paymentmode').append('<option value="select">---- Select ----</option>');
			$('#paymentmode').append('<option value="F">DC-NRE</option>');
			$('#paymentmode').append('<option value="G">NEFT-NRE</option>');
		}
		
		if($("#nrenroind").val() == 'NRO') {
			
			$("#paymentmode option[value='F']").remove();
			$("#paymentmode option[value='G']").remove();
			$("#paymentmode option[value='1']").remove();
			$("#paymentmode option[value='B']").remove();
			$("#paymentmode option[value='5']").remove();
			$("#paymentmode option[value='E']").remove();
			$("#paymentmode option[value='9']").remove();
			$("#paymentmode option[value='select']").remove();
			$('#paymentmode').append('<option value="select">---- Select ----</option>');
			$('#paymentmode').append('<option value="1">CHEQUE</option>');
			$('#paymentmode').append('<option value="B">NEFT</option>');
			$('#paymentmode').append('<option value="5">Direct Credit</option>');
			$('#paymentmode').append('<option value="9">ECS</option>');
			$('#paymentmode').append('<option value="E">AADHAR</option>');
		}
		
	}
	
	
	if (mainpaymentmode === 'B') {
	    $("#yesNroNre").prop('checked', true);
	    $("#nrenroind").val('NRO');
	    
	    
	    
	    if($("#nrenroind").val() == 'NRE') {
			
			$("#paymentmode option[value='1']").remove();
			$("#paymentmode option[value='B']").remove();
			$("#paymentmode option[value='5']").remove();
			$("#paymentmode option[value='E']").remove();
			$("#paymentmode option[value='9']").remove();
			$("#paymentmode option[value='F']").remove();
			$("#paymentmode option[value='G']").remove();
			$("#paymentmode option[value='select']").remove();
			$('#paymentmode').append('<option value="select">---- Select ----</option>');
			$('#paymentmode').append('<option value="F">DC-NRE</option>');
			$('#paymentmode').append('<option value="G">NEFT-NRE</option>');
		}
		
		if($("#nrenroind").val() == 'NRO') {
			
			$("#paymentmode option[value='F']").remove();
			$("#paymentmode option[value='G']").remove();
			$("#paymentmode option[value='1']").remove();
			$("#paymentmode option[value='B']").remove();
			$("#paymentmode option[value='5']").remove();
			$("#paymentmode option[value='E']").remove();
			$("#paymentmode option[value='9']").remove();
			$("#paymentmode option[value='select']").remove();
			$('#paymentmode').append('<option value="select">---- Select ----</option>');
			$('#paymentmode').append('<option value="1">CHEQUE</option>');
			$('#paymentmode').append('<option value="B">NEFT</option>');
			$('#paymentmode').append('<option value="5">Direct Credit</option>');
			$('#paymentmode').append('<option value="9">ECS</option>');
			$('#paymentmode').append('<option value="E">AADHAR</option>');
		}
		
	}
	
	
	if (mainpaymentmode === 'F') {
	    $("#yesNroNre").prop('checked', true);
	    $("#nrenroind").val('NRE');
	    
	    
	    
	    if($("#nrenroind").val() == 'NRE') {
			
			$("#paymentmode option[value='1']").remove();
			$("#paymentmode option[value='B']").remove();
			$("#paymentmode option[value='5']").remove();
			$("#paymentmode option[value='E']").remove();
			$("#paymentmode option[value='9']").remove();
			$("#paymentmode option[value='F']").remove();
			$("#paymentmode option[value='G']").remove();
			$("#paymentmode option[value='select']").remove();
			$('#paymentmode').append('<option value="select">---- Select ----</option>');
			$('#paymentmode').append('<option value="F">DC-NRE</option>');
			$('#paymentmode').append('<option value="G">NEFT-NRE</option>');
		}
		
		if($("#nrenroind").val() == 'NRO') {
			
			$("#paymentmode option[value='F']").remove();
			$("#paymentmode option[value='G']").remove();
			$("#paymentmode option[value='1']").remove();
			$("#paymentmode option[value='B']").remove();
			$("#paymentmode option[value='5']").remove();
			$("#paymentmode option[value='E']").remove();
			$("#paymentmode option[value='9']").remove();
			$("#paymentmode option[value='select']").remove();
			$('#paymentmode').append('<option value="select">---- Select ----</option>');
			$('#paymentmode').append('<option value="1">CHEQUE</option>');
			$('#paymentmode').append('<option value="B">NEFT</option>');
			$('#paymentmode').append('<option value="5">Direct Credit</option>');
			$('#paymentmode').append('<option value="9">ECS</option>');
			$('#paymentmode').append('<option value="E">AADHAR</option>');
		}
		
	}
	if (mainpaymentmode === 'G') {
	    $("#yesNroNre").prop('checked', true);
	    $("#nrenroind").val('NRE');
	    
	    
	    
	    if($("#nrenroind").val() == 'NRE') {
			
			$("#paymentmode option[value='1']").remove();
			$("#paymentmode option[value='B']").remove();
			$("#paymentmode option[value='5']").remove();
			$("#paymentmode option[value='E']").remove();
			$("#paymentmode option[value='9']").remove();
			$("#paymentmode option[value='F']").remove();
			$("#paymentmode option[value='G']").remove();
			$("#paymentmode option[value='select']").remove();
			$('#paymentmode').append('<option value="select">---- Select ----</option>');
			$('#paymentmode').append('<option value="F">DC-NRE</option>');
			$('#paymentmode').append('<option value="G">NEFT-NRE</option>');
		}
		
		if($("#nrenroind").val() == 'NRO') {
			
			$("#paymentmode option[value='F']").remove();
			$("#paymentmode option[value='G']").remove();
			$("#paymentmode option[value='1']").remove();
			$("#paymentmode option[value='B']").remove();
			$("#paymentmode option[value='5']").remove();
			$("#paymentmode option[value='E']").remove();
			$("#paymentmode option[value='9']").remove();
			$("#paymentmode option[value='select']").remove();
			$('#paymentmode').append('<option value="select">---- Select ----</option>');
			$('#paymentmode').append('<option value="1">CHEQUE</option>');
			$('#paymentmode').append('<option value="B">NEFT</option>');
			$('#paymentmode').append('<option value="5">Direct Credit</option>');
			$('#paymentmode').append('<option value="9">ECS</option>');
			$('#paymentmode').append('<option value="E">AADHAR</option>');
		}
		
	}
	
	
	
		
	


	$("#adddiscr").hide();
					$("#others").click(function() {
					
						if ($("input[id='others']").is(":checked")==true) {
							
							$("#adddiscr").show();
						} else {
							
							
							$("#adddiscr").hide();
						}

					});
					
					
						$("input[name='accNo']").click(function() {

						if ($("#yesAcc").is(":checked")) {

							$("#accountnumber").prop("readonly", false);
							$("#accountnumber").css("background", "#ffffff");

						} else if ($("#noAcc").is(":checked")) {

							$("#accountnumber").prop("readonly", true);
							$("#accountnumber").css("background", "#d9f6f6");

						}
					});

					$("input[name='vAccNO']").click(function() {

						if ($("#yesVAcc").is(":checked")) {

							$("#Vaccountnumber").prop("readonly", false);
							$("#Vaccountnumber").css("background", "#ffffff");

						} else if ($("#noVAcc").is(":checked")) {

							$("#Vaccountnumber").prop("readonly", true);
							$("#Vaccountnumber").css("background", "#d9f6f6");

						}
					});

					$("input[name='ifsc']").click(function() {

						if ($("#yesIfsc").is(":checked")) {

							$("#ifscCode").prop("readonly", false);
							$("#ifscCode").css("background", "#ffffff");

						} else if ($("#noIfsc").is(":checked")) {

							$("#ifscCode").prop("readonly", true);
							$("#ifscCode").css("background", "#d9f6f6");

						}
					});
		

					$("input[name='nmCode']").click(function() {

						if ($("#yesNmCode").is(":checked")) {

							$("#nmcode").prop("readonly", false);
							$("#nmcode").css("background", "#ffffff");

						} else if ($("#noNmCode").is(":checked")) {

							$("#nmcode").prop("readonly", true);
							$("#nmcode").css("background", "#d9f6f6");

						}
					});
		

						//	$("#nrenroind").prop("disabled", true);
					//$("#paymentmode").prop("disabled", true);

//					$("input[name='nreNro']").click(function() {
//
//						if ($("#yesNroNre").is(":checked")) {
//
//							$("#nrenroind").prop("disabled", false);
//							$("#paymentmode").prop("disabled", false);
//
//						} else if ($("#noNroNre").is(":checked")) {
//
//							$("#nrenroind").prop("disabled", true);
//							$("#paymentmode").prop("disabled", true);
//
//						}
//					});
	
	$("#Vaccountnumber").blur(function()
	 {
		 var aavaccno = $("#avaccno").val();
		 var Vaccountnumber = $("#Vaccountnumber").val();
	 	 if (aavaccno != Vaccountnumber){
			 
			 
			 var policyData = {};
			 policyData["vaccNo"] = $("#Vaccountnumber").val();
 
 			 $.ajax({
				 type: "GET",
				 url: "/Payoutprocess/baseFileT_04/getOneRsName",
				 cache: false,
				 data: policyData,
				 success: function(data) {
					 
					 $("#onersname").val(data.t04_sheet_BeneName);
					 $("#onersaccno").val(data.t04_onersaccno);
					 $("#onersifsc").val(data.t04_onersifsc);
					 $("#bankStatus").val(data.t04_bank_status);
					 $("#bankRemark").val(data.t04_bank_remark);
				 	 
					 }

		 });
	  }
	
	});
	
	
	
					$("#search").click(function() {

						var policyData = {};
						policyData["policyNo"] = $("#searchpolicyNo").val();
						policyData["status"] = $("#status").val();

						$.ajax({
							type : "GET",
							url : "/Payoutprocess/basefileprocess/Search",
							cache : false,
							data : policyData,
							success : function(data) {

								$("#policyno").val(data.policyno);
								$("#clientId").val(data.clientid);
								$("#dueDate").val(data.deuDate);
								$("#mainPaymentMode").val(data.mainPaymentMode);
								$("#applicationno").val(data.applicationno);
								$("#name").val(data.customername);
								$("#deathDate").val(data.deathDate);
								$("#type").val(data.type);
								$("#epmRecevDate").val(data.epmRecevDate);
								$("#epmCallDesc").val(data.epmCallDesc);
								$("#epmAccNumber").val(data.epmAccNumber);
								$("#accountnumber").val(data.accountnumber);
								$("#Vaccountnumber").val(data.accountnumber);
								$("#ifscCode").val(data.ifsccode);
								$("#nmcode").val(data.nmcode);
								$("#assigneeId").val(data.assignedid);
								$("#assignname").val(data.assignedname);
								$("#mmicrCode").val(data.micrcode);
								$("#mergeifsc").val(data.mergeifsc);
								$("#bankname").val(data.bankname);
								$("#branchname").val(data.branchname);
								$("#onersname").val(data.onersname);
								$("#onersaccno").val(data.onersaccno);
								$("#onersifsc").val(data.onersifsc);
								$("#bankStatus").val(data.bankStatus);
								$("#bankRemark").val(data.bankRemarks);
								$("#customername").val(data.customername);
								$("#disreason").val(data.discripancyreason);
 
								
								var mainpaymentmode = $("#mainpaymentmode").val();

								if (mainpaymentmode === '5') {
								    $("#yesNroNre").prop('checked', true);
								    $("#nrenroind").val('NRO');
								}

							}

						});

					});

					$("#searchT04").click(function() {

						var policyData = {};
						policyData["policyNo"] = $("#searchpolicyNo").val();
						policyData["status"] = $("#status").val();

						$.ajax({
							type : "GET",
							url : "/Payoutprocess/baseFileT_04/Search",
							cache : false,
							data : policyData,
							success : function(data) {	$("#policyno").val(data.policyno);
								$("#clientId").val(data.clientid);
								$("#dueDate").val(data.deuDate);
								$("#mainPaymentMode").val(data.mainPaymentMode);
								$("#applicationno").val(data.applicationno);
								$("#name").val(data.customername);
								$("#deathDate").val(data.deathDate);
								$("#type").val(data.type);
								$("#epmRecevDate").val(data.epmRecevDate);
								$("#epmCallDesc").val(data.epmCallDesc);
								$("#epmAccNumber").val(data.epmAccNumber);
								$("#accountnumber").val(data.t04_AccNo);
								$("#Vaccountnumber").val(data.t04_AccNo);
								$("#ifscCode").val(data.ifsccode);
								$("#nmcode").val(data.bankacc);
							//	$("#nmcode").val(data.nmcode);
								$("#assigneeId").val(data.assignedid);
								$("#assignname").val(data.assignedname);
								$("#mmicrCode").val(data.micrcode);
								$("#mergeifsc").val(data.mergeifsc);
								$("#bankname").val(data.bankname);
								$("#branchname").val(data.branchname);
								$("#onersname").val(data.t04_sheet_BeneName);
								$("#onersaccno").val(data.t04_onersaccno);
								$("#onersifsc").val(data.t04_onersifsc);
								$("#bankStatus").val(data.t04_bank_status);
								$("#bankRemark").val(data.t04_bank_remark);
								$("#customername").val(data.customername);
							 	$("#srcebus").val(data.srcebus);
								$("#trusteeID").val(data.trusteeclientid);
								$("#trusteeName").val(data.trusteename);
								$("#Vaccountnumber").val(data.t04_AccNo);
							 	$("#disreasont4").val(data.discripancyreason);



							}

						});

					});

					$("#searchT01").click(function() {

						var policyData = {};
						policyData["policyNo"] = $("#searchpolicyNo").val();
						policyData["status"] = $("#status").val();

						$.ajax({
							type : "GET",
							url : "/Payoutprocess/baseFileT_01/Search",
							cache : false,
							data : policyData,
							success : function(data) {
								
								$("#policyno").val(data.policyno);
								$("#clientId").val(data.clientid);
								$("#dueDate").val(data.deuDate);
								$("#mainPaymentMode").val(data.mainPaymentMode);
								$("#applicationno").val(data.applicationno);
								$("#name").val(data.customername);
								$("#deathDate").val(data.deathDate);
								$("#type").val(data.type);
								$("#epmRecevDate").val(data.epmRecevDate);
								$("#epmCallDesc").val(data.epmCallDesc);
								$("#epmAccNumber").val(data.epmAccNumber);
								$("#accountnumber").val(data.t01_AccNo);
								$("#Vaccountnumber").val(data.accountnumber);
								$("#ifscCode").val(data.ifsccode);
								$("#nmcode").val(data.bankacc);
							//	$("#nmcode").val(data.nmcode);
								$("#assigneeId").val(data.assignedid);
								$("#assignname").val(data.assignedname);
								$("#mmicrCode").val(data.micrcode);
								$("#mergeifsc").val(data.mergeifsc);
								$("#bankname").val(data.bankname);
								$("#branchname").val(data.branchname);
								$("#onersname").val(data.t01_sheet_BeneName);
								$("#onersaccno").val(data.t01_onersaccno);
								$("#onersifsc").val(data.t01_onersifsc);
								$("#bankStatus").val(data.t01_bank_status);
								$("#bankRemark").val(data.t01_bank_remark);
								$("#customername").val(data.customername);
							 	$("#srcebus").val(data.srcebus);
								$("#trusteeID").val(data.trusteeclientid);
								$("#trusteeName").val(data.trusteename);
								$("#Vaccountnumber").val(data.t01_AccNo);
							 	$("#disreasont1").val(data.t01discripancyreason);


							}

						});

					});

						
							$("#searchT90").click(function() {
						
								var policyData = {};
								policyData["policyNo"] = $("#searchpolicyNo").val();
								policyData["status"] = $("#status").val();
						
								$.ajax({
									type: "GET",
									url: "/Payoutprocess/baseFileT_90/Search",
									cache: false,
									data: policyData,
									success: function(data) {
						
										$("#policyno").val(data.policyno);
										$("#clientId").val(data.clientid);
										$("#dueDate").val(data.deuDate);
										$("#mainPaymentMode").val(data.mainPaymentMode);
										$("#applicationno").val(data.applicationno);
										$("#name").val(data.customername);
										$("#deathDate").val(data.deathDate);
										$("#type").val(data.type);
										$("#epmRecevDate").val(data.epmRecevDate);
										$("#epmCallDesc").val(data.epmCallDesc);
										$("#epmAccNumber").val(data.epmAccNumber);
										$("#accountnumber").val(data.t90_AccNo);
										$("#Vaccountnumber").val(data.accountnumber);
										$("#ifscCode").val(data.ifsccode);
										$("#nmcode").val(data.bankacc);
										//	$("#nmcode").val(data.nmcode);
										$("#assigneeId").val(data.assignedid);
										$("#assignname").val(data.assignedname);
										$("#mmicrCode").val(data.micrcode);
										$("#mergeifsc").val(data.mergeifsc);
										$("#bankname").val(data.bankname);
										$("#branchname").val(data.branchname);
										$("#onersname").val(data.t90_sheet_BeneName);
										$("#onersaccno").val(data.t90_onersaccno);
										$("#onersifsc").val(data.t90_onersifsc);
										$("#bankStatus").val(data.t90_bank_status);
										$("#bankRemark").val(data.t90_bank_remark);
										$("#customername").val(data.customername);
										$("#srcebus").val(data.srcebus);
										$("#trusteeID").val(data.trusteeclientid);
										$("#trusteeName").val(data.trusteename);
										$("#Vaccountnumber").val(data.t90_AccNo);
										$("#disreasont1").val(data.t90discripancyreason);
						
						
									}
						
								});
						
							});
							
							
							$("#searchT30").click(function() {
						
								var policyData = {};
								policyData["policyNo"] = $("#searchpolicyNo").val();
								policyData["status"] = $("#status").val();
						
								$.ajax({
									type: "GET",
									url: "/Payoutprocess/baseFileT_30/Search",
									cache: false,
									data: policyData,
									success: function(data) {
						
										$("#policyno").val(data.policyno);
										$("#clientId").val(data.clientid);
										$("#dueDate").val(data.deuDate);
										$("#mainPaymentMode").val(data.mainPaymentMode);
										$("#applicationno").val(data.applicationno);
										$("#name").val(data.customername);
										$("#deathDate").val(data.deathDate);
										$("#type").val(data.type);
										$("#epmRecevDate").val(data.epmRecevDate);
										$("#epmCallDesc").val(data.epmCallDesc);
										$("#epmAccNumber").val(data.epmAccNumber);
										$("#accountnumber").val(data.t30_AccNo);
										$("#Vaccountnumber").val(data.accountnumber);
										$("#ifscCode").val(data.ifsccode);
										$("#nmcode").val(data.bankacc);
										//	$("#nmcode").val(data.nmcode);
										$("#assigneeId").val(data.assignedid);
										$("#assignname").val(data.assignedname);
										$("#mmicrCode").val(data.micrcode);
										$("#mergeifsc").val(data.mergeifsc);
										$("#bankname").val(data.bankname);
										$("#branchname").val(data.branchname);
										$("#onersname").val(data.t30_sheet_BeneName);
										$("#onersaccno").val(data.t30_onersaccno);
										$("#onersifsc").val(data.t30_onersifsc);
										$("#bankStatus").val(data.t30_bank_status);
										$("#bankRemark").val(data.t30_bank_remark);
										$("#customername").val(data.customername);
										$("#srcebus").val(data.srcebus);
										$("#trusteeID").val(data.trusteeclientid);
										$("#trusteeName").val(data.trusteename);
										$("#Vaccountnumber").val(data.t30_AccNo);
										$("#disreasont1").val(data.t30discripancyreason);
 									}
 								});
 							});
 
	$("#searchT04").click(function() {

	 	var mainpaymentmode = $("#mainPaymentMode").val();

	if (mainpaymentmode == "5") {
	    $("#yesNroNre").prop('checked', true);
	    $("#nrenroind").val('NRO');
	    
	    
	    
	    if($("#nrenroind").val() == 'NRE') {
			
			$("#paymentmode option[value='1']").remove();
			$("#paymentmode option[value='B']").remove();
			$("#paymentmode option[value='5']").remove();
			$("#paymentmode option[value='E']").remove();
			$("#paymentmode option[value='9']").remove();
			$("#paymentmode option[value='F']").remove();
			$("#paymentmode option[value='G']").remove();
			$("#paymentmode option[value='select']").remove();
			$('#paymentmode').append('<option value="select">---- Select ----</option>');
			$('#paymentmode').append('<option value="F">DC-NRE</option>');
			$('#paymentmode').append('<option value="G">NEFT-NRE</option>');
		}
		
		if($("#nrenroind").val() == 'NRO') {
			
			$("#paymentmode option[value='F']").remove();
			$("#paymentmode option[value='G']").remove();
			$("#paymentmode option[value='1']").remove();
			$("#paymentmode option[value='B']").remove();
			$("#paymentmode option[value='5']").remove();
			$("#paymentmode option[value='E']").remove();
			$("#paymentmode option[value='9']").remove();
			$("#paymentmode option[value='select']").remove();
			$('#paymentmode').append('<option value="select">---- Select ----</option>');
			$('#paymentmode').append('<option value="1">CHEQUE</option>');
			$('#paymentmode').append('<option value="B">NEFT</option>');
			$('#paymentmode').append('<option value="5">Direct Credit</option>');
			$('#paymentmode').append('<option value="9">ECS</option>');
			$('#paymentmode').append('<option value="E">AADHAR</option>');
		}
		
	}
	
	
	if (mainpaymentmode === 'B') {
	    $("#yesNroNre").prop('checked', true);
	    $("#nrenroind").val('NRO');
	    
	    
	    
	    if($("#nrenroind").val() == 'NRE') {
			
			$("#paymentmode option[value='1']").remove();
			$("#paymentmode option[value='B']").remove();
			$("#paymentmode option[value='5']").remove();
			$("#paymentmode option[value='E']").remove();
			$("#paymentmode option[value='9']").remove();
			$("#paymentmode option[value='F']").remove();
			$("#paymentmode option[value='G']").remove();
			$("#paymentmode option[value='select']").remove();
			$('#paymentmode').append('<option value="select">---- Select ----</option>');
			$('#paymentmode').append('<option value="F">DC-NRE</option>');
			$('#paymentmode').append('<option value="G">NEFT-NRE</option>');
		}
		
		if($("#nrenroind").val() == 'NRO') {
			
			$("#paymentmode option[value='F']").remove();
			$("#paymentmode option[value='G']").remove();
			$("#paymentmode option[value='1']").remove();
			$("#paymentmode option[value='B']").remove();
			$("#paymentmode option[value='5']").remove();
			$("#paymentmode option[value='E']").remove();
			$("#paymentmode option[value='9']").remove();
			$("#paymentmode option[value='select']").remove();
			$('#paymentmode').append('<option value="select">---- Select ----</option>');
			$('#paymentmode').append('<option value="1">CHEQUE</option>');
			$('#paymentmode').append('<option value="B">NEFT</option>');
			$('#paymentmode').append('<option value="5">Direct Credit</option>');
			$('#paymentmode').append('<option value="9">ECS</option>');
			$('#paymentmode').append('<option value="E">AADHAR</option>');
		}
		
	}
	
	
	if (mainpaymentmode === 'F') {
	    $("#yesNroNre").prop('checked', true);
	    $("#nrenroind").val('NRE');
	    
	    
	    
	    if($("#nrenroind").val() == 'NRE') {
			
			$("#paymentmode option[value='1']").remove();
			$("#paymentmode option[value='B']").remove();
			$("#paymentmode option[value='5']").remove();
			$("#paymentmode option[value='E']").remove();
			$("#paymentmode option[value='9']").remove();
			$("#paymentmode option[value='F']").remove();
			$("#paymentmode option[value='G']").remove();
			$("#paymentmode option[value='select']").remove();
			$('#paymentmode').append('<option value="select">---- Select ----</option>');
			$('#paymentmode').append('<option value="F">DC-NRE</option>');
			$('#paymentmode').append('<option value="G">NEFT-NRE</option>');
		}
		
		if($("#nrenroind").val() == 'NRO') {
			
			$("#paymentmode option[value='F']").remove();
			$("#paymentmode option[value='G']").remove();
			$("#paymentmode option[value='1']").remove();
			$("#paymentmode option[value='B']").remove();
			$("#paymentmode option[value='5']").remove();
			$("#paymentmode option[value='E']").remove();
			$("#paymentmode option[value='9']").remove();
			$("#paymentmode option[value='select']").remove();
			$('#paymentmode').append('<option value="select">---- Select ----</option>');
			$('#paymentmode').append('<option value="1">CHEQUE</option>');
			$('#paymentmode').append('<option value="B">NEFT</option>');
			$('#paymentmode').append('<option value="5">Direct Credit</option>');
			$('#paymentmode').append('<option value="9">ECS</option>');
			$('#paymentmode').append('<option value="E">AADHAR</option>');
		}
		
	}
	if (mainpaymentmode === 'G') {
	    $("#yesNroNre").prop('checked', true);
	    $("#nrenroind").val('NRE');
	    
	    
	    
	    if($("#nrenroind").val() == 'NRE') {
			
			$("#paymentmode option[value='1']").remove();
			$("#paymentmode option[value='B']").remove();
			$("#paymentmode option[value='5']").remove();
			$("#paymentmode option[value='E']").remove();
			$("#paymentmode option[value='9']").remove();
			$("#paymentmode option[value='F']").remove();
			$("#paymentmode option[value='G']").remove();
			$("#paymentmode option[value='select']").remove();
			$('#paymentmode').append('<option value="select">---- Select ----</option>');
			$('#paymentmode').append('<option value="F">DC-NRE</option>');
			$('#paymentmode').append('<option value="G">NEFT-NRE</option>');
		}
		
		if($("#nrenroind").val() == 'NRO') {
			
			$("#paymentmode option[value='F']").remove();
			$("#paymentmode option[value='G']").remove();
			$("#paymentmode option[value='1']").remove();
			$("#paymentmode option[value='B']").remove();
			$("#paymentmode option[value='5']").remove();
			$("#paymentmode option[value='E']").remove();
			$("#paymentmode option[value='9']").remove();
			$("#paymentmode option[value='select']").remove();
			$('#paymentmode').append('<option value="select">---- Select ----</option>');
			$('#paymentmode').append('<option value="1">CHEQUE</option>');
			$('#paymentmode').append('<option value="B">NEFT</option>');
			$('#paymentmode').append('<option value="5">Direct Credit</option>');
			$('#paymentmode').append('<option value="9">ECS</option>');
			$('#paymentmode').append('<option value="E">AADHAR</option>');
		}
		
	}
	
	
	
	});

	// -----------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------

					$("#showtable180").hide();
					$("#showtable04").hide();
					$("#showtable01").hide();
					$("#trUserName").hide();
					$("#idT180").click(function() {

						$("#showtable180").show();
						$("#showtable04").hide();
						$("#showtable01").hide();
					});

					$("#idT04").click(function() {

						$("#showtable04").show();
						$("#showtable180").hide();
						$("#showtable01").hide();
					});

					$("#idT01").click(function() {

						$("#showtable01").show();
						$("#showtable180").hide();
						$("#showtable04").hide();
					});

	// -----------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------

					$("#newadddiscr").hide();
					$("#tr_KycName").hide()
					$("#tr_BankProofName").hide()
					var accountnumber = document.getElementById("accountnumber");
					accountnumber.type = "password";
					
					

					$("#namenotmatch").click(function() {
						if ($("input[name='checkedName']").is(":checked")) {
							
							$("#newadddiscr").show()

							$('#newadddiscr').change(function(){
								
								if($("#newadddiscr").val() == 'Refer To Ipru') {
									
									$("#tr_KycName").show()
									$("#tr_BankProofName").show()
									
								}
								if($("#newadddiscr").val() == 'Discripancy Case') {
									
									$("#tr_KycName").hide()
									$("#tr_BankProofName").hide()
								}
								
								
							});
							

						}
						else if ($("input[name='checkName']").is(":checked")) {
							
							$("#newadddiscr").show()

							$('#newadddiscr').change(function(){
								
								if($("#newadddiscr").val() == 'Refer To Ipru') {
									
									$("#tr_KycName").show()
									$("#tr_BankProofName").show()
									
								}
								if($("#newadddiscr").val() == 'Discripancy Case') {
									
									$("#tr_KycName").hide()
									$("#tr_BankProofName").hide()
								}
								
								
							});
							

						}
						
						

					});

					$("#Namechecked").click(function() {
						if ($("input[name='checkName']").is(":checked")) {

							$("#newadddiscr").hide();
							$("#tr_KycName").hide()
							$("#tr_BankProofName").hide()

						}

					});
					
					
					
//					
//					$('#nrenroind').change(function(){	
//					
//					if($("#nrenroind").val() == 'select') {
//						
//						$("#paymentmode option[value='select']").remove();
//						$("#paymentmode option[value='1']").remove();
//						$("#paymentmode option[value='B']").remove();
//						$("#paymentmode option[value='5']").remove();
//						$("#paymentmode option[value='E']").remove();
//						$("#paymentmode option[value='9']").remove();
//						$("#paymentmode option[value='F']").remove();
//						$("#paymentmode option[value='G']").remove();
//						$('#paymentmode').append('<option value="select">---- Select ----</option>');
//					}
//					
////					if($("#nrenroind").val() == 'NRE') {
////				
////						$("#paymentmode option[value='1']").remove();
////						$("#paymentmode option[value='B']").remove();
////						$("#paymentmode option[value='5']").remove();
////						$("#paymentmode option[value='E']").remove();
////						$("#paymentmode option[value='9']").remove();
////						$("#paymentmode option[value='F']").remove();
////						$("#paymentmode option[value='G']").remove();
////						$("#paymentmode option[value='select']").remove();
////						$('#paymentmode').append('<option value="select">---- Select ----</option>');
////						$('#paymentmode').append('<option value="F">DC-NRE</option>');
////						$('#paymentmode').append('<option value="G">NEFT-NRE</option>');
////					}
////					
////					if($("#nrenroind").val() == 'NRO') {
////						
////						$("#paymentmode option[value='F']").remove();
////						$("#paymentmode option[value='G']").remove();
////						$("#paymentmode option[value='1']").remove();
////						$("#paymentmode option[value='B']").remove();
////						$("#paymentmode option[value='5']").remove();
////						$("#paymentmode option[value='E']").remove();
////						$("#paymentmode option[value='9']").remove();
////						$("#paymentmode option[value='select']").remove();
////						$('#paymentmode').append('<option value="select">---- Select ----</option>');
////						$('#paymentmode').append('<option value="1">CHEQUE</option>');
////						$('#paymentmode').append('<option value="B">NEFT</option>');
////						$('#paymentmode').append('<option value="5">Direct Credit</option>');
////						$('#paymentmode').append('<option value="9">ECS</option>');
////						$('#paymentmode').append('<option value="E">AADHAR</option>');
////					}
////					
//					});
					var paymentMode = $("#paymentmode").val()

	// -----------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------

					$("#lablediscripancy").hide();
					$("#discripancytag").hide();
					$("#othersreason").hide();
					$("#others").hide();
					$("#adddiscr").hide();
					$("#trlocation").hide();
					$("#trgrpname").hide();
					$("#trsubgrp").hide();
					$("#trassignee").hide();
					$("#onersstatus").hide();

					$("#selectchoice")
							.change(
									function() {
										if ($("#selectchoice").val() == 'yes') {
											$("#lablediscripancy").show();
											$("#discripancytag").show();
											$("#othersreason").show();
											$("#others").show();
											$("#hideBankProof").hide();

											
											document.getElementById("remarks").value = "Discrepancy";

										} else if ($('#selectchoice').val() == 'no') {

											$("#lablediscripancy").hide();
											$("#discripancytag").hide();
											$("#othersreason").hide();
											$("#others").hide();
											$("#adddiscr").hide();
											$("#hideBankProof").show();

											document.getElementById("remarks").value = "Process";

										}

										else {

										}

									});

					

						

	
	// -----------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------
	
	$("#trlanno").hide();
	$("#tdnoc").hide();
	$("#trloandate").hide();
	
	var assignid = $('#assigneeId').val()
	if ($('#assigneeId').val() != '') {
		$("#tdnoc").show();
	} else {
		$("#tdnoc").hide();	
	}
	
	$("input[name='noc']").click(function() {
	if ($("#nocyes").is(":checked")) {
		
		$("#trlanno").show();
		$("#trloandate").show();
			
		$("#accountnumber").val('');																																																																
		$("#Vaccountnumber").val('');
	    $("#ifscCode").val('');													
		$("#mmicrCode").val('');
		$("#bankname").val('');	
		$("#mergeifsc").val('');	
		$("#nmcode").val('');
		$("#branchname").val('');
		$("#nrenroind").val('select');
		$("#paymentmode").val('select');
		
		$("#accountnumber").prop("readonly", false);
		$("#accountnumber").css("background", "#ffffff");
		$("#Vaccountnumber").prop("readonly", false);
		$("#Vaccountnumber").css("background", "#ffffff");
		$("#ifscCode").prop("readonly", false);
		$("#ifscCode").css("background", "#ffffff");
		
	} else if ($("#nocno").is(":checked")) {
		
		$("#accountnumber").prop("readonly", true);
		$("#accountnumber").css("background", "#d9f6f6");
		$("#Vaccountnumber").prop("readonly", true);
		$("#Vaccountnumber").css("background", "#d9f6f6");
		$("#ifscCode").prop("readonly", true);
		$("#ifscCode").css("background", "#d9f6f6");
		$("#nrenroind").val("NRO");	
			
		var Str = {};
		Str["assigneeId"] = $("#assigneeId").val();
		$.ajax({				
			type : "GET",
			dataType : 'json',
			url : "/Payoutprocess/validation/fetchnonocdata",
			data : Str,
			catche : false,
			success : function(data) {													
				for (var i = 0; i < data.length; i++) {
						
				$("#accountnumber").val(data[i].accountno),	
				$("#Vaccountnumber").val(data[i].accountno),
				$("#ifscCode").val(data[i].ifsccode)													
				$("#mmicrCode").val(data[i].micrcode)
				$("#bankname").val(data[i].bankname)
				$("#nmcode").val(data[i].nmcode)
				$("#branchname").val(data[i].branchname)
				$("#mergeifsc").val(data[i].mergeifsc)		
				
				let text = data[i].ifscCode;
				let ifsc = text.substring(0,4);					
			    alert(ifsc)
				if (ifsc != "ICIC") {
					$("#paymentmode").val("B");
				} else {
					$("#paymentmode").val("Direct Credit");
				}
				
				}																										
			}																						
		});																																																																							
		$("#trlanno").hide();
		$("#trloandate").hide();								
	}
});
	
	if  ($("#status").val() == 'partialOk') {

		$("#Namechecked").prop('checked',true);

	}

	
	
						 $("#save").click(
									function() {	
										
										var nameRadioButton = $("input[type='radio'][name='checkName']:checked").val();
										
										
												if  (nameRadioButton == undefined && $("#status").val() == 'NeedToBeCheck' && $("#selectchoice").val() != 'yes') {
										
												$.confirm({
													title: 'Error!',
													content: 'Please Select Name Discrepancy',
													buttons: {
														OK: function() {
															return true;
														}
													}
												});
												return false;
										
										
											}
												else if($("#discrepancyraised").change(function() {
													if($("#discrepancyraised").val()=="yes"){
														$("#bankproof").hide();
													}
													else{
														$("#bankproof").show();
														
													}
													
												}));
												if  ($("#bankproof").val() == 'select' && $("#status").val() != 'partialOk' && $("#newadddiscr").val() != 'Discripancy Case' && $("#selectchoice").val() != 'yes') {
													
													$.confirm({
														title: 'Error!',
														content: 'Please Select Bank Proof',
														buttons: {
															OK: function() {
																return true;
															}
														}
													});
													return false;
											
											
												}
												
												
									});
	 
	 
	 $("#ifscCode").blur(function() {
		
    var ifscCodeValue = $(this).val(); // Get the value of #ifscCode element
    var ifsc = ifscCodeValue.substring(0, 4); // Extract the first 4 characters
		 var ss = 'ICIC'; // Assuming this is the correct value you want to compare with ifscCodeValue

		 if (ifsc === ss) {
			 $("#nmcode").val('000229000');
			 var mai =  $("#mainPaymentMode").val('5');
      		 var mai2 =  $("#mainPaymentMode2").val('5');
      		 var nre =  $("#nrenroind").val('NRO');
		 }
   else if (ifsc != "ICIC") {
       var mai =  $("#mainPaymentMode").val('B');
       var mai2 =  $("#mainPaymentMode2").val('B');
       var nre =  $("#nrenroind").val('NRO');
    } else {
      
    }
});

	
	
});




function dialogbox1_hide() {
	
	document.getElementById('show1').style.display = "none";

}

function getIfscDetails(x) {
	var ifsc = x.value;
	
	if (ifsc.length == 11) {
		
			$.get("/Payoutprocess/validation/getIfscDetails",
							{
								"ifsc" : ifsc
							},   
							function(data) {
								if (!data) {
									$.confirm({
										title : 'Error !',
										content : 'Invalid Dc Mode',
										buttons : {
											OK : function() {
												$("#ifscCode").val('');
												$("#mmicrCode").val('');
												$("#bankname").val('');
												$("#nmcode").val('');
												$("#mergeifsc").val('');
												$("#branchname").val('');
												
								
											}
										}
									});
									return false;
								} else {
									
									document.getElementById("mmicrCode").value = data.micrcode;
									document.getElementById("bankname").value = data.bankname;
									document.getElementById("nmcode").value = data.nmcode;
									document.getElementById("mergeifsc").value = data.mergeifsc;
									document.getElementById("branchname").value = data.branchname;
									
									
								}
							});
	      
	}
}

