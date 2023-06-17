$(document).ready(function() {

	$(".datepicker1").datepicker({
		dateFormat : 'yy-mm-dd'
	});
	
	$(".datepicker2").datepicker({
		dateFormat : 'dd-mm-yy'
	});

	var start_date = $("#date").val();

});