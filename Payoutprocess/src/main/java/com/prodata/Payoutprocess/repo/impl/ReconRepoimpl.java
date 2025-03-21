package com.prodata.Payoutprocess.repo.impl;

import java.sql.CallableStatement;
import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import javax.sql.DataSource;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.DataAccessException;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.ResultSetExtractor;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.jdbc.core.namedparam.MapSqlParameterSource;
import org.springframework.jdbc.core.namedparam.NamedParameterJdbcTemplate;
import org.springframework.jdbc.core.namedparam.SqlParameterSource;
import org.springframework.stereotype.Service;

import com.prodata.Payoutprocess.model.ReconModel;
import com.prodata.Payoutprocess.model.ReconPivotModel;
import com.prodata.Payoutprocess.repo.ReconRepo;

@Service
public class ReconRepoimpl implements ReconRepo {
	
	@Autowired
	JdbcTemplate jdbcTemplate;
	
	@Autowired
	NamedParameterJdbcTemplate jdbcTemplate2;
	
	
	@Autowired
	private DataSource datasource;


	@Override
	public List<String> fetchFileName() {
		
		
		return jdbcTemplate.queryForList("select [filename] from [payout].[dbo].[ReconInput] where flag='Y'", String.class);
	}

	@Override
	public List<String> exportFetchFile() {
	
		
		return jdbcTemplate.queryForList("select [filename] from [payout].[dbo].[ReconExport] where flag='Y'", String.class);
	}
	
	
	
