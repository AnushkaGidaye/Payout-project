package com.prodata.Payoutprocess.repo.impl;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.DataAccessException;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.ResultSetExtractor;
import org.springframework.stereotype.Repository;

import com.prodata.Payoutprocess.model.ExportOneRsData;
import com.prodata.Payoutprocess.model.ExportPayoutFile;
import com.prodata.Payoutprocess.model.ExportReferToIpru;
import com.prodata.Payoutprocess.model.Export_DiscrepancyFile;
import com.prodata.Payoutprocess.model.Export_SamplingFile;
import com.prodata.Payoutprocess.repo.BaseFileExportRepoT01;
@Repository
public class BaseFileExportRepoImplT01 implements BaseFileExportRepoT01 {

	@Autowired
	private JdbcTemplate jdbcTemplate;

	
	@Override
	public List<Export_SamplingFile> co_InitiatedExportOKCase(String startdate, String enddate) {

		
		final String query = "  select contractno,appno,reqntype,T01_AccNo,ifsccode,nmcode,bankname,branchname,custfullname,clientnumber,T01_finalRemarks,T01_assignto,T01_ProcessDate,maturitydate from [payout].[dbo].[tbl_payoutfileT01] where T01_Remarks like '%Ok%' and T01_Flag = 'Y' and convert(date,maturitydate,105) between '"
				+ startdate + "' and '" + enddate + "'";

		System.out.println("query " + query);

		return jdbcTemplate.query(query, new ResultSetExtractor<List<Export_SamplingFile>>() {
			@Override
			public List<Export_SamplingFile> extractData(ResultSet rs) throws SQLException, DataAccessException {
				List<Export_SamplingFile> studentList = new ArrayList<Export_SamplingFile>();
				while (rs.next()) {
					Export_SamplingFile student = new Export_SamplingFile(rs.getString(1), rs.getString(2),
							rs.getString(3), rs.getString(4), rs.getString(5), rs.getString(6), rs.getString(7),
							rs.getString(8), rs.getString(9), rs.getString(10), rs.getString(11), rs.getString(12),
							rs.getString(13), rs.getString(14), "", "","");
					studentList.add(student);
				}
				return studentList;
			}
		});
	}

	@Override
	public List<Export_DiscrepancyFile> co_InitiatedExportDiscrepancyCase(String startdate, String enddate) {

		jdbcTemplate.update("update [payout].[dbo].[tbl_payoutfileT01] set T01_discripancyreason=T04_discripancyreason where T01_Remarks like'%Disc%' and T01_Flag = 'Y' and T01_discripancyreason is null and convert(date,maturitydate,105) between '"+ startdate +  "' and '" + enddate + "'");
  		
		final String query = "select contractno,appno,reqntype,T01_AccNo,ifsccode,nmcode,bankname,branchname,custfullname,clientnumber,T01_discripancyreason,T01_finalRemarks,T01_assignto,T01_ProcessDate,maturitydate from [payout].[dbo].[tbl_payoutfileT01] where T01_Remarks like '%dis%' and T01_Flag = 'Y' and convert(date,maturitydate,105) between '"+ startdate + "' and '" + enddate + "'";

		System.out.println("query2 " + query);

		return jdbcTemplate.query(query, new ResultSetExtractor<List<Export_DiscrepancyFile>>() {
			@Override
			public List<Export_DiscrepancyFile> extractData(ResultSet rs) throws SQLException, DataAccessException {
				List<Export_DiscrepancyFile> studentList = new ArrayList<Export_DiscrepancyFile>();
				while (rs.next()) {
					Export_DiscrepancyFile student = new Export_DiscrepancyFile(rs.getString(1), rs.getString(2),
							rs.getString(3), rs.getString(4), rs.getString(5), rs.getString(6), rs.getString(7),
							rs.getString(8), rs.getString(9), rs.getString(10), rs.getString(11), rs.getString(12),
							rs.getString(13), rs.getString(14), rs.getString(15),  "","");
					
					System.out.println("Name="+rs.getString(12));
					studentList.add(student);
				}
				return studentList;
			}
		});

	}

