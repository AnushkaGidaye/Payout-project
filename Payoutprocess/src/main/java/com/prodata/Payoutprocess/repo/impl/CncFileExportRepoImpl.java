package com.prodata.Payoutprocess.repo.impl;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.DataAccessException;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.ResultSetExtractor;
import org.springframework.stereotype.Service;

import com.prodata.Payoutprocess.model.ExRefundModel;
import com.prodata.Payoutprocess.model.ExportCncFile;
import com.prodata.Payoutprocess.repo.CncFileExportRepo;

@Service
public class CncFileExportRepoImpl implements CncFileExportRepo {

	@Autowired
	private JdbcTemplate jdbcTemplate;

	@Override
	public List<ExportCncFile> Companyinitiated() {

		final String query = "select callid,recvddatedateformat,calltype,subtype,callcategory,policyno,owner,callsource,location1,state,calldesc,custid,applicationno,callstatus,tatdate,expectedclosuredatetime,todadate,committat,days,ageing,escage,tatstatus,recvdby,callsourceref,prodcode,nri,recvdtime,callalerts,modeofdispatch,expresspayout,agentid,advisorname,affinitynonaffinity from [payout].[dbo].[cncfile]  where subtype in ('Annuity Regular payout','Foreclosure Payout','Survival-benefit Payout','Maturity Payout') and upl_date=(SELECT CAST( GETDATE() AS Date ))";

		return jdbcTemplate.query(query, new ResultSetExtractor<List<ExportCncFile>>() {
			@Override
			public List<ExportCncFile> extractData(ResultSet rs) throws SQLException, DataAccessException {
				List<ExportCncFile> studentList = new ArrayList<ExportCncFile>();
				while (rs.next()) {
					ExportCncFile student = new ExportCncFile(rs.getString(1), rs.getString(2), rs.getString(3),
							rs.getString(4), rs.getString(5), rs.getString(6), rs.getString(7), rs.getString(8),
							rs.getString(9), rs.getString(10), rs.getString(11), rs.getString(12), rs.getString(13),
							rs.getString(14), rs.getString(15), rs.getString(16), rs.getString(17), rs.getString(18),
							rs.getString(19), rs.getString(20), rs.getString(21), rs.getString(22), rs.getString(23),
							rs.getString(24), rs.getString(25), rs.getString(26), rs.getString(27), rs.getString(28),
							rs.getString(29), rs.getString(30), rs.getString(31), rs.getString(32), rs.getString(33));
					studentList.add(student);
				}
				return studentList;
			}
		});
	}

	@Override
	public List<ExportCncFile> SUPW(String param) {

		final String query = "select callid,recvddatedateformat,calltype,subtype,callcategory,policyno,owner,callsource,location1,state,calldesc,custid,applicationno,callstatus,tatdate,expectedclosuredatetime,todadate,committat,days,ageing,escage,tatstatus,recvdby,callsourceref,prodcode,nri,recvdtime,callalerts,modeofdispatch,expresspayout,agentid,advisorname,affinitynonaffinity from [payout].[dbo].[cncfile]  where subtype in ("
				+ param + ")";

		return jdbcTemplate.query(query, new ResultSetExtractor<List<ExportCncFile>>() {
			@Override
			public List<ExportCncFile> extractData(ResultSet rs) throws SQLException, DataAccessException {
				List<ExportCncFile> studentList = new ArrayList<ExportCncFile>();
				while (rs.next()) {
					ExportCncFile student = new ExportCncFile(rs.getString(1), rs.getString(2), rs.getString(3),
							rs.getString(4), rs.getString(5), rs.getString(6), rs.getString(7), rs.getString(8),
							rs.getString(9), rs.getString(10), rs.getString(11), rs.getString(12), rs.getString(13),
							rs.getString(14), rs.getString(15), rs.getString(16), rs.getString(17), rs.getString(18),
							rs.getString(19), rs.getString(20), rs.getString(21), rs.getString(22), rs.getString(23),
							rs.getString(24), rs.getString(25), rs.getString(26), rs.getString(27), rs.getString(28),
							rs.getString(29), rs.getString(30), rs.getString(31), rs.getString(32), rs.getString(33));
					studentList.add(student);
				}
				return studentList;
			}
		});
	}

