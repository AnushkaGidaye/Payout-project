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
import com.prodata.Payoutprocess.repo.BaseFileExportRepoT90;
@Repository
public class BaseFileExportRepoImplT90 implements BaseFileExportRepoT90 {
	
	@Autowired
	private JdbcTemplate jdbcTemplate;
	

	@Override
	public List<Export_SamplingFile> co_InitiatedExportOKCase(String startdate, String enddate) {

		
		final String query = "select contractno,appno,reqntype,T90_AccNo,ifsccode,nmcode,bankname,branchname,custfullname,clientnumber,T90_finalRemarks,T90_assignto,T90_ProcessDate,maturitydate from [payout].[dbo].[tbl_payoutfileT90] where T90_Remarks='Ok To Process' and convert(date,maturitydate,105) between '"+ startdate + "' and '" + enddate + "'";

		//System.out.println("query " + query);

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
		
		jdbcTemplate.update("update [SheetKraft].[dbo].[tbl_SamplingOneRs] set formattedDate = CAST(RIGHT(upldate , 4 ) + SUBSTRING(upldate , 3 , 2 ) + LEFT (upldate , 2 ) as Date ) where formattedDate is null");
	 	
		jdbcTemplate.update(
				"UPDATE a SET a.T90_SheetUplDate = (select max(formattedDate) from [SheetKraft].[dbo].[tbl_SamplingOneRs] b where a.T90_AccNo COLLATE SQL_Latin1_General_CP1_CI_AS = b.CREDIT_ACCOUNT_NO) FROM [payout].[dbo].[tbl_payoutfileT90] a where a.T90_Remarks like '%ONE%'");

		jdbcTemplate.update(
				"UPDATE a SET a.T90_sheet_BeneName = b.Bene_Name, a.T90_onersaccno=b.CREDIT_ACCOUNT_NO,a.T90_onersifsc=b.IFSC_CODE,a.T90_bank_status=b.CURRENT_STATUS,a.T90_bank_remark=b.Remarks FROM [payout].[dbo].[tbl_payoutfileT90] a INNER JOIN [SheetKraft].[dbo].[tbl_SamplingOneRs] b ON a.T90_AccNo COLLATE SQL_Latin1_General_CP1_CI_AS = b.CREDIT_ACCOUNT_NO and a.T90_SheetUplDate COLLATE SQL_Latin1_General_CP1_CI_AS = b.formattedDate and  a.T90_Remarks like '%ONE%'");
		
		jdbcTemplate.update(
				"update [payout].[dbo].[tbl_payoutfileT90] set custfullname = LOWER(custfullname) , T90_sheet_BeneName = LOWER(T90_sheet_BeneName) where custfullname is NOT NULL and T90_sheet_BeneName is NOT NULL and  T90_Remarks like '%ONE%'");
		
		jdbcTemplate.update(
				  "UPDATE a SET a.T90_finalRemarks = 'OK TO PROCESS ONE RS', a.T90_Remarks = 'Ok To Process', \r\n"
				  + "a.current_Status = 'REONE DONE', a.T90_Flag = 'Y', a.assignto = 'System Done' FROM \r\n"
				  + " [payout].[dbo].[tbl_payoutfileT90] a INNER JOIN [SheetKraft].[dbo].[tbl_SamplingOneRs] b\r\n"
				  + " ON a.T90_AccNo COLLATE SQL_Latin1_General_CP1_CI_AS = b.CREDIT_ACCOUNT_NO AND\r\n"
				  + " a.custfullname COLLATE SQL_Latin1_General_CP1_CI_AS = b.Bene_Name  and a.T90_SheetUplDate\r\n"
				  + " COLLATE SQL_Latin1_General_CP1_CI_AS = b.upldate and a.T90_Remarks like '%ONE%'");
		 
		jdbcTemplate.update(
				" update [payout].[dbo].[tbl_payoutfileT90] set T90_Remarks = 'Need To Be Check'\r\n"
				+ " where T90_sheet_BeneName='NA' and T90_Remarks like '%ONE%'");
		
		jdbcTemplate.update(
				" update [payout].[dbo].[tbl_payoutfileT90] set T90_Remarks ='Partial OK' , [current_Status] = 'REONE PENDING' , T90_Flag='Y'  WHERE (SUBSTRING(custfullname,LEN(custfullname)-5,LEN(custfullname)) = SUBSTRING(T90_sheet_BeneName,LEN(T90_sheet_BeneName)-5,LEN(T90_sheet_BeneName)) or SUBSTRING(custfullname,0,7) = SUBSTRING(T90_sheet_BeneName,0,7) or SUBSTRING(T90_sheet_BeneName,0,LEN(T90_sheet_BeneName)/2) = SUBSTRING(custfullname,0,LEN(custfullname)/2))  and T90_Remarks like '%ONE%'");
		 
		jdbcTemplate.update(
				"update [payout].[dbo].[tbl_payoutfileT01] set T01_Remarks = 'Need To Be Check' , T01_Flag='Y'  , [current_Status] = 'REONE PENDING' where custfullname != LOWER(T01_sheet_BeneName) and T01_Remarks like '%ONE%'");
		
	
	  	
		final String query = "select contractno,appno,reqntype,T90_AccNo,ifsccode,nmcode,bankname,branchname,custfullname,clientnumber,T90_discripancyreason,T90_finalRemarks,T90_assignto,T90_ProcessDate,maturitydate from [payout].[dbo].[tbl_payoutfileT90] where T90_Remarks like'%Discre%' and TRY_CONVERT(date,maturitydate,105) between '"+ startdate + "' and '" + enddate + "'";

		//System.out.println("query2 " + query);

		return jdbcTemplate.query(query, new ResultSetExtractor<List<Export_DiscrepancyFile>>() {
			@Override
			public List<Export_DiscrepancyFile> extractData(ResultSet rs) throws SQLException, DataAccessException {
				List<Export_DiscrepancyFile> studentList = new ArrayList<Export_DiscrepancyFile>();
				while (rs.next()) {
					Export_DiscrepancyFile student = new Export_DiscrepancyFile(rs.getString(1), rs.getString(2),
							rs.getString(3), rs.getString(4), rs.getString(5), rs.getString(6), rs.getString(7),
							rs.getString(8), rs.getString(9), rs.getString(10), rs.getString(11), rs.getString(12),
							rs.getString(13), rs.getString(14), rs.getString(15),  "","");
					
					//System.out.println("Name="+rs.getString(12));
					studentList.add(student);
				}
				return studentList;
			}
		});
	}

