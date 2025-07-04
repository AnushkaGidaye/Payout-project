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
import org.springframework.stereotype.Service;

import com.prodata.Payoutprocess.model.AutoSamplingModel;
import com.prodata.Payoutprocess.repo.AutoSamplingRepo;

@Service
public class AutoSamplingRepoImpl implements AutoSamplingRepo {
	

	@Autowired
	JdbcTemplate jdbcTemplate;
	
	@Autowired
	NamedParameterJdbcTemplate jdbctemplate;

	
	@Override
	public List<String> fetchFileName() {
		
		return jdbcTemplate.queryForList("select [filename] from [payout].[dbo].[tbl_AutoSamplingInputFileName] where flag='Y'",String.class);
	
	}

	@Override
	public List<String> exportFetchFile() {
		return jdbcTemplate.queryForList("select [filename] from [payout].[dbo].[tbl_AutoSamplingExportFileName] where flag='Y'", String.class);

	}
	
	//===========================================================================================================================================================


	@Override
	public boolean executequery() {
		Date date = Calendar.getInstance().getTime();
		DateFormat Formatter = new SimpleDateFormat("dd-MM-yyyy");
		String today = Formatter.format(date);
		
		
		jdbcTemplate.update("INSERT INTO [payout].[dbo].[tbl_BkupAutoSamplingBase] SELECT * FROM [payout].[dbo].[tbl_AutoSamplingBase] AS src\r\n"
				+ "WHERE NOT EXISTS (\r\n"
				+ "    SELECT 1\r\n"
				+ "    FROM [payout].[dbo].[tbl_BkupAutoSamplingBase] AS tgt\r\n"
				+ "    WHERE tgt.PRN_NO = src.PRN_NO\r\n"
				+ ")");
		
		jdbcTemplate.update("truncate table  [payout].[dbo].[tbl_AutoSamplingBase]"); 
		
		jdbcTemplate.update("INSERT INTO [payout].[dbo].[tbl_AutoSamplingBase] (\r\n"
				+ "    PRN_NO, POLICY_NO, Ac_No, SAMPLING_STATUS, AUTO_SAMPLING_REMARKS, LIFE_ASIA_NAME, BANK_BENE_NAME,\r\n"
				+ "    BENEFICIARY_NAME, CORDYS_MATCHED_PERCETAGE, LIFE_ASIA_BENEFICIARY_PERCENTAGE, LIFE_ASIA_BENE_PERCENTAGE,\r\n"
				+ "    NAME_MATCHED, DATE_OF_BIRTH, VENDOR_NAME, BANK_PAYMENT_STATUS, VENDOR_REMARKS, IPRU_MANAGER_REMARKS,\r\n"
				+ "    DISCREPANCY_REMARKS, VERIFICATION_NAME, BANK_DOCUMENTS_VERIFIED, LEVEL_OF_MISMATCH, OTHER_DOCUMENTS,\r\n"
				+ "    CALL_ID, FINAL_DECISION, PAYMENT_AMOUNT, PRODUCT_CODE, Pay_Type, Reasons, upl_date, upl_name\r\n"
				+ ")\r\n"
				+ "SELECT \r\n"
				+ "    prnNo, policyNo, x2, samplingStatus, autoSamplingRemarks, lifeAsiaName, bankBeneName, beneficiaryName,\r\n"
				+ "    cordysMatchedPercentage, lifeAsiaBeneficiaryPercentage, lifeAsiaBenePercentage, nameMatched, dateOfBirth,\r\n"
				+ "    vendorName, bankPaymentStatus, vendorRemarks, ipruManagerRemarks, discrepancyRemarks, verificationName,\r\n"
				+ "    bankDocumentsVerified, levelOfMismatch, otherDocuments, callId, finalDecision, paymentAmount, productCode,\r\n"
				+ "    x3, x1, upl_date, upl_name\r\n"
				+ "FROM [payout].[dbo].[tbl_AutoSamplingMRNGSpool] AS src\r\n"
				+ "WHERE NOT EXISTS (\r\n"
				+ "    SELECT 1\r\n"
				+ "    FROM tbl_AutoSamplingBase AS tgt\r\n"
				+ "    WHERE tgt.PRN_NO = src.prnNo\r\n"
				+ ")");
		jdbcTemplate.update("INSERT INTO [payout].[dbo].[tbl_AutoSamplingBase] (\r\n"
				+ "    PRN_NO, POLICY_NO, Ac_No, SAMPLING_STATUS, AUTO_SAMPLING_REMARKS, LIFE_ASIA_NAME, BANK_BENE_NAME,\r\n"
				+ "    BENEFICIARY_NAME, CORDYS_MATCHED_PERCETAGE, LIFE_ASIA_BENEFICIARY_PERCENTAGE, LIFE_ASIA_BENE_PERCENTAGE,\r\n"
				+ "    NAME_MATCHED, DATE_OF_BIRTH, VENDOR_NAME, BANK_PAYMENT_STATUS, VENDOR_REMARKS, IPRU_MANAGER_REMARKS,\r\n"
				+ "    DISCREPANCY_REMARKS, VERIFICATION_NAME, BANK_DOCUMENTS_VERIFIED, LEVEL_OF_MISMATCH, OTHER_DOCUMENTS,\r\n"
				+ "    CALL_ID, FINAL_DECISION, PAYMENT_AMOUNT, PRODUCT_CODE, Pay_Type, Reasons, upl_date, upl_name\r\n"
				+ ")\r\n"
				+ "SELECT \r\n"
				+ "    prnNo, policyNo, x2, samplingStatus, autoSamplingRemarks, lifeAsiaName, bankBeneName, beneficiaryName,\r\n"
				+ "    cordysMatchedPercentage, lifeAsiaBeneficiaryPercentage, lifeAsiaBenePercentage, nameMatched, dateOfBirth,\r\n"
				+ "    vendorName, bankPaymentStatus, vendorRemarks, ipruManagerRemarks, discrepancyRemarks, verificationName,\r\n"
				+ "    bankDocumentsVerified, levelOfMismatch, otherDocuments, callId, finalDecision, paymentAmount, productCode,\r\n"
				+ "    x3, x1, upl_date, upl_name\r\n"
				+ "FROM [payout].[dbo].[tbl_AutoSamplingEvngSpool] AS src\r\n"
				+ "WHERE NOT EXISTS (\r\n"
				+ "    SELECT 1\r\n"
				+ "    FROM tbl_AutoSamplingBase AS tgt\r\n"
				+ "    WHERE tgt.PRN_NO = src.prnNo\r\n"
				+ ")");
		jdbcTemplate.update("update [payout].[dbo].[tbl_AutoSamplingBase] set Final_Remaks='COMPANY INTIATED PAYMENT' ,Actionable='WIP', ActionableTeam='COI-Navneet' where Pay_Type  in ('AN','EO','FRULIP','MU','RP_EO','RP_FRU','RP_MU','RP_SB','RP_AN','ST','RP_ST','RP_FRULIP','') or Pay_Type is null");
		jdbcTemplate.update("update [payout].[dbo].[tbl_AutoSamplingBase] set  Final_Remaks='COMPANY INTIATED PAYMENT' ,ActionableTeam='COI-Navneet', Actionable='As per Previous Payout (Need to Submit)'  where Pay_Type in ('IA','IA_RP','RP_IA','GCB','RP_GCB')");
		jdbcTemplate.update("update [payout].[dbo].[tbl_AutoSamplingBase] set Final_Remaks='PRN START WITH GA',ActionableTeam='PRN START WITH GA',Actionable='Group Payment - but in Cordys still cases moved in Name Mismatch pool' where PRN_NO like 'GA%'");
		jdbcTemplate.update("update [payout].[dbo].[tbl_AutoSamplingBase] set Final_Remaks='PARTNER CLAIM CASES',ActionableTeam='PARTNER CLAIM CASES', Actionable='No Action'  where Reasons='IBank Cases'");
		jdbcTemplate.update("update [payout].[dbo].[tbl_AutoSamplingBase] set Final_Remaks='CLAIM CASES',ActionableTeam='CLAIM CASES', Actionable='No Action'  where Pay_Type in ('CL','RC','HC','RP_CL','RP_RC','RP_HC')");
		jdbcTemplate.update("update [payout].[dbo].[tbl_AutoSamplingBase] set Final_Remaks='SUPW CASES',ActionableTeam='Akshata' , Actionable='WIP'  where Pay_Type in ('SU','PW','RP_SU','RP_PW') ");
		jdbcTemplate.update("update [payout].[dbo].[tbl_AutoSamplingBase] set Final_Remaks='LOAN CASES_CAMS',ActionableTeam='LOAN CASES_CAMS' , Actionable='WIP'  where Pay_Type in ('LN','RP_LN') ");
		jdbcTemplate.update("update [payout].[dbo].[tbl_AutoSamplingBase] set Final_Remaks='NRI GST CASES', ActionableTeam='COI-Navneet' , Actionable='WIP'  where Pay_Type in ('NG','RP_NG')");
		jdbcTemplate.update("update [payout].[dbo].[tbl_AutoSamplingBase] set Final_Remaks='PAYMENT PROCESSED - IPRU', ActionableTeam='PAYMENT PROCESSED - IPRU', Actionable='As per Previous Payout (Need to Submit)' where Pay_Type in ('PI','RP_PI','PL','RP_PL','RP_PR')  ");
		jdbcTemplate.update("update [payout].[dbo].[tbl_AutoSamplingBase] set Final_Remaks='NB_FL REFUND CASES',ActionableTeam='Priya' , Actionable='WIP'  where Pay_Type in ('CN','CR','DECLINE','DECLNE','FLCFI','POSTPN','RP_CN','RP_CR','RP_DECLINE','RP_FLCFI','RP_POSTPN')");
		jdbcTemplate.update("update [payout].[dbo].[tbl_AutoSamplingBase] set Final_Remaks='Need To be Check' ,ActionableTeam='Need To be Check' where Pay_Type is null");
//		jdbcTemplate.update("update [payout].[dbo].[tbl_AutoSamplingBase] set  ActionableTeam='COI-Navneet'  where Final_Remaks='COMPANY INTIATED PAYMENT'");
//		jdbcTemplate.update("update [payout].[dbo].[tbl_AutoSamplingBase] set ActionableTeam='Akshata'  where Final_Remaks='SUPW CASES'");
//		jdbcTemplate.update("update [payout].[dbo].[tbl_AutoSamplingBase] set ActionableTeam='COI-Navneet'  where Final_Remaks='NRI GST CASES'");
//		jdbcTemplate.update("update [payout].[dbo].[tbl_AutoSamplingBase] set ActionableTeam='Priya'  where Final_Remaks='NB_FL REFUND CASES'");
//		jdbcTemplate.update("UPDATE tbl_AutoSamplingBase\r\n"
//				+ "SET ActionableTeam = CASE Final_Remaks\r\n"
//				+ "    WHEN 'PARTNER CLAIM CASES' THEN 'PARTNER CLAIM CASES'\r\n"
//				+ "    WHEN 'CLAIM CASES' THEN 'CLAIM CASES'\r\n"
//				+ "    WHEN 'ASSIGNED_TO_IPRU' THEN 'ASSIGNED_TO_IPRU'\r\n"
//				+ "    WHEN 'PRN START WITH GA' THEN 'PRN START WITH GA'\r\n"
//				+ "    WHEN 'LOAN CASES_CAMS' THEN 'LOAN CASES_CAMS'\r\n"
//				+ "    WHEN 'PAYMENT PROCESSED - IPRU' THEN 'PAYMENT PROCESSED - IPRU'\r\n"
//				+ "    WHEN 'EX_CAMS' THEN 'EX_CAMS'\r\n"
//				+ "END\r\n"
//				+ "WHERE Final_Remaks IN (\r\n"
//				+ "    'PARTNER CLAIM CASES','CLAIM CASES','ASSIGNED_TO_IPRU','PRN START WITH GA','LOAN CASES_CAMS','PAYMENT PROCESSED - IPRU','EX_CAMS'");
//		jdbcTemplate.update("");
//		
		
		
		
		return false;
	}

//===========================================================================================================================================================
	
