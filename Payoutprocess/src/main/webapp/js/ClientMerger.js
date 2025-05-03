$(document).ready(function() {



	$("#disbtn").hide();
	


       $("#dropdownfiles").change(function() {

		var selectedValue = $("#dropdownfiles").val();

		if (selectedValue == 'ClientMergerDisbursalSpoolFile') {
			$("#choose, #uplreport").hide();
			$("#disbtn").show();
			

			
		}else {
			
			$("#choose, #uplreport").show();
			$("#disbtn").hide();
		}
		
		});


});
		
