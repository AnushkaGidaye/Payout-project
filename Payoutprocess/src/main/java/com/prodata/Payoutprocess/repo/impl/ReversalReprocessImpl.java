package com.prodata.Payoutprocess.repo.impl;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.DataAccessException;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.ResultSetExtractor;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.jdbc.core.namedparam.MapSqlParameterSource;
import org.springframework.jdbc.core.namedparam.NamedParameterJdbcTemplate;
import org.springframework.jdbc.core.namedparam.SqlParameterSource;
import org.springframework.stereotype.Component;
import org.springframework.stereotype.Service;

import com.prodata.Payoutprocess.model.ReversalReprocessModel;
import com.prodata.Payoutprocess.repo.ReprocessReversalRepo;

@Component
@Service
public class ReversalReprocessImpl implements ReprocessReversalRepo {

	@Autowired
	JdbcTemplate jdbctemplate;

	@Autowired
	NamedParameterJdbcTemplate jdbcTemplate;

	@Override
	public List<String> fetchFileName() {
		return jdbctemplate.queryForList(
				"select [filename] from [payout].[dbo].[tbl_ReversalReprocessInput] where flag='Y'", String.class);
	}

	@Override
	public List<String> exportFetchFile() {
		return jdbctemplate.queryForList(
				"select [filename] from [payout].[dbo].[tbl_ReversalReprocessExport] where flag='Y'", String.class);
	}

	@Override
	public String insertReprocessReversal(String query, List<MapSqlParameterSource> params) {
		int[] rowAff = jdbcTemplate.batchUpdate(query, params.toArray(new SqlParameterSource[params.size()]));
		return rowAff.toString();
	}

	@Override
	public List<ReversalReprocessModel> reversalReprocessExportfile(String startdate, String enddate,
			String ownership) {

		String query;
		if (!ownership.isEmpty()) {

//		 	
//			query = "select SpoolDate,CustomerName,PRNNo,Mode,PolicyNo,Amount,ClientID,PaymentType,ProductCode,DecisionReason,ReprocessRequestDate,Vendor,DESCR,OWNERSHIP,FinalRemark,TillDate,Ageing,[Aging Tat],NewPRN,[PRNAuthdate],ReprocessPendingReason,FinalReprocessStatus from [payout].[dbo].[ReversalReprocess] WHERE Finaland convert(date,ReprocessRequestDate,105)  between '"
//				+ startdate + "' and '" + enddate + "' And ownership = '" + ownership + "'";

			query = "select SpoolDate,CustomerName,PRNNo,Mode,PolicyNo,Amount,ClientID,PaymentType,ProductCode,DecisionReason,ReprocessRequestDate,Vendor,DESCR,OWNERSHIP,FinalRemark,TillDate,Ageing,[Aging Tat],NewPRN,[PRNAuthdate],ReprocessPendingReason,FinalReprocessStatus from [payout].[dbo].[ReversalReprocess] WHERE convert(date,ReprocessRequestDate,105)  between '"
					+ startdate + "' and '" + enddate + "' And ownership = '" + ownership + "'";

		} else {

//			query = "select SpoolDate,CustomerName,PRNNo,Mode,PolicyNo,Amount,ClientID,PaymentType,ProductCode,DecisionReason,ReprocessRequestDate,Vendor,DESCR,OWNERSHIP,FinalRemark,TillDate,Ageing,[Aging Tat],NewPRN,[PRNAuthdate],ReprocessPendingReason,FinalReprocessStatus from [payout].[dbo].[ReversalReprocess] WHERE FinalReprocessStatus='Pending'and convert(date,ReprocessRequestDate,105)  between '"
//					+ startdate + "' and '" + enddate + "'";

			query = "select SpoolDate,CustomerName,PRNNo,Mode,PolicyNo,Amount,ClientID,PaymentType,ProductCode,DecisionReason,ReprocessRequestDate,Vendor,DESCR,OWNERSHIP,FinalRemark,TillDate,Ageing,[Aging Tat],NewPRN,[PRNAuthdate],ReprocessPendingReason,FinalReprocessStatus from [payout].[dbo].[ReversalReprocess] WHERE convert(date,ReprocessRequestDate,105)  between '"
					+ startdate + "' and '" + enddate + "'";

		}

		System.out.println(" " + query);

		return jdbctemplate.query(query, new ResultSetExtractor<List<ReversalReprocessModel>>() {
			@Override
			public List<ReversalReprocessModel> extractData(ResultSet rs) throws SQLException, DataAccessException {
				List<ReversalReprocessModel> studentList = new ArrayList<ReversalReprocessModel>();
				while (rs.next()) {
					ReversalReprocessModel student = new ReversalReprocessModel(rs.getString(1), rs.getString(2),
							rs.getString(3), rs.getString(4), rs.getString(5), rs.getString(6), rs.getString(7),
							rs.getString(8), rs.getString(9), rs.getString(10), rs.getString(11), rs.getString(12),
							rs.getString(13), rs.getString(14), rs.getString(15), rs.getString(16), rs.getString(17),
							rs.getString(18), rs.getString(19), rs.getString(20), rs.getString(21), rs.getString(22));
					studentList.add(student);
				}
				return studentList;
			}
		});

	}

