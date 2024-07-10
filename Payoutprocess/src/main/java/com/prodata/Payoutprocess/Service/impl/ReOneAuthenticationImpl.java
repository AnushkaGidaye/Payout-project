package com.prodata.Payoutprocess.Service.impl;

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

import com.prodata.Payoutprocess.Service.ReOneAuthenticationService;
import com.prodata.Payoutprocess.model.ReOneAuthenticationExport;
import com.prodata.Payoutprocess.model.ReOneCount;
import com.prodata.Payoutprocess.model.ReOneRejectCaseExport;
import com.prodata.Payoutprocess.model.ReOneStatus;
import com.prodata.Payoutprocess.model.UserModel;
import com.prodata.Payoutprocess.repo.ReOneAuthenticationRepo;

@Service
public class ReOneAuthenticationImpl implements ReOneAuthenticationService {

	@Autowired
	ReOneAuthenticationRepo reOneAuthentication;

	@Autowired
	JdbcTemplate jdbctemplate;

	public static boolean isAlpha(String s) {
		return s != null && s.matches("^[a-zA-Z]*$");
	}

	@Override
	public void insertOneRsFile(List<MapSqlParameterSource> paramList, HttpSession s) {

		try {

			UserModel user = (UserModel) s.getAttribute("user");
			String username = user.getEmpid();

			Date date = Calendar.getInstance().getTime();
			DateFormat Formatter = new SimpleDateFormat("dd-MM-yyyy");
			String today = Formatter.format(date);

			String sql = "insert into [payout].[dbo].[oneRsAuthentication]([policyNo],[beneName],[beneAccNo],[ifscCode],[addRefNo],[paymentReason],[upl_date],[upl_name],remark,accNoDigit) values(:policyNo,:beneName,:beneAccNo,:ifscCode,:clientNo,:paymentReason,'"
					+ today + "',('" + username + "'),:remark,:accNoDigit)";

			reOneAuthentication.insertOneRsFile(sql, paramList);

		} catch (Exception e) {

			e.printStackTrace();

		}

	}

	@Override
	public void insertOneRsFile(String policyNo, String beneName, String beneAccNo, String ifscCode, String clientNo,
			String paymentReason, List<MapSqlParameterSource> paramList) {

		String regex = "[0-9]+";
		String remark;

		if (isAlpha(ifscCode.substring(0, 4)) == true) {
			//System.out.println("valid");
		}

		MapSqlParameterSource param = new MapSqlParameterSource();
		param.addValue("policyNo", policyNo);
		param.addValue("beneName", beneName);
		param.addValue("beneAccNo", beneAccNo);
		param.addValue("ifscCode", ifscCode);
		param.addValue("clientNo", clientNo);
		param.addValue("paymentReason", paymentReason);
		param.addValue("accNoDigit", beneAccNo.substring(0, 4));
		remark = Character.isDigit(ifscCode.charAt(0)) ? "Invalid Ifsc Code" : null;
		param.addValue("remark", remark);
		if (remark == null) {
			remark = beneAccNo.matches(regex) ? null : "Invalid Account Number";
			param.addValue("remark", remark);
		}
		paramList.add(param);
	}