	//===========================================================================================================================================================================================

	
	//===========================================================================================================================================================================================

	
	@Override
	public boolean executequery() {
		
      jdbcTemplate.update("truncate table [payout].[dbo].[tbl_ReconWorkingBaseFile]");
      
      jdbcTemplate.update("INSERT INTO [payout].[dbo].[tbl_ReconWorkingBaseFile] (PolicyNo, Type, DueDate,upl_date) SELECT policy_no, TYPE, FomratPayoutDate,upl_date\r\n"
				+ "FROM [payout].[dbo].[tbl_ReconBaseFile] rb WHERE NOT EXISTS (SELECT 1 FROM [payout].[dbo].[tbl_ReconWorkingBaseFile] rwb WHERE rwb.PolicyNo = rb.policy_no)");

	   jdbcTemplate.update("update a set  a.Source='Base' from [payout].[dbo].[tbl_ReconWorkingBaseFile] a,[payout].[dbo].[tbl_ReconBaseFile] b where a.PolicyNo=b.policy_no");
       jdbcTemplate.update("INSERT INTO [payout].[dbo].[tbl_ReconWorkingBaseFile] (PolicyNo, DueDate, Type, Source)\r\n"
       		+ "SELECT \r\n"
       		+ "    b.CHDRNUM AS PolicyNo,\r\n"
       		+ "    b.[Date] AS DueDate,\r\n"
       		+ "    b.PYMTSURC AS Type,\r\n"
       		+ "    'Non Base' AS Source\r\n"
       		+ "FROM [payout].[dbo].[tbl_ReconSpoolFileConso] b\r\n"
       		+ "WHERE b.DESCR IS NULL\r\n"
       		+ "AND b.PYMTSURC IN ('GCB', 'MU', 'SB', 'EO', 'FRULIP', 'RP_GCB', 'RP_SB', 'RP_FRU', 'RP_EO', 'RP_MU') \r\n"
       		+ "AND NOT EXISTS (\r\n"
       		+ "    SELECT 1 \r\n"
       		+ "    FROM [payout].[dbo].[tbl_ReconWorkingBaseFile] w \r\n"
       		+ "    WHERE w.PolicyNo = b.CHDRNUM \r\n"
       		+ ");");
       jdbcTemplate.update("UPDATE base\r\n"
       		+ "SET \r\n"
       		+ "    base.PRN = spool.REQNNO,\r\n"
       		+ "    base.AuthDate = spool.AUTHDATE,\r\n"
       		+ "    base.CLNTNUM = spool.CLNTNUM,\r\n"
       		+ "    base.PAYAMT = spool.PAYAMT,\r\n"
       		+ "    base.Mode = spool.REQNTYPE,\r\n"
       		+ "    base.AppNo = spool.TTMPRCNO,\r\n"
       		+ "    base.ProductCode2 = spool.PRODUCT_CODE,\r\n"
       		+ "    base.AccountNo = spool.BANKACCKEY,\r\n"
       		+ "    base.CustomerName= spool.CustomerName,\r\n"
       		+ "    base.IFSC = spool.IFSC,\r\n"
       		+ "    base.Type2 = spool.PYMTSURC\r\n"
       		+ "FROM [payout].[dbo].[tbl_ReconWorkingBaseFile] base\r\n"
       		+ "JOIN [payout].[dbo].[tbl_ReconSpoolFileConso] spool\r\n"
       		+ "    ON base.PolicyNo = spool.CHDRNUM\r\n"
       		+ "JOIN (\r\n"
       		
       		+ "    SELECT CHDRNUM, MAX(REQNNO) AS MaxREQNNO\r\n"
       		+ "    FROM [payout].[dbo].[tbl_ReconSpoolFileConso]\r\n"
       		+ "    GROUP BY CHDRNUM\r\n"
       		+ ") sub \r\n"
       		+ "    ON spool.CHDRNUM = sub.CHDRNUM \r\n"
       		+ "    AND spool.REQNNO = sub.MaxREQNNO;");
       jdbcTemplate.update("update  a set a.DisbursalDate=b.DISBURSAL_DATE,a.Remark=b.DISBURSAL_FINAL_STATUS,a.FinalRemarks=b.REVERSAL_STATUS from [payout].[dbo].[tbl_ReconWorkingBaseFile] a,[payout].[dbo].[tbl_DisbursalTOTFile] b where a.PRN=b.REQNNO");
       

       jdbcTemplate.update("UPDATE [payout].[dbo].[tbl_ReconWorkingBaseFile]\r\n"
       		+ "SET Remark = CASE \r\n"
       		+ "                WHEN Remark = 'DISBURSED' THEN 'Payment Processed'\r\n"
       		+ "                WHEN Remark = 'DISBURSAL_ELIGIBLE' THEN 'Disbursal Hold'\r\n"
       		+ "                WHEN Remark = 'CONFIRMATION' THEN 'Disbursal Hold'\r\n"
       		+ "                WHEN Remark = 'MANUAL_CONFIRMATION' THEN 'Disbursal Hold'\r\n"
       		+ "                WHEN Remark = 'HOLD' THEN 'Policy on Hold'\r\n"
       		+ "                WHEN Remark = 'AUTO_SAMPLING_FAILED' THEN 'Disbursal Hold'\r\n"
       		+ "                WHEN Remark LIKE '%REVERS%' THEN 'Reprocess Pending'\r\n"
       		+ "             END,\r\n"
       		+ "    FinalRemarks = CASE \r\n"
       		+ "                     WHEN Remark = 'DISBURSED' THEN 'Processed'\r\n"
       		+ "                     ELSE 'Not Processed'\r\n"
       		+ "                   END\r\n"
       		+ "WHERE Remark IN ('DISBURSED', 'DISBURSAL_ELIGIBLE', 'CONFIRMATION', 'MANUAL_CONFIRMATION', \r\n"
       		+ "                 'HOLD', 'AUTO_SAMPLING_FAILED') \r\n"
       		+ "   OR Remark LIKE '%REVERS%'");
		
       
       jdbcTemplate.update("update [payout].[dbo].[tbl_ReconWorkingBaseFile] set Remark='Transaction Not Trigger',FinalRemarks='Not Processed'   where PRN is null");
    
       jdbcTemplate.update("update [payout].[dbo].[tbl_ReconWorkingBaseFile] set FinalRemarks='Disbursal Status Pending',Remark='Disbursal Status Pending' where PRN is not null and FinalRemarks is null");

      
       jdbcTemplate.update("update  a set a.HoldReason=b.[source] from [payout].[dbo].[tbl_ReconWorkingBaseFile] a, [payout].[dbo].[holdfile] b where a.PolicyNo=b.[contract no]");
     
       jdbcTemplate.update("update [payout].[dbo].[tbl_ReconWorkingBaseFile] set Remark='Policy on Hold' where HoldReason is not null and Remark='Reprocess Pending'");
      
       jdbcTemplate.update("update  a set a.RegisterRemark=b.remark,a.RegisterHoldReason=b.HoldData from [payout].[dbo].[tbl_ReconWorkingBaseFile] a, [payout].[dbo].[tbl_ReconConsoRegister] b where a.PolicyNo=b.PolicyNo");
       jdbcTemplate.update("update [payout].[dbo].[tbl_ReconWorkingBaseFile] set Remark=RegisterRemark where Remark='Reprocess Pending' and (RegisterRemark !='Payment processed' or  RegisterRemark is not null )");
       
       jdbcTemplate.update("update [payout].[dbo].[tbl_ReconWorkingBaseFile] set  HoldReason=RegisterHoldReason   where RegisterRemark='Policy on Hold'  and HoldReason is null");
       jdbcTemplate.update("update a set a.ProductCode=b.ProductCode ,a.Statcode=b.Statcode  from [payout].[dbo].[tbl_ReconWorkingBaseFile] a,[tbl_reconRegisterQuery] b where a.PolicyNo=b.Contract");
       jdbcTemplate.update("update [payout].[dbo].[tbl_ReconWorkingBaseFile] set Remark='Policy Status Otherthan SBAMFRU' where Remark not in ('Payment Processed','Disbursal Hold') and  Statcode in ('SU','DH','CF','NV','FL','RD','DR','SO','WD')");
       jdbcTemplate.update("UPDATE [payout].[dbo].[tbl_ReconWorkingBaseFile]  SET Ageing = DATEDIFF(DAY,  CONVERT(DATE, DueDate, 103),  CONVERT(DATE, DisbursalDate, 103));");
       jdbcTemplate.update("UPDATE [payout].[dbo].[tbl_ReconWorkingBaseFile]  SET TAT = CASE  \r\n"
       		+ "            WHEN Ageing IN ('0', '1', '2') THEN 'Within TAT'  \r\n"
       		+ "            WHEN Ageing > 2 THEN 'Beyond TAT'  \r\n"
       		+ "          END  WHERE Ageing IS NOT NULL;\r\n"
       		+ "");
		
       
       jdbcTemplate.update("update [tbl_ReconWorkingBaseFile] set AuthDateFormat=FORMAT(CAST(AuthDate AS DATETIME), 'dd-MM-yyyy') where AuthDateFormat is null");
       jdbcTemplate.update("UPDATE [payout].[dbo].[tbl_ReconWorkingBaseFile]  SET AgingAuthDue = DATEDIFF(DAY,  CONVERT(DATE, DueDate, 103),  CONVERT(DATE, AuthDateFormat, 103)) where AgingAuthDue is null;");
       jdbcTemplate.update("update [payout].[dbo].[tbl_ReconWorkingBaseFile] set DelayReason='Delay Due to Disbursal' where  AgingAuthDue <= 2 and TAT='Beyond TAT'");
       jdbcTemplate.update("");
//       jdbcTemplate.update("");
//       jdbcTemplate.update("");
//		
//       
//       jdbcTemplate.update("");
//       jdbcTemplate.update("");
//       jdbcTemplate.update("");
//       jdbcTemplate.update("");
//       jdbcTemplate.update("");
//		
		
       return false;
	}

//===========================================================================================================================================================================================

