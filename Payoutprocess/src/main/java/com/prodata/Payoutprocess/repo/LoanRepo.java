package com.prodata.Payoutprocess.repo;

import java.util.List;

import org.springframework.jdbc.core.namedparam.MapSqlParameterSource;
import org.springframework.stereotype.Service;

import com.prodata.Payoutprocess.model.ChequeReprocessingModel;
import com.prodata.Payoutprocess.model.LoanReprocessingModel;

@Service
public interface LoanRepo {
	
	public String insertLoansparrcAssignment(String query, List<MapSqlParameterSource> params);

	public String insertLoanContractBo(String query, List<MapSqlParameterSource> params);

	List<String> LoanfetchFileName();
	
	List<String> fetchdiscripancytag();
	
	String updateOneRupee(LoanReprocessingModel loande);
	
	String saveDis(LoanReprocessingModel loande);


	
	
}
