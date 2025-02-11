package com.prodata.Payoutprocess.repo.impl;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.DataAccessException;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.ResultSetExtractor;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Service;

import com.prodata.Payoutprocess.model.PbModel;
import com.prodata.Payoutprocess.model.PbPivotModel;
import com.prodata.Payoutprocess.repo.PolicyBajarRepo;

@Service
public class PolicyBajarRepoImpl implements PolicyBajarRepo {

	@Autowired
	JdbcTemplate jdbcTemplate;

	@Override
	public List<String> fetchfileName() {

		return jdbcTemplate.queryForList("select [Filename] from [payout].[dbo].[tbl_PBInputFile] where Flag='Y'",
				String.class);
	}

	@Override
	public List<String> exportFetchFile() {
		return jdbcTemplate.queryForList("select [Filename] from [payout].[dbo].[tbl_PBExportFile] where Flag='Y'",
				String.class);
	}

	Calendar day = Calendar.getInstance();

	@Override
	public boolean executeQuery() {

//		jdbcTemplate.update(
//				"insert into  [payout].[dbo].[tbl_PBBaseFile](call_id,received_date,subtype,call_log_received_time,call_source,call_source_ref,policy_no,application_no,prn,final_remarks,mail_received_date_time,upl_date)\r\n"
//						+ "select  CallID,RecvdDate,SubType,recvdtime,Source,Reference,PolicyNo,ApplicationNo,PRN,REMARKS,MailRecdDateTime,upl_date from  [payout].[dbo].[tbl_PBCALLID] WHERE CallID NOT IN (SELECT call_id FROM tbl_PBBaseFile)");

		jdbcTemplate.update(
				"INSERT INTO [payout].[dbo].[tbl_PBBaseFile] \r\n"
				+ "    (call_id, received_date, subtype, call_log_received_time, call_source, call_source_ref, \r\n"
				+ "     policy_no, application_no, prn, final_remarks, mail_received_date_time, upl_date)\r\n"
				+ "SELECT CallID, RecvdDate, SubType, recvdtime, Source, Reference, \r\n"
				+ "       PolicyNo, ApplicationNo, PRN, REMARKS, MailRecdDateTime, upl_date \r\n"
				+ "FROM [payout].[dbo].[tbl_PBCALLID] PB\r\n"
				+ "WHERE NOT EXISTS (SELECT 1 FROM [payout].[dbo].[tbl_PBBaseFile] BF WHERE BF.call_id = PB.CallID)");

		
		
		jdbcTemplate.update(
				"update a set a.RecvedDateCNC=b.recvddatedateformat,a.subtype=b.subtype,a.policy_no=b.policyno,\r\n"
						+ "a.call_source=b.callsource,a.application_no=b.applicationno,a.call_source_ref=b.callsourceref,a.call_log_received_time=b.recvdtime from [payout].[dbo].[tbl_PBBaseFile] a , [payout].[dbo].[cncfile] b where a.call_id=b.callid");

		jdbcTemplate.update("update a set  a.call_source=b.Source,a.subtype=b.SubType,a.application_no=b.ApplicationNo,a.policy_no=b.PolicyNo,call_log_received_time=RecvdTime\r\n"
				+ "from [payout].[dbo].[tbl_PBBaseFile] a,[payout].[dbo].[tbl_PBCALLID]  b where a.call_source is null or call_source=''");
//		jdbcTemplate
//				.update("UPDATE [payout].[dbo].[tbl_PBBaseFile] SET call_log_date = SUBSTRING(call_log_date, 1, 11);");

		jdbcTemplate.update("update [payout].[dbo].[tbl_PBBaseFile]  set call_log_date=FORMAT(CAST(RecvedDateCNC AS DATE), 'dd-MM-yyyy') where call_log_date is  null\r\n"
				+ "or call_log_date=''");

		//		jdbcTemplate.update(
//				"UPDATE [payout].[dbo].[tbl_PBBaseFile] SET call_log_date = FORMAT(CAST(call_log_date AS DATE), 'dd-MM-yyyy') where [upl_date] =(SELECT CAST( GETDATE() AS Date) )");

		jdbcTemplate.update(
				"update a set a.date_assigned=b.Dateassign,a.time_assigned=b.Timeassign from [payout].[dbo].[tbl_PBBaseFile] a,[payout].[dbo].[tbl_pbBoRun] b where a.call_id=b.Callid");

//		jdbcTemplate.update("UPDATE [payout].[dbo].[tbl_PBBaseFile] SET date_assigned = FORMAT(CAST(date_assigned AS DATE), 'dd-MM-yyyy') where [upl_date] =(SELECT CAST( GETDATE() AS Date) )");
		jdbcTemplate.update(
				"update a set a.mode=b.payAmt  from [payout].[dbo].[tbl_PBBaseFile] a ,[payout].[dbo].[PBDisbursalSpool] b where a.prn=b.seqNo");

		jdbcTemplate.update("UPDATE [payout].[dbo].[tbl_PBCALLID] SET CurrentDate = SUBSTRING(CurrentDate, 1, 10)");
		jdbcTemplate.update(
				"update  a set a.call_log_date=b.CurrentDate from [payout].[dbo].[tbl_PBBaseFile] a,[payout].[dbo].[tbl_PBCALLID] b where a.call_id=b.CallID and a.call_log_date is  null or a.call_log_date=''");
		jdbcTemplate
				.update("update [payout].[dbo].[tbl_PBBaseFile] set till_date=received_date where till_date is null");
		jdbcTemplate.update(
				"update [payout].[dbo].[tbl_PBBaseFile] set ageing_1=DATEDIFF(day, CONVERT(DATE, call_log_date, 103), CONVERT(DATE, received_date, 103))");
		jdbcTemplate.update(
				"update  a set  a.rec_call_log_date_call_log_ageing=b.Tat from [payout].[dbo].[tbl_PBBaseFile] a,[payout].[dbo].[tbl_PBAgeing] b where a.[ageing_1]=b.Ageing");
		
		//new query 
		jdbcTemplate.update(
				"update [tbl_PBBaseFile]  set hold_reason=null ,today_hold_status=null");
		
		jdbcTemplate.update(
				"update a set a.today_hold_status=b.source from [payout].[dbo].[tbl_PBBaseFile] a,[payout].[dbo].[holdfile] b where a.policy_no=b.[contract no]");
		
		
		jdbcTemplate.update(
				"update a set a.disbursal_date=b.refundProcessedDate  from [payout].[dbo].[tbl_PBBaseFile] a ,[payout].[dbo].[tbl_PbWebReversalMaster] b where a.prn=b.prn");
		
//		jdbcTemplate.update(
//				"update a set a.prn_auth_date=b.postDate,a.disbursal_date=b.refundProcessedDate  from [payout].[dbo].[tbl_PBBaseFile] a ,[payout].[dbo].[tbl_PbWebReversalMaster] b where a.prn=b.prn and a.prn_auth_date is null");
	
		jdbcTemplate.update(
				"update a set a.prn_auth_date=b.postDate from [payout].[dbo].[tbl_PBBaseFile] a ,[payout].[dbo].[tbl_PbWebReversalMaster] b where a.prn=b.prn and a.prn_auth_date is null");
	
		jdbcTemplate.update(
				"UPDATE [payout].[dbo].[tbl_PBBaseFile] SET disbursal_date = FORMAT(CAST(SUBSTRING(disbursal_date, CHARINDEX('on ', disbursal_date) + 3, 9) AS DATE), 'dd-MM-yyyy') WHERE disbursal_date LIKE 'Web Reversal Processed on%'");
		
	
		jdbcTemplate.update(
				"update [payout].[dbo].[tbl_PBBaseFile] set payment_mode='EFT Processed' ,disbursal_status='Disbursed' where disbursal_date not in ('','Pending','PRN Reversed')");
		
		jdbcTemplate.update(
				"update [payout].[dbo].[tbl_PBBaseFile] set payment_mode='PRN Reversed', hold_status='PRN Reversed',hold_reason='PRN Reversed',disbursal_status='PRN Reversed' where disbursal_date='PRN Reversed'");
	
		jdbcTemplate.update(
				"update [payout].[dbo].[tbl_PBBaseFile] set payment_mode='Policy On Hold', hold_status='Policy On Hold',hold_reason='Requirement Pending',disbursal_status='Policy On Hold' where disbursal_date='Pending'");
	
		//  disbursal_status in ('Policy On Hold','') add this condition
		jdbcTemplate.update(
				"update  [payout].[dbo].[tbl_PBBaseFile] set hold_reason=today_hold_status,disbursal_status='Policy On Hold',payment_mode='Policy On Hold' where  (disbursal_status is null or disbursal_status in ('Policy On Hold','') ) and today_hold_status is not null");
		
		jdbcTemplate.update(
				"update  [payout].[dbo].[tbl_PBBaseFile] set disbursal_status='PRN Reversed', payment_mode='PRN Reversed' where  disbursal_status is null and disbursal_date like '%PRN Rever%'");

//		jdbcTemplate.update(
//				"update  [payout].[dbo].[tbl_PBBaseFile] set disbursal_status='Policy On Hold', payment_mode='Policy On Hold',hold_reason='Requirement Pending',hold_status='Policy On Hold' where  disbursal_status is null");
		
		
		jdbcTemplate.update(
				"update  [payout].[dbo].[tbl_PBBaseFile] set disbursal_status='Policy On Hold', payment_mode='Policy On Hold',hold_reason='Requirement Pending',hold_status='Policy On Hold' where ( disbursal_status is null or disbursal_status in ('Policy On Hold','') ) and hold_reason is null");
		
		jdbcTemplate.update(
				"update [payout].[dbo].[tbl_PBBaseFile] set hold_status='Policy On Hold',payment_mode='Policy On Hold'  where disbursal_status='Policy On Hold'");
		jdbcTemplate.update(
				"update [payout].[dbo].[tbl_PBBaseFile] set payment_mode='PRN Reversed', hold_status='PRN Reversed',hold_reason='PRN Reversed' where disbursal_status='PRN Reversed'");
		
		
		jdbcTemplate.update(
				"update [payout].[dbo].[tbl_PBBaseFile] set hold_status='Hold Released & Disbursed',hold_reason='-' where disbursal_status='Disbursed' and hold_status='Policy On Hold'");
		jdbcTemplate.update(
				"update [payout].[dbo].[tbl_PBBaseFile] set hold_status='Disbursed',hold_reason='-' where disbursal_status='Disbursed' and hold_status is null");
		jdbcTemplate.update(
				"update [payout].[dbo].[tbl_PBBaseFile] set ageing_2=DATEDIFF(day, CONVERT(DATE, call_log_date, 103), CONVERT(DATE, disbursal_date, 103)) where  hold_status='Disbursed'");
		jdbcTemplate.update(
				"update [payout].[dbo].[tbl_PBBaseFile] set ageing_2=DATEDIFF(day, CONVERT(DATE, call_log_date, 103), CONVERT(DATE, till_date, 103)) where hold_status!='Disbursed'");
		jdbcTemplate.update(
				"update  a set  a.disbursal_date_ageing_call_log_date=b.Tat from [payout].[dbo].[tbl_PBBaseFile] a, [payout].[dbo].[tbl_PBAgeing] b where a.ageing_2=b.Ageing");
		jdbcTemplate.update(
				"update [payout].[dbo].[tbl_PBBaseFile] set old_final_remarks=final_remarks where old_final_remarks is null ");
		jdbcTemplate.update(
				"update [payout].[dbo].[tbl_PBBaseFile] set final_remarks='Payment processed' where disbursal_status='Disbursed'");
		jdbcTemplate.update(
				"update  [payout].[dbo].[tbl_PBBaseFile] set ageing_1='0',rec_call_log_date_call_log_ageing='T + 0',\r\n"
						+ "ageing_2='0',disbursal_date_ageing_call_log_date='T + 0', payment_mode='Other than EFT',disbursal_status='Other than EFT', hold_reason='Other than EFT',\r\n"
						+ "hold_status='Other than EFT' where mode!='A'");

		
		if (Calendar.getInstance().get(Calendar.DAY_OF_WEEK) == 1) {
			jdbcTemplate.update(
					"update [payout].[dbo].[tbl_PBBaseFile]  set ageing_1='0' ,rec_call_log_date_call_log_ageing='T + 0',ageing_2='0',\r\n"
							+ "disbursal_date_ageing_call_log_date='T + 0' , remark='Call Log received after 6PM'  WHERE hold_status = 'Disbursed'  AND call_log_received_time > '18:00:00'\r\n"
							+ "  AND CONVERT(datetime, received_date, 103) = (SELECT MAX(CONVERT(datetime, received_date, 103)) FROM tbl_PBBaseFile)\r\n"
							+ "  AND CONVERT(datetime, call_log_date, 103) = DATEADD(day, -2, (SELECT MAX(CONVERT(datetime, received_date, 103)) FROM tbl_PBBaseFile));");
		} else {
			jdbcTemplate.update(
					"update [payout].[dbo].[tbl_PBBaseFile]  set ageing_1='0' ,rec_call_log_date_call_log_ageing='T + 0',ageing_2='0',\r\n"
							+ "disbursal_date_ageing_call_log_date='T + 0' , remark='Call Log received after 6PM'  WHERE hold_status = 'Disbursed'  AND call_log_received_time > '18:00:00'\r\n"
							+ "  AND CONVERT(datetime, received_date, 103) = (SELECT MAX(CONVERT(datetime, received_date, 103)) FROM tbl_PBBaseFile)\r\n"
							+ "  AND CONVERT(datetime, call_log_date, 103) = DATEADD(day, -1, (SELECT MAX(CONVERT(datetime, received_date, 103)) FROM tbl_PBBaseFile));");

		}
		jdbcTemplate.update("update  [payout].[dbo].[tbl_PBBaseFile] set ageing_1='0',ageing_2='0',rec_call_log_date_call_log_ageing='T + 0',disbursal_date_ageing_call_log_date='T + 0',remark='Already Disbursed' where ageing_2 like '%-%'");
		
		jdbcTemplate.update(
				"update  [payout].[dbo].[tbl_PBBaseFile] set ageing_1='0',ageing_2='0',rec_call_log_date_call_log_ageing='T + 0',\r\n"
						+ "disbursal_date_ageing_call_log_date='T + 0',remark='Call Log received on Sunday'\r\n"
						+ "where  hold_status = 'Disbursed' and  datename(dw ,CONVERT(datetime, call_log_date, 103))='Sunday'");
		jdbcTemplate
				.update("update a set a.ageing_1='0',a.ageing_2='0',a.rec_call_log_date_call_log_ageing='T + 0',\r\n"
						+ "a.disbursal_date_ageing_call_log_date='T + 0',a.remark=b.remark from  [payout].[dbo].[tbl_PBBaseFile] a,[payout].[dbo].[tbl_HolidayCallLog] b where a.call_log_date=b.CalllogDate");

		jdbcTemplate.update("update a set a.ageing_1='0',a.ageing_2='0',a.rec_call_log_date_call_log_ageing='T + 0',a.disbursal_date_ageing_call_log_date='T + 0',a.remark=b.Remark  from [payout].[dbo].[tbl_PBBaseFile] a,[payout].[dbo].[tbl_PBCallLogDate] b where a.call_log_date=b.CallLogDate");
		
		jdbcTemplate.update("update [payout].[dbo].[tbl_PBBaseFile] set  ageing_1='0',ageing_2='0',rec_call_log_date_call_log_ageing='T + 0',disbursal_date_ageing_call_log_date='T + 0'  where remark is not null");
		
		// new query 
		jdbcTemplate.update("update a set a.ProductCode=b.ProdCode  from [payout].[dbo].[tbl_PBBaseFile] a, [payout].[dbo].[tbl_PbLiveCnc] b where a.call_id=b.CallID");
		
		jdbcTemplate.update("update [payout].[dbo].[tbl_PBBaseFile]  set  UlipNonUlipStatus='Ulip'  where ProductCode like  '%U%'");
		
		jdbcTemplate.update("update [payout].[dbo].[tbl_PBBaseFile]  set  UlipNonUlipStatus='NonUlip'  where ProductCode not  like  '%U%'");

		
		jdbcTemplate.update("WITH p AS (SELECT ROW_NUMBER() OVER (PARTITION BY call_id ORDER BY call_id)\r\n"
				+ "AS seq,callidCount FROM [payout].[dbo].[tbl_PBBaseFile]) UPDATE p SET callidCount = seq");
		
		jdbcTemplate.update("delete from [payout].[dbo].[tbl_PBBaseFile] where callidCount='2'");
		
		jdbcTemplate.update("update [payout].[dbo].[tbl_PBBaseFile] set callidCount=null");
		
//		jdbcTemplate.update("");
		
		return false;
		
	}

