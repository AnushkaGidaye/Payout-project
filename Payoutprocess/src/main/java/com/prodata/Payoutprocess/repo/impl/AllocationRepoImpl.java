package com.prodata.Payoutprocess.repo.impl;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

import com.prodata.Payoutprocess.model.UserModel;
import com.prodata.Payoutprocess.repo.AllocationRepo;

@Repository
public class AllocationRepoImpl implements AllocationRepo {

	@Autowired
	private JdbcTemplate JdbcTemplate;

	@Override
	public int assignTask(String employee, String assignee, int task) {

		int al = JdbcTemplate.update("update LoanMasterFile set assignTo=? where policyno in(select top " + task
				+ " policyno from LoanMasterFile where assignTo=? and dataEntryflag is null) and dataEntryflag is null", assignee, employee);
		//JdbcTemplate.update("update a set a.assignTo=b.[emp id] from [payout].[dbo].[LoanMasterFile] a,[payout].[dbo].[tbl_user] b where a.assignTo=b.username and a.dataEntryflag is null");
		//System.out.println(al);
		return al;
	}

	@Override
	public int chequeAssignTask(String employee, String assignee, int task) {
		int  assign=JdbcTemplate.update("update [payout].[dbo].[cheque_reprocessing_revalidation] set assignTo=? where policyno in (select top " + task
				+ " policyno from [payout].[dbo].[cheque_reprocessing_revalidation] where assignTo=? and DataEntryFlag is null) and DataEntryFlag is null",assignee,employee);
			//System.out.println(assign);
         return assign;
		
	}

//	@Override
//	public String UserMap(UserModel user) {
//
//		String query = "select [emp id],username from tbl_user";
//		return query;
//	}

}
