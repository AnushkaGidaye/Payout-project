$(document).ready(function() {

	$("#search").click(function() {
		
		var policyData = {};
		policyData["policyNo"] = $("#AnnuitySearch").val();
		policyData["status"] = $("#status").val();

		$.ajax({
			type : "GET",
			url : "/Payoutprocess/annuity/Search",
			cache : false,
			data : policyData,
			success : function(data) {
		
				$("#policyNo").val(data.policyNo);
				$("#applicationNo").val(data.applicationNo);
				$("#deuDate").val(data.deuDate);
				$("#deathDate").val(data.deathDate);
				$("#mandateRefNo").val(data.mandateRefNo);
				$("#paymentMode").val(data.paymentMode);
				$("#clientNumber").val(data.clientNumber);
				$("#callDesc").val(data.callDesc);
				$("#accountnumber").val(data.accNumber);
				$("#Vaccountnumber").val(data.accNumber);
				$("#ifscCode").val(data.ifscCode);
				$("#mmicrCode").val(data.micrcode);
				$("#mergeifsc").val(data.mergeifsc);
				$("#bankname").val(data.bankname);
				$("#nmcode").val(data.nmcode);
				$("#branchname").val(data.branchname);
				$("#onersname").val(data.onersname);
				$("#onersaccno").val(data.onersaccno);
				$("#onersifsc").val(data.onersifsc);
				$("#bankStatus").val(data.bankStatus);
				$("#bankRemark").val(data.bankRemarks);
				$("#customername").val(data.customername);

			}

		});

	});
 	
		   $("#cheqdisbtn").hide();
	   $("#dropdownfiles").change(function() {

		var selectedValue = $("#dropdownfiles").val();
		if(selectedValue=='CHQ NAME CHKEICNG Status'){
			$("#choose, #upload").hide();
			 $("#cheqdisbtn").show();
			}
			else{
				$("#choose, #upload").show();
				$("#cheqdisbtn").hide();
			}

	});

});


	