	@Override
	public String insertMrngSpool(String query, List<MapSqlParameterSource> params) {

		int[] rowAff = jdbctemplate.batchUpdate(query, params.toArray(new SqlParameterSource[params.size()]));

		return rowAff.toString();
	}


	@Override
	public String insertEvngSpool(String query, List<MapSqlParameterSource> params) {

		int[] rowAff = jdbctemplate.batchUpdate(query, params.toArray(new SqlParameterSource[params.size()]));

		return rowAff.toString();
	}
	//===========================================================================================================================================================

	@Override
	public List<AutoSamplingModel> coiPayList() {
		 List<AutoSamplingModel> l=jdbctemplate.query("\r\n"
		 		+ "select Final_Remaks,Pay_Type,COUNT(*) as count,Actionable from [payout].[dbo].[tbl_AutoSamplingBase] where  Final_Remaks='COMPANY INTIATED PAYMENT' and (VENDOR_NAME in ('PRO DATA','PRODATA','') or VENDOR_NAME is null) and Reasons!='IBank Cases' \r\n"
		 		+ "group by Final_Remaks,Actionable,Pay_Type order by Final_Remaks,Actionable,Pay_Type",new  coiMisListRowMapper());
					return l;
	}
	
	
	private static class coiMisListRowMapper implements RowMapper<AutoSamplingModel>{

