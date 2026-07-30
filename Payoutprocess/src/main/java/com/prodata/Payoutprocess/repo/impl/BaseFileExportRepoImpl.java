package com.prodata.Payoutprocess.repo.impl;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.List;

import javax.servlet.http.HttpSession;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.DataAccessException;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.ResultSetExtractor;
import org.springframework.stereotype.Repository;

import com.prodata.Payoutprocess.model.ExportFC24;
import com.prodata.Payoutprocess.model.ExportHoldBifurcation;
import com.prodata.Payoutprocess.model.ExportIBankManual;
import com.prodata.Payoutprocess.model.ExportMandateVerification;
import com.prodata.Payoutprocess.model.ExportOneRsData;
import com.prodata.Payoutprocess.model.ExportPayoutFile;
import com.prodata.Payoutprocess.model.ExportReferToIpru;
import com.prodata.Payoutprocess.model.ExportSummaryBaseFile;
import com.prodata.Payoutprocess.model.Export_BulkCallCreation;
import com.prodata.Payoutprocess.model.Export_DiscrepancyFile;
import com.prodata.Payoutprocess.model.Export_MandateAttachFile;
import com.prodata.Payoutprocess.model.Export_SamplingFile;
import com.prodata.Payoutprocess.model.Export_SamplingFile_Second;
import com.prodata.Payoutprocess.model.Export_re1uplcordy;
import com.prodata.Payoutprocess.model.ExportcallClosure;
import com.prodata.Payoutprocess.model.ReferToRepatModel;
import com.prodata.Payoutprocess.model.UserModel;
import com.prodata.Payoutprocess.repo.BaseFileExportRepo;

@Repository
public class BaseFileExportRepoImpl implements BaseFileExportRepo {

	@Autowired
	private JdbcTemplate jdbcTemplate;

