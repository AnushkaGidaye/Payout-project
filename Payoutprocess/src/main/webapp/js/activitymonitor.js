$(document).ready(function() {

 
$("#PannelHide").click(function() {
    $("#fileListHide").toggle();
});

	function updateProgress(inputId, progressBarId, widgetNumbersId) {
		var value = $("#" + inputId).val()?.trim();
		var randomValues = [10, 20, 30];
		var finalValue = (value && value !== "") ? 100 : randomValues[Math.floor(Math.random() * randomValues.length)];

		$("#" + progressBarId).css("width", finalValue + "%").attr("aria-valuenow", finalValue);
		$("#" + widgetNumbersId).text(finalValue + "%");
	}

	updateProgress("CLientMergerOk", "progress-bar-client-merger", "widget-numbers-client-merger");
	updateProgress("checkRegisterOk", "progress-bar-register", "widget-numbers-register");
	updateProgress("checkCoiMisOk", "progress-bar-coi-mis", "widget-numbers-coi-mis");
	updateProgress("checkReconOk", "progress-bar-recon", "widget-numbers-recon");
});


	

