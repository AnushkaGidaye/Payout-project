package com.prodata.Payoutprocess.Service.impl;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.prodata.Payoutprocess.Service.CncFileService;
import com.prodata.Payoutprocess.repo.CncFileRepo;

@Service
public class CncFileServiceImpl implements CncFileService {

	@Autowired
	CncFileRepo cncbasedrepo;

	@Override
	public String query() {
		return cncbasedrepo.query();
	}

	@Override
	public String mapquery() {
		return cncbasedrepo.mapquery();
	}

}