	@Override
	public List<ExportPayoutFile> exportpayoutfile(String startdate, String enddate) {

		final String query = "select [contractno],[maturitydate],[type],[appno],[calldesc],[recvd],[epmac],[truefasle],[mandaterefno],[reqntype],[effectivedate],[bankacc],[bankaccno],[mandatestatus],[ifsccode],[newifsc],[type1],[mode],[nmcode],[deathdate],[srcebus],[trusteeclientid],[trusteename],[assigneeid],[assigneename],[clientnumber],[custfullname],[rs1name],bank_remark,[remark] from [payout].[dbo].[payoutfile] where convert(date,maturitydate,105) between '"
				+ startdate + "' and '" + enddate + "'";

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
	public int exportfc24() {

		int rowcountfc24 = jdbcTemplate.queryForObject(
				"select count(*) from [payout].[dbo].[payoutfile] where [accno remark]='Mandate Acc' and reqntype in ('F','G') and finalRemark = 'OK TO PROCESS'",
				Integer.class);

		return rowcountfc24;

	}

	@Override
	public List<ExportFC24> paymandateatt(String startdate, String enddate, int offset, int rownum) {

		final String query = "select contractno,reqntype,'01',nmcode,ifsccode,bankaccno,'S',custfullname,'','','',branchname,'','','','',clientnumber,'' from (select record = ROW_NUMBER() over(order by contractno asc) ,* from [payout].[dbo].[payoutfile] where and [accno remark]='Mandate Acc' and reqntype in ('F','G') and finalRemark = 'OK TO PROCESS' order by contractno asc offset "
				+ offset + " rows) as countif where countif.record <= " + rownum
				+ " and [accno remark]='Mandate Acc' and reqntype in ('F','G') and finalRemark = 'OK TO PROCESS'";

		return jdbcTemplate.query(query, new ResultSetExtractor<List<ExportFC24>>() {
			@Override
			public List<ExportFC24> extractData(ResultSet rs) throws SQLException, DataAccessException {
				List<ExportFC24> studentList = new ArrayList<ExportFC24>();
				while (rs.next()) {
					ExportFC24 student = new ExportFC24(rs.getString(1), rs.getString(2), rs.getString(3),
							rs.getString(4), rs.getString(5), rs.getString(6), rs.getString(7), rs.getString(8),
							rs.getString(9), rs.getString(10), rs.getString(11), rs.getString(12), rs.getString(13),
							rs.getString(14), rs.getString(15), rs.getString(16), rs.getString(17), rs.getString(18));
					studentList.add(student);
				}
				return studentList;
			}
		});
	}

	@Override
	public int exportcount() {

		int rowcountbulkfile = jdbcTemplate.queryForObject(
				"select count(*) from [payout].[dbo].[payoutfile] where [accno remark] in ('Mandate Acc','Epm Acc') and remark='Need To Be Check'",
				Integer.class);

		return rowcountbulkfile;

	}

	@Override
	public List<Export_BulkCallCreation> exportbulkcall(String startdate, String enddate, int offset, int rownum) {

		final String query = "select contractno,appno,'dbo.customer','00000000','00000000','ipru33338','InternalTrackin','Settlements','Payouts','Refund of premiums','','','NULL','Please refer approval and process payout','Finops','Analysis','','' from (select record = ROW_NUMBER() over(order by contractno asc) ,* from [payout].[dbo].[payoutfile] where [accno remark] in ('Mandate Acc','Epm Acc') and remark='Need To Be Check' order by contractno asc offset "
				+ offset + " rows) as countif where countif.record <= " + rownum
				+ " and [accno remark] in ('Mandate Acc','Epm Acc') and remark='Need To Be Check'";

		return jdbcTemplate.query(query, new ResultSetExtractor<List<Export_BulkCallCreation>>() {
			@Override
			public List<Export_BulkCallCreation> extractData(ResultSet rs) throws SQLException, DataAccessException {
				List<Export_BulkCallCreation> studentList = new ArrayList<Export_BulkCallCreation>();
				while (rs.next()) {
					Export_BulkCallCreation student = new Export_BulkCallCreation(rs.getString(1), rs.getString(2),
							rs.getString(3), rs.getString(4), rs.getString(5), rs.getString(6), rs.getString(7),
							rs.getString(8), rs.getString(9), rs.getString(10), rs.getString(11), rs.getString(12),
							rs.getString(13), rs.getString(14), rs.getString(15), rs.getString(16), rs.getString(17),
							rs.getString(18));
					studentList.add(student);
				}
				return studentList;
			}
		});
	}

	@Override
	public List<ExportMandateVerification> mandateverification(String startdate, String enddate, HttpSession s) {

		UserModel user = (UserModel) s.getAttribute("user");
		String username = user.getEmpid();

		String ipriId = jdbcTemplate.queryForObject(
				"select ipru_id from [payout].[dbo].[tbl_user] where [emp id]= '" + username + "'", String.class);
		String ipriName = jdbcTemplate.queryForObject(
				"select username from [payout].[dbo].[tbl_user] where [emp id]= '" + username + "'", String.class);

		final String query = "select contractno,'','Co-Initiated','',custfullname,onersname,kyc_name,'" + ipriId + "','"
				+ ipriName
				+ "','','','' from [payout].[dbo].[payoutfile] where namediscripancy = 'Refer To Ipru' and flag = 'N' and convert(date,[processdate],105) between '"
				+ startdate + "' and '" + enddate + "'";

		return jdbcTemplate.query(query, new ResultSetExtractor<List<ExportMandateVerification>>() {
			@Override
			public List<ExportMandateVerification> extractData(ResultSet rs) throws SQLException, DataAccessException {
				List<ExportMandateVerification> studentList = new ArrayList<ExportMandateVerification>();
				while (rs.next()) {
					ExportMandateVerification student = new ExportMandateVerification(rs.getString(1), rs.getString(2),
							rs.getString(3), rs.getString(4), rs.getString(5), rs.getString(6), rs.getString(7),
							rs.getString(8), rs.getString(9), rs.getString(10), rs.getString(11), rs.getString(12));
					studentList.add(student);
				}
				return studentList;
			}
		});
	}

	@Override
	public List<Export_re1uplcordy> Re1uplcordy(String startdate, String enddate) {

		Date date = Calendar.getInstance().getTime();
		DateFormat Formatter = new SimpleDateFormat("dd.MM.yyyy");
		String today = Formatter.format(date);

		final String query = "select contractno,custfullname,bankaccno,ifsccode,clientnumber,'COI_Prodata_" + today
				+ "' From [payout].[dbo].[payoutfile] where remark='One Rs Not Found' and [accno remark] = 'Mandate Acc' and flag != 'D'";

		return jdbcTemplate.query(query, new ResultSetExtractor<List<Export_re1uplcordy>>() {
			@Override
			public List<Export_re1uplcordy> extractData(ResultSet rs) throws SQLException, DataAccessException {
				List<Export_re1uplcordy> studentList = new ArrayList<Export_re1uplcordy>();
				while (rs.next()) {
					Export_re1uplcordy student = new Export_re1uplcordy(rs.getString(1), rs.getString(2),
							rs.getString(3), rs.getString(4), rs.getString(5), rs.getString(6));
					studentList.add(student);
				}
				return studentList;
			}
		});
	}

	@Override
	public List<ExportIBankManual> ibankmanual(String startdate, String enddate) {

		final String query = "select custfullname,'1',(SELECT CAST( GETDATE() AS Date )),'',bankaccno,ifsccode,'000405118205',contractno,clientnumber,'Account validation by IPRU LIFE' From [payout].[dbo].[payoutfile] where remark='One Rs Not Found' and [accno remark] = 'Mandate Acc' and flag != 'D'";

		return jdbcTemplate.query(query, new ResultSetExtractor<List<ExportIBankManual>>() {
			@Override
			public List<ExportIBankManual> extractData(ResultSet rs) throws SQLException, DataAccessException {
				List<ExportIBankManual> studentList = new ArrayList<ExportIBankManual>();
				while (rs.next()) {
					ExportIBankManual student = new ExportIBankManual(rs.getString(1), rs.getString(2), rs.getString(3),
							rs.getString(4), rs.getString(5), rs.getString(6), rs.getString(7), rs.getString(8),
							rs.getString(9), rs.getString(10));
					studentList.add(student);
				}
				return studentList;
			}
		});
	}

	@Override
	public List<ExportHoldBifurcation> holdbifurcation(String startdate, String enddate) {

		final String query = "select callid,Hold_Date,Till_Date,Hold_Ageing,contractno,source,Calltype,subtype,recvdby,Hold_Calldesc,ownership,Department from [payout].[dbo].[payoutfile] where Holdflag='Y'";

		return jdbcTemplate.query(query, new ResultSetExtractor<List<ExportHoldBifurcation>>() {
			@Override
			public List<ExportHoldBifurcation> extractData(ResultSet rs) throws SQLException, DataAccessException {
				List<ExportHoldBifurcation> studentList = new ArrayList<ExportHoldBifurcation>();
				while (rs.next()) {
					ExportHoldBifurcation student = new ExportHoldBifurcation(rs.getString(1), rs.getString(2),
							rs.getString(3), rs.getString(4), rs.getString(5), rs.getString(6), rs.getString(7),
							rs.getString(8), rs.getString(9), rs.getString(10), rs.getString(11), rs.getString(12));
					studentList.add(student);
				}
				return studentList;
			}
		});
	}

	@Override
	public List<ExportSummaryBaseFile> summaryformat(String startdate, String enddate) {

		final String query = "select [countOfBaseFile],[mandateToBeAttached],[mandateToBeDetached],[noMandateCount] from [payout].[dbo].[baseFileSummary]";

		return jdbcTemplate.query(query, new ResultSetExtractor<List<ExportSummaryBaseFile>>() {
			@Override
			public List<ExportSummaryBaseFile> extractData(ResultSet rs) throws SQLException, DataAccessException {
				List<ExportSummaryBaseFile> studentList = new ArrayList<ExportSummaryBaseFile>();
				while (rs.next()) {
					ExportSummaryBaseFile student = new ExportSummaryBaseFile(rs.getString(1), rs.getString(2),
							rs.getString(3), rs.getString(4));
					studentList.add(student);
				}
				return studentList;
			}
		});
	}

	@Override
	public List<Export_SamplingFile> productivityOkCases(String startdate, String enddate) {

		final String query = "select contractno,appno,reqntype,bankaccno,ifsccode,micrcode,bankname,branchname,custfullname,clientnumber,finalRemark,assignto,processdate from [payout].[dbo].[payoutfile] where flag='N' and namediscripancy = 'Name matched' and finalRemark='OK TO PROCESS' and convert(date,processdate,105) between '"
				+ startdate + "' and '" + enddate + "'";

		return jdbcTemplate.query(query, new ResultSetExtractor<List<Export_SamplingFile>>() {
			@Override
			public List<Export_SamplingFile> extractData(ResultSet rs) throws SQLException, DataAccessException {
				List<Export_SamplingFile> studentList = new ArrayList<Export_SamplingFile>();
				while (rs.next()) {
					Export_SamplingFile student = new Export_SamplingFile(rs.getString(1), rs.getString(2),
							rs.getString(3), rs.getString(4), rs.getString(5), rs.getString(6), rs.getString(7),
							rs.getString(8), rs.getString(9), rs.getString(10), rs.getString(11), rs.getString(12),
							rs.getString(13), null, null, null, null);
					studentList.add(student);
				}
				return studentList;
			}
		});
	}

	@Override
	public List<Export_SamplingFile> productivityDiscrepancyCases(String startdate, String enddate) {

		final String query = "select contractno,appno,reqntype,bankaccno,ifsccode,micrcode,bankname,branchname,custfullname,clientnumber,discripancyreason,assignto,processdate from [payout].[dbo].[payoutfile] where flag='N' and status='Discrepancy' and convert(date,processdate,105) between '"
				+ startdate + "' and '" + enddate + "'";

		return jdbcTemplate.query(query, new ResultSetExtractor<List<Export_SamplingFile>>() {
			@Override
			public List<Export_SamplingFile> extractData(ResultSet rs) throws SQLException, DataAccessException {
				List<Export_SamplingFile> studentList = new ArrayList<Export_SamplingFile>();
				while (rs.next()) {
					Export_SamplingFile student = new Export_SamplingFile(rs.getString(1), rs.getString(2),
							rs.getString(3), rs.getString(4), rs.getString(5), rs.getString(6), rs.getString(7),
							rs.getString(8), rs.getString(9), rs.getString(10), rs.getString(11), rs.getString(12),
							rs.getString(13), null, null, null, null);
					studentList.add(student);
				}
				return studentList;
			}
		});
	}

	@Override
	public List<Export_SamplingFile> okToProcessStatusFile() {

		final String query = "select contractno,appno,reqntype,bankaccno,ifsccode,micrcode,bankname,branchname,custfullname,clientnumber,finalRemark,assignto,processdate from [payout].[dbo].[payoutfile] where finalRemark like'OK%' and [accno remark] != 'No Mandate'";

		return jdbcTemplate.query(query, new ResultSetExtractor<List<Export_SamplingFile>>() {
			@Override
			public List<Export_SamplingFile> extractData(ResultSet rs) throws SQLException, DataAccessException {
				List<Export_SamplingFile> studentList = new ArrayList<Export_SamplingFile>();
				while (rs.next()) {
					Export_SamplingFile student = new Export_SamplingFile(rs.getString(1), rs.getString(2),
							rs.getString(3), rs.getString(4), rs.getString(5), rs.getString(6), rs.getString(7),
							rs.getString(8), rs.getString(9), rs.getString(10), rs.getString(11), rs.getString(12),
							rs.getString(13), null, null, null, null);
					studentList.add(student);
				}
				return studentList;
			}
		});
	}

	@Override
	public List<Export_SamplingFile> partialOkStatusFile() {

		final String query = "select contractno,appno,reqntype,bankaccno,ifsccode,micrcode,bankname,branchname,custfullname,clientnumber,finalRemark,assignto,processdate from [payout].[dbo].[payoutfile] where remark='Partial OK' and [accno remark] != 'No Mandate' and flag = 'Y'";

		return jdbcTemplate.query(query, new ResultSetExtractor<List<Export_SamplingFile>>() {
			@Override
			public List<Export_SamplingFile> extractData(ResultSet rs) throws SQLException, DataAccessException {
				List<Export_SamplingFile> studentList = new ArrayList<Export_SamplingFile>();
				while (rs.next()) {
					Export_SamplingFile student = new Export_SamplingFile(rs.getString(1), rs.getString(2),
							rs.getString(3), rs.getString(4), rs.getString(5), rs.getString(6), rs.getString(7),
							rs.getString(8), rs.getString(9), rs.getString(10), rs.getString(11), rs.getString(12),
							rs.getString(13), null, null, null, null);
					studentList.add(student);
				}
				return studentList;
			}
		});
	}

	@Override
	public List<Export_SamplingFile> dataEntryStatusFile() {

		final String query = "select contractno,appno,reqntype,bankaccno,ifsccode,micrcode,bankname,branchname,custfullname,clientnumber,finalRemark,assignto,processdate from [payout].[dbo].[payoutfile] where remark='DataEntryPool' and flag = 'N' and [accno remark] != 'No Mandate' ";

		return jdbcTemplate.query(query, new ResultSetExtractor<List<Export_SamplingFile>>() {
			@Override
			public List<Export_SamplingFile> extractData(ResultSet rs) throws SQLException, DataAccessException {
				List<Export_SamplingFile> studentList = new ArrayList<Export_SamplingFile>();
				while (rs.next()) {
					Export_SamplingFile student = new Export_SamplingFile(rs.getString(1), rs.getString(2),
							rs.getString(3), rs.getString(4), rs.getString(5), rs.getString(6), rs.getString(7),
							rs.getString(8), rs.getString(9), rs.getString(10), rs.getString(11), rs.getString(12),
							rs.getString(13), null, null, null, null);
					studentList.add(student);
				}
				return studentList;
			}
		});
	}

	@Override
	public List<Export_SamplingFile> dataEntryPendingStatusFile() {

		final String query = "select contractno,appno,reqntype,bankaccno,ifsccode,micrcode,bankname,branchname,custfullname,clientnumber,finalRemark,assignto,processdate from [payout].[dbo].[payoutfile] where remark='DataEntryPool' and flag = 'Y' and [accno remark] != 'No Mandate' ";

		return jdbcTemplate.query(query, new ResultSetExtractor<List<Export_SamplingFile>>() {
			@Override
			public List<Export_SamplingFile> extractData(ResultSet rs) throws SQLException, DataAccessException {
				List<Export_SamplingFile> studentList = new ArrayList<Export_SamplingFile>();
				while (rs.next()) {
					Export_SamplingFile student = new Export_SamplingFile(rs.getString(1), rs.getString(2),
							rs.getString(3), rs.getString(4), rs.getString(5), rs.getString(6), rs.getString(7),
							rs.getString(8), rs.getString(9), rs.getString(10), rs.getString(11), rs.getString(12),
							rs.getString(13), null, null, null, null);
					studentList.add(student);
				}
				return studentList;
			}
		});
	}

	@Override
	public List<Export_SamplingFile> needToBeCheckStatusFile() {

		final String query = "select contractno,appno,reqntype,bankaccno,ifsccode,micrcode,bankname,branchname,custfullname,clientnumber,finalRemark,assignto,processdate from [payout].[dbo].[payoutfile] where remark='Need To Be Check' and [accno remark] != 'No Mandate' and flag = 'N'";

		return jdbcTemplate.query(query, new ResultSetExtractor<List<Export_SamplingFile>>() {
			@Override
			public List<Export_SamplingFile> extractData(ResultSet rs) throws SQLException, DataAccessException {
				List<Export_SamplingFile> studentList = new ArrayList<Export_SamplingFile>();
				while (rs.next()) {
					Export_SamplingFile student = new Export_SamplingFile(rs.getString(1), rs.getString(2),
							rs.getString(3), rs.getString(4), rs.getString(5), rs.getString(6), rs.getString(7),
							rs.getString(8), rs.getString(9), rs.getString(10), rs.getString(11), rs.getString(12),
							rs.getString(13), null, null, null, null);
					studentList.add(student);
				}
				return studentList;
			}
		});
	}

	@Override
	public List<Export_SamplingFile> oneRsNotDoneStatusFile() {

		final String query = "select contractno,appno,reqntype,bankaccno,ifsccode,micrcode,bankname,branchname,custfullname,sheet_BeneName,clientnumber,remark,assignto,processdate from [payout].[dbo].[payoutfile] where remark='One Rs Not Found' and sheet_BeneName is null";

		return jdbcTemplate.query(query, new ResultSetExtractor<List<Export_SamplingFile>>() {
			@Override
			public List<Export_SamplingFile> extractData(ResultSet rs) throws SQLException, DataAccessException {
				List<Export_SamplingFile> studentList = new ArrayList<Export_SamplingFile>();
				while (rs.next()) {
					Export_SamplingFile student = new Export_SamplingFile(rs.getString(1), rs.getString(2),
							rs.getString(3), rs.getString(4), rs.getString(5), rs.getString(6), rs.getString(7),
							rs.getString(8), rs.getString(9), rs.getString(10), rs.getString(11), rs.getString(12),
							rs.getString(13), null, null, null, null);
					studentList.add(student);
				}
				return studentList;
			}
		});
	}

	@Override
	public List<Export_SamplingFile> discrepancyCaseStatusFile() {

		final String query = "select contractno,appno,reqntype,bankaccno,ifsccode,micrcode,bankname,branchname,custfullname,clientnumber,discripancyreason,assignto,processdate from [payout].[dbo].[payoutfile] where finalRemark = 'Discrepancy' and [accno remark] != 'No Mandate'";

		return jdbcTemplate.query(query, new ResultSetExtractor<List<Export_SamplingFile>>() {
			@Override
			public List<Export_SamplingFile> extractData(ResultSet rs) throws SQLException, DataAccessException {
				List<Export_SamplingFile> studentList = new ArrayList<Export_SamplingFile>();
				while (rs.next()) {
					Export_SamplingFile student = new Export_SamplingFile(rs.getString(1), rs.getString(2),
							rs.getString(3), rs.getString(4), rs.getString(5), rs.getString(6), rs.getString(7),
							rs.getString(8), rs.getString(9), rs.getString(10), rs.getString(11), rs.getString(12),
							rs.getString(13), null, null, null, null);
					studentList.add(student);
				}
				return studentList;
			}
		});
	}

	@Override
	public List<Export_SamplingFile> noMandate() {

		final String query = "select contractno,appno,reqntype,bankaccno,ifsccode,micrcode,bankname,branchname,custfullname,clientnumber,[accno remark],assignto,processdate from [payout].[dbo].[payoutfile] where [accno remark] = 'No Mandate'";

		return jdbcTemplate.query(query, new ResultSetExtractor<List<Export_SamplingFile>>() {
			@Override
			public List<Export_SamplingFile> extractData(ResultSet rs) throws SQLException, DataAccessException {
				List<Export_SamplingFile> studentList = new ArrayList<Export_SamplingFile>();
				while (rs.next()) {
					Export_SamplingFile student = new Export_SamplingFile(rs.getString(1), rs.getString(2),
							rs.getString(3), rs.getString(4), rs.getString(5), rs.getString(6), rs.getString(7),
							rs.getString(8), rs.getString(9), rs.getString(10), rs.getString(11), rs.getString(12),
							rs.getString(13), null, null, null, null);
					studentList.add(student);
				}
				return studentList;
			}
		});
	}

	@Override
	public List<Export_SamplingFile> CheckingOkCases() {

		final String query = "select contractno,appno,reqntype,bankaccno,ifsccode,micrcode,bankname,branchname,custfullname,clientnumber,finalRemark,assignto,processdate from [payout].[dbo].[payoutfile] where remark in ('Need To Be Check','Partial OK') and flag='N' and status='Process' and [accno remark] != 'No Mandate'";

		return jdbcTemplate.query(query, new ResultSetExtractor<List<Export_SamplingFile>>() {
			@Override
			public List<Export_SamplingFile> extractData(ResultSet rs) throws SQLException, DataAccessException {
				List<Export_SamplingFile> studentList = new ArrayList<Export_SamplingFile>();
				while (rs.next()) {
					Export_SamplingFile student = new Export_SamplingFile(rs.getString(1), rs.getString(2),
							rs.getString(3), rs.getString(4), rs.getString(5), rs.getString(6), rs.getString(7),
							rs.getString(8), rs.getString(9), rs.getString(10), rs.getString(11), rs.getString(12),
							rs.getString(13), null, null, null, null);
					studentList.add(student);
				}
				return studentList;
			}
		});
	}

	@Override
	public List<Export_SamplingFile> CheckingDiscrepancyCases() {

//		final String query = "select contractno,appno,reqntype,bankaccno,ifsccode,micrcode,bankname,branchname,custfullname,clientnumber,discripancyreason,assignto,processdate from [payout].[dbo].[payoutfile] where remark in ('Need To Be Check','Partial OK') and flag='N' and status='Discrepancy' and [accno remark] != 'No Mandate'";
		final String query = " select contractno,appno,reqntype,bankaccno,ifsccode,micrcode,bankname,branchname,custfullname,clientnumber,discripancyreason,assignto,processdate from [payout].[dbo].[payoutfile] where   finalRemark like 'Dis%' and [accno remark] != 'No Mandate'";

		return jdbcTemplate.query(query, new ResultSetExtractor<List<Export_SamplingFile>>() {
			@Override
			public List<Export_SamplingFile> extractData(ResultSet rs) throws SQLException, DataAccessException {
				List<Export_SamplingFile> studentList = new ArrayList<Export_SamplingFile>();
				while (rs.next()) {
					Export_SamplingFile student = new Export_SamplingFile(rs.getString(1), rs.getString(2),
							rs.getString(3), rs.getString(4), rs.getString(5), rs.getString(6), rs.getString(7),
							rs.getString(8), rs.getString(9), rs.getString(10), rs.getString(11), rs.getString(12),
							rs.getString(13), null, null, null, null);
					studentList.add(student);
				}
				return studentList;
			}
		});
	}

	@Override
	public List<Export_SamplingFile_Second> samplingConsoReport(String startdate, String enddate) {

		jdbcTemplate.update(
				"update [payout].[dbo].[payoutfile]   set  setdiscrepancy='Discrepancy' where finalRemark is not null and finalRemark not in ('OK TO PROCESS','OK TO PROCESS ONE RS') and setdiscrepancy is null ");
		jdbcTemplate.update(
				"update [payout].[dbo].[payoutfile]	  set  setdiscrepancy=finalRemark where finalRemark in ('OK TO PROCESS','OK TO PROCESS ONE RS')");
		jdbcTemplate.update(
				"update [payout].[dbo].[payoutfile]	  set  setdiscrepancy = 'No Mandate' ,finalRemark = 'No Mandate'  where remark = 'No Mandate'");

		jdbcTemplate.update(
				"update [payout].[dbo].[payoutfile]	  set  setdiscrepancy = 'Discrepancy' , finalRemark = 'Discrepancy' where remark = 'Discrepancy' and finalRemark != 'Discrepancy Maker'");
		jdbcTemplate.update(
				"update [payout].[dbo].[payoutfile]	  set  setdiscrepancy = 'Discrepancy' , finalRemark = 'Discrepancy' where discripancyreason is not null  and finalRemark != 'Discrepancy Maker'");
		
//		jdbcTemplate.update(
//				"update [payout].[dbo].[payoutfile]	  set  finalRemark = 'Discrepancy' where setdiscrepancy = 'Discrepancy'  and finalRemark != 'Discrepancy Maker'");
		
//		jdbcTemplate.update(
//				"update [payout].[dbo].[payoutfile]   set  setdiscrepancy = 'Discrepancy' , finalRemark = 'Discrepancy' where discripancyreason is not null  and finalRemark != 'Discrepancy Maker' ");
		
		jdbcTemplate.update(
				"update [payout].[dbo].[payoutfile]   set  setdiscrepancy = 'Discrepancy' where discripancyreason is not null  and finalRemark = 'Discrepancy Maker' ");
		jdbcTemplate.update(
				"update [payout].[dbo].[payoutfile]	  set  setdiscrepancy = 'DataEntryPool' ,finalRemark = 'DataEntryPool'  where remark = 'DataEntryPool'");
		jdbcTemplate.update(
				"update [payout].[dbo].[payoutfile]	  set  setdiscrepancy = 'One Rs Not Found' ,finalRemark = 'One Rs Not Found'  where remark = 'One Rs Not Found'");
		jdbcTemplate.update(
				"update [payout].[dbo].[payoutfile]   set  finalRemark = 'Need To Be Check' , setdiscrepancy = 'Need To Be Check' where remark = 'Need To Be Check' and assignto is null ");
		jdbcTemplate.update(
				"update [payout].[dbo].[payoutfile]   set  assignto = null, finalRemark = 'Need To Be Check' , setdiscrepancy = 'Need To Be Check' where finalRemark ='One Rs Not Found' and remark = 'Need To Be Check' ");
		jdbcTemplate.update(
				"update [payout].[dbo].[payoutfile]	  set  finalRemark = 'Partial OK' , setdiscrepancy = 'Partial OK' where remark = 'Partial OK' and assignto is null and discripancyreason is null");
		jdbcTemplate.update(
				"update [payout].[dbo].[payoutfile]	  set  assignto = null, finalRemark = 'Partial OK' , setdiscrepancy = 'Partial OK' where finalRemark ='One Rs Not Found' and remark = 'Partial OK' ");
		jdbcTemplate.update(
				"update [payout].[dbo].[payoutfile]   set  finalRemark = 'Discrepancy' where discripancyreason is not null and remark = 'Need To Be Check'   and  checkername is not null");
		jdbcTemplate.update(
				"update [payout].[dbo].[payoutfile]   set  setdiscrepancy = 'OK TO PROCESS' where finalRemark in ('OK TO PROCESS ONE RS','OK TO PROCESS') and remark !='Ok To Process'");
		jdbcTemplate.update(
				"update [payout].[dbo].[payoutfile]   set  finalRemark = 'Other than COI',setdiscrepancy = 'No Action' where remark ='No Action'");

		jdbcTemplate.update(
				"update [payout].[dbo].[payoutfile]   set  finalRemark = 'OK TO PROCESS',CheckCaseRemark='OK TO PROCESS ONE RS' where remark = 'Ok To Process' and assignto = 'System Done' and finalRemark = 'Discrepancy'");

		jdbcTemplate.update(
				"update [payout].[dbo].[payoutfile]   set  setdiscrepancy = 'Discrepancy' , finalRemark = 'Discrepancy' where finalRemark = 'Discrepancy Maker' and assignto is not null");

		// changes 18-07-2025
		jdbcTemplate.update(
				"update [payout].[dbo].[payoutfile] set finalRemark='Refer To Repat Team' where discripancyreason like '%nre%'");

		jdbcTemplate.update(
				"update [payout].[dbo].[payoutfile] set finalRemark='Refer To Repat Team' where discripancyreason like  '%Froz%'");

		jdbcTemplate.update(
				"update [payout].[dbo].[payoutfile] set finalRemark='OK TO PROCESS'  where RepatStatus like '%Ok For Repat%'");

		jdbcTemplate.update(
				"update [payout].[dbo].[payoutfile] set finalRemark='Discrepancy',discripancyreason=RepatReason  where RepatStatus='Not Ok'");

		jdbcTemplate.update("update [payout].[dbo].[payoutfile] set  MWPA='MWPA' where srcebus='MW'");

		jdbcTemplate.update(
				"update  [payout].[dbo].[payoutfile] set  ICICI_NONICICI='ICICI BANK' WHERE ifsccode LIKE 'ICIC%' AND LEN(bankaccno) = 12");

		jdbcTemplate.update(
				"update  [payout].[dbo].[payoutfile] set  ICICI_NONICICI='Non ICICI BANK' WHERE ICICI_NONICICI is null");

		jdbcTemplate.update(
				"update  [payout].[dbo].[payoutfile] set  IPRUREMARK='Rectification Pending',Actionable='Discrepancy',FinalMandateStatus='Detachment pending' where  finalRemark in ('Need To Be Check','DataEntryPool','One Rs Not Found','Partial OK')");

		jdbcTemplate.update(
				"update  [payout].[dbo].[payoutfile] set  IPRUREMARK='Refer to Repat Team',Actionable='Discrepancy',FinalMandateStatus='Detachment pending' where  finalRemark='Refer To Repat Team'");
		jdbcTemplate.update(
				"update  [payout].[dbo].[payoutfile] set  IPRUREMARK='Detachment pending',Actionable='Discrepancy',FinalMandateStatus='Detachment pending'  where  finalRemark='Discrepancy' and RepatStatus is null and MandateDetachedCallId is null and NameMismatchipruRemark is null and NameMismatchIPRUConfrimationMailBy is null and MandateDeatchmentIPRUConfrimationMailBy is null");
		
		jdbcTemplate.update(
				"update  [payout].[dbo].[payoutfile] set  IPRUREMARK='OK TO PROCESS',Actionable='Process',FinalMandateStatus='Mandate Attached' where  finalRemark in ('OK TO PROCESS','OK TO PROCESS ONE RS')");

		
				jdbcTemplate.update("update [payout].[dbo].[payoutfile] set IPRUREMARK='Detachment pending',Actionable='Discrepancy',FinalMandateStatus='Detachment pending',finalRemark='Discrepancy'  where RepatStatus like '%Not Ok%'");
		
		jdbcTemplate.update(
				"update a set a.ReasonCodeNew=b.ReasonCodeNew from [payout].[dbo].[payoutfile] a,[payout].[dbo].[tbl_MandateDetachmentRemark] b where a.discripancyreason=b.DiscrepancyReason");
		jdbcTemplate.update(
				"update [payout].[dbo].[payoutfile] set ReasonCodeNew=discripancyreason  where discripancyreason  like '%Account inoperative%' and  discripancyreason is not null and ReasonCodeNew is null");

		jdbcTemplate.update(
				"update payoutfile set ReasonCodeNew='NRE premium payment proof not available' where discripancyreason  like '%Kindly provide NRE bank statement for premium%'  and ReasonCodeNew is null");

		jdbcTemplate.update(
				"update [payout].[dbo].[payoutfile] set ReasonCodeNew=discripancyreason where discripancyreason  like '%account type%'  and ReasonCodeNew is null");

		//no mandate 
//		jdbcTemplate.update(
//				"update a set IPRUREMARK='Name Mismatch Confirmation Received From IPRU-Ok To Process',Actionable='Process',FinalMandateStatus='Mandate Attached' from   payoutfile a ,tbl_NameMimsatchApporval b where a.contractno=b.policyno and a.maturitydate=b.DueDate and b.NameMismatchIpruRemark in ('ok','okay','Okay to process','Ok to Process','Okay','okay to process','okay to process basis payin method','okay to process based on revised 1 Rs','Okay-payin method')");

		
		jdbcTemplate.update("update [payout].[dbo].[payoutfile]  set IPRUREMARK='Name Mismatch Confirmation Received From IPRU-Ok To Process',Actionable='Process',FinalMandateStatus='Mandate Attached' from   [payout].[dbo].[payoutfile] where NameMismatchIpruRemark in ('ok','okay','Okay to process','Ok to Process','Okay','okay to process','okay to process basis payin method','okay to process based on revised 1 Rs','Okay-payin method')");

//		jdbcTemplate.update(
//				"update a set IPRUREMARK='Ok To Process',Actionable='Process',FinalMandateStatus='Mandate Attached' from   payoutfile a ,tbl_NameMimsatchApporval b where a.contractno=b.policyno and a.maturitydate=b.DueDate and b.NameMismatchIpruRemark like '%100%%'");
//		
		jdbcTemplate.update("update [payout].[dbo].[payoutfile] set IPRUREMARK='Ok To Process',Actionable='Process',FinalMandateStatus='Mandate Attached'  where NameMismatchipruRemark like '%100%%'");
//		jdbcTemplate.update(
//				"update a set IPRUREMARK='Detachment Done-Name Mismatch Confirmation Received From IPRU-Not Ok',Actionable='Discrepancy',FinalMandateStatus='Detachment Done' from   payoutfile a ,tbl_NameMimsatchApporval b where a.contractno=b.policyno and a.maturitydate=b.DueDate and b.NameMismatchIpruRemark like '%Not%%'");
//		
		
		
		jdbcTemplate.update("update [payout].[dbo].[payoutfile] set IPRUREMARK='Detachment Done-Name Mismatch Confirmation Received From IPRU-Not Ok',Actionable='Discrepancy',FinalMandateStatus='Detachment Done' where NameMismatchipruRemark like '%Not%%'");
		jdbcTemplate.update(
				"update  [payout].[dbo].[payoutfile] set  IPRUREMARK='Detachment done',Actionable='Discrepancy',FinalMandateStatus='Detachment done' where  MandateDetachedCallId is not null and MandateDetachedCallId!=''");
		jdbcTemplate.update("UPDATE [payoutfile]\r\n"
				+ "SET mandateName = \r\n"
				+ "    CASE \r\n"
				+ "        WHEN mandatestatus = '10' THEN 'Payin'\r\n"
				+ "        WHEN mandatestatus = 'AC' THEN 'Payout'\r\n"
				+ "        WHEN mandatestatus IS NULL THEN 'No Mandate'\r\n"
				+ "        ELSE mandateName\r\n"
				+ "    END;");
		jdbcTemplate.update("UPDATE [payout].[dbo].[payoutfile]  SET Month = FORMAT(CONVERT(date, maturitydate, 105), 'MMM_yy')");
		jdbcTemplate.update("UPDATE [payout].[dbo].[payoutfile] SET ifsccode = 'ICIC000' + LEFT(bankaccno, 4) WHERE ifsccode LIKE '%ICIC%' AND reqntype = '5'");
		jdbcTemplate.update("");
		jdbcTemplate.update("");
		jdbcTemplate.update("");
		 
        jdbcTemplate.update(
				"update  [payout].[dbo].[payoutfile] set  ICICI_NONICICI='No Mandate',IPRUREMARK='No Mandate',Actionable='No Mandate',FinalMandateStatus='No Mandate' where finalRemark in ('Other than COI','No Mandate')");

      
        jdbcTemplate.update("update [payout].[dbo].[payoutfile]\r\n"
				+ " set current_Status = 'DISCREPANCY POOL',discripancyreason='Incomplete Account Number',flag='D',remark='Discrepancy',finalRemark='Discrepancy' \r\n"
				+ " WHERE LEN(bankaccno) < 8 and finalRemark not in ('No Mandate','Other than COI')");
     
        
        jdbcTemplate.update("update [payout].[dbo].[payoutfile]\r\n"
				+ " set current_Status = 'DISCREPANCY POOL',discripancyreason='Incorrect Account Number',flag='D',remark='Discrepancy',finalRemark='Discrepancy' \r\n"
				+ " WHERE bankaccno LIKE '%[A-Za-z]%' and finalRemark not in ('No Mandate','Other than COI')");
		
//		jdbcTemplate.update("update [payout].[dbo].[payoutfile]   set  finalRemark = 'Refer to Repat Team' where discripancyreason = 'NRE BANK ACCOUNT HOLDER'");
//		jdbcTemplate.update("update [payout].[dbo].[payoutfile]   set  finalRemark = 'Refer to IPRU' where discripancyreason = 'ACC HOLDER NAME MISMATCH'");

//	jdbcTemplate.update("update [payout].[dbo].[payoutfile]	  set  setdiscrepancy = 'Discrepancy' , finalRemark = 'Discrepancy' where remark = 'Discrepancy' and finalRemark != 'Discrepancy Maker'");
//	jdbcTemplate.update("update [payout].[dbo].[payoutfile]	  set  remark = 'Discrepancy' , setdiscrepancy = 'Discrepancy' , finalRemark = 'Discrepancy' where discripancyreason is not null  and finalRemark != 'Discrepancy Maker'");
//	jdbcTemplate.update("update [payout].[dbo].[payoutfile]	  set remark = 'Discrepancy',  finalRemark = 'Discrepancy' where setdiscrepancy = 'Discrepancy'  and finalRemark != 'Discrepancy Maker'");
//	jdbcTemplate.update("update [payout].[dbo].[payoutfile]   set  remark = 'Discrepancy', setdiscrepancy = 'Discrepancy' , finalRemark = 'Discrepancy' where discripancyreason is not null  and finalRemark != 'Discrepancy Maker' ");
//	jdbcTemplate.update("update [payout].[dbo].[payoutfile]   set  remark = 'Discrepancy', setdiscrepancy = 'Discrepancy' where discripancyreason is not null  and finalRemark = 'Discrepancy Maker' "); 	
//	jdbcTemplate.update("update [payout].[dbo].[payoutfile] set remark = 'OK TO PROCESS' where finalRemark like '%OK TO PROCESS%'");

//		jdbcTemplate.update(" UPDATE [payout].[dbo].[payoutfile]\r\n"
//				+ "SET \r\n"
//				+ "    setdiscrepancy = CASE \r\n"
//				+ "                        WHEN remark = 'Discrepancy' THEN 'Discrepancy'\r\n"
//				+ "                        WHEN discripancyreason IS NOT NULL THEN 'Discrepancy'\r\n"
//				+ "                        ELSE setdiscrepancy\r\n"
//				+ "                     END\r\n"
//				+ "WHERE \r\n"
//				+ "    remark = 'Discrepancy' \r\n"
//				+ "    OR discripancyreason IS NOT NULL \r\n"
//				+ "    OR setdiscrepancy = 'Discrepancy'");

//		final String query = "SELECT contractno, appno, reqntype, bankaccno, ifsccode, bankacc, bankname, branchname, custname, sheet_BeneName, bank_status, bank_remark, clientnumber, remark, CASE WHEN discripancyreason = 'ACC HOLDER NAME MISMATCH' THEN 'Refer to IPRU' WHEN discripancyreason  = 'NRE BANK ACCOUNT HOLDER' THEN 'Refer to Repat Team' ELSE finalRemark END AS finalRemark, discripancyreason, assignto, MakerCheckerStatus, checkername, processdate, maturitydate, type,Tagging,Contract_Status,productcode,statcode,detachment_status,bank_details_remark_Mandate,jobDate,attachDetachStatus,MWPA,assigneeid,assigneename,mandatestatus,Amount,'','','',Actionable,ICICI_NONICICI,'','','','','','','','','','' FROM [payout].[dbo].[payoutfile] WHERE CONVERT(DATE, maturitydate, 105) BETWEEN '"
//				+ startdate + "' and '" + enddate + "' order by maturitydate";
         
		final String query = "SELECT contractno, appno, reqntype, bankaccno, ifsccode, bankacc, bankname, branchname, custname, sheet_BeneName, bank_status, bank_remark, clientnumber, remark,finalRemark, discripancyreason, assignto, MakerCheckerStatus, checkername, processdate, maturitydate, type,Tagging,Contract_Status,productcode,statcode,deathdate,MWPA,assigneeid,assigneename,mandateName,Amount,Month,ReasonCodeNew,IPRUREMARK,Actionable,ICICI_NONICICI,FinalMandateStatus,MandateDetachedCallId,MandateDeatchCallDes,RecvdDateDateFormat,RepatStatus,RepatReason,MandateDeatchmentIPRUConfrimationMailBy,NameMismatchipruRemark,NameMismatchIPRUConfrimationMailBy FROM [payout].[dbo].[payoutfile] WHERE CONVERT(DATE, maturitydate, 105) BETWEEN '"
				+ startdate + "' and '" + enddate + "' order by maturitydate";

//		System.out.println("EXport Priti" + query);
//		final String query = "SELECT contractno,appno,reqntype,bankaccno,ifsccode,nmcode,bankname,branchname,custfullname,clientnumber,setdiscrepancy,CASE\r\n"
//				+ "    WHEN discripancyreason IS not NULL AND assignto IS not NULL THEN 'Discrepancy'  ELSE finalremark\r\n"
//				+ "  END AS finalremark,discripancyreason, assignto + ' ' + MakerCheckerStatus AS assign,processdate,maturitydate,type FROM payoutfile WHERE CONVERT(date, maturitydate, 105) BETWEEN '"+ startdate +"' AND '" + enddate + "' ORDER BY maturitydate ASC";

		return jdbcTemplate.query(query, new ResultSetExtractor<List<Export_SamplingFile_Second>>() {
			@Override
			public List<Export_SamplingFile_Second> extractData(ResultSet rs) throws SQLException, DataAccessException {
				List<Export_SamplingFile_Second> studentList = new ArrayList<Export_SamplingFile_Second>();
				while (rs.next()) {
					Export_SamplingFile_Second student = new Export_SamplingFile_Second(rs.getString(1),
							rs.getString(2), rs.getString(3), rs.getString(4), rs.getString(5), rs.getString(6),
							rs.getString(7), rs.getString(8), rs.getString(9), rs.getString(10), rs.getString(11),
							rs.getString(12), rs.getString(13), rs.getString(14), rs.getString(15), rs.getString(16),
							rs.getString(17), rs.getString(18), rs.getString(19), rs.getString(20), rs.getString(21),
							rs.getString(22), rs.getString(23), rs.getString(24), rs.getString(25), rs.getString(26),
							rs.getString(27), rs.getString(28), rs.getString(29), rs.getString(30), rs.getString(31),
							rs.getString(32), rs.getString(33), rs.getString(34), rs.getString(35), rs.getString(36),
							rs.getString(37), rs.getString(38), rs.getString(39), rs.getString(40), rs.getString(41),
							rs.getString(42), rs.getString(43), rs.getString(44), rs.getString(45), rs.getString(46));
					studentList.add(student);
				}
				return studentList;
			}
		});
	}

	@Override
	public List<Export_SamplingFile> DiscrepancyStatusReport(String startdate, String enddate) {
		final String query = "SELECT contractno,appno,reqntype,bankaccno,ifsccode,nmcode,bankname,branchname,custfullname,clientnumber,remark,finalRemark,discripancyreason,assignto,processdate,maturitydate FROM [payout].[dbo].[payoutfile] WHERE CONVERT(date, processdate, 105) BETWEEN '"
				+ startdate + "' AND '" + enddate + "' ORDER BY maturitydate ASC";
		return jdbcTemplate.query(query, new ResultSetExtractor<List<Export_SamplingFile>>() {
			@Override
			public List<Export_SamplingFile> extractData(ResultSet rs) throws SQLException, DataAccessException {
				List<Export_SamplingFile> studentList = new ArrayList<Export_SamplingFile>();
				while (rs.next()) {
					Export_SamplingFile student = new Export_SamplingFile(rs.getString(1), rs.getString(2),
							rs.getString(3), rs.getString(4), rs.getString(5), rs.getString(6), rs.getString(7),
							rs.getString(8), rs.getString(9), rs.getString(10), rs.getString(11), rs.getString(12),
							rs.getString(13), rs.getString(14), rs.getString(15), rs.getString(16), null);
					studentList.add(student);
				}
				return studentList;
			}
		});
	}

	@Override
	public List<Export_SamplingFile> partialOkPendingStatusFile() {

		final String query = "select contractno,appno,reqntype,bankaccno,ifsccode,micrcode,bankname,branchname,custfullname,clientnumber,remark,assignto,processdate from [payout].[dbo].[payoutfile] WHERE remark='Partial OK' and flag = 'Y'";

		return jdbcTemplate.query(query, new ResultSetExtractor<List<Export_SamplingFile>>() {
			@Override
			public List<Export_SamplingFile> extractData(ResultSet rs) throws SQLException, DataAccessException {
				List<Export_SamplingFile> studentList = new ArrayList<Export_SamplingFile>();
				while (rs.next()) {
					Export_SamplingFile student = new Export_SamplingFile(rs.getString(1), rs.getString(2),
							rs.getString(3), rs.getString(4), rs.getString(5), rs.getString(6), rs.getString(7),
							rs.getString(8), rs.getString(9), rs.getString(10), rs.getString(11), rs.getString(12),
							rs.getString(13), null, null, null, null);
					studentList.add(student);
				}
				return studentList;
			}
		});
	}

	@Override
	public List<Export_SamplingFile> needToBeCheckPendingStatusFile() {

		final String query = "select contractno,appno,reqntype,bankaccno,ifsccode,micrcode,bankname,branchname,custfullname,clientnumber,remark,assignto,processdate from [payout].[dbo].[payoutfile] WHERE remark='Need To Be Check' and  flag = 'Y'";

		return jdbcTemplate.query(query, new ResultSetExtractor<List<Export_SamplingFile>>() {
			@Override
			public List<Export_SamplingFile> extractData(ResultSet rs) throws SQLException, DataAccessException {
				List<Export_SamplingFile> studentList = new ArrayList<Export_SamplingFile>();
				while (rs.next()) {
					Export_SamplingFile student = new Export_SamplingFile(rs.getString(1), rs.getString(2),
							rs.getString(3), rs.getString(4), rs.getString(5), rs.getString(6), rs.getString(7),
							rs.getString(8), rs.getString(9), rs.getString(10), rs.getString(11), rs.getString(12),
							rs.getString(13), null, null, null, null);
					studentList.add(student);
				}
				return studentList;
			}
		});
	}

	@Override
	public List<Export_SamplingFile> SamplingConsoReport() {

		// final String query = "select
		// contractno,appno,reqntype,bankaccno,ifsccode,micrcode,bankname,branchname,custfullname,clientnumber,remark,finalRemark,assignto,processdate
		// from [payout].[dbo].[payoutfile] where [accno remark] != 'No Mandate'";
		// final String query = "select
		// contractno,appno,reqntype,bankaccno,ifsccode,micrcode,bankname,branchname,custfullname,clientnumber,remark,finalRemark,assignto,processdate
		// from [payout].[dbo].[payoutfile]";
		// final String query = "select
		// contractno,appno,reqntype,bankaccno,ifsccode,micrcode,bankname,branchname,custfullname,bank_status,bank_remark,sheet_BeneName,clientnumber,remark,finalRemark,assignto,processdate
		// from [payout].[dbo].[payoutfile]";
		jdbcTemplate.update("update payoutfile set finaldisreason=finalRemark where finalRemark is not null");
		jdbcTemplate
				.update("update payoutfile set finaldisreason=discripancyreason where discripancyreason is not null");
		jdbcTemplate.update("update payoutfile set finaldisreason='No Mandate' where remark='No Mandate'");
		jdbcTemplate.update(
				"update payoutfile set finaldisreason = 'Partial OK' where finalRemark = 'Partial OK' and remark = 'Partial OK' and  finaldisreason = 'One Rs Not Found'");
		jdbcTemplate.update(
				" update payoutfile set finaldisreason = 'Need To Be Check' where finalRemark = 'Need To Be Check' and remark = 'Need To Be Check' and  finaldisreason = 'One Rs Not Found'");

//		final String query = "select contractno,appno,reqntype,bankaccno,ifsccode,micrcode,bankname,branchname,custfullname,bank_status,bank_remark,sheet_BeneName,clientnumber,remark,finaldisreason,assignto + ' ' + MakerCheckerStatus as assign,processdate,maturitydate,type from [payout].[dbo].[payoutfile]";

		final String query = "select contractno,appno,reqntype,bankaccno,ifsccode,micrcode,bankname,branchname,custfullname,bank_status,bank_remark,sheet_BeneName,clientnumber,remark,finaldisreason, assignto as assign,processdate,maturitydate,type from [payout].[dbo].[payoutfile]";

		return jdbcTemplate.query(query, new ResultSetExtractor<List<Export_SamplingFile>>() {
			@Override
			public List<Export_SamplingFile> extractData(ResultSet rs) throws SQLException, DataAccessException {
				List<Export_SamplingFile> studentList = new ArrayList<Export_SamplingFile>();
				while (rs.next()) {
					Export_SamplingFile student = new Export_SamplingFile(rs.getString(1), rs.getString(2),
							rs.getString(3), rs.getString(4), rs.getString(5), rs.getString(6), rs.getString(7),
							rs.getString(8), rs.getString(9), rs.getString(10), rs.getString(11), rs.getString(12),
							rs.getString(13), rs.getString(14), rs.getString(15), rs.getString(16), rs.getString(17),
							rs.getString(18), rs.getString(19), "");
					studentList.add(student);
				}
				return studentList;
			}
		});
	}

	@Override
	public List<Export_SamplingFile> co_InitiatedExportOKCase(String startdate, String enddate) {

		final String query = "select contractno,appno,reqntype,T04_AccNo,ifsccode,nmcode,bankname,branchname,custfullname,clientnumber,T04_finalRemarks,T04_assignto,T04_ProcessDate,maturitydate from [payout].[dbo].[tbl_payoutfileT04] where T04_Remarks='Ok To Process' and convert(date,maturitydate,105) between '"
				+ startdate + "' and '" + enddate + "'";

		// System.out.println("query " + query);

		return jdbcTemplate.query(query, new ResultSetExtractor<List<Export_SamplingFile>>() {
			@Override
			public List<Export_SamplingFile> extractData(ResultSet rs) throws SQLException, DataAccessException {
				List<Export_SamplingFile> studentList = new ArrayList<Export_SamplingFile>();
				while (rs.next()) {
					Export_SamplingFile student = new Export_SamplingFile(rs.getString(1), rs.getString(2),
							rs.getString(3), rs.getString(4), rs.getString(5), rs.getString(6), rs.getString(7),
							rs.getString(8), rs.getString(9), rs.getString(10), rs.getString(11), rs.getString(12),
							rs.getString(13), rs.getString(14), "", "", "");
					studentList.add(student);
				}
				return studentList;
			}
		});
	}

	@Override
	public List<Export_DiscrepancyFile> co_InitiatedExportDiscrepancyCase(String startdate, String enddate) {

		jdbcTemplate.update(
				"update [payout].[dbo].[tbl_payoutfileT04] set T04_discripancyreason=finalRemark where T04_Remarks like'%Discre%' and T04_discripancyreason is null and TRY_CONVERT(date,maturitydate,105) between '"
						+ startdate + "' and '" + enddate + "'");

		jdbcTemplate.update(
				"update tbl_payoutfileT04 set T04_discripancyreason = T30_discripancyreason   where T04_assignto = 'System Done' and T04_discripancyreason  = 'Discrepancy Maker' and TRY_CONVERT(date,maturitydate,105) between '"
						+ startdate + "' and '" + enddate + "'");

		jdbcTemplate.update(
				"update [SheetKraft].[dbo].[tbl_SamplingOneRs] set formattedDate = CAST(RIGHT(upldate , 4 ) + SUBSTRING(upldate , 3 , 2 ) + LEFT (upldate , 2 ) as Date ) where formattedDate is null");

		jdbcTemplate.update(
				"update [payout].[dbo].[tbl_payoutfileT04] set custfullname= replace(custfullname,' ', '')  where custfullname is NOT NULL and  T04_Remarks like '%ONE%'");

		jdbcTemplate.update(
				"update [payout].[dbo].[tbl_payoutfileT04] set custfullname = replace(replace(replace(replace(replace(replace(replace(replace(replace(replace(replace(replace(replace(replace(replace(replace(replace(replace(replace(replace(replace(replace(replace(replace(replace(replace(replace(custfullname, '!', ''), '@', ''), '#', ''), '$', ''), '%', ''), '^', '') , '&', ''),'*', ''), '(', ''), ')', ''), '.', ''), ',', ''), '/', ''), '?', ''), ':', ''), ';', ''), ':', '') , '-', ''), '+', ''),'=', ''), '{', ''), '}', ''), '.....', ''), '..', ''), '...', ''), '....', ''), '&amp', '') where custfullname is NOT NULL and  T04_Remarks like '%ONE%'");

		jdbcTemplate.update(
				"update [payout].[dbo].[tbl_payoutfileT04] set custfullname = SUBSTRING(custfullname,4,LEN(custfullname)-1) where (custfullname like 'mrs%') and custfullname is NOT NULL and T04_Remarks like '%ONE%'");

		jdbcTemplate.update(
				"update [payout].[dbo].[tbl_payoutfileT04] set custfullname = SUBSTRING(custfullname,4,LEN(custfullname)-1) where (custfullname like 'mrs%') and custfullname is NOT NULL and  T04_Remarks like '%ONE%'");

		jdbcTemplate.update(
				"update [payout].[dbo].[tbl_payoutfileT04] set custfullname = SUBSTRING(custfullname,3,LEN(custfullname)-1) where (custfullname like 'mr%' OR custfullname like 'ms%') and custfullname is NOT NULL and  T04_Remarks like '%ONE%'");

		jdbcTemplate.update(
				"update [payout].[dbo].[tbl_payoutfileT04] set custfullname = SUBSTRING(custfullname,5,LEN(custfullname)-1) where (custfullname like 'miss%') and custfullname is NOT NULL and  T04_Remarks like '%ONE%'");

		jdbcTemplate.update(
				"update [payout].[dbo].[tbl_payoutfileT04] set custfullname = LOWER(custfullname)  where custfullname is NOT NULL and T04_Remarks like '%ONE%'");

		jdbcTemplate.update(
				"UPDATE a SET a.T04_SheetUplDate = (select max(formattedDate) from [SheetKraft].[dbo].[tbl_SamplingOneRs] b where a.T04_AccNo COLLATE SQL_Latin1_General_CP1_CI_AS = b.CREDIT_ACCOUNT_NO) FROM [payout].[dbo].[tbl_payoutfileT04] a where a.T04_Remarks like '%ONE%'");

		jdbcTemplate.update(
				"UPDATE a SET a.T04_sheet_BeneName = b.Bene_Name, a.T04_onersaccno=b.CREDIT_ACCOUNT_NO,a.T04_onersifsc=b.IFSC_CODE,a.T04_bank_status=b.CURRENT_STATUS,a.T04_bank_remark=b.Remarks FROM [payout].[dbo].[tbl_payoutfileT04] a INNER JOIN [SheetKraft].[dbo].[tbl_SamplingOneRs] b ON a.T04_AccNo COLLATE SQL_Latin1_General_CP1_CI_AS = b.CREDIT_ACCOUNT_NO and a.T04_SheetUplDate COLLATE SQL_Latin1_General_CP1_CI_AS = b.formattedDate and  a.T04_Remarks like '%ONE%'");

		jdbcTemplate.update(
				"update [payout].[dbo].[tbl_payoutfileT04] set  T04_sheet_BeneName = replace(T04_sheet_BeneName,' ', '') where  T04_sheet_BeneName is NOT NULL and T04_Remarks like '%ONE%' ");

		jdbcTemplate.update(
				"update [payout].[dbo].[tbl_payoutfileT04] set T04_sheet_BeneName = replace(replace(replace(replace(replace(replace(replace(replace(replace(replace(replace(replace(replace(replace(replace(replace(replace(replace(replace(replace(replace(replace(replace(replace(replace(replace(replace(T04_sheet_BeneName, '!', ''), '@', ''), '#', ''), '$', ''), '%', ''), '^', '') , '&', ''),'*', ''), '(', ''), ')', ''), '.', ''), ',', ''), '/', ''), '?', ''), ':', ''), ';', ''), ':', '') , '-', ''), '+', ''),'=', ''), '{', ''), '}', ''), '.....', ''), '..', ''), '...', ''), '....', ''), '&amp', '') where T04_sheet_BeneName is NOT NULL and  T04_Remarks like '%ONE%'");

		jdbcTemplate.update(
				" UPDATE a SET a.T04_finalRemarks = 'OK TO PROCESS ONE RS', a.T04_Remarks = 'Ok To Process',\r\n"
						+ "   a.current_Status = 'REONE DONE', a.T04_Flag = 'N', a.assignto = 'System Done' FROM\r\n"
						+ "  [payout].[dbo].[tbl_payoutfileT04] a INNER JOIN [SheetKraft].[dbo].[tbl_SamplingOneRs] b\r\n"
						+ "  ON a.T04_AccNo COLLATE SQL_Latin1_General_CP1_CI_AS = b.CREDIT_ACCOUNT_NO AND \r\n"
						+ "  a.custfullname COLLATE SQL_Latin1_General_CP1_CI_AS = b.Bene_Name  and a.T04_SheetUplDate\r\n"
						+ "  COLLATE SQL_Latin1_General_CP1_CI_AS = b.formattedDate and a.T04_Remarks like '%ONE%'");

		jdbcTemplate.update("update [payout].[dbo].[tbl_payoutfileT04] set T04_Remarks = 'Need To Be Check'\r\n"
				+ "where T04_sheet_BeneName='NA' and T04_Remarks like '%ONE%'");

		jdbcTemplate.update(
				"update [payout].[dbo].[tbl_payoutfileT04] set T04_Remarks = 'Need To Be Check' , T04_Flag='N'  , [current_Status] = 'REONE PENDING' where custfullname != LOWER(T04_sheet_BeneName) and T04_Remarks like '%ONE%'");

		jdbcTemplate.update(
				"update [payout].[dbo].[tbl_payoutfileT04] set T04_Remarks ='Partial OK' , [current_Status] = 'REONE PENDING' , T04_Flag='N'  WHERE (SUBSTRING(custfullname,LEN(custfullname)-5,LEN(custfullname)) = SUBSTRING(T04_sheet_BeneName,LEN(T04_sheet_BeneName)-5,LEN(T04_sheet_BeneName)) or SUBSTRING(custfullname,0,7) = SUBSTRING(T04_sheet_BeneName,0,7) or SUBSTRING(T04_sheet_BeneName,0,LEN(T04_sheet_BeneName)/2) = SUBSTRING(custfullname,0,LEN(custfullname)/2))  and T04_Remarks like '%ONE%'");

		jdbcTemplate.update(
				"update tbl_payoutfileT04 set T04_discripancyreason = T30_discripancyreason  where T04_discripancyreason = 'Discrepancy Maker' and T04_assignto = 'System Done'");

		jdbcTemplate.update(
				"update [payout].[dbo].[tbl_payoutfileT04]  set T04_finalRemarks = 'OK TO PROCESS ONE RS', T04_Remarks = 'Ok To Process',\r\n"
						+ "  current_Status = 'REONE DONE',  T04_Flag = 'N', T04_assignto = 'System Done' where T04_sheet_BeneName = custfullname and\r\n"
						+ "  T04_AccNo = T04_onersaccno and T04_Remarks = 'Partial OK'");

		final String query = "select contractno,appno,reqntype,T04_AccNo,ifsccode,nmcode,bankname,branchname,custfullname,clientnumber,T04_discripancyreason,T04_finalRemarks,T04_assignto,T04_ProcessDate,maturitydate from [payout].[dbo].[tbl_payoutfileT04] where T04_Remarks like'%Discre%' and TRY_CONVERT(date,maturitydate,105) between '"
				+ startdate + "' and '" + enddate + "'";

		// System.out.println("query2 " + query);

		return jdbcTemplate.query(query, new ResultSetExtractor<List<Export_DiscrepancyFile>>() {
			@Override
			public List<Export_DiscrepancyFile> extractData(ResultSet rs) throws SQLException, DataAccessException {
				List<Export_DiscrepancyFile> studentList = new ArrayList<Export_DiscrepancyFile>();
				while (rs.next()) {
					Export_DiscrepancyFile student = new Export_DiscrepancyFile(rs.getString(1), rs.getString(2),
							rs.getString(3), rs.getString(4), rs.getString(5), rs.getString(6), rs.getString(7),
							rs.getString(8), rs.getString(9), rs.getString(10), rs.getString(11), rs.getString(12),
							rs.getString(13), rs.getString(14), rs.getString(15), "", "");

					// System.out.println("Name="+rs.getString(12));
					studentList.add(student);
				}
				return studentList;
			}
		});
	}

	@Override
	public List<ExportOneRsData> co_initiatedOneRsData(String startdate, String enddate) {

		final String query = "select contractno,custfullname,T04_AccNo,ifsccode,clientnumber,'COI' from [payout].[dbo].[tbl_payoutfileT04] where T04_Remarks like '%One%'  AND convert(date,maturitydate,105) between '"
				+ startdate + "' and '" + enddate + "'";

		// System.out.println("query4 " + query);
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
	public List<ExportPayoutFile> co_initiatedAllData(String startdate, String enddate) {

		
		jdbcTemplate.update("UPDATE [payout].[dbo].[tbl_payoutfileT04] SET [ifsccode] = 'ICIC000' + LEFT([T04_AccNo], 4) WHERE [ifsccode] LIKE '%ICIC%' AND [reqntype] = '5'");

		
		final String query = "SELECT [contractno],[maturitydate],[type],[appno],[calldesc04],[recvd04],[epmac],[truefasle],[mandaterefno],[reqntype04],[effectivedate04],[bankacc04],[T04_AccNo],[mandatestatus04],[ifsccode04],[newifsc],[type1],[mode],[nmcode],[deathdate],[srcebus],[trusteeclientid],[trusteename],[assigneeid],[assigneename],[clientnumber],[custfullname],T04_sheet_BeneName,T04_bank_remark,remark,discripancyreason,assignto,MakerCheckerStatus,checkername,processdate,T30_Remarks,T30_discripancyreason,T30_assignto,T30_ProcessDate,detachment_status,T04_Remarks,T04_finalRemarks,T04_discripancyreason,T04_assignto,T04_ProcessDate,detachment_status FROM [payout].[dbo].[tbl_payoutfileT04]  WHERE convert(date,maturitydate,105) BETWEEN '"
				+ startdate + "' and '" + enddate + "'";

		// System.out.println("query3 " + query);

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
							rs.getString(29), rs.getString(30), rs.getString(31), rs.getString(32), rs.getString(33),
							rs.getString(34), rs.getString(35), rs.getString(36), rs.getString(37), rs.getString(38),
							rs.getString(39), rs.getString(40), rs.getString(41), rs.getString(42), rs.getString(43),
							rs.getString(44), rs.getString(45), rs.getString(46));
					studentList.add(student);
				}
				return studentList;
			}
		});
	}

	@Override
	public List<Export_SamplingFile> co_Initiated_EpmExportOkCase(String startdate, String enddate) {

//		final String query = "select contractno,appno,reqntype,bankaccno,ifsccode,micrcode,bankname,branchname,custfullname,clientnumber,T01_finalRemarks,T01_assignto,T01_ProcessDate from [payout].[dbo].[payoutfile] where T01_Flag='N' and T01_namediscripancy = 'Name matched' and T04_finalRemarks='OK TO PROCESS' and convert(date,maturitydate,105) between '" + startdate + "' and '" + enddate + "'";
		final String query = "select contractno,appno,reqntype,bankaccno,ifsccode,micrcode,bankname,branchname,custfullname,clientnumber,T01_finalRemarks,T01_assignto,T01_ProcessDate from [payout].[dbo].[tbl_payoutfileT04] where T01_Remarks='OK TO PROCESS' and T01_flag = 'Y'and convert(date,maturitydate,105) between '"
				+ startdate + "' and '" + enddate + "'";

		return jdbcTemplate.query(query, new ResultSetExtractor<List<Export_SamplingFile>>() {
			@Override
			public List<Export_SamplingFile> extractData(ResultSet rs) throws SQLException, DataAccessException {
				List<Export_SamplingFile> studentList = new ArrayList<Export_SamplingFile>();
				while (rs.next()) {
					Export_SamplingFile student = new Export_SamplingFile(rs.getString(1), rs.getString(2),
							rs.getString(3), rs.getString(4), rs.getString(5), rs.getString(6), rs.getString(7),
							rs.getString(8), rs.getString(9), rs.getString(10), rs.getString(11), rs.getString(12),
							rs.getString(13), null, null, null, null);
					studentList.add(student);
				}
				return studentList;
			}
		});
	}

	@Override
	public List<Export_SamplingFile> co_Initiated_EpmExportDiscrepancyCase(String startdate, String enddate) {

		// final String query = "select
		// contractno,appno,reqntype,bankaccno,ifsccode,micrcode,bankname,branchname,custfullname,clientnumber,T01_discripancyreason,T01_assignto,T01_ProcessDate
		// from [payout].[dbo].[payoutfile] where T01_Flag='N' and status='Discrepancy'
		// and T01_namediscripancy = 'Discripancy Case' and
		// convert(date,maturitydate,105) between '" + startdate + "' and '" + enddate +
		// "'";
		final String query = "select contractno,appno,reqntype,bankaccno,ifsccode,micrcode,bankname,branchname,custfullname,clientnumber,T01_discripancyreason,T01_assignto,T01_ProcessDate from [payout].[dbo].[tbl_payoutfileT04] where T01_discripancyreason is not null and convert(date,maturitydate,105) between '"
				+ startdate + "' and '" + enddate + "'";

		return jdbcTemplate.query(query, new ResultSetExtractor<List<Export_SamplingFile>>() {
			@Override
			public List<Export_SamplingFile> extractData(ResultSet rs) throws SQLException, DataAccessException {
				List<Export_SamplingFile> studentList = new ArrayList<Export_SamplingFile>();
				while (rs.next()) {
					Export_SamplingFile student = new Export_SamplingFile(rs.getString(1), rs.getString(2),
							rs.getString(3), rs.getString(4), rs.getString(5), rs.getString(6), rs.getString(7),
							rs.getString(8), rs.getString(9), rs.getString(10), rs.getString(11), rs.getString(12),
							rs.getString(13), null, null, null, null);
					studentList.add(student);
				}
				return studentList;
			}
		});
	}

	@Override
	public List<ExportPayoutFile> co_Initiated_EpmExportConsoT01(String startdate, String enddate) {

		final String query = "select [contractno],[maturitydate],[type],[appno],[calldesc],[recvd],[epmac],[truefasle],[mandaterefno],[reqntype],[effectivedate],[bankacc],[T01_AccNo],[mandatestatus],[ifsccode],[newifsc],[type1],[mode],[nmcode],[deathdate],[srcebus],[trusteeclientid],[trusteename],[assigneeid],[assigneename],[clientnumber],[custfullname],[rs1name],bank_remark,T01_Remarks from [payout].[dbo].[payoutfile] where T01_Flag='Y' and convert(date,maturitydate,105) between '"
				+ startdate + "' and '" + enddate + "'";

		// System.out.println("query3 " + query);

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
	public List<ExportOneRsData> co_initiatedOneRsDataT01(String startdate, String enddate) {

		final String query = "select contractno,custfullname,bankacc,ifsccode,clientnumber,'COI' from [payout].[dbo].[payoutfile] where T01_Remarks='ONE RS NOT DONE' AND convert(date,maturitydate,105) between'"
				+ startdate + "' and '" + enddate + "'";

		// System.out.println("query4 " + query);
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
	public List<Export_SamplingFile> okToProcessStatusFileT04() {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<Export_SamplingFile> CheckingOkCasesT04() {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<Export_SamplingFile> CheckingDiscrepancyCasesT04() {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<Export_SamplingFile> partialOkStatusFileT04() {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<Export_SamplingFile> partialOkPendingStatusFileT04() {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<Export_SamplingFile> needToBeCheckStatusFileT04() {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<Export_SamplingFile> needToBeCheckPendingStatusFileT04() {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<Export_SamplingFile> oneRsNotDoneStatusFileT04() {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<Export_SamplingFile> discrepancyCaseStatusFileT04() {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<Export_SamplingFile> noMandateT04() {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<Export_SamplingFile> referToIpruT04() {

		final String query = "select contractno,maturitydate,appno,reqntype,bankaccno,ifsccode,micrcode,bankname,branchname,custfullname,bank_status,bank_remark, sheet_BeneName,clientnumber,T04_Remarks,remark,T04_assignto,T04_ProcessDate from [payout].[dbo].[tbl_payoutfileT04] where T04_Remarks is not null and T04_Remarks !=''";

		return jdbcTemplate.query(query, new ResultSetExtractor<List<Export_SamplingFile>>() {
			@Override
			public List<Export_SamplingFile> extractData(ResultSet rs) throws SQLException, DataAccessException {
				List<Export_SamplingFile> studentList = new ArrayList<Export_SamplingFile>();
				while (rs.next()) {
					Export_SamplingFile student = new Export_SamplingFile(rs.getString(1), rs.getString(2),
							rs.getString(3), rs.getString(4), rs.getString(5), rs.getString(6), rs.getString(7),
							rs.getString(8), rs.getString(9), rs.getString(10), rs.getString(11), rs.getString(12),
							rs.getString(13), rs.getString(14), rs.getString(15), rs.getString(16), rs.getString(17),
							rs.getString(18), null);
					studentList.add(student);
				}
				return studentList;
			}
		});
	}

	@Override
	public List<Export_SamplingFile> SamplingConsoReportT04() {

		// final String query = "select
		// contractno,appno,reqntype,bankaccno,ifsccode,micrcode,bankname,branchname,custfullname,clientnumber,remark,finalRemark,assignto,processdate
		// from [payout].[dbo].[payoutfile] where [accno remark] != 'No Mandate'";
		// final String query = "select
		// contractno,appno,reqntype,bankaccno,ifsccode,micrcode,bankname,branchname,custfullname,clientnumber,remark,finalRemark,assignto,processdate
		// from [payout].[dbo].[payoutfile]";
		// final String query = "select
		// contractno,appno,reqntype,bankaccno,ifsccode,micrcode,bankname,branchname,custfullname,bank_status,bank_remark,sheet_BeneName,clientnumber,remark,finalRemark,assignto,processdate
		// from [payout].[dbo].[payoutfile]";
//		jdbcTemplate.update("update payoutfile set finaldisreason=finalRemark where finalRemark is not null");
//		jdbcTemplate.update("update payoutfile set finaldisreason=discripancyreason where discripancyreason is not null");
//		jdbcTemplate.update("update payoutfile set finaldisreason='No Mandate' where remark='No Mandate'");
		final String query = "select contractno,maturitydate,appno,reqntype,bankaccno,ifsccode,micrcode,bankname,branchname,custfullname,bank_status,bank_remark, sheet_BeneName,clientnumber,T04_Remarks,remark,assignto,processdate from [payout].[dbo].[payoutfile] where T04_Remarks is not null and T04_Remarks !=''";

		return jdbcTemplate.query(query, new ResultSetExtractor<List<Export_SamplingFile>>() {
			@Override
			public List<Export_SamplingFile> extractData(ResultSet rs) throws SQLException, DataAccessException {
				List<Export_SamplingFile> studentList = new ArrayList<Export_SamplingFile>();
				while (rs.next()) {
					Export_SamplingFile student = new Export_SamplingFile(rs.getString(1), rs.getString(2),
							rs.getString(3), rs.getString(4), rs.getString(5), rs.getString(6), rs.getString(7),
							rs.getString(8), rs.getString(9), rs.getString(10), rs.getString(11), rs.getString(12),
							rs.getString(13), rs.getString(14), rs.getString(15), rs.getString(16), rs.getString(17),
							rs.getString(18), null);
					studentList.add(student);
				}
				return studentList;
			}
		});
	}

	@Override
	public List<Export_MandateAttachFile> MandateAttached(String startdate, String enddate) {

		final String query = "select contractno,reqntype,'01',CASE   WHEN ifsccode LIKE '%icic%' THEN '000229000'\r\n"
				+ "ELSE nmcode END as nmcode ,ifsccode, bankaccno + '...,' AS bankaccno,'S', custfullname,'',type,'','','','','', '',clientnumber,''\r\n"
				+ " from [payout].[dbo].[payoutfile]\r\n"
				+ " where finalRemark like 'OK TO PROCESS%' and convert(date,maturitydate,105) between'" + startdate
				+ "' and '" + enddate + "'";

		return jdbcTemplate.query(query, new ResultSetExtractor<List<Export_MandateAttachFile>>() {
			@Override
			public List<Export_MandateAttachFile> extractData(ResultSet rs) throws SQLException, DataAccessException {
				List<Export_MandateAttachFile> studentList = new ArrayList<Export_MandateAttachFile>();
				while (rs.next()) {
					Export_MandateAttachFile student = new Export_MandateAttachFile(rs.getString(1), rs.getString(2),
							rs.getString(3), rs.getString(4), rs.getString(5), rs.getString(6), rs.getString(7),
							rs.getString(8), rs.getString(9), rs.getString(10), rs.getString(11), rs.getString(12),
							rs.getString(13), rs.getString(14), rs.getString(15), rs.getString(16), rs.getString(17),
							rs.getString(18));
					studentList.add(student);
				}
				return studentList;
			}
		});
	}

	@Override
	public List<Export_SamplingFile> MandateDetachedReport(String startdate, String enddate) {

		final String query = "SELECT  CONCAT( CONCAT('xxxx', RIGHT(contractno, 4)), ' ', \r\n"
				+ "CASE  WHEN discripancyreason LIKE 'Name Mismatch%' \r\n"
				+ "THEN ' Life Asia Name & Penny Drop Name Mismatch, so please detach the mandate.' WHEN discripancyreason\r\n"
				+ "LIKE '%BANK PROOF NOT LEGIBLE%' THEN 'Bank Details Not Legible In File Net, so please detach the mandate' \r\n"
				+ "WHEN discripancyreason LIKE '%IFSC CODE NOT FOUND%' THEN 'IFSC CODE NOT FOUND, so please detach the mandate' ELSE NULL END )\r\n"
				+ "AS masked_contact_with_remark FROM  [payout].[dbo].[tbl_payoutfileT04]\r\n"
				+ "WHERE T04_Remarks like '%Dis%' and contractno is not null and  convert(date,maturitydate,105) between'"
				+ startdate + "' and '" + enddate + "'";

		return jdbcTemplate.query(query, new ResultSetExtractor<List<Export_SamplingFile>>() {
			@Override
			public List<Export_SamplingFile> extractData(ResultSet rs) throws SQLException, DataAccessException {
				List<Export_SamplingFile> studentList = new ArrayList<Export_SamplingFile>();
				while (rs.next()) {
					Export_SamplingFile student = new Export_SamplingFile(rs.getString(1));
					studentList.add(student);
				}
				return studentList;
			}
		});
	}

	@Override
	public List<ExportReferToIpru> refertoIpru(String startdate, String enddate) {

		final String query = " select  FORMAT (getdate(), 'dd-MM-yy'),contractno,appno,'','','',custfullname,T04_bankProof_Name,T04_sheet_BeneName,T04_KYCName,'Name Mis Matched' from [payout].[dbo].[tbl_payoutfileT04] where T04_finalRemarks='REFER TO IPRU' AND convert(date,maturitydate,105) between'"
				+ startdate + "' and '" + enddate + "'";

		// System.out.println("query4 " + query);
		return jdbcTemplate.query(query, new ResultSetExtractor<List<ExportReferToIpru>>() {

			@Override
			public List<ExportReferToIpru> extractData(ResultSet rs) throws SQLException, DataAccessException {
				List<ExportReferToIpru> onersdataList = new ArrayList<ExportReferToIpru>();
				while (rs.next()) {
					ExportReferToIpru oners = new ExportReferToIpru(rs.getString(1), rs.getString(2), rs.getString(3),
							rs.getString(4), rs.getString(5), rs.getString(6), rs.getString(7), rs.getString(8),
							rs.getString(9), rs.getString(10), rs.getString(11));
					onersdataList.add(oners);

				}
				return onersdataList;

			}

		});

	}

	@Override
	public List<ExportcallClosure> BulkCallCreationReport(String startdate, String enddate) {

		final String query = "select   contractno,appno,'dbo.customer','00000000','00000000','IPRU58363','InternalTrackin','Settlements','Payouts-Other requests',"
				+ "'Payout mandate detachment','','','Null',(SELECT  CONCAT( CONCAT('xxxx', RIGHT(contractno, 4)), ' ', \r\n"
				+ "CASE  WHEN discripancyreason LIKE 'Name Mismatch%' \r\n"
				+ "THEN ' Life Asia Name & Penny Drop Name Mismatch, so please detach the mandate.' WHEN discripancyreason\r\n"
				+ "LIKE '%BANK PROOF NOT LEGIBLE%' THEN 'Bank Details Not Legible In File Net, so please detach the mandate' \r\n"
				+ "WHEN discripancyreason LIKE '%IFSC CODE NOT FOUND%' THEN 'IFSC CODE NOT FOUND, so please detach the mandate' ELSE NULL END )\r\n"
				+ "AS CallDesc) as calldesc,'Service Central','Analysis','NA','' from [payout].[dbo].[tbl_payoutfileT04] where T04_finalRemarks like '%Dis%' AND convert(date,maturitydate,105) between'"
				+ startdate + "' and '" + enddate + "'";

		// System.out.println("query4 " + query);
		return jdbcTemplate.query(query, new ResultSetExtractor<List<ExportcallClosure>>() {

			@Override
			public List<ExportcallClosure> extractData(ResultSet rs) throws SQLException, DataAccessException {
				List<ExportcallClosure> onersdataList = new ArrayList<ExportcallClosure>();
				while (rs.next()) {
					ExportcallClosure oners = new ExportcallClosure(rs.getString(1), rs.getString(2), rs.getString(3),
							rs.getString(4), rs.getString(5), rs.getString(6), rs.getString(7), rs.getString(8),
							rs.getString(9), rs.getString(10), rs.getString(11), rs.getString(12), rs.getString(13),
							rs.getString(14), rs.getString(15), rs.getString(16), rs.getString(17), rs.getString(18));
					onersdataList.add(oners);

				}
				return onersdataList;

			}

		});

	}

	@Override
	public List<Export_MandateAttachFile> MandateAttachedT180(String startdate, String enddate) {

		final String query = "select contractno,reqntype,'01',CASE   WHEN ifsccode LIKE '%icic%' THEN '000229000' \r\n"
				+ " ELSE nmcode END as nmcode ,'', bankaccno,'S', custfullname,'','','','',mandate_flag,'','', '',clientnumber,''\r\n"
				+ " from [payout].[dbo].[payoutfile] \r\n"
				+ " where remark !='ONE RS NOT DONE' and mandate_flag is not null and convert(date,maturitydate,105) between'"
				+ startdate + "' and '" + enddate + "'";

		return jdbcTemplate.query(query, new ResultSetExtractor<List<Export_MandateAttachFile>>() {
			@Override
			public List<Export_MandateAttachFile> extractData(ResultSet rs) throws SQLException, DataAccessException {
				List<Export_MandateAttachFile> studentList = new ArrayList<Export_MandateAttachFile>();
				while (rs.next()) {
					Export_MandateAttachFile student = new Export_MandateAttachFile(rs.getString(1), rs.getString(2),
							rs.getString(3), rs.getString(4), rs.getString(5), rs.getString(6), rs.getString(7),
							rs.getString(8), rs.getString(9), rs.getString(10), rs.getString(11), rs.getString(12),
							rs.getString(13), rs.getString(14), rs.getString(15), rs.getString(16), rs.getString(17),
							rs.getString(18));
					studentList.add(student);
				}
				return studentList;
			}
		});
	}

	@Override
	public List<Export_SamplingFile> co_InitiatedMISSummary(String startdate, String enddate) {

		final String query = "select contractno,maturitydate,appno,reqntype,bankaccno,ifsccode,micrcode,bankname,branchname,custfullname,bank_status,bank_remark, sheet_BeneName,clientnumber,T04_Remarks,remark,assignto,processdate from [payout].[dbo].[payoutfile] where  contractno in ('62181869','63057374','63276207','63247295','62225651','62161740','62193328','62228158','63122843','62166824','62280331','48829167')";

		return jdbcTemplate.query(query, new ResultSetExtractor<List<Export_SamplingFile>>() {
			@Override
			public List<Export_SamplingFile> extractData(ResultSet rs) throws SQLException, DataAccessException {
				List<Export_SamplingFile> studentList = new ArrayList<Export_SamplingFile>();
				while (rs.next()) {
					Export_SamplingFile student = new Export_SamplingFile(rs.getString(1), rs.getString(2),
							rs.getString(3), rs.getString(4), rs.getString(5), rs.getString(6), rs.getString(7),
							rs.getString(8), rs.getString(9), rs.getString(10), rs.getString(11), rs.getString(12),
							rs.getString(13), rs.getString(14), rs.getString(15), rs.getString(16), rs.getString(17),
							rs.getString(18), null);
					studentList.add(student);
				}
				return studentList;
			}
		});
	}

	@Override
	public List<Export_SamplingFile> co_InitiatedExportOKCaseT30(String startdate, String enddate) {

		final String query = "select contractno,appno,reqntype,T30_AccNo,ifsccode,nmcode,bankname,branchname,custfullname,clientnumber,T30_finalRemarks,T30_assignto,T30_ProcessDate,maturitydate from [payout].[dbo].[tbl_payoutfileT30] where T30_Remarks='Ok To Process' and convert(date,maturitydate,105) between '"
				+ startdate + "' and '" + enddate + "'";

		// System.out.println("query " + query);

		return jdbcTemplate.query(query, new ResultSetExtractor<List<Export_SamplingFile>>() {
			@Override
			public List<Export_SamplingFile> extractData(ResultSet rs) throws SQLException, DataAccessException {
				List<Export_SamplingFile> studentList = new ArrayList<Export_SamplingFile>();
				while (rs.next()) {
					Export_SamplingFile student = new Export_SamplingFile(rs.getString(1), rs.getString(2),
							rs.getString(3), rs.getString(4), rs.getString(5), rs.getString(6), rs.getString(7),
							rs.getString(8), rs.getString(9), rs.getString(10), rs.getString(11), rs.getString(12),
							rs.getString(13), rs.getString(14), "", "", "");
					studentList.add(student);
				}
				return studentList;
			}
		});
	}

	@Override
	public List<Export_DiscrepancyFile> co_InitiatedExportDiscrepancyCaseT30(String startdate, String enddate) {

		jdbcTemplate.update(
				"update [payout].[dbo].[tbl_payoutfileT30] set T30_discripancyreason=finalRemark where T30_Remarks like'%Discre%' and T30_discripancyreason is null and TRY_CONVERT(date,maturitydate,105) between '"
						+ startdate + "' and '" + enddate + "'");

		jdbcTemplate.update(
				"update [SheetKraft].[dbo].[tbl_SamplingOneRs] set formattedDate = CAST(RIGHT(upldate , 4 ) + SUBSTRING(upldate , 3 , 2 ) + LEFT (upldate , 2 ) as Date ) where formattedDate is null");

		jdbcTemplate.update(
				"UPDATE a SET a.T30_SheetUplDate = (select max(formattedDate) from [SheetKraft].[dbo].[tbl_SamplingOneRs] b where a.T30_AccNo COLLATE SQL_Latin1_General_CP1_CI_AS = b.CREDIT_ACCOUNT_NO) FROM [payout].[dbo].[tbl_payoutfileT30] a where a.T30_Remarks like '%ONE%'");

		jdbcTemplate.update(
				"UPDATE a SET a.T30_sheet_BeneName = b.Bene_Name, a.T30_onersaccno=b.CREDIT_ACCOUNT_NO,a.T30_onersifsc=b.IFSC_CODE,a.T30_bank_status=b.CURRENT_STATUS,a.T30_bank_remark=b.Remarks FROM [payout].[dbo].[tbl_payoutfileT30] a INNER JOIN [SheetKraft].[dbo].[tbl_SamplingOneRs] b ON a.T30_AccNo COLLATE SQL_Latin1_General_CP1_CI_AS = b.CREDIT_ACCOUNT_NO and a.T30_SheetUplDate COLLATE SQL_Latin1_General_CP1_CI_AS = b.formattedDate and  a.T30_Remarks like '%ONE%'");

		jdbcTemplate.update(
				"UPDATE a SET a.T30_finalRemarks = 'OK TO PROCESS ONE RS', a.T30_Remarks = 'Ok To Process', \r\n"
						+ " a.current_Status = 'REONE DONE', a.T30_Flag = 'N', a.assignto = 'System Done' FROM \r\n"
						+ " [payout].[dbo].[tbl_payoutfileT30] a INNER JOIN [SheetKraft].[dbo].[tbl_SamplingOneRs] b  \r\n"
						+ " ON a.T30_AccNo COLLATE SQL_Latin1_General_CP1_CI_AS = b.CREDIT_ACCOUNT_NO AND  \r\n"
						+ " a.custfullname COLLATE SQL_Latin1_General_CP1_CI_AS = b.Bene_Name  and a.T30_SheetUplDate   \r\n"
						+ " COLLATE SQL_Latin1_General_CP1_CI_AS = b.formattedDate and a.T30_Remarks like '%ONE%'");

		jdbcTemplate.update("update [payout].[dbo].[tbl_payoutfileT30] set T30_Remarks = 'Need To Be Check'\r\n"
				+ "where T30_sheet_BeneName='NA' and T30_Remarks like '%ONE%'");

		jdbcTemplate.update(
				"update [payout].[dbo].[tbl_payoutfileT30] set T30_Remarks ='Partial OK' , [current_Status] = 'REONE PENDING' , T30_Flag='N'  WHERE (SUBSTRING(custfullname,LEN(custfullname)-5,LEN(custfullname)) = SUBSTRING(T30_sheet_BeneName,LEN(T30_sheet_BeneName)-5,LEN(T30_sheet_BeneName)) or SUBSTRING(custfullname,0,7) = SUBSTRING(T30_sheet_BeneName,0,7) or SUBSTRING(T30_sheet_BeneName,0,LEN(T30_sheet_BeneName)/2) = SUBSTRING(custfullname,0,LEN(custfullname)/2))  and T30_Remarks like '%ONE%'");

		jdbcTemplate.update(
				"update [payout].[dbo].[tbl_payoutfileT30] set T30_Remarks = 'Need To Be Check' , T30_Flag='N'  , [current_Status] = 'REONE PENDING' where custfullname != LOWER(T30_sheet_BeneName) and T30_Remarks like '%ONE%'");

		final String query = "select contractno,appno,reqntype,T04_AccNo,ifsccode,nmcode,bankname,branchname,custfullname,clientnumber,T30_discripancyreason,T30_finalRemarks,T30_assignto,T30_ProcessDate,maturitydate from [payout].[dbo].[tbl_payoutfileT30] where T30_Remarks like'%Discre%' and TRY_CONVERT(date,maturitydate,105) between '"
				+ startdate + "' and '" + enddate + "'";

		// System.out.println("query2 " + query);

		return jdbcTemplate.query(query, new ResultSetExtractor<List<Export_DiscrepancyFile>>() {
			@Override
			public List<Export_DiscrepancyFile> extractData(ResultSet rs) throws SQLException, DataAccessException {
				List<Export_DiscrepancyFile> studentList = new ArrayList<Export_DiscrepancyFile>();
				while (rs.next()) {
					Export_DiscrepancyFile student = new Export_DiscrepancyFile(rs.getString(1), rs.getString(2),
							rs.getString(3), rs.getString(4), rs.getString(5), rs.getString(6), rs.getString(7),
							rs.getString(8), rs.getString(9), rs.getString(10), rs.getString(11), rs.getString(12),
							rs.getString(13), rs.getString(14), rs.getString(15), "", "");

					// System.out.println("Name="+rs.getString(12));
					studentList.add(student);
				}
				return studentList;
			}
		});
	}

	@Override
	public List<ExportPayoutFile> co_initiatedAllDataT30(String startdate, String enddate) {

		final String query = "SELECT [contractno],[maturitydate],[type],[appno],[calldesc],[recvd],[epmac],[truefasle],[mandaterefno],[reqntype],[effectivedate],[bankacc],[T30_AccNo],[mandatestatus],[ifsccode],[newifsc],[type1],[mode],[nmcode],[deathdate],[srcebus],[trusteeclientid],[trusteename],[assigneeid],[assigneename],[clientnumber],[custfullname],T30_sheet_BeneName,T30_bank_remark,T30_Remarks FROM [payout].[dbo].[tbl_payoutfileT30] WHERE convert(date,maturitydate,105) BETWEEN '"
				+ startdate + "' and '" + enddate + "'";

		// System.out.println("query3 " + query);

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
	public List<ExportOneRsData> co_initiatedAllOneRsDataT30(String startdate, String enddate) {

		final String query = "select contractno,custfullname,T30_AccNo,ifsccode,clientnumber,'COI' from [payout].[dbo].[tbl_payoutfileT30] where T30_Remarks like '%One%'  AND convert(date,maturitydate,105) between '"
				+ startdate + "' and '" + enddate + "'";

		// System.out.println("query4 " + query);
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
	public List<ExportReferToIpru> refertoIpruT30(String startdate, String enddate) {

		final String query = "select  FORMAT (getdate(), 'dd-MM-yy'),contractno,appno,'','','',custfullname,T30_bankProof_Name,T30_sheet_BeneName,T30_KYCName,'Name Mis Matched' from [payout].[dbo].[tbl_payoutfileT30] where T30_finalRemarks='REFER TO IPRU' AND convert(date,maturitydate,105) between'"
				+ startdate + "' and '" + enddate + "'";

		// System.out.println("query4 " + query);
		return jdbcTemplate.query(query, new ResultSetExtractor<List<ExportReferToIpru>>() {

			@Override
			public List<ExportReferToIpru> extractData(ResultSet rs) throws SQLException, DataAccessException {
				List<ExportReferToIpru> onersdataList = new ArrayList<ExportReferToIpru>();
				while (rs.next()) {
					ExportReferToIpru oners = new ExportReferToIpru(rs.getString(1), rs.getString(2), rs.getString(3),
							rs.getString(4), rs.getString(5), rs.getString(6), rs.getString(7), rs.getString(8),
							rs.getString(9), rs.getString(10), rs.getString(11));
					onersdataList.add(oners);

				}
				return onersdataList;

			}

		});

	}

	@Override
	public List<Export_MandateAttachFile> MandateAttachedT190(String startdate, String enddate) {

		final String query = "select contractno,reqntype,'01',CASE   WHEN ifsccode LIKE '%icic%' THEN '000229000'\r\n"
				+ "ELSE nmcode END as nmcode,ifsccode, T90_AccNo + '...,' AS bankaccno,'S', custfullname,'',type,'','','','','', '',clientnumber,''\r\n"
				+ "from [payout].[dbo].[tbl_payoutfileT90] where T90_finalRemarks like 'OK TO PROCESS%' and convert(date,maturitydate,105) between'"
				+ startdate + "' and '" + enddate + "'";

		return jdbcTemplate.query(query, new ResultSetExtractor<List<Export_MandateAttachFile>>() {
			@Override
			public List<Export_MandateAttachFile> extractData(ResultSet rs) throws SQLException, DataAccessException {
				List<Export_MandateAttachFile> studentList = new ArrayList<Export_MandateAttachFile>();
				while (rs.next()) {
					Export_MandateAttachFile student = new Export_MandateAttachFile(rs.getString(1), rs.getString(2),
							rs.getString(3), rs.getString(4), rs.getString(5), rs.getString(6), rs.getString(7),
							rs.getString(8), rs.getString(9), rs.getString(10), rs.getString(11), rs.getString(12),
							rs.getString(13), rs.getString(14), rs.getString(15), rs.getString(16), rs.getString(17),
							rs.getString(18));
					studentList.add(student);
				}
				return studentList;
			}
		});
	}

	@Override
	public List<Export_SamplingFile> MandateDetachedReportT90(String startdate, String enddate) {

		final String query = "SELECT  CONCAT( CONCAT('xxxx', RIGHT(contractno, 4)), ' ', \r\n"
				+ "CASE  WHEN T90_discripancyreason LIKE 'Name Mismatch%'\r\n"
				+ "THEN ' Life Asia Name & Penny Drop Name Mismatch, so please detach the mandate.' WHEN T90_discripancyreason\r\n"
				+ "LIKE '%BANK PROOF NOT LEGIBLE%' THEN 'Bank Details Not Legible In File Net, so please detach the mandate' \r\n"
				+ "WHEN T90_discripancyreason LIKE '%IFSC CODE NOT FOUND%' THEN 'IFSC CODE NOT FOUND, so please detach the mandate' ELSE NULL END )\r\n"
				+ "AS masked_contact_with_remark FROM  [payout].[dbo].[tbl_payoutfileT90]\r\n"
				+ "WHERE T90_Remarks like '%Dis%' and contractno is not null and  convert(date,maturitydate,105) between'"
				+ startdate + "' and '" + enddate + "'";

		return jdbcTemplate.query(query, new ResultSetExtractor<List<Export_SamplingFile>>() {
			@Override
			public List<Export_SamplingFile> extractData(ResultSet rs) throws SQLException, DataAccessException {
				List<Export_SamplingFile> studentList = new ArrayList<Export_SamplingFile>();
				while (rs.next()) {
					Export_SamplingFile student = new Export_SamplingFile(rs.getString(1));
					studentList.add(student);
				}
				return studentList;
			}
		});
	}

	@Override
	public List<Export_SamplingFile_Second> samplingMonthlyConsoReport(String startdate, String enddate) {

		jdbcTemplate.update(
				"update [payout].[dbo].[payoutfile]   set  setdiscrepancy='Discrepancy' where finalRemark is not null and finalRemark not in ('OK TO PROCESS','OK TO PROCESS ONE RS') and setdiscrepancy is null ");
		jdbcTemplate.update(
				"update [payout].[dbo].[payoutfile]	  set  setdiscrepancy=finalRemark where finalRemark in ('OK TO PROCESS','OK TO PROCESS ONE RS')");
		jdbcTemplate.update(
				"update [payout].[dbo].[payoutfile]	  set  setdiscrepancy = 'No Mandate' ,finalRemark = 'No Mandate'  where remark = 'No Mandate'");

		jdbcTemplate.update(
				"update [payout].[dbo].[payoutfile]	  set  setdiscrepancy = 'Discrepancy' , finalRemark = 'Discrepancy' where remark = 'Discrepancy' and finalRemark != 'Discrepancy Maker'");
		jdbcTemplate.update(
				"update [payout].[dbo].[payoutfile]	  set  setdiscrepancy = 'Discrepancy' , finalRemark = 'Discrepancy' where discripancyreason is not null  and finalRemark != 'Discrepancy Maker'");
		jdbcTemplate.update(
				"update [payout].[dbo].[payoutfile]	  set  finalRemark = 'Discrepancy' where setdiscrepancy = 'Discrepancy'  and finalRemark != 'Discrepancy Maker'");
		jdbcTemplate.update(
				"update [payout].[dbo].[payoutfile]   set  setdiscrepancy = 'Discrepancy' , finalRemark = 'Discrepancy' where discripancyreason is not null  and finalRemark != 'Discrepancy Maker' ");
		jdbcTemplate.update(
				"update [payout].[dbo].[payoutfile]   set  setdiscrepancy = 'Discrepancy' where discripancyreason is not null  and finalRemark = 'Discrepancy Maker' ");
		jdbcTemplate.update(
				"update [payout].[dbo].[payoutfile]	  set  setdiscrepancy = 'DataEntryPool' ,finalRemark = 'DataEntryPool'  where remark = 'DataEntryPool'");
		jdbcTemplate.update(
				"update [payout].[dbo].[payoutfile]	  set  setdiscrepancy = 'One Rs Not Found' ,finalRemark = 'One Rs Not Found'  where remark = 'One Rs Not Found'");
		jdbcTemplate.update(
				"update [payout].[dbo].[payoutfile]   set  finalRemark = 'Need To Be Check' , setdiscrepancy = 'Need To Be Check' where remark = 'Need To Be Check' and assignto is null ");
		jdbcTemplate.update(
				"update [payout].[dbo].[payoutfile]   set  assignto = null, finalRemark = 'Need To Be Check' , setdiscrepancy = 'Need To Be Check' where finalRemark ='One Rs Not Found' and remark = 'Need To Be Check' ");
		jdbcTemplate.update(
				"update [payout].[dbo].[payoutfile]	  set  finalRemark = 'Partial OK' , setdiscrepancy = 'Partial OK' where remark = 'Partial OK' and assignto is null and discripancyreason is null");
		jdbcTemplate.update(
				"update [payout].[dbo].[payoutfile]	  set  assignto = null, finalRemark = 'Partial OK' , setdiscrepancy = 'Partial OK' where finalRemark ='One Rs Not Found' and remark = 'Partial OK' ");
		jdbcTemplate.update(
				"update [payout].[dbo].[payoutfile]   set  finalRemark = 'Discrepancy' where discripancyreason is not null and remark = 'Need To Be Check'   and  checkername is not null");
		jdbcTemplate.update(
				"update [payout].[dbo].[payoutfile]   set  setdiscrepancy = 'OK TO PROCESS' where finalRemark in ('OK TO PROCESS ONE RS','OK TO PROCESS') and remark !='Ok To Process'");
		jdbcTemplate.update(
				"update [payout].[dbo].[payoutfile]   set  finalRemark = 'Other than COI',setdiscrepancy = 'No Action' where remark ='No Action'");

		jdbcTemplate.update(
				"update [payout].[dbo].[payoutfile]   set  finalRemark = 'OK TO PROCESS',CheckCaseRemark='OK TO PROCESS ONE RS' where remark = 'Ok To Process' and assignto = 'System Done' and finalRemark = 'Discrepancy'");

		jdbcTemplate.update(
				"update [payout].[dbo].[payoutfile] set finalRemark='Discrepancy' where discripancyreason in ('ACC HOLDER NAME MISMATCH','ACC HOLDER NAME MISMATCH')");

//		final String query = "SELECT contractno, appno, reqntype, bankaccno, ifsccode, bankacc, bankname, branchname, custname, sheet_BeneName, bank_status, bank_remark, clientnumber, remark, CASE WHEN discripancyreason = 'ACC HOLDER NAME MISMATCH' THEN 'Refer to IPRU' WHEN discripancyreason  = 'NRE BANK ACCOUNT HOLDER' THEN 'Refer to Repat Team' ELSE finalRemark END AS finalRemark, discripancyreason, assignto, MakerCheckerStatus, checkername, processdate, maturitydate, type,Tagging,Contract_Status,productcode,statcode,detachment_status,bank_details_remark_Mandate,jobDate,attachDetachStatus FROM [payout].[dbo].[payoutfileDuplicate] WHERE CONVERT(DATE, maturitydate, 105) BETWEEN '"
//				+ startdate + "' and '" + enddate + "' order by maturitydate";

		final String query = "SELECT contractno, appno, reqntype, bankaccno, ifsccode, bankacc, bankname, branchname, custname, sheet_BeneName, bank_status, bank_remark, clientnumber, remark,finalRemark, discripancyreason, assignto, MakerCheckerStatus, checkername, processdate, maturitydate, type,Tagging,Contract_Status,productcode,statcode,detachment_status,bank_details_remark_Mandate,jobDate,attachDetachStatus FROM [payout].[dbo].[payoutfileDuplicate] WHERE CONVERT(DATE, maturitydate, 105) BETWEEN '"
				+ startdate + "' and '" + enddate + "' order by maturitydate";

		return jdbcTemplate.query(query, new ResultSetExtractor<List<Export_SamplingFile_Second>>() {
			@Override
			public List<Export_SamplingFile_Second> extractData(ResultSet rs) throws SQLException, DataAccessException {
				List<Export_SamplingFile_Second> studentList = new ArrayList<Export_SamplingFile_Second>();
				while (rs.next()) {
					Export_SamplingFile_Second student = new Export_SamplingFile_Second(rs.getString(1),
							rs.getString(2), rs.getString(3), rs.getString(4), rs.getString(5), rs.getString(6),
							rs.getString(7), rs.getString(8), rs.getString(9), rs.getString(10), rs.getString(11),
							rs.getString(12), rs.getString(13), rs.getString(14), rs.getString(15), rs.getString(16),
							rs.getString(17), rs.getString(18), rs.getString(19), rs.getString(20), rs.getString(21),
							rs.getString(22), rs.getString(23), rs.getString(24), rs.getString(25), rs.getString(26),
							rs.getString(27), rs.getString(28), rs.getString(29), rs.getString(30));
					studentList.add(student);
				}
				return studentList;
			}
		});
	}

	@Override
	public List<ReferToRepatModel> referToRepat(String startdate, String enddate) {

//		jdbcTemplate.update(
//				"update [payout].[dbo].[payoutfile] set finalRemark='Discrepancy' where discripancyreason in ('ACC HOLDER NAME MISMATCH','ACC HOLDER NAME MISMATCH')");

		final String query = "select maturitydate,contractno,appno,type,Amount,reqntype,'',''  from [payout].[dbo].[payoutfile] where finalRemark='Refer To Repat Team' and CONVERT(DATE, maturitydate, 105) BETWEEN '"
				+ startdate + "' and '" + enddate + "' order by maturitydate";

		return jdbcTemplate.query(query, new ResultSetExtractor<List<ReferToRepatModel>>() {
			@Override
			public List<ReferToRepatModel> extractData(ResultSet rs) throws SQLException, DataAccessException {
				List<ReferToRepatModel> studentList = new ArrayList<ReferToRepatModel>();
				while (rs.next()) {
					ReferToRepatModel student = new ReferToRepatModel(rs.getString(1), rs.getString(2), rs.getString(3),
							rs.getString(4), rs.getString(5), rs.getString(6), rs.getString(7), rs.getString(8));
					studentList.add(student);
				}
				return studentList;
			}
		});
	}

}
