package com.prodata.Payoutprocess.Service.impl;

import java.math.BigInteger;
import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;
import java.util.List;

import javax.servlet.http.HttpSession;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.namedparam.MapSqlParameterSource;
import org.springframework.stereotype.Service;

import com.prodata.Payoutprocess.Service.ChequeUploadService;
import com.prodata.Payoutprocess.model.UserModel;
import com.prodata.Payoutprocess.repo.ChqueUploadRepo;

@Service
public class ChequeUploadServiceImpl implements ChequeUploadService {

	@Autowired
	JdbcTemplate jdbctemplate;

	@Autowired
	ChqueUploadRepo chequeUploadRepo;

	@Override
	public String insert_payoutContractLevel(List<MapSqlParameterSource> paramList, HttpSession s) {

		UserModel user = (UserModel) s.getAttribute("user");
		String username = user.getEmpid();

		Date date = Calendar.getInstance().getTime();
		DateFormat Formatter = new SimpleDateFormat("dd-MM-yyyy");
		String today = Formatter.format(date);

		jdbctemplate.update("truncate table [payout].[dbo].[payout contract level BO]");
		String sql = "insert into [payout].[dbo].[payout contract level BO](contractno,assigneeid,assigneename,clientnumber,policystatus,suspenseamount,custfullname,custindicator,dateofdeath,upl_date,upl_name) values "
				+ "(:contractno,:assigneId,:assigneName,:clientNumber,:policyStatus,:suspensAmt,:custFullName,:custIndicator,:dateOfDeath,'"
				+ today + "',('" + username + "'))";
		return chequeUploadRepo.insert_payoutContractLevel(sql, paramList);
	}

	@Override
	public void insert_payoutContractLevel(String contractno, String assigneId, String assigneName, String clientNumber,
			String policyStatus, Double suspensAmt, String custFullName, String custIndicator, BigInteger dateOfDeath,
			List<MapSqlParameterSource> paramList) {
		MapSqlParameterSource param = new MapSqlParameterSource();
		param.addValue("contractno", contractno);
		param.addValue("assigneId", assigneId);
		param.addValue("assigneName", assigneName);
		param.addValue("clientNumber", clientNumber);
		param.addValue("policyStatus", policyStatus);
		param.addValue("suspensAmt", suspensAmt);
		param.addValue("custFullName", custFullName);
		param.addValue("custIndicator", custIndicator);
		param.addValue("dateOfDeath", dateOfDeath);
		paramList.add(param);
	}

}
