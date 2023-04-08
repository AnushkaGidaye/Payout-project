package com.prodata.Payoutprocess.Service.impl;

import java.util.List;

import javax.servlet.http.HttpSession;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.namedparam.MapSqlParameterSource;
import org.springframework.stereotype.Service;

import com.prodata.Payoutprocess.Service.BoUploadService;
import com.prodata.Payoutprocess.model.UserModel;
import com.prodata.Payoutprocess.repo.BoUploadRepo;

@Service
public class BoUploadServiceImpl implements BoUploadService {

	@Autowired
	BoUploadRepo Bouplrepo;

	@Autowired
	JdbcTemplate jdbctemplate;

	@Override
	public String insertpayoutcontract(List<MapSqlParameterSource> paramList, HttpSession s) {

		UserModel user = (UserModel) s.getAttribute("user");
		String username = user.getEmpid();

		jdbctemplate.update("truncate table [payout].[dbo].[payout contract level BO]");
		String sql = "insert into [payout].[dbo].[payout contract level BO] ([contractno],[assigneeid],[assigneename],[clientnumber],[policystatus],[suspenseamount],[custfullname],[custindicator],[dateofdeath],[upl_date],[upl_name]) values (:contractno,:assigneeid,:assigneename,:clientnumber,:policystatus,:suspenseamount,:custfullname,:custindicator,:dateofdeath,(SELECT CAST( GETDATE() AS Date )),('"
				+ username + "'))";
		return Bouplrepo.insertpayoutcontract(sql, paramList);
	}

	@Override
	public void insertpayoutcontract(String contractno, String assigneeid, String assigneename, String clientnumber,
			String policystatus, Double suspenseamount, String custfullname, String custindicator, Double dateofdeath,
			List<MapSqlParameterSource> paramList) {
		MapSqlParameterSource param = new MapSqlParameterSource();
		param.addValue("contractno", contractno);
		param.addValue("assigneeid", assigneeid);
		param.addValue("assigneename", assigneename);
		param.addValue("clientnumber", clientnumber);
		param.addValue("policystatus", policystatus);
		param.addValue("suspenseamount", suspenseamount);
		param.addValue("custfullname", custfullname);
		param.addValue("custindicator", custindicator);
		param.addValue("dateofdeath", dateofdeath);
		paramList.add(param);
	}

	// ================================================================================================================================================================================================

	@Override
	public String insertprnreqiure(List<MapSqlParameterSource> paramList, HttpSession s) {

		UserModel user = (UserModel) s.getAttribute("user");
		String username = user.getEmpid();

		jdbctemplate.update("truncate table [payout].[dbo].[prn_reqiure]");
		String sql = "insert into [payout].[dbo].[prn_reqiure] ([contractnumber],[sacscode],[sacstype],[paytype],[prn],[paymentdate],[origamount],[procind],[paymentreason],[upl_date],[upl_name]) values (:contractnumber,:sacscode,:sacstype,:paytype,:prn,:paymentdate,:origamount,:procind,:paymentreason,(SELECT CAST( GETDATE() AS Date )),('"
				+ username + "'))";
		return Bouplrepo.insertpayoutcontract(sql, paramList);
	}

	@Override
	public void insertprnreqiure(String contractnumber, String sacscode, String sacstype, String paytype, String prn,
			String paymentdate, Double origamount, String procind, String paymentreason,
			List<MapSqlParameterSource> paramList) {
		MapSqlParameterSource param = new MapSqlParameterSource();
		param.addValue("contractnumber", contractnumber);
		param.addValue("sacscode", sacscode);
		param.addValue("sacstype", sacstype);
		param.addValue("paytype", paytype);
		param.addValue("prn", prn);
		param.addValue("paymentdate", paymentdate);
		param.addValue("origamount", origamount);
		param.addValue("procind", procind);
		param.addValue("paymentreason", paymentreason);
		paramList.add(param);
	}

	// ================================================================================================================================================================================================

	@Override
	public String insertscwf(List<MapSqlParameterSource> paramList, HttpSession s) {

		UserModel user = (UserModel) s.getAttribute("user");
		String username = user.getEmpid();

		jdbctemplate.update("truncate table [payout].[dbo].[scwf]");
		String sql = "insert into [payout].[dbo].[scwf]([chdrnum],[batctrcde],[tranno],[transactiondate],[ptrneff],[upl_date],[upl_name]) values (:chdrnum,:batctrcde,:tranno,:transactiondate,:ptrneff,(SELECT CAST( GETDATE() AS Date )),('"
				+ username + "'))";
		return Bouplrepo.insertpayoutcontract(sql, paramList);
	}

	@Override
	public void insertscwf(String chdrnum, String batctrcde, Double tranno, Double transactiondate, Double ptrneff,
			List<MapSqlParameterSource> paramList) {
		MapSqlParameterSource param = new MapSqlParameterSource();
		param.addValue("chdrnum", chdrnum);
		param.addValue("batctrcde", batctrcde);
		param.addValue("tranno", tranno);
		param.addValue("transactiondate", transactiondate);
		param.addValue("ptrneff", ptrneff);
		paramList.add(param);
	}

	// ================================================================================================================================================================================================

	@Override
	public String insertunclaimboscreencapture(List<MapSqlParameterSource> paramList, HttpSession s) {

		UserModel user = (UserModel) s.getAttribute("user");
		String username = user.getEmpid();

		jdbctemplate.update("truncate table [payout].[dbo].[unclaimboscreen]");
		String sql = "insert into [payout].[dbo].[unclaimboscreen]([ContractNumber],[TransactionNumber],[ProductCode],[PolicyStatus],[CustomerIndicator],[OrigAmtRevised],[Sacstyp],[Sacscode],[CurrentValue],[NriIndicator],[Category],[EffectiveDateD],[upl_date],[upl_name]) values (:contractnumber,:transactionnumber,:productcode,:policystatus,:customerindicator,:origamtrevised,:sacstyp,:sacscode,:currentvalue,:nriindicator,:category,:effectivedated,(SELECT CAST( GETDATE() AS Date )),('"
				+ username + "'))";
		return Bouplrepo.insertpayoutcontract(sql, paramList);
	}

	@Override
	public void insertunclaimboscreencapture(String contractnumber, Double transactionnumber, String productcode,
			String policystatus, String customerindicator, Double origamtrevised, String sacstyp, String sacscode,
			Double currentvalue, String nriindicator, String category, Double effectivedated,
			List<MapSqlParameterSource> paramList) {
		MapSqlParameterSource param = new MapSqlParameterSource();
		param.addValue("contractnumber", contractnumber);
		param.addValue("transactionnumber", transactionnumber);
		param.addValue("productcode", productcode);
		param.addValue("policystatus", policystatus);
		param.addValue("customerindicator", customerindicator);
		param.addValue("origamtrevised", origamtrevised);
		param.addValue("sacstyp", sacstyp);
		param.addValue("sacscode", sacscode);
		param.addValue("currentvalue", currentvalue);
		param.addValue("nriindicator", nriindicator);
		param.addValue("category", category);
		param.addValue("effectivedated", effectivedated);
		paramList.add(param);
	}

}