		@Override
		public AutoSamplingModel mapRow(ResultSet rs, int rowNum) throws SQLException {
			AutoSamplingModel autosamp=new AutoSamplingModel();
			autosamp.setFinalRemaks(rs.getString("Final_Remaks"));
			autosamp.setPayType(rs.getString("Pay_Type"));
            autosamp.setCount(rs.getInt("count"));
			autosamp.setActionable(rs.getString("Actionable"));
           return autosamp;
		}
		
	}
	
	
	@Override
	public List<AutoSamplingModel> nonCoiPayList() {
		 List<AutoSamplingModel> l=jdbctemplate.query("select Final_Remaks,COUNT(*) as count,Actionable,ActionableTeam from [payout].[dbo].[tbl_AutoSamplingBase]  where  (VENDOR_NAME in ('PRO DATA','PRODATA','') or VENDOR_NAME is null)\r\n"
		 		+ "  and  Final_Remaks not in ('CLAIM CASES','EX_CAMS','LOAN CASES_CAMS','PARTNER CLAIM CASES','PRN START WITH GA','PAYMENT PROCESSED - IPRU',\r\n"
		 		+ "  'COMPANY INTIATED PAYMENT') and Reasons!='IBank Cases' group by Final_Remaks,Actionable,ActionableTeam order by Final_Remaks,Actionable,ActionableTeam\r\n"
		 		+ "",new  nonCoiMisListRowMapper());
						return l;
		}
	
	
	