	@Override
	public String insertBaseFile(String query, List<MapSqlParameterSource> params) {
		int[] rowAff = jdbcTemplate2.batchUpdate(query, params.toArray(new SqlParameterSource[params.size()]));
		return rowAff.toString();
	}

	@Override
	public String insertConsoRegisterFile(String query, List<MapSqlParameterSource> params) {
		int[] rowAff = jdbcTemplate2.batchUpdate(query, params.toArray(new SqlParameterSource[params.size()]));
		return rowAff.toString();
	}

	@Override
	public String insertGlRegisterFile(String query, List<MapSqlParameterSource> params) {
		int[] rowAff = jdbcTemplate2.batchUpdate(query, params.toArray(new SqlParameterSource[params.size()]));
		return rowAff.toString();
	}

	
	
	@Override
	public boolean uplDisSpoolfile(String string) {
		try(Connection con = datasource.getConnection()) {
			CallableStatement cs = con.prepareCall("{ call [dbo].[uplSpoolFileConso](?) }");
			cs.setString(1, string);
			cs.execute();
			cs.close();

			con.close();

		} catch (Exception e) {
			e.printStackTrace();
			return false;
		}
		return true;
	}
	
	
	
	
	@Override
	public boolean uplReconBasefile(String string) {
		try(Connection con = datasource.getConnection()) {
			CallableStatement cs = con.prepareCall("{ call [dbo].[uplReconBaseFile](?) }");
			cs.setString(1, string);
			cs.execute();
			cs.close();

			con.close();

		} catch (Exception e) {
			e.printStackTrace();
			return false;
		}
		return true;
	}
	
	
	@Override
	public boolean uplConsoRegfile(String string) {
		try(Connection con = datasource.getConnection()) {
			CallableStatement cs = con.prepareCall("{ call [dbo].[uplReconRegisterFile](?) }");
			cs.setString(1, string);
			cs.execute();
			cs.close();

			con.close();

		} catch (Exception e) {
			e.printStackTrace();
			return false;
		}
		return true;
	}

//===================================================Export=======================================================================================================================================
	
