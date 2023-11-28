$(document).ready(function(){
	
	$("#selectchoice").change(function(){
		

		var dropval=$("#selectchoice").val();
		
		if($("#selectchoice").val()=='Reprocess Export File'){
			
			$.ajax({    //controller vr use karto ahe mhnun ajax cha use kartat
			type:"GET",
			url:"/Payoutprocess/Reversal/ownership",
			data:dropval,
		    catche:false,
			success:function(data){
				var ownershipdetails="";
				$.each(data,function(key,value){
					ownershipdetails+="<option>"+value.ownership+"<option>"
					
				});
				
				$("#ownership option").remove();
				$("#ownership").append(ownershipdetails);
				
				//alert('insuc')
			},
			error:function(e){
				
			}
		})
		}
});


$("#ownershipBox").hide();
	
	$("#selectchoice").change(function() {

		
		if ($("#selectchoice").val() == 'Reprocess Export File') {

			$("#ownershipBox").show();


		}

		else {

			$("#ownershipBox").hide();

		}


	

	});

});