	@Override
	public List<ExportCncFile> TOF() {

		final String query = "select callid,recvddatedateformat,calltype,subtype,callcategory,policyno,owner,callsource,location1,state,calldesc,custid,applicationno,callstatus,tatdate,expectedclosuredatetime,todadate,committat,days,ageing,escage,tatstatus,recvdby,callsourceref,prodcode,nri,recvdtime,callalerts,modeofdispatch,expresspayout,agentid,advisorname,affinitynonaffinity from [payout].[dbo].[cncfile]  where subtype in ('Transfer Of Funds Towards Re-Investment','Refund Cheque Resubmitted','Payout Chq Towards Reinvestment','Direct Policy Transfer','Payout chq towards Renewal') and upl_date=(SELECT CAST( GETDATE() AS Date ))";

		return jdbcTemplate.query(query, new ResultSetExtractor<List<ExportCncFile>>() {
			@Override
			public List<ExportCncFile> extractData(ResultSet rs) throws SQLException, DataAccessException {
				List<ExportCncFile> studentList = new ArrayList<ExportCncFile>();
				while (rs.next()) {
					ExportCncFile student = new ExportCncFile(rs.getString(1), rs.getString(2), rs.getString(3),
							rs.getString(4), rs.getString(5), rs.getString(6), rs.getString(7), rs.getString(8),
							rs.getString(9), rs.getString(10), rs.getString(11), rs.getString(12), rs.getString(13),
							rs.getString(14), rs.getString(15), rs.getString(16), rs.getString(17), rs.getString(18),
							rs.getString(19), rs.getString(20), rs.getString(21), rs.getString(22), rs.getString(23),
							rs.getString(24), rs.getString(25), rs.getString(26), rs.getString(27), rs.getString(28),
							rs.getString(29), rs.getString(30), rs.getString(31), rs.getString(32), rs.getString(33));
					studentList.add(student);
				}
				return studentList;
			}
		});
	}

	@Override
	public List<ExportCncFile> FLCFI() {

		final String query = "select callid,recvddatedateformat,calltype,subtype,callcategory,policyno,owner,callsource,location1,state,calldesc,custid,applicationno,callstatus,tatdate,expectedclosuredatetime,todadate,committat,days,ageing,escage,tatstatus,recvdby,callsourceref,prodcode,nri,recvdtime,callalerts,modeofdispatch,expresspayout,agentid,advisorname,affinitynonaffinity from [payout].[dbo].[cncfile]  where subtype in ('Refund of premiums','Freelook Refund','Freelook Misselling Refund','Fraud Refund','NPS – Freelook Refund') and upl_date=(SELECT CAST( GETDATE() AS Date ))";

		return jdbcTemplate.query(query, new ResultSetExtractor<List<ExportCncFile>>() {
			@Override
			public List<ExportCncFile> extractData(ResultSet rs) throws SQLException, DataAccessException {
				List<ExportCncFile> studentList = new ArrayList<ExportCncFile>();
				while (rs.next()) {
					ExportCncFile student = new ExportCncFile(rs.getString(1), rs.getString(2), rs.getString(3),
							rs.getString(4), rs.getString(5), rs.getString(6), rs.getString(7), rs.getString(8),
							rs.getString(9), rs.getString(10), rs.getString(11), rs.getString(12), rs.getString(13),
							rs.getString(14), rs.getString(15), rs.getString(16), rs.getString(17), rs.getString(18),
							rs.getString(19), rs.getString(20), rs.getString(21), rs.getString(22), rs.getString(23),
							rs.getString(24), rs.getString(25), rs.getString(26), rs.getString(27), rs.getString(28),
							rs.getString(29), rs.getString(30), rs.getString(31), rs.getString(32), rs.getString(33));
					studentList.add(student);
				}
				return studentList;
			}
		});
	}