	@Override
	public boolean executquery() {
		Date date = Calendar.getInstance().getTime();
		DateFormat Formatter = new SimpleDateFormat("dd-MM-yyyy");
		String today = Formatter.format(date);

		jdbctemplate.update(
				"INSERT INTO [payout].[dbo].[ReversalReprocess] (SpoolDate, CustomerName, PRNNo,Mode, PolicyNo, Amount,\r\n"
						+ " ClientID, PaymentType, ProductCode,DecisionReason, FinalRemark,DESCR) \r\n"
						+ "SELECT Date, CustomerName, PRNNo, PaymentType,contractNo, PaymentAmount, ClientNo, PaymentReason, Productcode,FinalDestination,\r\n"
						+ " StandardRemarks,INSTRUCTIONS\r\n" + "FROM [payout].[dbo].[tbl_totcheque] AS ttc\r\n"
						+ "WHERE StandardRemarks = '1 - PRN Reversed'\r\n" + "AND NOT EXISTS (\r\n"
						+ "    SELECT 1 \r\n" + "    FROM [payout].[dbo].[ReversalReprocess] AS rr\r\n"
						+ "    WHERE rr.PRNNo = ttc.PRNNo\r\n" + ")");
//		jdbctemplate.update("\r\n" + "INSERT INTO [payout].[dbo].[ReversalReprocess] (\r\n"
//				+ "    SpoolDate, CustomerName, PRNNo, mode, PolicyNo, Amount,\r\n"
//				+ "    ClientID, PaymentType,ProductCode, FinalRemark,DESCR\r\n" + ") \r\n" + "SELECT \r\n"
//				+ "    Date, CustomerName, PRN, ReqnType, contractNo, NetAmt,\r\n"
//				+ "    ClientID,PaymentReason, Productcode, FinalRemark,DESCR FROM [payout].[dbo].[tbl_TotElectronic] AS tte\r\n"
//				+ "WHERE DisbursalDate = 'PRN REVERSED'\r\n" + "AND NOT EXISTS (\r\n" + "    SELECT 1 \r\n"
//				+ "    FROM [payout].[dbo].[ReversalReprocess] AS rr\r\n" + "    WHERE rr.PRNNo = tte.PRN\r\n"
//				+ ");\r\n" + "");

		jdbctemplate.update("\r\n" + "INSERT INTO [payout].[dbo].[ReversalReprocess] (\r\n"
				+ "    SpoolDate, CustomerName, PRNNo, mode, PolicyNo, Amount,\r\n"
				+ "    ClientID, PaymentType,ProductCode, FinalRemark,DESCR,DecisionReason\r\n" + ") \r\n"
				+ "SELECT \r\n" + "    Date, CustomerName, PRN, ReqnType, contractNo, NetAmt,\r\n"
				+ "    ClientID,PaymentReason,Productcode, FinalRemark,DESCR,StatusDecision FROM [payout].[dbo].[tbl_TotElectronic] AS tte\r\n"
				+ "WHERE DisbursalDate = 'PRN REVERSED'\r\n" + "AND NOT EXISTS (\r\n" + "    SELECT 1 \r\n"
				+ "    FROM [payout].[dbo].[ReversalReprocess] AS rr\r\n" + "    WHERE rr.PRNNo = tte.PRN\r\n"
				+ ");\r\n" + "");
		jdbctemplate.update(
				"update [payout].[dbo].[ReversalReprocess] set ReprocessRequestDate=CONVERT(varchar, GETDATE(), 105)  where ReprocessRequestDate is null");
		jdbctemplate.update("update [payout].[dbo].[ReversalReprocess] set TillDate=CONVERT(varchar, GETDATE(), 105)");
		jdbctemplate.update("UPDATE [payout].[dbo].[ReversalReprocess]\r\n" + "SET [ageing] = \r\n" + "    CASE \r\n"
				+ "        WHEN TRY_CONVERT(DATE, [TillDate], 120) IS NOT NULL AND TRY_CONVERT(DATE, [ReprocessRequestDate], 120) IS NOT NULL \r\n"
				+ "        THEN DATEDIFF(DAY, CONVERT(DATE, [TillDate], 120), CONVERT(DATE, [ReprocessRequestDate], 120))\r\n"
				+ "        ELSE 0 \r\n" + "    END\r\n" + "");
		
		jdbctemplate.update("update [payout].[dbo].[ReversalReprocess] set Ageing=DATEDIFF(day, CONVERT(DATE, ReprocessRequestDate, 103), CONVERT(DATE, TillDate, 103))");
		jdbctemplate.update(
				"update a set a.[Aging Tat] = b.AgingTat from [payout].[dbo].[ReversalReprocess] a,[payout].[dbo].[PayoutAging] b where a.Ageing=b.Aging");
//		jdbctemplate.update(
//				"update a set a.Vendor = b.vendor from [payout].[dbo].[ReversalReprocess] a, [payout].[dbo].[tbl_Nature_OF_Refund] b where a.PaymentType=b.Type");
    	jdbctemplate.update(
				"update [payout].[dbo].ReversalReprocess set Vendor='PRODATA/CAMS' where PaymentType in ('SU','RP_SU','PW','RP_PW')");
		jdbctemplate.update(
				"update [payout].[dbo].ReversalReprocess set Vendor='PRODATA',OWNERSHIP='Akshata Labde' where DESCR  like '%MMT%' ");
		jdbctemplate.update(
				"update [payout].[dbo].ReversalReprocess set Vendor='PRODATA',OWNERSHIP='Akshata Labde' where DESCR  like '%SRU%' ");
		jdbctemplate.update(
				"update [payout].[dbo].ReversalReprocess set Vendor ='CAMS',OWNERSHIP='CAMS'  where  DESCR like '%SUPW%'");
		jdbctemplate.update(
				"update [payout].[dbo].ReversalReprocess set Vendor='CAMS MUMBAI',OWNERSHIP='Vasant Chavan' where DESCR  like '%GL%'");
		jdbctemplate.update(
				"update [payout].[dbo].ReversalReprocess set Vendor='PRODATA',OWNERSHIP='Nikita Joshi' where DESCR  like '%CHQ%'");
		jdbctemplate.update(
				"update [payout].[dbo].ReversalReprocess set Vendor='CAMS', OWNERSHIP='CAMS' where DESCR  like '%NBEX%'");
		jdbctemplate.update(
				"update [payout].[dbo].ReversalReprocess set Vendor='PRODATA',OWNERSHIP='Sangeetha S' where DESCR  like '%NBR%'");
		jdbctemplate.update(
				"update [payout].[dbo].ReversalReprocess set Vendor='PRODATA',OWNERSHIP='Sangeetha S' where DESCR  like '%NBIT%'");
		jdbctemplate.update(
				"update [payout].[dbo].[ReversalReprocess] set Vendor='CAMS',OWNERSHIP='CAMS' where DESCR  like '%SUSPENSE CLEANUP%'");
		jdbctemplate.update(
				"update [payout].[dbo].[ReversalReprocess] set Vendor='CAMS',OWNERSHIP='CAMS' where DESCR  like '%CONTRACT SUSPENSE%'");
		jdbctemplate.update(
				"update [payout].[dbo].[ReversalReprocess] set Vendor='DATAMATICS',OWNERSHIP='DATAMATICS' where DESCR  like '%UN-CLAIM DATA%'");
		jdbctemplate.update(
				"update [payout].[dbo].[ReversalReprocess] set Vendor='IPRU',OWNERSHIP='Vilas Gad' where DESCR  like '%STALE CLEANUP%'");
		jdbctemplate.update(
				"update [payout].[dbo].[ReversalReprocess] set Vendor='PRODATA',OWNERSHIP='Akshata Labde' where DESCR  like '%I BANK ACTIVITY%'");
		jdbctemplate
				.update("update [payout].[dbo].[ReversalReprocess] set Vendor='PRODATA' where DESCR  like '%CSB TO %'");
		jdbctemplate.update(
				"update [payout].[dbo].[ReversalReprocess] set Vendor='CAMS',OWNERSHIP='CAMS' where DESCR  like '%SUPW %' ");
		jdbctemplate.update(
				"update [payout].[dbo].[ReversalReprocess] set Vendor='PRODATA',OWNERSHIP='Bhumika Dhawale' where DESCR  like '%PENAL INTEREST%'");
		jdbctemplate.update(
				"update [payout].[dbo].[ReversalReprocess] set Vendor='CAMS',OWNERSHIP='CAMS' where DESCR  like '%SBMAFC%'");
		jdbctemplate.update(
				"update [payout].[dbo].[ReversalReprocess] set Vendor='PRODATA',OWNERSHIP='Nikita Joshi' where DESCR  like '%CHEQUE REPROCESS%'");
		jdbctemplate.update(
				"update [payout].[dbo].[ReversalReprocess] set Vendor='PRODATA',OWNERSHIP='Nikita Joshi' where DESCR like '%CHEQUE REPROCESSING%'");
		jdbctemplate.update(
				"update [payout].[dbo].[ReversalReprocess] set Vendor='PRODATA',OWNERSHIP='Nikita Joshi' where DESCR like '%cheques reprocessing%'");
		jdbctemplate.update(
				"update [payout].[dbo].[ReversalReprocess] set Vendor='PRODATA',OWNERSHIP='Bhumika Dhawale' where DESCR like 'AN%'");
		jdbctemplate.update(
				"update [payout].[dbo].[ReversalReprocess] set Vendor='CAMS',OWNERSHIP='CAMS' where DESCR like 'EX CALL ID%'");
		jdbctemplate.update(
				"update [payout].[dbo].[ReversalReprocess] set Vendor='PRODATA',OWNERSHIP='Bhumika Dhawale' where DESCR like 'DG%'");
		jdbctemplate.update(
				"update [payout].[dbo].[ReversalReprocess] set Vendor='IPRU',OWNERSHIP='IPRU' where DESCR like 'INTERIM BOUNS%'");
		jdbctemplate.update(
				"update [payout].[dbo].[ReversalReprocess] set Vendor='IPRU',OWNERSHIP='IPRU' where DESCR like 'DISHONOR CHARGES%'");
		jdbctemplate.update(
				"update [payout].[dbo].[ReversalReprocess] set Vendor='PRODATA',OWNERSHIP='Anjali Pataye' where DESCR like  'CLAIM CASE%'");
		jdbctemplate.update(
				"update [payout].[dbo].[ReversalReprocess] set Vendor='PRODATA',OWNERSHIP='Anjali Pataye' where DESCR  like 'REPROCESS CLAIM CASE%'");
		jdbctemplate.update(
				"update [payout].[dbo].[ReversalReprocess] set Vendor='CAMS MUMBAI',OWNERSHIP='Vasant Chavan' where DESCR  like 'LAN#%'");
		jdbctemplate.update(
				"update [payout].[dbo].[ReversalReprocess] set Vendor='DATAMATICS',OWNERSHIP='Siddhant Baniya' where DESCR  like '%TOF%'");
		jdbctemplate.update(
				"update [payout].[dbo].[ReversalReprocess] set Vendor='IPRU',OWNERSHIP='Vilas Gad' where DESCR  like '%STALE%'");

		jdbctemplate.update(
				"update a set a.Vendor = b.vendor from [payout].[dbo].[ReversalReprocess] a, [payout].[dbo].[tbl_Nature_OF_Refund] b where a.PaymentType=b.Type and a.Vendor is null	");
	
		jdbctemplate.update(
				"update a set a.OWNERSHIP = b.ownership from [payout].[dbo].[ReversalReprocess] a, [payout].[dbo].[tbl_Nature_OF_Refund] b where a.PaymentType=b.Type and a.Vendor='Prodata' and b.vendor='Prodata' and a.OWNERSHIP is null");
		
		jdbctemplate.update(
				"update  [payout].[dbo].[ReversalReprocess] set OWNERSHIP=Vendor where OWNERSHIP is null and Vendor !='PRODATA/CAMS'");
		jdbctemplate.update(
				"update  [payout].[dbo].[ReversalReprocess] set Vendor='PRODATA' ,OWNERSHIP='Shrimant Belvekar' where CAST(Amount AS decimal(18, 2)) >= 200000 and Vendor='PRODATA/CAMS'");
		jdbctemplate.update(
				"update  [payout].[dbo].[ReversalReprocess] set Vendor='CAMS' ,OWNERSHIP='CAMS' where CAST(Amount AS decimal(18, 2)) < 200000 and Vendor='PRODATA/CAMS'");
		jdbctemplate.update(
				"update  [payout].[dbo].[ReversalReprocess] set Vendor='IPRU',OWNERSHIP='IPRU' where PaymentType is null");

		jdbctemplate.update(
				"update a set a.NewPRN=b.NewPRN,a.PrnAuthDate=b.PrnAuthDate,a.ReprocessPendingReason=b.ReprocessPendingReason,\r\n"
						+ "a.FinalReprocessStatus=b.FinalReprocesStatus from  [payout].[dbo].[ReversalReprocess] a,[payout].[dbo].[ReprocessUploadFile] b where a.PRNNo=b.OldPRNNo");
		jdbctemplate.update(
				"update [payout].[dbo].[ReversalReprocess] set ReprocessPendingReason='Reprocess Pending' where ReprocessPendingReason is null");
		jdbctemplate.update(
				"update  [payout].[dbo].[ReversalReprocess] set FinalReprocessStatus='Pending' where ReprocessPendingReason='Reprocess Pending'");
		jdbctemplate.update(
				"update  [payout].[dbo].[ReversalReprocess]  set [Aging Tat]='30 days above' where [Aging Tat] is null");
		jdbctemplate.update(
				"update [payout].[dbo].[ReversalReprocess] set DecisionReason='Cordys Reversal' where Mode='1' and (DecisionReason is null  or DecisionReason='')");

		jdbctemplate.update("");
		jdbctemplate.update("");
		jdbctemplate.update("");
		jdbctemplate.update("");
		jdbctemplate.update("");
		jdbctemplate.update("");
		jdbctemplate.update("");
		jdbctemplate.update("");
		jdbctemplate.update("");
		jdbctemplate.update("");
		jdbctemplate.update("");
		jdbctemplate.update("");

		return false;
	}

	@Override
	public List<ReversalReprocessModel> ownershipdata() {

		List<ReversalReprocessModel> l = new ArrayList<>();

		l = jdbctemplate.query(
				"select DISTINCT ownership from [payout].[dbo].[ReversalReprocess] where ownership is not null",
				new showownership());
		System.out.println("list " + l);
		return l;
	}

	private static class showownership implements RowMapper<ReversalReprocessModel> {

		@Override
		public ReversalReprocessModel mapRow(ResultSet rs, int rowNum) throws SQLException {
			ReversalReprocessModel reversal = new ReversalReprocessModel();
			reversal.setOwnership(rs.getString(1));

			return reversal;
		}

	}
}