	@Override
	public List<AutoSamplingModel> finalSummaryPayList() {
		 List<AutoSamplingModel> l=jdbctemplate.query("select Final_Remaks,COUNT(*) as count,Actionable,ActionableTeam from [payout].[dbo].[tbl_AutoSamplingBase]  \r\n"
		 		+ "where Final_Remaks not in ('COMPANY INTIATED PAYMENT') and   (VENDOR_NAME in ('PRO DATA','PRODATA','') or VENDOR_NAME is null) group by Final_Remaks,Actionable,ActionableTeam \r\n"
		 		+ "order by Final_Remaks,Actionable,ActionableTeam",new  nonCoiMisListRowMapper());
							return l;
			}



	
	private static class nonCoiMisListRowMapper implements RowMapper<AutoSamplingModel>{

		@Override
		public AutoSamplingModel mapRow(ResultSet rs, int rowNum) throws SQLException {
			AutoSamplingModel autosamp=new AutoSamplingModel();
			autosamp.setFinalRemaks(rs.getString("Final_Remaks"));
            autosamp.setCount(rs.getInt("count"));
			autosamp.setActionable(rs.getString("Actionable"));
			autosamp.setActionableTeam(rs.getString("ActionableTeam"));

           return autosamp;
		}
		
	}

	//===========================================================================================================================================================