	@Override
	public List<ExportCncFile> NBR() {

		final String query = "select callid,recvddatedateformat,calltype,subtype,callcategory,policyno,owner,callsource,location1,state,calldesc,custid,applicationno,callstatus,tatdate,expectedclosuredatetime,todadate,committat,days,ageing,escage,tatstatus,recvdby,callsourceref,prodcode,nri,recvdtime,callalerts,modeofdispatch,expresspayout,agentid,advisorname,affinitynonaffinity from [payout].[dbo].[cncfile]  where subtype in ('New Business Refund') and upl_date=(SELECT CAST( GETDATE() AS Date ))";

		return jdbcTemplate.query(query, new ResultSetExtractor<List<ExportCncFile>>() {
			@Override
			public List<ExportCncFile> extractData(ResultSet rs) throws SQLException, DataAccessException {
				List<ExportCncFile> studentList = new ArrayList<ExportCncFile>();
				while (rs.next()) {
					ExportCncFile student = new ExportCncFile(rs.getString(1), rs.getString(2), rs.getString(3),
							rs.getString(4), rs.getString(5), rs.getString(6), rs.getString(7), rs.getString(8),
							rs.getString(9), rs.getString(10), rs.getString(11), rs.getString(12), rs.getString(13),
							rs.getString(14), rs.getString(15), rs.getString(16), rs.getString(17), rs.getString(18),
							rs.getString(19), rs.getString(20), rs.getString(21), rs.getString(22), rs.getString(23),
							rs.getString(24), rs.getString(25), rs.getString(26), rs.getString(27), rs.getString(28),
							rs.getString(29), rs.getString(30), rs.getString(31), rs.getString(32), rs.getString(33));
					studentList.add(student);
				}
				return studentList;
			}
		});
	}

	@Override
	public List<ExportCncFile> GroupandI_Bank() {

		final String query = "select callid,recvddatedateformat,calltype,subtype,callcategory,policyno,owner,callsource,location1,state,calldesc,custid,applicationno,callstatus,tatdate,expectedclosuredatetime,todadate,committat,days,ageing,escage,tatstatus,recvdby,callsourceref,prodcode,nri,recvdtime,callalerts,modeofdispatch,expresspayout,agentid,advisorname,affinitynonaffinity from [payout].[dbo].[cncfile]  where subtype in ('I-Bank Refund of Premiums','Surrender','Excess Refunds-Post Issuance','Excess Refunds- Pre Issuance','New Business Refund','Freelook Refund','Group-New Business Refund','Refund of premiums') and upl_date=(SELECT CAST( GETDATE() AS Date ))";

		return jdbcTemplate.query(query, new ResultSetExtractor<List<ExportCncFile>>() {
			@Override
			public List<ExportCncFile> extractData(ResultSet rs) throws SQLException, DataAccessException {
				List<ExportCncFile> studentList = new ArrayList<ExportCncFile>();
				while (rs.next()) {
					ExportCncFile student = new ExportCncFile(rs.getString(1), rs.getString(2), rs.getString(3),
							rs.getString(4), rs.getString(5), rs.getString(6), rs.getString(7), rs.getString(8),
							rs.getString(9), rs.getString(10), rs.getString(11), rs.getString(12), rs.getString(13),
							rs.getString(14), rs.getString(15), rs.getString(16), rs.getString(17), rs.getString(18),
							rs.getString(19), rs.getString(20), rs.getString(21), rs.getString(22), rs.getString(23),
							rs.getString(24), rs.getString(25), rs.getString(26), rs.getString(27), rs.getString(28),
							rs.getString(29), rs.getString(30), rs.getString(31), rs.getString(32), rs.getString(33));
					studentList.add(student);
				}
				return studentList;
			}
		});
	}

	@Override
	public List<ExportCncFile> Ex_Refund() {

		final String query = "select callid,recvddatedateformat,calltype,subtype,callcategory,policyno,owner,callsource,location1,state,calldesc,custid,applicationno,callstatus,tatdate,expectedclosuredatetime,todadate,committat,days,ageing,escage,tatstatus,recvdby,callsourceref,prodcode,nri,recvdtime,callalerts,modeofdispatch,expresspayout,agentid,advisorname,affinitynonaffinity from [payout].[dbo].[cncfile]  where subtype in ('Excess Refunds- Pre Issuance','Excess Refunds-Post Issuance') and upl_date=(SELECT CAST( GETDATE() AS Date ))";

		return jdbcTemplate.query(query, new ResultSetExtractor<List<ExportCncFile>>() {
			@Override
			public List<ExportCncFile> extractData(ResultSet rs) throws SQLException, DataAccessException {
				List<ExportCncFile> studentList = new ArrayList<ExportCncFile>();
				while (rs.next()) {
					ExportCncFile student = new ExportCncFile(rs.getString(1), rs.getString(2), rs.getString(3),
							rs.getString(4), rs.getString(5), rs.getString(6), rs.getString(7), rs.getString(8),
							rs.getString(9), rs.getString(10), rs.getString(11), rs.getString(12), rs.getString(13),
							rs.getString(14), rs.getString(15), rs.getString(16), rs.getString(17), rs.getString(18),
							rs.getString(19), rs.getString(20), rs.getString(21), rs.getString(22), rs.getString(23),
							rs.getString(24), rs.getString(25), rs.getString(26), rs.getString(27), rs.getString(28),
							rs.getString(29), rs.getString(30), rs.getString(31), rs.getString(32), rs.getString(33));
					studentList.add(student);
				}
				return studentList;
			}
		});
	}
	
