package com.prodata.Payoutprocess.repo.impl;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Service;

import com.prodata.Payoutprocess.model.Cheque;
import com.prodata.Payoutprocess.model.SruModel;
import com.prodata.Payoutprocess.repo.ValidationRepo;

@Service
public class ValidationRepoImpl implements ValidationRepo {

	@Autowired
	JdbcTemplate jdbctemplate;

	@Override
	public Cheque getpaymentmode(String paymentmode) {
		Cheque cnc = jdbctemplate.queryForObject(
				"select [Bank Name],[Nm Code],[branch name],[Ifsc Code],[Micr Code] from [payout].[dbo].[BankCredentials] where [Payment Mode] = ?",
				new dcRowMapper(), paymentmode);
		return cnc;
	}

	private static class dcRowMapper implements RowMapper<Cheque> {
		@Override
		public Cheque mapRow(ResultSet rs, int rowNum) throws SQLException {
			Cheque cnc = new Cheque();
			cnc.setBankname(rs.getString("Bank Name"));
			cnc.setNmcode(rs.getString("Nm Code"));
			cnc.setBranchname(rs.getString("branch name"));
			cnc.setIfsccode(rs.getString("Ifsc Code"));
			cnc.setMicrcode(rs.getString("Micr Code"));
			return cnc;
		}
	}

	@Override
	public Cheque getifsccode(String ifscCode) {

		int i = jdbctemplate.queryForObject(
				"select count(*) from [payout].[dbo].[mergeifsc_nm_bankname] where [oldifsc] = ?", Integer.class,
				ifscCode);
		if (i > 0) {
			Cheque cheque1 = jdbctemplate.queryForObject(
					"select newifsc,newnmcode,bankname,branchname from [payout].[dbo].[mergeifsc_nm_bankname] where [oldifsc] = ?",
					new ifscRowMapper1(), ifscCode);
			return cheque1;
		} else {
			Cheque cheque = jdbctemplate.queryForObject(
					"select [Micr Code],[Nm Code],[Bank Name],[branch name] from [payout].[dbo].[BankCredentials] where [Ifsc Code] = ?",
					new ifscRowMapper(), ifscCode);
			return cheque;

		}
	}
	
	@Override
	public Cheque getChequeType(String chequeType) {
		// TODO Auto-generated method stub
		return null;
	}


	private static class ifscRowMapper implements RowMapper<Cheque> {
		@Override
		public Cheque mapRow(ResultSet rs, int rowNum) throws SQLException {
			Cheque cnc = new Cheque();
			cnc.setMicrcode(rs.getString("Micr Code"));
			cnc.setNmcode(rs.getString("Nm Code"));
			cnc.setBankname(rs.getString("Bank Name"));
			cnc.setBranchname(rs.getString("branch name"));
			return cnc;
		}
	}

	private static class ifscRowMapper1 implements RowMapper<Cheque> {
		@Override
		public Cheque mapRow(ResultSet rs, int rowNum) throws SQLException {
			Cheque cnc = new Cheque();
			cnc.setMergeifsc(rs.getString("newifsc"));
			cnc.setNmcode(rs.getString("newnmcode"));
			cnc.setBankname(rs.getString("bankname"));
			cnc.setBranchname(rs.getString("branchname"));
			return cnc;
		}

	}

	@Override
	public List<Cheque> listofnoc(String assignid) {

		List<Cheque> l = jdbctemplate.query(
				"select bankaccountno,ifsccode,micrcode,bankbranch,bankdiscription,branchname,mergeifsc from [payout].[dbo].[masterchecklist] where assigneecode = ?",
				new assignedidrowmapper(), assignid);
		return l;
	}

	private static class assignedidrowmapper implements RowMapper<Cheque> {
		@Override
		public Cheque mapRow(ResultSet rs, int rowNum) throws SQLException {
			Cheque cnc = new Cheque();
			cnc.setAccountno(rs.getString("bankaccountno"));
			cnc.setIfsccode(rs.getString("ifsccode"));
			cnc.setMicrcode(rs.getString("micrcode"));
			cnc.setNmcode(rs.getString("bankbranch"));
			cnc.setBankname(rs.getString("bankdiscription"));
			cnc.setBranchname(rs.getString("branchname"));
			cnc.setMergeifsc(rs.getString("mergeifsc"));
			return cnc;
		}
	}

	@Override
	public List<Cheque> listofbranchlocation(String location) {

		List<Cheque> l = jdbctemplate.query(
				"select groupname,assignee,subgroup from [payout].[dbo].[branchlocation] where location = ?",
				new locationrowmapper(), location);
		return l;
	}

	private static class locationrowmapper implements RowMapper<Cheque> {
		@Override
		public Cheque mapRow(ResultSet rs, int rowNum) throws SQLException {
			Cheque cnc = new Cheque();
			cnc.setGroupname(rs.getString("groupname"));
			cnc.setAssignee(rs.getString("assignee"));
			cnc.setSubgroup(rs.getString("subgroup"));

			return cnc;
		}
	}

	@Override
	public List<SruModel> SplitBranchLocation(String location) {

		List<SruModel> l = jdbctemplate.query(
				"select groupname,assignee,subgroup from [payout].[dbo].[branchlocation] where location = ?",
				new locationrowmapper1(), location);
		return l;
	}

	private static class locationrowmapper1 implements RowMapper<SruModel> {
		@Override
		public SruModel mapRow(ResultSet rs, int rowNum) throws SQLException {
			SruModel cnc = new SruModel();
			cnc.setSplitgroupname(rs.getString("groupname"));
			cnc.setSplitassignee(rs.getString("assignee"));
			cnc.setSplitsubgroup(rs.getString("subgroup"));

			return cnc;
		}
	}

	
}
