function status() {

	var Str = {};
	Str["accNO"] = $("#accNO").val();
	$
			.ajax({
				type : "GET",
				dataType : 'json',
				url : "/Payoutprocess/reOneAuthentication/getstatus",
				data : Str,
				catche : false,
				success : function(data) {
					var table = $("#statustable tbody");
					$("#statustable tbody").empty();
					table
							.append('<tr><td><b>Policy No</b></td><td><b>Beneficiary Name</b></td><td><b>Ifsc Code</b></td><td><b>Payment Reason</b></td><td><b>Remarks</b></td></tr>');
					for (var i = 0; i < data.length; i++) {
						table
								.append('<tr><td><input size=20 readonly type="text"  name="policyNo" id="policyNo'
										+ i
										+ '" value="'
										+ data[i].policyNo
										+ '"/></td><td><input size=20 readonly type="text"  name="beneName" id="beneName'
										+ i
										+ '" value="'
										+ data[i].bankBeneName
										+ '"/></td><td><input size=20 readonly type="text" name="ifscCode" id="ifscCode'
										+ i
										+ '" value="'
										+ data[i].ifscCode
										+ '"/></td><td><input size=50 type="text" name="paymentReason" id="paymentReason'
										+ i
										+ '" value="'
										+ data[i].paymentReason
										+ '"/></td><td><input size=50 type="text" name="remarks" id="remarks'
										+ i
										+ '" value="'
										+ data[i].remarks
										+ '"/></td></tr>');
					}

				},
				error : function(e) {
					e
				}
			});
}