$(document).ready(function() {




	if ($("#callid").val() != '') {

		$('#policyno').prop('readonly', true);
		$('#assignee').prop('readonly', true);
		$('#holdflag').prop('readonly', true);
		$('#holddeptname').prop('readonly', true);
		$('#callid').prop('readonly', true);
		$('#clientid').prop('readonly', true);
		$('#holdreason').prop('readonly', true);
		$('#calltype').prop('readonly', true);
		$('#holdcallid').prop('readonly', true);
		$('#subtype').prop('readonly', true);
		$('#calldecision').prop('readonly', true);
		$('#holdownership').prop('readonly', true);
		$('#nocyes').hide();


	}
	
	



	var currentstatus = $("#status").val();

	if (currentstatus == "APPROVAL CHECKING") {

		$('#sourceClientId').prop('readonly', true);
		$('#targetClientId').prop('readonly', true);
		$('#sourcepolicyholdername').prop('readonly', true);
		$('#targetpolicyholdername').prop('readonly', true);
		
	//	if ($("#namematch").is(":checked")) {
		
		$('#namemismatch').attr('disabled', true);

//		$('#namematch').prop('readonly', true);
//		$('#namemismatch').prop('readonly', true);
//}

		$('#backtof').hide();
		$('#backapproval').show();

	}


	else {

		$('#backtof').show();
		$('#backapproval').hide();



	}









	var namestatus = $("#namestatus").val();


	if (namestatus == "Name Match") {

		$("#namematch").prop('checked', true);
		$("#namematch").attr("checked", "checked");
	}
	else {

		$("#namemismatch").prop("checked", true);
		//	$("#namemismatch").attr("checked", "checked");

		//$("#namemismatchdivshow").show();
	}



	$("#vsavebtn").click(function() {
		var approver1 = $("#approval1").val();
		var approver2 = $("#approvaltwo").val();
		var statehead = $("#stateheadapproval").val();
		var dnp = $("#dnpapproval1").val();
		var subtype = $("#subtype").val();
		var policyno = $("#policyno").val();
		var callid = $("#callid").val();
		var tiaaprover1 = $("#app1").val();
		var tiaaprover2 = $("#app2").val();
		var tidnp = $("#dnp").val();

		var approvaldiscreason = $("#approvalreqreason").val();






		if (approver1 != "select") {
			$.ajax({
				type: "GET",
				url: "/Payoutprocess/tofprocess/saveApproverChecking",
				data: {
					"approver1": approver1, "approver2": approver2, "statehead": statehead, "dnp": dnp, "approvaldiscreason": approvaldiscreason, "policyno": policyno, "callid": callid
				},

				success: function(data) {
					//alert(data);
					$.confirm({
						title: 'Success',
						content: data,
						buttons: {
							OK: function() {



								document.getElementById('xyz').style.display = "none";


								return true;
							}
						}
					});
					return false;
				}

			});
		}
		return false;




	});






	var sname = $("#sourcepolicyholdername").val();
	var tname = $("#targetpolicyholdername").val();
var currentstatus = $("#status").val();


	$("input[name=namecheck]").click(function() {
		if ($(this).val() == "Name Mismatch") {
			$("#namemismatchdivshow").show();
			$("#nameMismatchReason").val("As per Source Name " + sname + " and as per Target Name " + tname + "Name Mismatch.");
		} else {
			$("#namemismatchdivshow").hide();
		}
	});


$("input[name=namecheck]").click(function() {
		if ((currentstatus != "APPROVAL CHECKING")  &&  ($(this).val() == "Name Match")) {
			$("#namematchdivshow").show();
		} else {
			$("#namematchdivshow").hide();
		}
	});



	$("input[name=btnadd]").click(function() {
		if ($(this).val() == "Yes") {
			$("#divadd").show();
			$("#discremark").focus();
		} else {
			$("#divadd").hide();
		}
	});


	$("input[name=btndlt]").click(function() {
		if ($(this).val() == "Yes") {
			$("#divadd2").show();
		} else {
			$("#divadd2").hide();
		}
	});
	
	
	
	$("input[name=noc]").click(function() {
		if ($(this).val() == "yes") {
			$("#nocyes").show();
		} else {
			$("#nocyes").hide();
		}
	});





	$("#Add").click(function() {
		//alert("hiiiiiiii");
		var discremark = $("#discremark").val();





		if (discremark == "") {
			$.confirm({
				title: 'Error!',
				content: "Fields Can't Be Empty!!!",
				buttons: {
					OK: function() {
						return true;
					}
				}
			});
			return false;
		}
		else {
			$.ajax({
				type: "GET",
				url: "/Payoutprocess/tofprocess/adddiscremark",
				data: {
					"discremark": discremark
				},

				success: function(data) {
					//alert(data);
					$.confirm({
						title: 'Success',
						content: data,
						buttons: {
							OK: function() {



								//document.getElementById('abc').style.display = "none";
								location.reload();

								return true;
							}
						}
					});
					return false;
				}

			});
		}
		return false;
	});



	$("#Delete").click(function() {
		//alert("hiiiiiiii");
		var dltdiscrepancymark = $("#dltdiscrepancymark").val();
		//  alert("originator2"+originator2);




		if (dltdiscrepancymark == "select") {
			$.confirm({
				title: 'Error!',
				content: "Fields Can't Be Empty!!!",
				buttons: {
					OK: function() {
						return true;
					}
				}
			});
			return false;
		}
		else {
			$.ajax({
				type: "GET",
				url: "/Payoutprocess/tofprocess/deletediscreamrk",
				data: {
					"dltdiscrepancymark": dltdiscrepancymark
				},

				success: function(data) {
					//alert(data);
					$.confirm({
						title: 'Success',
						content: data,
						buttons: {
							OK: function() {



								//document.getElementById('abc').style.display = "none";
								location.reload();

								return true;
							}
						}
					});
					return false;
				}

			});
		}
		return false;
	});




	


	//	var approverok = $("input[type='radio'][name='approvalcheck']:checked").val();
	//var approverreq = $("input[type='radio'][name='approvalcheck']:checked").val();



	//		if  (approverok == undefined) {
	//
	//		$.confirm({
	//			title: 'Error!',
	//			content: 'Please choose Approval Remark!!!',
	//			buttons: {
	//				OK: function() {
	//					return true;
	//				}
	//			}
	//		});
	//		return false;
	//
	//
	//	}


//$("#upload").click(function() {
//    document.getElementById("upload").disabled = true;
//     setTimeout(function () { document.getElementById("upload").disabled = false; }, 1000);
//});




	$("#save").click(function() {








	});

});



