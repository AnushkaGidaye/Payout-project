package com.prodata.Payoutprocess.Service.impl;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.prodata.Payoutprocess.Service.Cncbased_services;
import com.prodata.Payoutprocess.repo.Cncbased_repo;

@Service
public class Cncbased_impl implements Cncbased_services{

	@Autowired
	Cncbased_repo cncbasedrepo;

	@Override
	public String query() {
		return cncbasedrepo.query();
	}

	@Override
	public String mapquery() {
		return cncbasedrepo.mapquery();
	}

}
