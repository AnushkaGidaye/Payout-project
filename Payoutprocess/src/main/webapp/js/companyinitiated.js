$(document).ready(function() {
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
    var value = $(item.id).val();
    if (value === '0') {
        $(item.target).fadeOut();
    } else {
        $(item.target).fadeIn();
    }
});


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
						if ($("input[name='checkName']").is(":checked")) {
							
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