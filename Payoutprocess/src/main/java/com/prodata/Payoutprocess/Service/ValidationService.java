package com.prodata.Payoutprocess.Service;

import java.util.List;

import com.prodata.Payoutprocess.model.Cheque;

public interface ValidationService {

	Cheque getpaymentmode(String paymentmode);

	Cheque getifsccode(String ifscCode);

	List<Cheque> listofnoc(String assignid);

	List<Cheque> listofbranchlocation(String location);
}
