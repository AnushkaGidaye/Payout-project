package com.prodata.Payoutprocess.repo.impl;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.List;

import javax.servlet.http.HttpSession;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Component;

import com.prodata.Payoutprocess.model.Cheque;
import com.prodata.Payoutprocess.model.UserModel;
import com.prodata.Payoutprocess.repo.ChequeRepo;

@Component
public class ChequeRepoImpl implements ChequeRepo {

	@Autowired
	JdbcTemplate jdbctemplate;

	@Override
	public List<String> fetchdiscripancytag() {

		return jdbctemplate.queryForList(
				"select [disc_tag] from [payout].[dbo].[tbl_discripancytag] where remark = 'sampling'", String.class);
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
	public int chequeCount(HttpSession s) {

		int count = jdbctemplate.queryForObject(
				"select count(*) from [payout].[dbo].[cheque_reprocessing_revalidation] where callsource not in ('Finops','Legal')",
				Integer.class);
		return count;
	}

	@Override
	public List<Cheque> chequeCaseList(HttpSession s) {

		List<Cheque> l = jdbctemplate.query(
				"select ROW_NUMBER() over(order by [callsource] asc) as srno,policyno,callid,callsource from [payout].[dbo].[cheque_reprocessing_revalidation] where callsource not in ('Finops','Legal')",
				new chequeCaseRowMapper());
		return l;
	}

	private static class chequeCaseRowMapper implements RowMapper<Cheque> {
		@Override
		public Cheque mapRow(ResultSet rs, int rowNum) throws SQLException {
			Cheque cheque = new Cheque();
			cheque.setSrno(rs.getString("srno"));
			cheque.setPolicyno(rs.getString("policyno"));
			cheque.setCallid(rs.getString("callid"));
			cheque.setCallsource(rs.getString("callsource"));
			return cheque;
		}
	}

	@Override
	public List<Cheque> searchCase(HttpSession s, String policyno) {

		List<Cheque> l = jdbctemplate.query(
				"select ROW_NUMBER() over(order by [callsource] asc) as srno,policyno,callid,callsource from [payout].[dbo].[cheque_reprocessing_revalidation] where callsource not in ('Finops','Legal') and policyno = ?",
				new chequeCaseRowMapper(), policyno);
		return l;
	}

	@Override
	public List<Cheque> fetchSruPolicy(String policyNo, HttpSession s, String callId) {
		// TODO Auto-generated method stub
		return null;
	}
}