function div_show() {
	document.getElementById('xyz').style.display = "block";


	var subtype = $("#subtype").val();




	var callid = {};
	callid["callid"] = $("#callid").val();
	//alert("Nominee IFSC"+ifsc);
	$.ajax({
		type: "GET",
		dataType: 'json',
		url: "/Payoutprocess/tofprocess/getDipApprover",
		data: callid,
		catche: false,
		success: function(data) {

			for (var i = 0; i < data.length; i++) {
				var dnp = data[i].dnpApprover;


				if (subtype == 'Payout chq towards Renewal') {

					//	  $("#a1").show();
					//	  $("#stateheadapproval").show();


					$("#a").hide();


				}

				else if (dnp == '' || dnp == 'NULL') {
					$("#state").hide();
					$("#stateheadapproval").hide();
					$("#dnp").hide();
					$("#dnpapproval1").hide();


				}


				else if (dnp != '' || dnp != 'NULL') {

					$("#a2").hide();
					$("#approvaltwo").hide();
					$("#state").hide();
					$("#stateheadapproval").hide();
				}





			}
		},

		error: function(e) {
			e
		}

	});


}







function div_show1() {
	document.getElementById('pqr').style.display = "block";


	var subtype = $("#subtype").val();




	var callid = {};
	callid["callid"] = $("#callid").val();
	//alert("Nominee IFSC"+ifsc);
	$.ajax({
		type: "GET",
		dataType: 'json',
		url: "/Payoutprocess/tofprocess/getDipApprover",
		data: callid,
		catche: false,
		success: function(data) {

			for (var i = 0; i < data.length; i++) {
				var dnp = data[i].dnpApprover;


				if (subtype == 'Payout chq towards Renewal') {

					//	  $("#a1").show();
					//	  $("#stateheadapproval").show();


					$("#a").hide();


				}

				else if (dnp == '' || dnp == 'NULL') {
					$("#state").hide();
					$("#stateheadapproval").hide();
					$("#dnp").hide();
					$("#dnpapproval1").hide();


				}


				else if (dnp != '' || dnp != 'NULL') {

					$("#a2").hide();
					$("#approvaltwo").hide();
					$("#state").hide();
					$("#stateheadapproval").hide();
				}





			}
		},

		error: function(e) {
			e
		}

	});


}




