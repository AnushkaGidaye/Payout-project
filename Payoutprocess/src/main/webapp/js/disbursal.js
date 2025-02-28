$(document).ready(function() {

	$("#datediv").hide();
	$("#daterev").hide();
	$("#selectchoice").change(function() {

		
		if ($("#selectchoice").val() == 'IBANK') {

			$("#datediv").show();


		}

		else {

			$("#datediv").hide();

		}


		if ($('#selectchoice').val() == 'BARE' || $('#selectchoice').val() == 'EXSampling') {

			$("#daterev").show();


		}

		else {

			$("#daterev").hide();

		}

	});

});