	@Override
	public List<ExportPayoutFile> co_initiatedAllData(String startdate, String enddate) {

		final String query = "SELECT [contractno],[maturitydate],[type],[appno],[calldesc],[recvd],[epmac],[truefasle],[mandaterefno],[reqntype],[effectivedate],[bankacc],[T90_AccNo],[mandatestatus],[ifsccode],[newifsc],[type1],[mode],[nmcode],[deathdate],[srcebus],[trusteeclientid],[trusteename],[assigneeid],[assigneename],[clientnumber],[custfullname],T90_sheet_BeneName,T90_bank_remark,finalRemark,discripancyreason,assignto,MakerCheckerStatus,checkername,processdate,T90_Remarks,T90_discripancyreason,T90_assignto,T90_ProcessDate,detachment_status  FROM [payout].[dbo].[tbl_payoutfileT90] WHERE convert(date,maturitydate,105) BETWEEN '"
				+ startdate + "' and '" + enddate + "'";

		//System.out.println("query3 " + query);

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
							rs.getString(29), rs.getString(30), rs.getString(31), rs.getString(32), rs.getString(33)
							, rs.getString(34), rs.getString(35), rs.getString(36), rs.getString(37), rs.getString(38),
							rs.getString(39),rs.getString(40));
					studentList.add(student);
				}
				return studentList;
			}
		});
	}

	@Override
	public List<ExportOneRsData> co_initiatedAllOneRsData(String startdate, String enddate) {

		final String query = "select contractno,custfullname,T90_AccNo,ifsccode,clientnumber,'COI' from [payout].[dbo].[tbl_payoutfileT90] where T90_Remarks like '%One%'  AND convert(date,maturitydate,105) between '"
				+ startdate + "' and '" + enddate + "'";

		//System.out.println("query4 " + query);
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

		final String query = "select  FORMAT (getdate(), 'dd-MM-yy'),contractno,appno,'','','',custfullname,T90_bankProof_Name,T90_sheet_BeneName,T90_KYCName,'Name Mis Matched' from [payout].[dbo].[tbl_payoutfileT90] where T90_finalRemarks='REFER TO IPRU' AND convert(date,maturitydate,105) between'" + startdate + "' and '" + enddate + "'";

		//System.out.println("query4 " + query);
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