	@Override
	public List<PbModel> pbMis(String startdate,String enddate){

//		jdbctemplate.update("update [payout].[dbo].[tbl_FinopsMISBaseFile] set RecvdDate = FORMAT(cast(RecvdDate as date),'dd-MMM-yyyy')");

		final String query = "select  received_date,mail_received_date_time,call_id,call_log_date,call_log_received_time,date_assigned,\r\n"
				+ "time_assigned,subtype,call_source,call_source_ref,policy_no,application_no,prn,mode,prn_auth_date,disbursal_date,final_remarks,\r\n"
				+ "payment_mode,disbursal_status,till_date,ageing_1,rec_call_log_date_call_log_ageing,ageing_2,disbursal_date_ageing_call_log_date,\r\n"
				+ "old_final_remarks,remark,hold_reason,hold_status,ProductCode,UlipNonUlipStatus  from [payout].[dbo].[tbl_PBBaseFile] WHERE convert(date,received_date,105)  between '"+ startdate + "' and '" + enddate + "'";

		return jdbcTemplate.query(query, new ResultSetExtractor<List<PbModel>>() {
			@Override
			public List<PbModel> extractData(ResultSet rs) throws SQLException, DataAccessException {
				List<PbModel> studentList = new ArrayList<PbModel>();
				while (rs.next()) {
					PbModel student = new PbModel(rs.getString(1), rs.getString(2), rs.getString(3), rs.getString(4),
							rs.getString(5), rs.getString(6), rs.getString(7), rs.getString(8), rs.getString(9),
							rs.getString(10), rs.getString(11), rs.getString(12), rs.getString(13), rs.getString(14),
							rs.getString(15), rs.getString(16), rs.getString(17), rs.getString(18), rs.getString(19),
							rs.getString(20), rs.getString(21), rs.getString(22), rs.getString(23), rs.getString(24),
							rs.getString(25), rs.getString(26), rs.getString(27), rs.getString(28),rs.getString(29), rs.getString(30));
					studentList.add(student);
				}
				return studentList;
			}
		});

	}