	@Override
	public String exeQueryForOneRs(HttpSession s) {

		Date date = Calendar.getInstance().getTime();
		DateFormat Formatter = new SimpleDateFormat("dd-MM-yyyy");
		String today = Formatter.format(date);

		UserModel user = (UserModel) s.getAttribute("user");
		String username = user.getEmpid();

		jdbctemplate.update(
				"update [payout].[dbo].[oneRsAuthentication]  set [policyNo]= (RIGHT('00000000'+CAST(ISNULL([policyNo],0) AS VARCHAR),8))");
		jdbctemplate.update(
				"update [payout].[dbo].[oneRsAuthentication]  set [addRefNo]= (RIGHT('00000000'+CAST(ISNULL([addRefNo],0) AS VARCHAR),8))");
		jdbctemplate.update(
				"update [payout].[dbo].[oneRsAuthentication] set ifscCode = CONCAT('ICIC000',accNoDigit) where ifscCode like 'ICIC000%'");
		jdbctemplate.update(
				"update [payout].[dbo].[oneRsAuthentication] set ifscCode = CONCAT('ICIC000',accNoDigit) where ifscCode = '000229000'");
		jdbctemplate.update(
				"update a set a.ifscCode=b.newifsc FROM [payout].[dbo].[oneRsAuthentication] a,[payout].[dbo].[mergeifsc_nm_bankname] b  where a.ifscCode=b.oldifsc");
		jdbctemplate.update(
				"update [payout].[dbo].[oneRsAuthentication] set [lenAcc] = LEN([beneAccNo]) where [lenAcc] is NULL");
		jdbctemplate.update(
				"update [payout].[dbo].[oneRsAuthentication] set [lenIfsc] = LEN([ifscCode]) where [lenIfsc] is NULL");
		jdbctemplate.update(
				"update [payout].[dbo].[oneRsAuthentication] set [remark] = 'Invalid Account Number' where ifscCode like 'ICIC%' and [lenAcc] <> 12");
		jdbctemplate.update(
				"update [payout].[dbo].[oneRsAuthentication] set [remark] = 'Invalid Account Number' where [lenAcc] > 18");
		jdbctemplate.update(
				"update [payout].[dbo].[oneRsAuthentication] set [remark] = 'Invalid Account Number' where [lenAcc] <= 5");
		jdbctemplate.update(
				"update [payout].[dbo].[oneRsAuthentication] set [remark] = 'Invalid Ifsc Code' where [lenIfsc] <> 11");
		jdbctemplate.update(
				"update [payout].[dbo].[oneRsAuthentication] set [paymentReason] = CONCAT([paymentReason],'_','Prodata','_','"
						+ today + "') where flag is NULL");
		jdbctemplate.update(
				"update [payout].[dbo].[oneRsAuthentication] set [beneAccNo] = replace(replace(replace(replace(replace(replace(replace(replace(replace(replace(replace(replace(replace(replace(replace(replace(replace(replace(replace(replace(replace(replace(replace(replace(replace(replace(replace([beneAccNo], '!', ''), '@', ''), '#', ''), '$', ''), '%', ''), '^', '') , '&', ''),'*', ''), '(', ''), ')', ''), '.', ''), ',', ''), '/', ''), '?', ''), ':', ''), ';', ''), ':', '') , '-', ''), '+', ''),'=', ''), '{', ''), '}', ''), '.....', ''), '..', ''), '...', ''), '....', ''), '&amp', '') where [beneAccNo] is NOT NULL");
		jdbctemplate.update(
				"update [payout].[dbo].[oneRsAuthentication] set [beneName] = replace(replace(replace(replace(replace(replace(replace(replace(replace(replace(replace(replace(replace(replace(replace(replace(replace(replace(replace(replace(replace(replace(replace(replace(replace(replace(replace([beneName], '!', ''), '@', ''), '#', ''), '$', ''), '%', ''), '^', '') , '&', ''),'*', ''), '(', ''), ')', ''), '.', ''), ',', ''), '/', ''), '?', ''), ':', ''), ';', ''), ':', '') , '-', ''), '+', ''),'=', ''), '{', ''), '}', ''), '.....', ''), '..', ''), '...', ''), '....', ''), '&amp', '') where [beneName] is NOT NULL");

		List<String> usernameList = jdbctemplate.queryForList("select distinct(empId) from [payout].[dbo].[oneRsCount]",
				String.class);

		if (!usernameList.contains(username)) {
			jdbctemplate.update("insert into [payout].[dbo].[oneRsCount] (empId) values ('" + username + "')");
			jdbctemplate.update(
					"update [payout].[dbo].[oneRsCount] set sucessCount = (select count(*) from [payout].[dbo].[oneRsAuthentication] where [remark] is NULL and upl_name='"
							+ username + "' and exportFlag is NULL) where empId='" + username + "'");
			jdbctemplate.update(
					"update [payout].[dbo].[oneRsCount] set rejectCount = (select count(*) from [payout].[dbo].[oneRsAuthentication] where [remark] is NOT NULL and upl_name='"
							+ username + "' and exportFlag is NULL) where empId='" + username + "'");
			jdbctemplate.update(
					"update [payout].[dbo].[oneRsCount] set total = (select count(*) from [payout].[dbo].[oneRsAuthentication] where upl_name = '"
							+ username + "' and exportFlag is NULL) where empId='" + username + "'");

		} else {

			jdbctemplate.update(
					"update [payout].[dbo].[oneRsCount] set sucessCount = (select count(*) from [payout].[dbo].[oneRsAuthentication] where [remark] is NULL and upl_name='"
							+ username + "' and exportFlag is NULL) where empId='" + username + "'");
			jdbctemplate.update(
					"update [payout].[dbo].[oneRsCount] set rejectCount = (select count(*) from [payout].[dbo].[oneRsAuthentication] where [remark] is NOT NULL and upl_name='"
							+ username + "' and exportFlag is NULL) where empId='" + username + "'");
			jdbctemplate.update(
					"update [payout].[dbo].[oneRsCount] set total = (select count(*) from [payout].[dbo].[oneRsAuthentication] where upl_name = '"
							+ username + "' and exportFlag is NULL) where empId='" + username + "'");

		}

		jdbctemplate.update("update [payout].[dbo].[oneRsAuthentication] set flag = 'Y' where flag is NULL");

		return null;
	}

	@Override
	public List<ReOneAuthenticationExport> exportReOne(String startDate, String endDate) {
		return reOneAuthentication.exportReOne(startDate, endDate);
	}

	@Override
	public List<ReOneRejectCaseExport> discripancyReport(String startDate, String endDate) {
		return reOneAuthentication.discripancyReport(startDate, endDate);
	}

	@Override
	public List<ReOneStatus> fetchData(String policyNo, String accNo, String status, String startDate, String endDtae) {
		return reOneAuthentication.fetchData(policyNo, accNo, status, startDate, endDtae);
	}

	@Override
	public List<ReOneCount> oneRsCount() {
		return reOneAuthentication.oneRsCount();
	}

	@Override
	public List<ReOneStatus> fetchDeatils(String accNo) {
		return reOneAuthentication.fetchDeatils(accNo);
	}

}