	@Override
	public List<ExRefundModel> exRefundfile(String startdate, String enddate) {

		final String query = "select PRN,CustomerName,ContractNo,CallID,GrossAmount,NetAmt,TDSAmt,ClientID,ProductCode,ReqnType,PaymentReason,Type,Category,CONVERT(VARCHAR(10), CallLogDate, 23),CONVERT(VARCHAR(10), DisbursalDate, 23),Entity,ChannelDescription,CallDescription,Amt2,tag1,Flag,Remarks from [payout].[dbo].[tbl_ExRefund] where upl_date  between '"+ startdate + "' and '" + enddate + "'";
		
		System.out.println(" "+query);
		
		return jdbcTemplate.query(query, new ResultSetExtractor<List<ExRefundModel>>() {
			@Override
			public List<ExRefundModel> extractData(ResultSet rs) throws SQLException, DataAccessException {
				List<ExRefundModel> studentList = new ArrayList<ExRefundModel>();
				while (rs.next()) {
					ExRefundModel student = new ExRefundModel(rs.getString(1), rs.getString(2), rs.getString(3),
							rs.getString(4), rs.getString(5), rs.getString(6), rs.getString(7), rs.getString(8),
							rs.getString(9), rs.getString(10), rs.getString(11), rs.getString(12), rs.getString(13),
							rs.getString(14), rs.getString(15), rs.getString(16), rs.getString(17), rs.getString(18),
							rs.getString(19), rs.getString(20), rs.getString(21), rs.getString(22));
					studentList.add(student);
				}
				return studentList;
			}
		});
	}

	
	@Override
	public List<ExRefundModel> exRefundfile() {

		final String query = "select PRN,CustomerName,ContractNo,CallID,GrossAmount,NetAmt,TDSAmt,ClientID,ProductCode,ReqnType,PaymentReason,Type,Category,CONVERT(VARCHAR(10), CallLogDate, 23),CONVERT(VARCHAR(10), DisbursalDate, 23),Entity,ChannelDescription,CallDescription,Amt2,tag1,Flag,Remarks from [payout].[dbo].[tbl_ExRefund] where SpoolFlag9AM='Y' and todayflag is null";
		
//		System.out.println(" "+query);
		
		return jdbcTemplate.query(query, new ResultSetExtractor<List<ExRefundModel>>() {
			@Override
			public List<ExRefundModel> extractData(ResultSet rs) throws SQLException, DataAccessException {
				List<ExRefundModel> studentList = new ArrayList<ExRefundModel>();
				while (rs.next()) {
					ExRefundModel student = new ExRefundModel(rs.getString(1), rs.getString(2), rs.getString(3),
							rs.getString(4), rs.getString(5), rs.getString(6), rs.getString(7), rs.getString(8),
							rs.getString(9), rs.getString(10), rs.getString(11), rs.getString(12), rs.getString(13),
							rs.getString(14), rs.getString(15), rs.getString(16), rs.getString(17), rs.getString(18),
							rs.getString(19), rs.getString(20), rs.getString(21), rs.getString(22));
					studentList.add(student);
				}
				return studentList;
			}
		});
	}
	
	
	@Override
	public List<ExRefundModel> exRefund4pmfile() {

		final String query = "select PRN,CustomerName,ContractNo,CallID,GrossAmount,NetAmt,TDSAmt,ClientID,ProductCode,ReqnType,PaymentReason,Type,Category,CONVERT(VARCHAR(10), CallLogDate, 23),CONVERT(VARCHAR(10), DisbursalDate, 23),Entity,ChannelDescription,CallDescription,Amt2,tag1,Flag,Remarks from [payout].[dbo].[tbl_ExRefund] where SpoolFlag4PM='Y' and todayflag is null";
		
//		System.out.println(" "+query);
		
		return jdbcTemplate.query(query, new ResultSetExtractor<List<ExRefundModel>>() {
			@Override
			public List<ExRefundModel> extractData(ResultSet rs) throws SQLException, DataAccessException {
				List<ExRefundModel> studentList = new ArrayList<ExRefundModel>();
				while (rs.next()) {
					ExRefundModel student = new ExRefundModel(rs.getString(1), rs.getString(2), rs.getString(3),
							rs.getString(4), rs.getString(5), rs.getString(6), rs.getString(7), rs.getString(8),
							rs.getString(9), rs.getString(10), rs.getString(11), rs.getString(12), rs.getString(13),
							rs.getString(14), rs.getString(15), rs.getString(16), rs.getString(17), rs.getString(18),
							rs.getString(19), rs.getString(20), rs.getString(21), rs.getString(22));
					studentList.add(student);
				}
				return studentList;
			}
		});
	}

