package com.prodata.Payoutprocess.repo;

import java.util.List;

import org.springframework.stereotype.Component;

import com.prodata.Payoutprocess.model.BranchModel;
import com.prodata.Payoutprocess.model.FreelookModel;
import com.prodata.Payoutprocess.model.NbrModel;

@Component
public interface branchRepo {


	List<String> fetchFileName();

	List<String> exportFetchFileName();

	List<BranchModel> BranchExportReport(String startdate, String enddate);

	boolean exeQuery();

}
