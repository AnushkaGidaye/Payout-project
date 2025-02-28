package com.prodata.Payoutprocess.Service;

import java.util.List;

import com.prodata.Payoutprocess.model.Cheque;
import com.prodata.Payoutprocess.model.SruModel;

public interface ValidationService {

	Cheque getpaymentmode(String paymentmode);

	Cheque getifsccode(String ifscCode);

	List<Cheque> listofnoc(String assignid);

	List<Cheque> listofbranchlocation(String location);

	List<SruModel> SplitBranchLocation(String location);
	
	Cheque getchequeType(String chequeType);

}