	@Override
	public List<AutoSamplingModel> autoSamplingMis() {

	
//		jdbctemplate.update("update [payout].[dbo].[tbl_FinopsMISBaseFile] set RecvdDate = FORMAT(cast(RecvdDate as date),'dd-MMM-yyyy')");

		final String query = "SELECT  [PRN_NO],[POLICY_NO],[Ac_No],[SAMPLING_STATUS],[AUTO_SAMPLING_REMARKS],[LIFE_ASIA_NAME],[BANK_BENE_NAME],[BENEFICIARY_NAME],\r\n"
				+ "[CORDYS_MATCHED_PERCETAGE],[LIFE_ASIA_BENEFICIARY_PERCENTAGE],[LIFE_ASIA_BENE_PERCENTAGE],[NAME_MATCHED],[DATE_OF_BIRTH],[VENDOR_NAME],\r\n"
				+ "[BANK_PAYMENT_STATUS],[VENDOR_REMARKS],[IPRU_MANAGER_REMARKS],[DISCREPANCY_REMARKS],[VERIFICATION_NAME],[BANK_DOCUMENTS_VERIFIED],\r\n"
				+ "[LEVEL_OF_MISMATCH],[OTHER_DOCUMENTS],[CALL_ID],[FINAL_DECISION],[PAYMENT_AMOUNT],[PRODUCT_CODE],[Pay_Type],[Reasons],[Final_Remaks],\r\n"
				+ "[Actionable] FROM [payout].[dbo].[tbl_AutoSamplingBase] where  (VENDOR_NAME in ('PRO DATA','PRODATA','') or VENDOR_NAME is null) and \r\n"
				+ "Final_Remaks\r\n"
				+ "not in ('CLAIM CASES','EX_CAMS','LOAN CASES_CAMS','PARTNER CLAIM CASES','PRN START WITH GA','PAYMENT PROCESSED - IPRU') and Reasons!='IBank Cases'";

	
		return jdbctemplate.query(query, new ResultSetExtractor<List<AutoSamplingModel>>() {
			@Override
			public List<AutoSamplingModel> extractData(ResultSet rs) throws SQLException, DataAccessException {
				List<AutoSamplingModel> studentList = new ArrayList<AutoSamplingModel>();
				while (rs.next()) {
					AutoSamplingModel student = new AutoSamplingModel(rs.getString(1), rs.getString(2),
							rs.getString(3), rs.getString(4), rs.getString(5), rs.getString(6), rs.getString(7),
							rs.getString(8), rs.getString(9), rs.getString(10), rs.getString(11), rs.getString(12),
							rs.getString(13), rs.getString(14), rs.getString(15), rs.getString(16), rs.getString(17),
							rs.getString(18), rs.getString(19), rs.getString(20), rs.getString(21), rs.getString(22),
							rs.getString(23), rs.getString(24), rs.getString(25), rs.getString(26), rs.getString(27),
							rs.getString(28), rs.getString(29), rs.getString(30));
					studentList.add(student);
				}
				return studentList;
			}
		});

	}
	
//===========================================================================================================================================================


	@Override
	public List<AutoSamplingModel> autoSamplingComapnyExport() {

	

		final String query = "SELECT  [PRN_NO],[POLICY_NO],[Ac_No],[SAMPLING_STATUS],[AUTO_SAMPLING_REMARKS],[LIFE_ASIA_NAME],[BANK_BENE_NAME],[BENEFICIARY_NAME],\r\n"
				+ "[CORDYS_MATCHED_PERCETAGE],[LIFE_ASIA_BENEFICIARY_PERCENTAGE],[LIFE_ASIA_BENE_PERCENTAGE],[NAME_MATCHED],[DATE_OF_BIRTH],[VENDOR_NAME],\r\n"
				+ "[BANK_PAYMENT_STATUS],[VENDOR_REMARKS],[IPRU_MANAGER_REMARKS],[DISCREPANCY_REMARKS],[VERIFICATION_NAME],[BANK_DOCUMENTS_VERIFIED],\r\n"
				+ "[LEVEL_OF_MISMATCH],[OTHER_DOCUMENTS],[CALL_ID],[FINAL_DECISION],[PAYMENT_AMOUNT],[PRODUCT_CODE],[Pay_Type],[Reasons],[Final_Remaks],\r\n"
				+ "[Actionable] FROM [payout].[dbo].[tbl_AutoSamplingBase] where  (VENDOR_NAME in ('PRO DATA','PRODATA','') or VENDOR_NAME is null) and \r\n"
				+ "Final_Remaks\r\n"
				+ "not in ('CLAIM CASES','EX_CAMS','LOAN CASES_CAMS','PARTNER CLAIM CASES','PRN START WITH GA','PAYMENT PROCESSED - IPRU') and Reasons!='IBank Cases' and Final_Remaks in ('COMPANY INTIATED PAYMENT','NRI GST CASES')";

	
		return jdbctemplate.query(query, new ResultSetExtractor<List<AutoSamplingModel>>() {
			@Override
			public List<AutoSamplingModel> extractData(ResultSet rs) throws SQLException, DataAccessException {
				List<AutoSamplingModel> studentList = new ArrayList<AutoSamplingModel>();
				while (rs.next()) {
					AutoSamplingModel student = new AutoSamplingModel(rs.getString(1), rs.getString(2),
							rs.getString(3), rs.getString(4), rs.getString(5), rs.getString(6), rs.getString(7),
							rs.getString(8), rs.getString(9), rs.getString(10), rs.getString(11), rs.getString(12),
							rs.getString(13), rs.getString(14), rs.getString(15), rs.getString(16), rs.getString(17),
							rs.getString(18), rs.getString(19), rs.getString(20), rs.getString(21), rs.getString(22),
							rs.getString(23), rs.getString(24), rs.getString(25), rs.getString(26), rs.getString(27),
							rs.getString(28), rs.getString(29), rs.getString(30));
					studentList.add(student);
				}
				return studentList;
			}
		});

	}

//===========================================================================================================================================================

