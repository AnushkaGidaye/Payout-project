package com.prodata.Payoutprocess.Service.impl;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.prodata.Payoutprocess.Service.ValidationService;
import com.prodata.Payoutprocess.model.Cheque;
import com.prodata.Payoutprocess.model.SruModel;
import com.prodata.Payoutprocess.repo.ValidationRepo;

@Service
public class ValidationServiceImpl implements ValidationService {

	@Autowired
	ValidationRepo validationrepo;

	@Override
	public Cheque getpaymentmode(String paymentmode) {
		return validationrepo.getpaymentmode(paymentmode);
	}

	@Override
	public Cheque getifsccode(String ifscCode) {
		return validationrepo.getifsccode(ifscCode);
	}

	@Override
	public List<Cheque> listofnoc(String assignid) {
		return validationrepo.listofnoc(assignid);
	}

	@Override
	public List<Cheque> listofbranchlocation(String location) {
		return validationrepo.listofbranchlocation(location);
	}

	@Override
	public List<SruModel> SplitBranchLocation(String location) {
		return validationrepo.SplitBranchLocation(location);
	}

	@Override
	public Cheque getchequeType(String chequeType) {
		return validationrepo.getChequeType(chequeType);
	}

}