	@Override
	public List<ExRefundModel> exRefund6pmfile() {

		final String query = "select PRN,CustomerName,ContractNo,CallID,GrossAmount,NetAmt,TDSAmt,ClientID,ProductCode,ReqnType,PaymentReason,Type,Category,CONVERT(VARCHAR(10), CallLogDate, 23),CONVERT(VARCHAR(10), DisbursalDate, 23),Entity,ChannelDescription,CallDescription,Amt2,tag1,Flag,Remarks from [payout].[dbo].[tbl_ExRefund] where SpoolFlag6PM='Y' and todayflag is null";
		
//		System.out.println(" "+query);
		
		return jdbcTemplate.query(query, new ResultSetExtractor<List<ExRefundModel>>() {
			@Override
			public List<ExRefundModel> extractData(ResultSet rs) throws SQLException, DataAccessException {
				List<ExRefundModel> studentList = new ArrayList<ExRefundModel>();
				while (rs.next()) {
					ExRefundModel student = new ExRefundModel(rs.getString(1), rs.getString(2), rs.getString(3),
							rs.getString(4), rs.getString(5), rs.getString(6), rs.getString(7), rs.getString(8),
							rs.getString(9), rs.getString(10), rs.getString(11), rs.getString(12), rs.getString(13),
							rs.getString(14), rs.getString(15), rs.getString(16), rs.getString(17), rs.getString(18),
							rs.getString(19), rs.getString(20), rs.getString(21), rs.getString(22));
					studentList.add(student);
				}
				return studentList;
			}
		});
	}

	@Override
	public List<ExRefundModel> exRefund8pmfile() {

		final String query = "select PRN,CustomerName,ContractNo,CallID,GrossAmount,NetAmt,TDSAmt,ClientID,ProductCode,ReqnType,PaymentReason,Type,Category,CONVERT(VARCHAR(10), CallLogDate, 23),CONVERT(VARCHAR(10), DisbursalDate, 23),Entity,ChannelDescription,CallDescription,Amt2,tag1,Flag,Remarks from [payout].[dbo].[tbl_ExRefund] where SpoolFlag8PM='Y' and todayflag is null";
		
		System.out.println(" "+query);
		
		return jdbcTemplate.query(query, new ResultSetExtractor<List<ExRefundModel>>() {
			@Override
			public List<ExRefundModel> extractData(ResultSet rs) throws SQLException, DataAccessException {
				List<ExRefundModel> studentList = new ArrayList<ExRefundModel>();
				while (rs.next()) {
					ExRefundModel student = new ExRefundModel(rs.getString(1), rs.getString(2), rs.getString(3),
							rs.getString(4), rs.getString(5), rs.getString(6), rs.getString(7), rs.getString(8),
							rs.getString(9), rs.getString(10), rs.getString(11), rs.getString(12), rs.getString(13),
							rs.getString(14), rs.getString(15), rs.getString(16), rs.getString(17), rs.getString(18),
							rs.getString(19), rs.getString(20), rs.getString(21), rs.getString(22));
					studentList.add(student);
				}
				return studentList;
			}
		});
	}

