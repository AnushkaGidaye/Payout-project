package com.prodata.Payoutprocess.Service.impl;

import java.util.List;

import javax.servlet.http.HttpSession;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.namedparam.MapSqlParameterSource;
import org.springframework.stereotype.Service;

import com.prodata.Payoutprocess.Service.ReversalReprocessService;
import com.prodata.Payoutprocess.model.UserModel;
import com.prodata.Payoutprocess.repo.ReprocessReversalRepo;

@Service
public class ReversalReprocessUploadServiceImpl implements ReversalReprocessService {

	@Autowired
	ReprocessReversalRepo reprocessReversalRepo;
	
	@Autowired
	JdbcTemplate jdbctemplate;
	
	@Override
	public String insertReprocessReversalUploadFile(List<MapSqlParameterSource> paramList, HttpSession s) {
		UserModel user = (UserModel) s.getAttribute("user");
		String username = user.getEmpid();

		jdbctemplate.update("truncate table [payout].[dbo].[ReprocessUploadFile]");
		String sql = "insert into [payout].[dbo].[ReprocessUploadFile] ([OldPRNNo],[PolicyNo],[NewPRN],[PrnAuthDate],[ReprocessPendingReason],[FinalReprocesStatus],[upl_date],[upl_name]) values (:oldPrnNO,:policyNo,:NewPRN,:pRNAuthDate,:reprocessPendingReason,:finalReprocessStatus,(SELECT CAST( GETDATE() AS Date )),('"
				+ username + "'))";
		return reprocessReversalRepo.insertReprocessReversal(sql, paramList);

	}

	@Override
	public void insertReprocessReversalUploadFile(String oldPrnNO, String policyNo, String NewPRN, String pRNAuthDate,
			String reprocessPendingReason, String finalReprocessStatus, List<MapSqlParameterSource> paramList) {
		MapSqlParameterSource param = new MapSqlParameterSource();
		param.addValue("oldPrnNO", oldPrnNO);
		param.addValue("policyNo", policyNo);
		param.addValue("NewPRN", NewPRN);
		param.addValue("pRNAuthDate", pRNAuthDate);
		param.addValue("reprocessPendingReason", reprocessPendingReason);
		param.addValue("finalReprocessStatus", finalReprocessStatus);
		paramList.add(param);
	}
	// ================================================================================================================================================================================================


}