	@Override
	public List<AutoSamplingModel> autoSamplingCustomberExport() {

	
//		jdbctemplate.update("update [payout].[dbo].[tbl_FinopsMISBaseFile] set RecvdDate = FORMAT(cast(RecvdDate as date),'dd-MMM-yyyy')");

		final String query = "SELECT  [PRN_NO],[POLICY_NO],[Ac_No],[SAMPLING_STATUS],[AUTO_SAMPLING_REMARKS],[LIFE_ASIA_NAME],[BANK_BENE_NAME],[BENEFICIARY_NAME],\r\n"
				+ "[CORDYS_MATCHED_PERCETAGE],[LIFE_ASIA_BENEFICIARY_PERCENTAGE],[LIFE_ASIA_BENE_PERCENTAGE],[NAME_MATCHED],[DATE_OF_BIRTH],[VENDOR_NAME],\r\n"
				+ "[BANK_PAYMENT_STATUS],[VENDOR_REMARKS],[IPRU_MANAGER_REMARKS],[DISCREPANCY_REMARKS],[VERIFICATION_NAME],[BANK_DOCUMENTS_VERIFIED],\r\n"
				+ "[LEVEL_OF_MISMATCH],[OTHER_DOCUMENTS],[CALL_ID],[FINAL_DECISION],[PAYMENT_AMOUNT],[PRODUCT_CODE],[Pay_Type],[Reasons],[Final_Remaks],\r\n"
				+ "[Actionable] FROM [payout].[dbo].[tbl_AutoSamplingBase] where  (VENDOR_NAME in ('PRO DATA','PRODATA','') or VENDOR_NAME is null) and \r\n"
				+ "Final_Remaks\r\n"
				+ "not in ('CLAIM CASES','EX_CAMS','LOAN CASES_CAMS','PARTNER CLAIM CASES','PRN START WITH GA','PAYMENT PROCESSED - IPRU') and Reasons!='IBank Cases' and Final_Remaks in ('NB_FL REFUND CASES','SUPW CASES')";

	
		return jdbctemplate.query(query, new ResultSetExtractor<List<AutoSamplingModel>>() {
			@Override
			public List<AutoSamplingModel> extractData(ResultSet rs) throws SQLException, DataAccessException {
				List<AutoSamplingModel> studentList = new ArrayList<AutoSamplingModel>();
				while (rs.next()) {
					AutoSamplingModel student = new AutoSamplingModel(rs.getString(1), rs.getString(2),
							rs.getString(3), rs.getString(4), rs.getString(5), rs.getString(6), rs.getString(7),
							rs.getString(8), rs.getString(9), rs.getString(10), rs.getString(11), rs.getString(12),
							rs.getString(13), rs.getString(14), rs.getString(15), rs.getString(16), rs.getString(17),
							rs.getString(18), rs.getString(19), rs.getString(20), rs.getString(21), rs.getString(22),
							rs.getString(23), rs.getString(24), rs.getString(25), rs.getString(26), rs.getString(27),
							rs.getString(28), rs.getString(29), rs.getString(30));
					studentList.add(student);
				}
				return studentList;
			}
		});

	}








}
