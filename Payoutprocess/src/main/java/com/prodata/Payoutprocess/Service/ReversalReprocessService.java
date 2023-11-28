package com.prodata.Payoutprocess.Service;

import java.util.List;

import javax.servlet.http.HttpSession;

import org.springframework.jdbc.core.namedparam.MapSqlParameterSource;
import org.springframework.stereotype.Service;

@Service
public interface ReversalReprocessService {
	public String insertReprocessReversalUploadFile(List<MapSqlParameterSource> paramList, HttpSession s);

	public void insertReprocessReversalUploadFile(String oldPrnNO, String policyNo, String NewPRN, String pRNAuthDate,
			String reprocessPendingReason, String finalReprocessStatus, 
			List<MapSqlParameterSource> list);

}