	@Override
	public List<PbModel> MisDisStatus() {
		
		List<PbModel> l=jdbcTemplate.query("select  call_source,disbursal_date_ageing_call_log_date,COUNT(*)  as count from [payout].[dbo].[tbl_PBBaseFile]  where hold_status='Disbursed' \r\n"
				+ "group by call_source,disbursal_date_ageing_call_log_date order by call_source,disbursal_date_ageing_call_log_date", new PBRowMapper());
		return l;
	}
	
	@Override
	public List<PbModel> MisHoldDisbursalStatus() {
		List<PbModel> l=jdbcTemplate.query("select  call_source,disbursal_date_ageing_call_log_date,COUNT(*)  as count from [payout].[dbo].[tbl_PBBaseFile]  where hold_status='Hold Released & Disbursed' \r\n"
			+ "group by call_source,disbursal_date_ageing_call_log_date order by call_source,disbursal_date_ageing_call_log_date", new PBRowMapper());
	return l;
    }

	@Override
	public List<PbModel> MisPolicyOnHoldStatus() {
		List<PbModel> l=jdbcTemplate.query("select  call_source,disbursal_date_ageing_call_log_date,COUNT(*)  as count from [payout].[dbo].[tbl_PBBaseFile]  where hold_status='Policy On Hold' \r\n"
				+ "group by call_source,disbursal_date_ageing_call_log_date order by call_source,disbursal_date_ageing_call_log_date", new PBRowMapper());
		return l;
    }

	
	