	@Override
	public List<ExportCncFile> Legal() {

		final String query = "";

		return jdbcTemplate.query(query, new ResultSetExtractor<List<ExportCncFile>>() {
			@Override
			public List<ExportCncFile> extractData(ResultSet rs) throws SQLException, DataAccessException {
				List<ExportCncFile> studentList = new ArrayList<ExportCncFile>();
				while (rs.next()) {
					ExportCncFile student = new ExportCncFile(rs.getString(1), rs.getString(2), rs.getString(3),
							rs.getString(4), rs.getString(5), rs.getString(6), rs.getString(7), rs.getString(8),
							rs.getString(9), rs.getString(10), rs.getString(11), rs.getString(12), rs.getString(13),
							rs.getString(14), rs.getString(15), rs.getString(16), rs.getString(17), rs.getString(18),
							rs.getString(19), rs.getString(20), rs.getString(21), rs.getString(22), rs.getString(23),
							rs.getString(24), rs.getString(25), rs.getString(26), rs.getString(27), rs.getString(28),
							rs.getString(29), rs.getString(30), rs.getString(31), rs.getString(32), rs.getString(33));
					studentList.add(student);
				}
				return studentList;
			}
		});
	}

	@Override
	public List<ExportCncFile> Cheq_reprocessing_revalidation() {

		final String query = "select callid,recvddatedateformat,calltype,subtype,callcategory,policyno,owner,callsource,location1,state,calldesc,custid,applicationno,callstatus,tatdate,expectedclosuredatetime,todadate,committat,days,ageing,escage,tatstatus,recvdby,callsourceref,prodcode,nri,recvdtime,callalerts,modeofdispatch,expresspayout,agentid,advisorname,affinitynonaffinity from [payout].[dbo].[cncfile]  where subtype in ('Cheque Reprocessing/Revalidation') and callsource != 'Finops' and upl_date=(SELECT CAST( GETDATE() AS Date ))";

		return jdbcTemplate.query(query, new ResultSetExtractor<List<ExportCncFile>>() {
			@Override
			public List<ExportCncFile> extractData(ResultSet rs) throws SQLException, DataAccessException {
				List<ExportCncFile> studentList = new ArrayList<ExportCncFile>();
				while (rs.next()) {
					ExportCncFile student = new ExportCncFile(rs.getString(1), rs.getString(2), rs.getString(3),
							rs.getString(4), rs.getString(5), rs.getString(6), rs.getString(7), rs.getString(8),
							rs.getString(9), rs.getString(10), rs.getString(11), rs.getString(12), rs.getString(13),
							rs.getString(14), rs.getString(15), rs.getString(16), rs.getString(17), rs.getString(18),
							rs.getString(19), rs.getString(20), rs.getString(21), rs.getString(22), rs.getString(23),
							rs.getString(24), rs.getString(25), rs.getString(26), rs.getString(27), rs.getString(28),
							rs.getString(29), rs.getString(30), rs.getString(31), rs.getString(32), rs.getString(33));
					studentList.add(student);
				}
				return studentList;
			}
		});
	}

	@Override
	public List<ExportCncFile> Other(String param) {

		final String query = "select callid,recvddatedateformat,calltype,subtype,callcategory,policyno,owner,callsource,location1,state,calldesc,custid,applicationno,callstatus,tatdate,expectedclosuredatetime,todadate,committat,days,ageing,escage,tatstatus,recvdby,callsourceref,prodcode,nri,recvdtime,callalerts,modeofdispatch,expresspayout,agentid,advisorname,affinitynonaffinity from [payout].[dbo].[cncfile]  where subtype in ("
				+ param + ")";

		return jdbcTemplate.query(query, new ResultSetExtractor<List<ExportCncFile>>() {
			@Override
			public List<ExportCncFile> extractData(ResultSet rs) throws SQLException, DataAccessException {
				List<ExportCncFile> studentList = new ArrayList<ExportCncFile>();
				while (rs.next()) {
					ExportCncFile student = new ExportCncFile(rs.getString(1), rs.getString(2), rs.getString(3),
							rs.getString(4), rs.getString(5), rs.getString(6), rs.getString(7), rs.getString(8),
							rs.getString(9), rs.getString(10), rs.getString(11), rs.getString(12), rs.getString(13),
							rs.getString(14), rs.getString(15), rs.getString(16), rs.getString(17), rs.getString(18),
							rs.getString(19), rs.getString(20), rs.getString(21), rs.getString(22), rs.getString(23),
							rs.getString(24), rs.getString(25), rs.getString(26), rs.getString(27), rs.getString(28),
							rs.getString(29), rs.getString(30), rs.getString(31), rs.getString(32), rs.getString(33));
					studentList.add(student);
				}
				return studentList;
			}
		});
	}

	




}