	@Override
	public List<ReconModel> reconbaseExportfile(String startdate, String enddate) {

		final String query = "select Source,PolicyNo,DueDate,Type,ProductCode,Statcode,PRN,AuthDate,CLNTNUM,PAYAMT,Mode,AppNo,CustomerName\r\n"
				+ ",ProductCode2,Type2,AccountNo,IFSC,DisbursalDate,Remark,FinalRemarks,Ageing,TAT,DelayReason,UTRNAirwayBillNo,HoldReason from [payout].[dbo].[tbl_ReconWorkingBaseFile]  where convert(date,DueDate,105)  between '"
				+ startdate + "' and '" + enddate + "'";

		System.out.println(" " + query);
		return jdbcTemplate.query(query, new ResultSetExtractor<List<ReconModel>>() {
			@Override
			public List<ReconModel> extractData(ResultSet rs) throws SQLException, DataAccessException {
				List<ReconModel> studentList = new ArrayList<ReconModel>();
				while (rs.next()) {
					ReconModel student = new ReconModel(rs.getString(1), rs.getString(2),
							rs.getString(3), rs.getString(4), rs.getString(5),
							rs.getString(6),rs.getString(7), rs.getString(8),
							rs.getString(9),rs.getString(10), rs.getString(11),
							rs.getString(12),rs.getString(13), rs.getString(14),
							rs.getString(15),rs.getString(16), rs.getString(17),
							rs.getString(18),rs.getString(19), rs.getString(20),
							rs.getString(21),rs.getString(22),rs.getString(23),rs.getString(24),rs.getString(25));
					studentList.add(student);
				}
				return studentList;
			}
		});

	}

	@Override
	public List<ReconModel> reconBofile(String startdate, String enddate) {

		final String query = "select PolicyNo from [payout].[dbo].[tbl_ReconWorkingBaseFile]  where upl_date between '"
				+ startdate + "' and '" + enddate + "'";

		System.out.println(" " + query);
		return jdbcTemplate.query(query, new ResultSetExtractor<List<ReconModel>>() {
			@Override
			public List<ReconModel> extractData(ResultSet rs) throws SQLException, DataAccessException {
				List<ReconModel> studentList = new ArrayList<ReconModel>();
				while (rs.next()) {
					ReconModel student = new ReconModel(rs.getString(1));
					studentList.add(student);
				}
				return studentList;
			}
		});

	}

	//===================================================Export=======================================================================================================================================

	@Override
	public List<ReconPivotModel> reconPivotCountStatus(String startdate, String enddate) {
		
		String query="";
		
		List<ReconPivotModel> l=jdbcTemplate.query("SELECT DueDate,[Source], FinalRemarks, COUNT(*) AS count  FROM [payout].[dbo].[tbl_ReconWorkingBaseFile] where convert(date,DueDate,105)  between '" + startdate + "' and '" + enddate + "'" 
				+ "GROUP BY DueDate,[Source],FinalRemarks  ORDER BY DueDate ASC,[Source],FinalRemarks", new ReconRowMapper());
		
		return l;
	   
	}
	
	private static class ReconRowMapper implements RowMapper<ReconPivotModel>{

		@Override
		public ReconPivotModel mapRow(ResultSet rs, int rowNum) throws SQLException {
  

	
			ReconPivotModel reconPivotModel=new ReconPivotModel();
			reconPivotModel.setDueDate(rs.getString(1));
			reconPivotModel.setSource(rs.getString(2));
            reconPivotModel.setFinalRemarks(rs.getString(3));
			reconPivotModel.setCount(rs.getString(4));
			return reconPivotModel;
		}

	}


	

	// ===================================================Export=======================================================================================================================================

}
