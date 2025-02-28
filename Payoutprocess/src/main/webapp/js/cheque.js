




$("#selectchoice").change(function() {
		if ($("#selectchoice").val()=='yes') {
			$("#lablediscripancy").show();
			$("#discripancytag").show();
			$("#othersreason").show();
			$("#others").show();
			$("#trlocation").show();
			$("#trgrpname").show();
			$("#trsubgrp").show();
			$("#trassignee").show();
			document.getElementById("statusCase").value = "Discrepancy";
		
		} 
		else if ($('#selectchoice').val() == 'no') {
			
			$("#lablediscripancy").hide();
			$("#discripancytag").hide();
			$("#othersreason").hide();
			$("#others").hide();
			$("#trlocation").hide();
			$("#trgrpname").hide();
			$("#trsubgrp").hide();
			$("#trassignee").hide();
			document.getElementById("statusCase").value = "Process";
			
		}

	});