	private static class PBRowMapper implements  RowMapper<PbModel>{

		@Override
		public PbModel mapRow(ResultSet rs, int rowNum) throws SQLException {
			PbModel pb=new PbModel();
			pb.setCallSource(rs.getString("call_source"));
			pb.setDisbursalDateAgeingCallLogDate(rs.getString("disbursal_date_ageing_call_log_date"));
			pb.setCount(rs.getInt("count"));
			return pb;
		}
		
	}
	
	@Override
	public List<PbModel> MisHoldPenResonStatus() {
		List<PbModel> l=jdbcTemplate.query("select  hold_reason,disbursal_date_ageing_call_log_date,COUNT(*)  as count from [payout].[dbo].[tbl_PBBaseFile]  where hold_status='Policy On Hold' \r\n"
				+ "group by hold_reason,disbursal_date_ageing_call_log_date order by hold_reason,disbursal_date_ageing_call_log_date", new PBHoldResRowMapper());
		return l;
	    }

	
	private static class PBHoldResRowMapper implements  RowMapper<PbModel>{

		@Override
		public PbModel mapRow(ResultSet rs, int rowNum) throws SQLException {
			PbModel pb=new PbModel();
			pb.setHoldReason(rs.getString("hold_reason"));;
			pb.setDisbursalDateAgeingCallLogDate(rs.getString("disbursal_date_ageing_call_log_date"));
			pb.setCount(rs.getInt("count"));
			return pb;
		}
		
	}

