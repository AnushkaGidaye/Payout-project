$(document).ready(function() {



	$("#COIBaseFile").hide();
	$("#EpmCallLogFile").hide();
	$("#SamplingStatusConso").hide();
 	$("#RegisterTOF").hide();
	$("#RegisterYesData").hide();
	

	$("#dropdownfiles")
		.change(
			function() {

				var selectedValue = $(
					"#dropdownfiles").val();

				if (selectedValue == 'COI Base File') {
					$("#choose").hide();
					$("#executebtn").hide();
					$("#uplreport").hide(); 
					$("#EpmCallLogFile").hide();
					$("#SamplingStatusConso").hide();
					$("#RegisterTOF").hide();
 
					$("#COIBaseFile").show();
					}
					
				else if (selectedValue == 'EPM CALL LOG File') {
					$("#choose").hide();
					$("#executebtn").hide();
					$("#uplreport").hide(); 
					
					$("#COIBaseFile").hide();
					$("#SamplingStatusConso").hide();
					$("#RegisterTOF").hide();
  					$("#EpmCallLogFile").show();
					}
					
							
				else if (selectedValue == 'Sampling Status Conso') {
					$("#choose").hide();
					$("#executebtn").hide();
					$("#uplreport").hide(); 
					$("#EpmCallLogFile").hide();
					$("#COIBaseFile").hide();
					$("#RegisterTOF").hide();
 					$("#SamplingStatusConso").show();
					}
							
				else if (selectedValue == 'TOF') {
					$("#choose").hide();
					$("#executebtn").hide();
					$("#uplreport").hide();
					
					$("#COIBaseFile").hide();
					$("#SamplingStatusConso").hide();
					$("#EpmCallLogFile").hide();
  					$("#RegisterTOF").show();
					}
					else if (selectedValue == 'Register MIS') {
					$("#choose").hide();
					$("#executebtn").hide();
					$("#uplreport").hide();
					
					$("#COIBaseFile").hide();
					$("#SamplingStatusConso").hide();
					$("#EpmCallLogFile").hide();
  					$("#RegisterYesData").show();
					$("#RegisterTOF").hide();
	
	
					}
					else if (selectedValue != 'COI Base File' || selectedValue != 'EPM CALL LOG File' || selectedValue != 'Sampling Status Conso' || selectedValue != 'TOF' || selectedValue != 'Register MIS' ) {
					$("#choose").show();
					$("#executebtn").show();
					$("#uplreport").show(); 
					$("#COIBaseFile").hide();
					$("#SamplingStatusConso").hide();
					$("#EpmCallLogFile").hide();
					$("#RegisterTOF").hide();
					$("#RegisterYesData").hide();
					
					}

			});

});

