package com.prodata.Payoutprocess.Service;

import java.math.BigInteger;
import java.util.List;

import javax.servlet.http.HttpSession;

import org.springframework.jdbc.core.namedparam.MapSqlParameterSource;

public interface ChequeUploadService {

	public String insert_payoutContractLevel(List<MapSqlParameterSource> paramList, HttpSession s);

	public void insert_payoutContractLevel(String contractno, String assigneId, String assigneName, String clientNumber,
			String policyStatus, Double suspensAmt, String custFullName, String custIndicator, BigInteger dateOfDeath,
			List<MapSqlParameterSource> list);

}