	@Override
	public List<PbModel> MisCsuCorresStatus() {
		List<PbModel> l=jdbcTemplate.query("select received_date,disbursal_date_ageing_call_log_date,COUNT(*)  as count from [payout].[dbo].[tbl_PBBaseFile]  where call_source='CSU-Corres' \r\n"
				+ "group by received_date,disbursal_date_ageing_call_log_date order by received_date ASC,disbursal_date_ageing_call_log_date", new PBCSURowMapper());
		return l;
	    }
	

	@Override
	public List<PbModel> MisOtherCsuCorresStatus() {
		List<PbModel> l=jdbcTemplate.query("select received_date,disbursal_date_ageing_call_log_date,COUNT(*)  as count from [payout].[dbo].[tbl_PBBaseFile]  where call_source!='CSU-Corres' \r\n"
				+ "group by received_date,disbursal_date_ageing_call_log_date order by received_date ASC,disbursal_date_ageing_call_log_date", new PBCSURowMapper());
		return l;
	    }
	
	
	private static class PBCSURowMapper implements RowMapper<PbModel>{

		@Override
		public PbModel mapRow(ResultSet rs, int rowNum) throws SQLException {
			PbModel pb=new PbModel();
			pb.setReceivedDate(rs.getString("received_date"));;
			pb.setDisbursalDateAgeingCallLogDate(rs.getString("disbursal_date_ageing_call_log_date"));
			pb.setCount(rs.getInt("count"));
			return pb;
			
		}
		
	}