function ongl() {

	var glcode = $("#glcode").val();
	var glcodrdropdown = $("#userselectedglcode").val();


	if ((glcode) != (glcodrdropdown)) {

		document.getElementById('glcode').type = 'text';



	}

}


function onchangedisc() {
	
	var disc =$("#discrepancydrop").val();
	
	if(disc == "Unclaim Amount" ){
		
		document.getElementById('myFirstDialog1').style.display = "block";
	
	}
	
	
	else if(disc == "SCWF" ){
		
		document.getElementById('myFirstDialog1').style.display = "block";
	
	}
	
	else if(disc == "Stale PRN Entry"){
		
		document.getElementById('myFirstDialog1').style.display = "block";
	
	}
	
	else if(disc == "Stop Payment"){
		
		document.getElementById('myFirstDialog2').style.display = "block";
	
	}
	else if(disc == "Payment Reversal"){
		
		document.getElementById('myFirstDialog2').style.display = "block";
	
	}
	
}




function check() {

	var approver1 = $("#approval1").val();
	var approver2 = $("#approvaltwo").val();
	var dnp = $("#dnpapproval1").val();

	var tiaaprover1 = $("#app1").val();
	var tiaaprover2 = $("#app2").val();
	var tidnpapp = $("#dnpapp").val();

	let txt1 = tiaaprover1.includes(approver1);

	//alert(txt1);

	let txt2 = tiaaprover2.includes(approver2);

	//alert(txt2);


	let txt3 = tidnpapp.includes(dnp);





	if (approver1 != "select" && (txt1 == false)) {

		$.confirm({
			title: 'Error!',
			content: 'Approver not available in list.Please Check!',
			buttons: {
				OK: function() {

					return true;

				}
			}
		});
		return false;

	}

	else if (approver2 != "select" && txt2 == false) {

		$.confirm({
			title: 'Error!',
			content: 'Approver not available in list.Please Check!',
			buttons: {
				OK: function() {

					return true;

				}
			}
		});
		return false;

	}


	else if (dnp != "select" && txt3 == false) {

		$.confirm({
			title: 'Error!',
			content: 'Approver not available in list.Please Check!',
			buttons: {
				OK: function() {
					return true;

				}
			}
		});
		return false;

	}

}










function div_hide() {
	document.getElementById('xyz').style.display = "none";


}

function div_hide1() {
	document.getElementById('pqr').style.display = "none";


}




function dialogbox_show() {
	document.getElementById('myFirstDialog').style.display = "block";
	// myFirstDialog.show(); 
}



function dialogbox_hide() {
	document.getElementById('show').style.display = "none";


}





function dialogbox1_hide() {
	document.getElementById('show1').style.display = "none";


}



function dialogbox2_hide() {
	document.getElementById('show2').style.display = "none";


}

