package com.prodata.Payoutprocess.Service;

import java.util.List;

import javax.servlet.http.HttpSession;

import org.springframework.jdbc.core.namedparam.MapSqlParameterSource;
import org.springframework.stereotype.Service;

@Service
public interface BoUploadService {
	
	public String insertpayoutcontract(List<MapSqlParameterSource> paramList, HttpSession s);

	public void insertpayoutcontract(String contractno, String assigneeid, String assigneename, String clientnumber,
			String policystatus, Double suspenseamount, String custfullname, String custindicator, Double dateofdeath,
			List<MapSqlParameterSource> list);

	// ========================================================================================================================

	public String insertprnreqiure(List<MapSqlParameterSource> paramList, HttpSession s);

	public void insertprnreqiure(String contractnumber, String sacscode, String sacstype, String paytype, String prn,
			String paymentdate, Double origamount, String procind, String paymentreason,
			List<MapSqlParameterSource> list);

	// ========================================================================================================================

	public String insertscwf(List<MapSqlParameterSource> paramList, HttpSession s);

	public void insertscwf(String chdrnum, String batctrcde, Double tranno, Double transactiondate, Double ptrneff,
			List<MapSqlParameterSource> list);

	// ========================================================================================================================

	public String insertunclaimboscreencapture(List<MapSqlParameterSource> paramList, HttpSession s);

	public void insertunclaimboscreencapture(String contractnumber, Double transactionnumber, String productcode,
			String policystatus, String customerindicator, Double origamtrevised, String sacstyp, String sacscode,
			Double currentvalue, String nriindicator, String category, Double effectivedated,
			List<MapSqlParameterSource> list);


}