	@Override
	public List<PbModel> UlipStatus() {
		List<PbModel> l=jdbcTemplate.query("select disbursal_status,disbursal_date_ageing_call_log_date,COUNT(*)  as count from [payout].[dbo].[tbl_PBBaseFile]  where  subtype like '%Freelook%' and call_source_ref='Partner Servicing' and UlipNonUlipStatus='Ulip'\r\n"
				+ "group by disbursal_status,disbursal_date_ageing_call_log_date order by disbursal_status,disbursal_date_ageing_call_log_date", new PBUlipRowMapper());
		return l;

}
	
	@Override
	public List<PbModel> NonUlipStatus() {
		List<PbModel> l=jdbcTemplate.query("select disbursal_status,disbursal_date_ageing_call_log_date,COUNT(*)  as count from [payout].[dbo].[tbl_PBBaseFile]  where  subtype like '%Freelook%' and call_source_ref='Partner Servicing' and UlipNonUlipStatus='NonUlip'\r\n"
				+ "group by disbursal_status,disbursal_date_ageing_call_log_date order by disbursal_status,disbursal_date_ageing_call_log_date", new PBUlipRowMapper());
		return l;

}

	
	


	
	private static class PBUlipRowMapper implements RowMapper<PbModel>{

		@Override
		public PbModel mapRow(ResultSet rs, int rowNum) throws SQLException {
			
			PbModel pbModel=new PbModel();
			pbModel.setDisbursalStatus(rs.getString("disbursal_status"));
            pbModel.setDisbursalDateAgeingCallLogDate(rs.getString("disbursal_date_ageing_call_log_date"));
			pbModel.setCount(rs.getInt("count"));
			return pbModel;
		}
		
		
	}
	
	
	


	
	@Override
	public List<PbPivotModel> MisDisbursalStatus() {
		List<PbPivotModel> l=jdbcTemplate.query("select received_date,disbursal_date_ageing_call_log_date,payment_mode,COUNT(*)  as count  from [payout].[dbo].[tbl_PBBaseFile]  \r\n"
				+ "group by received_date,disbursal_date_ageing_call_log_date,payment_mode order by received_date ASC, disbursal_date_ageing_call_log_date ,payment_mode", new PBDisRowMapper());
		return l;
	    }

	private static class PBDisRowMapper implements RowMapper<PbPivotModel>{

		@Override
		public PbPivotModel mapRow(ResultSet rs, int rowNum) throws SQLException {
			
			PbPivotModel pbModel = new PbPivotModel();
//			PbModel pb=new PbModel();
			pbModel.setRecvdDate(rs.getString("received_date"));;
			pbModel.setDisAging(rs.getString("disbursal_date_ageing_call_log_date"));
			pbModel.setPaymentMode(rs.getString("payment_mode"));
			pbModel.setCout(rs.getString("count"));
			return pbModel;
			
		}
		
	}

	

	
}