	@Override
	public List<ExportPayoutFile> co_initiatedAllData(String startdate, String enddate) {

		final String query = "SELECT [contractno],[maturitydate],[type],[appno],[calldesc],[recvd],[epmac],[truefasle],[mandaterefno],[reqntype],[effectivedate],[bankacc],[T01_AccNo],[mandatestatus],[ifsccode],[newifsc],[type1],[mode],[nmcode],[deathdate],[srcebus],[trusteeclientid],[trusteename],[assigneeid],[assigneename],[clientnumber],[custfullname],T01_sheet_BeneName,T01_bank_remark,T01_Remarks FROM [payout].[dbo].[tbl_payoutfileT01] WHERE T01_Flag = 'Y' and convert(date,maturitydate,105) BETWEEN '"
				+ startdate + "' and '" + enddate + "'";

		System.out.println("query3 " + query);

		return jdbcTemplate.query(query, new ResultSetExtractor<List<ExportPayoutFile>>() {
			@Override
			public List<ExportPayoutFile> extractData(ResultSet rs) throws SQLException, DataAccessException {
				List<ExportPayoutFile> studentList = new ArrayList<ExportPayoutFile>();
				while (rs.next()) {
					ExportPayoutFile student = new ExportPayoutFile(rs.getString(1), rs.getString(2), rs.getString(3),
							rs.getString(4), rs.getString(5), rs.getString(6), rs.getString(7), rs.getString(8),
							rs.getString(9), rs.getString(10), rs.getString(11), rs.getString(12), rs.getString(13),
							rs.getString(14), rs.getString(15), rs.getString(16), rs.getString(17), rs.getString(18),
							rs.getString(19), rs.getString(20), rs.getString(21), rs.getString(22), rs.getString(23),
							rs.getString(24), rs.getString(25), rs.getString(26), rs.getString(27), rs.getString(28),
							rs.getString(29), rs.getString(30));
					studentList.add(student);
				}
				return studentList;
			}
		});
	}

	@Override
	public List<ExportOneRsData> co_initiatedAllOneRsData(String startdate, String enddate) {

		final String query = "select contractno,custfullname,T01_AccNo,ifsccode,clientnumber,'COI' from [payout].[dbo].[tbl_payoutfileT01] where T01_Remarks like '%One%' and T01_Flag = 'Y' and convert(date,maturitydate,105) BETWEEN '"
				+ startdate + "' and '" + enddate + "'";

		System.out.println("query4 " + query);
		return jdbcTemplate.query(query, new ResultSetExtractor<List<ExportOneRsData>>() {

			@Override
			public List<ExportOneRsData> extractData(ResultSet rs) throws SQLException, DataAccessException {
				List<ExportOneRsData> onersdataList = new ArrayList<ExportOneRsData>();
				while (rs.next()) {
					ExportOneRsData oners = new ExportOneRsData(rs.getString(1), rs.getString(2), rs.getString(3),
							rs.getString(4), rs.getString(5), rs.getString(6));
					onersdataList.add(oners);
					
				}
				return onersdataList;
				
			}

		});

	}

	@Override
	public List<ExportReferToIpru> refertoIpru(String startdate, String enddate) {

		final String query = "select  FORMAT (getdate(), 'dd-MM-yy'),contractno,appno,'','','',custfullname,T01_bankProof_Name,T01_sheet_BeneName,T01_KYCName,'Name Mis Matched' from [payout].[dbo].[tbl_payoutfileT01] where T01_finalRemarks='REFER TO IPRU' and T01_Flag = 'Y' AND convert(date,maturitydate,105) between'" + startdate + "' and '" + enddate + "'";

		System.out.println("query4 " + query);
		return jdbcTemplate.query(query, new ResultSetExtractor<List<ExportReferToIpru>>() {

			@Override
			public List<ExportReferToIpru> extractData(ResultSet rs) throws SQLException, DataAccessException {
				List<ExportReferToIpru> onersdataList = new ArrayList<ExportReferToIpru>();
				while (rs.next()) {
					ExportReferToIpru oners = new ExportReferToIpru(rs.getString(1), rs.getString(2), rs.getString(3),
							rs.getString(4), rs.getString(5), rs.getString(6), rs.getString(7),
							rs.getString(8), rs.getString(9), rs.getString(10), rs.getString(11));
					onersdataList.add(oners);
					
				}
				return onersdataList;
				
			}

		});

	}

}
