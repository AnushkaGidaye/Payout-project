package com.prodata.Payoutprocess.repo.impl;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.List;

import javax.servlet.http.HttpSession;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Service;

import com.prodata.Payoutprocess.model.FreelookModel;
import com.prodata.Payoutprocess.model.UserModel;
import com.prodata.Payoutprocess.repo.FreelookRepo;

@Service
public class FreelookRepoImpl implements FreelookRepo {

	@Autowired
	JdbcTemplate jdbctemplate;

	@Override
	public List<String> fetchFileName() {
		return jdbctemplate.queryForList("select [FileName] from [payout].[dbo].[freelook_FileName] where flag = 'Y' ",
				String.class);
	}

	@Override
	public List<UserModel> userlist(UserModel user, HttpSession s) {
		UserModel loginuser1 = (UserModel) s.getAttribute("user");
		String username = loginuser1.getEmpid();

		List<UserModel> l = jdbctemplate.query("select [emp id] FROM [payout].[dbo].[tbl_user] where [emp id] != '"
				+ username + "' and processName = 'SRU' ", new showlistofvalidationuser());
		return l;
	}

	private static class showlistofvalidationuser implements RowMapper<UserModel> {
		@Override
		public UserModel mapRow(ResultSet rs, int rowNum) throws SQLException {
			UserModel user = new UserModel();
			user.setEmpid(rs.getString("emp id"));
			return user;

		}
	}

	@Override
	public List<UserModel> loginusername(UserModel user, HttpSession s) {
		UserModel loginuser1 = (UserModel) s.getAttribute("user");
		String username = loginuser1.getEmpid();

		List<UserModel> l = jdbctemplate.query(
				"select [emp id] FROM [payout].[dbo].[tbl_user] where [emp id] = '" + username + "' ",
				new showlistofloginuser());
		return l;
	}

	private static class showlistofloginuser implements RowMapper<UserModel> {
		@Override
		public UserModel mapRow(ResultSet rs, int rowNum) throws SQLException {
			UserModel user = new UserModel();
			user.setEmpid(rs.getString("emp id"));
			return user;
		}
	}

	@Override
	public int freelookCount(HttpSession s) {
		int count = jdbctemplate.queryForObject("SELECT * FROM [payout].[dbo].[tbl_freelook] WHERE callsource NOT IN ('legal')",
				Integer.class);
		return count;
	}

	
	@Override
	public List<FreelookModel> freelookCaseList(HttpSession s) {//UI policy list show click on dataentry 
		List<FreelookModel> l = jdbctemplate.query(
				"select ROW_NUMBER() over(order by [callsource] asc) as srno,policyno,callid,callsource from [payout].[dbo].[tbl_freelook]  where callsource not in  ('legal')",
				new freelookCaseRowMapper());
		return l;
	}

	
	
	private static class freelookCaseRowMapper implements RowMapper<FreelookModel> {
		@Override
		public FreelookModel mapRow(ResultSet rs, int rowNum) throws SQLException {
			FreelookModel freelook=new FreelookModel();
//			freelook.setSrno(rs.getString("srno"));
			freelook.setPolicyno(rs.getString("policyno"));
			freelook.setCallid(rs.getString("callid"));
			freelook.setCallsource(rs.getString("callsource"));
			return freelook;
		}
	}

	

}
