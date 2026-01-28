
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

import com.prodata.Payoutprocess.model.ExportFC24;
import com.prodata.Payoutprocess.model.ExportSruMasterfile;
import com.prodata.Payoutprocess.model.Export_BoSru;
import com.prodata.Payoutprocess.model.Export_BulkAssignClosure;
import com.prodata.Payoutprocess.model.Export_BulkAssignCreation;
import com.prodata.Payoutprocess.model.Export_Re1authentication;
import com.prodata.Payoutprocess.model.Export_SE06;
import com.prodata.Payoutprocess.model.Export_StopPayment;
import com.prodata.Payoutprocess.model.Export_Unclaim;
import com.prodata.Payoutprocess.model.Export_srufile;
import com.prodata.Payoutprocess.repo.SruExportRepo;

@Service
public class SruExportRepoImpl implements SruExportRepo {

	@Autowired
	private JdbcTemplate jdbcTemplate;

	@Override
	public List<ExportSruMasterfile> srufile(String startdate, String enddate) {

		if (startdate == null || startdate.trim().isEmpty() && enddate == null || enddate.trim().isEmpty()) {

			jdbcTemplate.update(
					"update a set a.Holdreason=b.[source] from [payout].[dbo].[sru_masterfile] a,[payout].[dbo].[holdfile] b where a.policyno=b.[contract no] and a.Holdreason is null");

			jdbcTemplate.update(
					"update a set a.nmcode=b.NMCode from sru_masterfile a, tbl_EftNmCode b where a.ifsc=b.ChequeType and a.paymentmode='A'");

			jdbcTemplate.update(
					"update sru_masterfile set mailrecdate=upl_date where upl_date is not null and mailrecdate is null");


// final String query = "select mailrecdate,assigneddate, aging, applicationno, LotNumber, assignedby, productcode,subtype,callid,policyno,clientid,clientname,policystatus, Gltype, finalamt,bankaccno,ifsc,nmcode,paymentmode,onersstatus,remarks,reason,prn,Holdreason,Hold_callId,advisorname,Disbursal_date,EFT_Reasons,onersstatus from sru_masterfile where callclose_flag is null";
//			final String query = "select mailrecdate,assigneddate, aging, applicationno, LotNumber, assignedby, productcode,subtype,callid,policyno,clientid,clientname,policystatus, paymentype, finalamt,bankaccno,ifsc,nmcode,paymentmode,onersstatus,remarks,reason,prn,Holdreason,Hold_callId,advisorname,Disbursal_date,EFT_Reasons,onersstatus from sru_masterfile where callclose_flag is null";

//			final String query = "select mailrecdate,assigneddate, aging, applicationno, LotNumber, assignedby, productcode,subtype,callid,policyno,clientid,clientname,policystatus, paymentype, finalamt,bankaccno,ChequeType,nmcode,paymentmode,onersstatus,remarks,reason,prn,Holdreason,Hold_callId,advisorname,Disbursal_date,EFT_Reasons,onersstatus from sru_masterfile where callclose_flag is null";
			final String query =
				    "SELECT mailrecdate, assigneddate, aging, applicationno, LotNumber, assignedby, " +
				    "productcode, subtype, callid, policyno, clientid, clientname, policystatus, " +
				    "paymentype, finalamt, bankaccno, " +
				    "CASE " +
				    "   WHEN remarks = 'EFT' THEN ChequeType " +
				    "   ELSE ifsc " +
				    "END AS ifsc, " +
				    "nmcode, paymentmode, onersstatus, remarks, reason, prn, Holdreason, Hold_callId, " +
				    "advisorname, Disbursal_date, EFT_Reasons, onersstatus " +
				    "FROM sru_masterfile " +
				    "WHERE callclose_flag IS NULL";


			return jdbcTemplate.query(query, new ResultSetExtractor<List<ExportSruMasterfile>>() {
				@Override
				public List<ExportSruMasterfile> extractData(ResultSet rs) throws SQLException, DataAccessException {
					List<ExportSruMasterfile> studentList = new ArrayList<ExportSruMasterfile>();
					while (rs.next()) {
						ExportSruMasterfile student = new ExportSruMasterfile(rs.getString(1), rs.getString(2),
								rs.getString(3), rs.getString(4), rs.getString(5), rs.getString(6), rs.getString(7),
								rs.getString(8), rs.getString(9), rs.getString(10), rs.getString(11), rs.getString(12),
								rs.getString(13), rs.getString(14), rs.getString(15), rs.getString(16),
								rs.getString(17), rs.getString(18), rs.getString(19), rs.getString(20),
								rs.getString(21), rs.getString(22), rs.getString(23), rs.getString(24),
								rs.getString(25), rs.getString(26), rs.getString(27), rs.getString(28),
								rs.getString(29));
						studentList.add(student);
					}
					return studentList;
				}
			});

		} else {

			jdbcTemplate.update(
					"update a set a.Holdreason=b.[source] from [payout].[dbo].[sru_masterfile] a,[payout].[dbo].[holdfile] b where a.policyno=b.[contract no] and a.Holdreason is null");

			jdbcTemplate.update(
					"update a set a.nmcode=b.NMCode from sru_masterfile a, tbl_EftNmCode b where a.ifsc=b.ChequeType and a.paymentmode='A'");
		
 
			jdbcTemplate.update(
					"update sru_masterfile set mailrecdate=upl_date where upl_date is not null and mailrecdate is null");

//			final String query = "select mailrecdate,assigneddate, aging, applicationno, LotNumber, assignedby, productcode,subtype,callid,policyno,clientid,clientname,policystatus, Gltype, finalamt,bankaccno,ifsc,nmcode,paymentmode,onersstatus,remarks,reason,prn,Holdreason,Hold_callId,advisorname,Disbursal_date,EFT_Reasons,onersstatus from sru_masterfile where callclose_flag is null and convert(date,[mailrecdate],105) between '"
//					+ startdate + "' and '" + enddate + "' ORDER BY CONVERT(date, mailrecdate, 105) ASC";
//			final String query = "select mailrecdate,assigneddate, aging, applicationno, LotNumber, assignedby, productcode,subtype,callid,policyno,clientid,clientname,policystatus, paymentype, finalamt,bankaccno,ifsc,nmcode,paymentmode,onersstatus,remarks,reason,prn,Holdreason,Hold_callId,advisorname,Disbursal_date,EFT_Reasons,onersstatus from sru_masterfile where callclose_flag is null and convert(date,[mailrecdate],105) between '"
//					+ startdate + "' and '" + enddate + "' ORDER BY CONVERT(date, mailrecdate, 105) ASC";
//			final String query = "select mailrecdate,assigneddate, aging, applicationno, LotNumber, assignedby, productcode,subtype,callid,policyno,clientid,clientname,policystatus, paymentreason, finalamt,bankaccno,ChequeType,nmcode,paymentmode,onersstatus,remarks,reason,prn,Holdreason,Hold_callId,advisorname,Disbursal_date,EFT_Reasons,onersstatus from sru_masterfile where callclose_flag is null and convert(date,[mailrecdate],105) between '"
//					+ startdate + "' and '" + enddate + "' ORDER BY CONVERT(date, mailrecdate, 105) ASC";
			final String query =
				    "SELECT mailrecdate, assigneddate, aging, applicationno, LotNumber, assignedby, " +
				    "productcode, subtype, callid, policyno, clientid, clientname, policystatus, " +
				    "paymentreason, finalamt, bankaccno, " +
				    "CASE " +
				    "   WHEN remarks = 'EFT' THEN ChequeType " +
				    "   ELSE ifsc " +
				    "END AS ifsc, " +
				    "nmcode, paymentmode, onersstatus, remarks, reason, prn, Holdreason, Hold_callId, " +
				    "advisorname, Disbursal_date, EFT_Reasons, onersstatus " +
				    "FROM sru_masterfile " +
				    "WHERE callclose_flag IS NULL " +
				    "AND CONVERT(date, [mailrecdate], 105) BETWEEN '" + startdate + "' AND '" + enddate + "' " +
				    "ORDER BY CONVERT(date, mailrecdate, 105) ASC";


			return jdbcTemplate.query(query, new ResultSetExtractor<List<ExportSruMasterfile>>() {
				@Override
				public List<ExportSruMasterfile> extractData(ResultSet rs) throws SQLException, DataAccessException {
					List<ExportSruMasterfile> studentList = new ArrayList<ExportSruMasterfile>();
					while (rs.next()) {
						ExportSruMasterfile student = new ExportSruMasterfile(rs.getString(1), rs.getString(2),
								rs.getString(3), rs.getString(4), rs.getString(5), rs.getString(6), rs.getString(7),
								rs.getString(8), rs.getString(9), rs.getString(10), rs.getString(11), rs.getString(12),
								rs.getString(13), rs.getString(14), rs.getString(15), rs.getString(16),
								rs.getString(17), rs.getString(18), rs.getString(19), rs.getString(20),
								rs.getString(21), rs.getString(22), rs.getString(23), rs.getString(24),
								rs.getString(25), rs.getString(26), rs.getString(27), rs.getString(28),
								rs.getString(29));
						studentList.add(student);
					}
					return studentList;
				}
			});
		}

	}

	@Override
	public List<ExportSruMasterfile> srufileCallClosed(String startdate, String enddate) {

		if (startdate == null || startdate.trim().isEmpty() && enddate == null || enddate.trim().isEmpty()) {

//			final String query = "select mailrecdate,assigneddate, aging, applicationno, LotNumber, assignedby, productcode,subtype,callid,policyno,clientid,clientname,policystatus, Gltype, finalamt,bankaccno,ifsc,nmcode,paymentmode,onersstatus,remarks,reason,prn,Holdreason,Hold_callId,advisorname,Disbursal_date,EFT_Reasons,onersstatus from sru_masterfile where callclose_flag is not null ";
//			final String query = "select mailrecdate,assigneddate, aging, applicationno, LotNumber, assignedby, productcode,subtype,callid,policyno,clientid,clientname,policystatus, paymentype, finalamt,bankaccno,ChequeType,nmcode,paymentmode,onersstatus,remarks,reason,prn,Holdreason,Hold_callId,advisorname,Disbursal_date,EFT_Reasons,onersstatus from sru_masterfile where callclose_flag is not null ";
			final String query =
				    "SELECT mailrecdate, assigneddate, aging, applicationno, LotNumber, assignedby, " +
				    "productcode, subtype, callid, policyno, clientid, clientname, policystatus, " +
				    "paymentype, finalamt, bankaccno, " +
				    "CASE " +
				    "   WHEN remarks = 'EFT' THEN ChequeType " +
				    "   ELSE ifsc " +
				    "END AS ifsc, " +
				    "nmcode, paymentmode, onersstatus, remarks, reason, prn, Holdreason, Hold_callId, " +
				    "advisorname, Disbursal_date, EFT_Reasons, onersstatus " +
				    "FROM sru_masterfile " +
				    "WHERE callclose_flag IS NOT NULL";

			return jdbcTemplate.query(query, new ResultSetExtractor<List<ExportSruMasterfile>>() {
				@Override
				public List<ExportSruMasterfile> extractData(ResultSet rs) throws SQLException, DataAccessException {
					List<ExportSruMasterfile> studentList = new ArrayList<ExportSruMasterfile>();
					while (rs.next()) {
						ExportSruMasterfile student = new ExportSruMasterfile(rs.getString(1), rs.getString(2),
								rs.getString(3), rs.getString(4), rs.getString(5), rs.getString(6), rs.getString(7),
								rs.getString(8), rs.getString(9), rs.getString(10), rs.getString(11), rs.getString(12),
								rs.getString(13), rs.getString(14), rs.getString(15), rs.getString(16),
								rs.getString(17), rs.getString(18), rs.getString(19), rs.getString(20),
								rs.getString(21), rs.getString(22), rs.getString(23), rs.getString(24),
								rs.getString(25), rs.getString(26), rs.getString(27), rs.getString(28),
								rs.getString(29));
						studentList.add(student);
					}
					return studentList;
				}
			});

		} else {

//			final String query = "select mailrecdate,assigneddate, aging, applicationno, LotNumber, recvddate, productcode,subtype,callid,policyno,clientid,clientname,policystatus, Gltype, finalamt,bankaccno,ifsc,nmcode,paymentmode,onersstatus,remarks,reason,prn,Holdreason,Hold_callId,advisorname,Disbursal_date,EFT_Reasons,onersstatus from sru_masterfile where callclose_flag is not null and convert(date,[upl_date],105) between '"
//					+ startdate + "' and '" + enddate + "' ORDER BY upl_date ASC ";
//			final String query = "select mailrecdate,assigneddate, aging, applicationno, LotNumber, recvddate, productcode,subtype,callid,policyno,clientid,clientname,policystatus, paymentype, finalamt,bankaccno,ChequeType,nmcode,paymentmode,onersstatus,remarks,reason,prn,Holdreason,Hold_callId,advisorname,Disbursal_date,EFT_Reasons,onersstatus from sru_masterfile where callclose_flag is not null and convert(date,[upl_date],105) between '"
//					+ startdate + "' and '" + enddate + "' ORDER BY upl_date ASC ";
			final String query =
				    "SELECT mailrecdate, assigneddate, aging, applicationno, LotNumber, recvddate, " +
				    "productcode, subtype, callid, policyno, clientid, clientname, policystatus, " +
				    "paymentype, finalamt, bankaccno, " +
				    "CASE " +
				    "   WHEN remarks = 'EFT' THEN ChequeType " +
				    "   ELSE ifsc " +
				    "END AS ifsc, " +
				    "nmcode, paymentmode, onersstatus, remarks, reason, prn, Holdreason, Hold_callId, " +
				    "advisorname, Disbursal_date, EFT_Reasons, onersstatus " +
				    "FROM sru_masterfile " +
				    "WHERE callclose_flag IS NOT NULL " +
				    "AND CONVERT(date, [upl_date], 105) BETWEEN '" + startdate + "' AND '" + enddate + "' " +
				    "ORDER BY upl_date ASC";


			return jdbcTemplate.query(query, new ResultSetExtractor<List<ExportSruMasterfile>>() {
				@Override
				public List<ExportSruMasterfile> extractData(ResultSet rs) throws SQLException, DataAccessException {
					List<ExportSruMasterfile> studentList = new ArrayList<ExportSruMasterfile>();
					while (rs.next()) {
						ExportSruMasterfile student = new ExportSruMasterfile(rs.getString(1), rs.getString(2),
								rs.getString(3), rs.getString(4), rs.getString(5), rs.getString(6), rs.getString(7),
								rs.getString(8), rs.getString(9), rs.getString(10), rs.getString(11), rs.getString(12),
								rs.getString(13), rs.getString(14), rs.getString(15), rs.getString(16),
								rs.getString(17), rs.getString(18), rs.getString(19), rs.getString(20),
								rs.getString(21), rs.getString(22), rs.getString(23), rs.getString(24),
								rs.getString(25), rs.getString(26), rs.getString(27), rs.getString(28),
								rs.getString(29));
						studentList.add(student);
					}
					return studentList;
				}
			});

		}

	}

	@Override
	public List<ExportFC24> paymentcreation(String startdate, String enddate) {

		jdbcTemplate.update(
				"update a set a.nmcode=b.NMCode from sru_masterfile a, tbl_EftNmCode b where a.ifsc=b.ChequeType and a.paymentmode='A'");

		final String query = "select policyno,paymentmode,'01',nmcode,ifsc,bankaccno,'S',clientname,finalamt,paymentreason,'COURIER',branchname,instructions,callid,sascode,sastype,clientid,prn from [payout].[dbo].[sru_masterfile] where Hold_flag is NULL and CurrentStatus='OK TO PROCESS'";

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
	public List<Export_SE06> paymentauthorization(String startdate, String enddate) {

		final String query = "select prn,policyno,'' from [payout].[dbo].[sru_masterfile] where CurrentStatus='PAYMENT CREATION DONE' and Hold_flag is NULL";

		return jdbcTemplate.query(query, new ResultSetExtractor<List<Export_SE06>>() {
			@Override
			public List<Export_SE06> extractData(ResultSet rs) throws SQLException, DataAccessException {
				List<Export_SE06> studentList = new ArrayList<Export_SE06>();
				while (rs.next()) {
					Export_SE06 student = new Export_SE06(rs.getString(1), rs.getString(2), rs.getString(3));
					studentList.add(student);
				}
				return studentList;
			}
		});
	}

	@Override
	public List<Export_BulkAssignCreation> blukassignmentcreation(String startdate, String enddate) {

//		jdbcTemplate.update(
//				"update [payout].[dbo].[sru_masterfile] set reason = CONCAT('Payment Process Done ' , prn) where reason is NULL");

		// final String query = "select callid,'CustomerService', 'SRU', 'SRU', 'Payment
		// processed done via PRN - ' + prn, 'J2' from [payout].[dbo].sru_masterfile
		// where Payment_flag='Done' and CurrentStatus='Payment Process Done' and utrn
		// is not null";
		final String query = "SELECT callid,'CustomerService' ,'SRU' ,'SRU' ,'Payment processed done via PRN - ' + prn  +   ' and  UTRN - ' + utrn ,'J2' FROM [payout].[dbo].sru_masterfile WHERE Payment_flag = 'Done'AND CurrentStatus = 'Payment Process Done' AND utrn IS NOT NULL";
		;
		return jdbcTemplate.query(query, new ResultSetExtractor<List<Export_BulkAssignCreation>>() {
			@Override
			public List<Export_BulkAssignCreation> extractData(ResultSet rs) throws SQLException, DataAccessException {
				List<Export_BulkAssignCreation> studentList = new ArrayList<Export_BulkAssignCreation>();
				while (rs.next()) {
					Export_BulkAssignCreation student = new Export_BulkAssignCreation(rs.getString(1), rs.getString(2),
							rs.getString(3), rs.getString(4), rs.getString(5), rs.getString(6));
					studentList.add(student);
				}
				return studentList;
			}
		});
	}

	@Override
	public List<Export_BulkAssignClosure> blukassignmentclosure(String startdate, String enddate) {

//		final String query = "select callid,'COPS','Finops - Payouts','Finops - Payouts','',reason from [payout].[dbo].[sru_masterfile] where CurrentStatus='DISCREPANCY POOL' and convert(date,[processdate],105) between '"
//				+ startdate + "' and '" + enddate + "'";

//		final String query = "select callid,'COPS','Finops-Payouts','Finops-Payouts',reason,'PDR' from [payout].[dbo].sru_masterfile where CurrentStatus='DISCREPANCY POOL' and convert(date,[processdate],105) between '"
//				+ startdate + "' and '" + enddate + "'";

		//final String query = "select callid,'COPS','Finops-Payouts','Finops-Payouts',reason,'PDR' from [payout].[dbo].sru_masterfile where Payment_flag='Done' and CurrentStatus='Payment Process Done' and utrn is not null";
		final String query = "select callid,'COPS','Finops-Payouts','Finops-Payouts',notesbyassignor,'PDR' from [payout].[dbo].sru_masterfile where Payment_flag='Done' and CurrentStatus='Payment Process Done' and utrn is not null";

		return jdbcTemplate.query(query, new ResultSetExtractor<List<Export_BulkAssignClosure>>() {
			@Override
			public List<Export_BulkAssignClosure> extractData(ResultSet rs) throws SQLException, DataAccessException {
				List<Export_BulkAssignClosure> studentList = new ArrayList<Export_BulkAssignClosure>();
				while (rs.next()) {
					Export_BulkAssignClosure student = new Export_BulkAssignClosure(rs.getString(1), rs.getString(2),
							rs.getString(3), rs.getString(4), rs.getString(5), rs.getString(6));
					studentList.add(student);
				}
				return studentList;
			}
		});
	}

	@Override
	public List<Export_Re1authentication> re1exportfile() {

//		final String query = "select policyno, clientname, bankaccno, ifsc, clientid, 'SRU' from sru_masterfile where onersstatus='Re1 Pending' and CurrentStatus='ReOne POOL' and convert(date,[processdate],105) between '"
//				+ startdate + "' and '" + enddate + "'";

		final String query = "select policyno, clientname, bankaccno, ifsc, paymentreason, 'AADHAR CARD' from sru_masterfile where onersstatus='Re1 Pending' and CurrentStatus='ReOne Pending'";

		return jdbcTemplate.query(query, new ResultSetExtractor<List<Export_Re1authentication>>() {
			@Override
			public List<Export_Re1authentication> extractData(ResultSet rs) throws SQLException, DataAccessException {
				List<Export_Re1authentication> studentList = new ArrayList<Export_Re1authentication>();
				while (rs.next()) {
					Export_Re1authentication student = new Export_Re1authentication(rs.getString(1), rs.getString(2),
							rs.getString(3), rs.getString(4), rs.getString(5), rs.getString(6));
					studentList.add(student);
				}
				jdbcTemplate.update(
						"update sru_masterfile set CurrentStatus='ReOne POOL' where onersstatus='Re1 Pending' and CurrentStatus='ReOne Pending'");

				return studentList;

			}

		});

	}

	@Override
	public List<Export_BoSru> boformatexport() {

		final String query = "select callid,policyno from [payout].[dbo].[sru_masterfile] where flag='Y' and remarks = 'Fresh Case'";

		return jdbcTemplate.query(query, new ResultSetExtractor<List<Export_BoSru>>() {
			@Override
			public List<Export_BoSru> extractData(ResultSet rs) throws SQLException, DataAccessException {
				List<Export_BoSru> studentList = new ArrayList<Export_BoSru>();
				while (rs.next()) {
					Export_BoSru student = new Export_BoSru(rs.getString(1), rs.getString(2));
					studentList.add(student);
				}
				return studentList;
			}
		});
	}

	@Override
	public List<Export_StopPayment> stopPayment(String startdate, String enddate) {

		final String query = "select mailrecdate,'SRU',prn,cheq_Amt,cheq_Date,cheq_Number,'','',clientname,policyno,'',callid,'SELF DECLARATION' from [payout].[dbo].[sru_masterfile] where remarks='Stop Payment' and onersstatus='One Rs Ok' and flag='N'";

		return jdbcTemplate.query(query, new ResultSetExtractor<List<Export_StopPayment>>() {
			@Override
			public List<Export_StopPayment> extractData(ResultSet rs) throws SQLException, DataAccessException {
				List<Export_StopPayment> studentList = new ArrayList<Export_StopPayment>();
				while (rs.next()) {
					Export_StopPayment student = new Export_StopPayment(rs.getString(1), rs.getString(2),
							rs.getString(3), rs.getString(4), rs.getString(5), rs.getString(6), rs.getString(7),
							rs.getString(8), rs.getString(9), rs.getString(10), rs.getString(11), rs.getString(12),
							rs.getString(13));
					studentList.add(student);
				}
				return studentList;
			}
		});
	}

	@Override
	public List<Export_Unclaim> unclaimPayment(String startdate, String enddate) {

		final String query = "select '','',callid,policyno,transactio_No,'','','','','','','Only send for unclaimed Reinstatment' from [payout].[dbo].[sru_masterfile] where remarks='Unclaim' and onersstatus='One Rs Ok' and flag='N'";

		return jdbcTemplate.query(query, new ResultSetExtractor<List<Export_Unclaim>>() {
			@Override
			public List<Export_Unclaim> extractData(ResultSet rs) throws SQLException, DataAccessException {
				List<Export_Unclaim> studentList = new ArrayList<Export_Unclaim>();
				while (rs.next()) {
					Export_Unclaim student = new Export_Unclaim(rs.getString(1), rs.getString(2), rs.getString(3),
							rs.getString(4), rs.getString(5), rs.getString(6), rs.getString(7), rs.getString(8),
							rs.getString(9), rs.getString(10), rs.getString(11), rs.getString(12));
					studentList.add(student);
				}
				return studentList;
			}
		});
	}

	@Override
	public List<Export_srufile> dePool() {

		final String query = "select mailrecdate,assignedby,callid,policyno,clientid,clientname,onersname,productcode,paymentreason,paymentype,finalamt,bankaccno,ifsc,nmcode,paymentmode,onersstatus,remarks,prn,status from [payout].[dbo].[sru_masterfile] where CurrentStatus = 'DE POOL'";
//		final String query =
//			    "SELECT mailrecdate, assignedby, callid, policyno, clientid, clientname, " +
//			    "onersname, productcode, paymentreason, paymentype, finalamt, bankaccno, " +
//			    "CASE " +
//			    "   WHEN remarks = 'EFT' THEN ChequeType " +
//			    "   ELSE ifsc " +
//			    "END AS ifsc, " +
//			    "nmcode, paymentmode, onersstatus, remarks, prn, status " +
//			    "FROM [payout].[dbo].[sru_masterfile] " +
//			    "WHERE CurrentStatus = 'DE POOL'";


		return jdbcTemplate.query(query, new ResultSetExtractor<List<Export_srufile>>() {
			@Override
			public List<Export_srufile> extractData(ResultSet rs) throws SQLException, DataAccessException {
				List<Export_srufile> studentList = new ArrayList<Export_srufile>();
				while (rs.next()) {
					Export_srufile student = new Export_srufile(rs.getString(1), rs.getString(2), rs.getString(3),
							rs.getString(4), rs.getString(5), rs.getString(6), rs.getString(7), rs.getString(8),
							rs.getString(9), rs.getString(10), rs.getString(11), rs.getString(12), rs.getString(13),
							rs.getString(14), rs.getString(15), rs.getString(16), rs.getString(17), rs.getString(18),
							rs.getString(19), null);
					studentList.add(student);
				}
				return studentList;
			}
		});
	}

	@Override
	public List<Export_srufile> reOnePool() {

		final String query = "select mailrecdate,assignedby,callid,policyno,clientid,clientname,onersname,productcode,paymentreason,paymentype,finalamt,bankaccno,ifsc,nmcode,paymentmode,onersstatus,remarks,prn,status from [payout].[dbo].[sru_masterfile] where CurrentStatus = 'ReOne POOL'";

		return jdbcTemplate.query(query, new ResultSetExtractor<List<Export_srufile>>() {
			@Override
			public List<Export_srufile> extractData(ResultSet rs) throws SQLException, DataAccessException {
				List<Export_srufile> studentList = new ArrayList<Export_srufile>();
				while (rs.next()) {
					Export_srufile student = new Export_srufile(rs.getString(1), rs.getString(2), rs.getString(3),
							rs.getString(4), rs.getString(5), rs.getString(6), rs.getString(7), rs.getString(8),
							rs.getString(9), rs.getString(10), rs.getString(11), rs.getString(12), rs.getString(13),
							rs.getString(14), rs.getString(15), rs.getString(16), rs.getString(17), rs.getString(18),
							rs.getString(19), null);
					studentList.add(student);
				}
				return studentList;
			}
		});
	}

	@Override
	public List<Export_srufile> discrepancyPool() {

		final String query = "select mailrecdate,assignedby,callid,policyno,clientid,clientname,onersname,productcode,paymentreason,paymentype,finalamt,bankaccno,ifsc,nmcode,paymentmode,onersstatus,remarks,prn,status from [payout].[dbo].[sru_masterfile] where CurrentStatus = 'DISCREPANCY POOL'";

		return jdbcTemplate.query(query, new ResultSetExtractor<List<Export_srufile>>() {
			@Override
			public List<Export_srufile> extractData(ResultSet rs) throws SQLException, DataAccessException {
				List<Export_srufile> studentList = new ArrayList<Export_srufile>();
				while (rs.next()) {
					Export_srufile student = new Export_srufile(rs.getString(1), rs.getString(2), rs.getString(3),
							rs.getString(4), rs.getString(5), rs.getString(6), rs.getString(7), rs.getString(8),
							rs.getString(9), rs.getString(10), rs.getString(11), rs.getString(12), rs.getString(13),
							rs.getString(14), rs.getString(15), rs.getString(16), rs.getString(17), rs.getString(18),
							rs.getString(19), null);
					studentList.add(student);
				}
				return studentList;
			}
		});
	}

	@Override
	public List<Export_srufile> okToProcess() {

		final String query = "select mailrecdate,assignedby,callid,policyno,clientid,clientname,onersname,productcode,paymentreason,paymentype,finalamt,bankaccno,ifsc,nmcode,paymentmode,onersstatus,remarks,prn,status from [payout].[dbo].[sru_masterfile] where CurrentStatus = 'OK TO PROCESS'";

		return jdbcTemplate.query(query, new ResultSetExtractor<List<Export_srufile>>() {
			@Override
			public List<Export_srufile> extractData(ResultSet rs) throws SQLException, DataAccessException {
				List<Export_srufile> studentList = new ArrayList<Export_srufile>();
				while (rs.next()) {
					Export_srufile student = new Export_srufile(rs.getString(1), rs.getString(2), rs.getString(3),
							rs.getString(4), rs.getString(5), rs.getString(6), rs.getString(7), rs.getString(8),
							rs.getString(9), rs.getString(10), rs.getString(11), rs.getString(12), rs.getString(13),
							rs.getString(14), rs.getString(15), rs.getString(16), rs.getString(17), rs.getString(18),
							rs.getString(19), null);
					studentList.add(student);
				}
				return studentList;
			}
		});
	}

	@Override
	public List<Export_srufile> partialOk() {

		final String query = "select mailrecdate,assignedby,callid,policyno,clientid,clientname,onersname,productcode,paymentreason,paymentype,finalamt,bankaccno,ifsc,nmcode,paymentmode,onersstatus,remarks,prn,status from [payout].[dbo].[sru_masterfile] where CurrentStatus = 'PARTIAL OK'";

		return jdbcTemplate.query(query, new ResultSetExtractor<List<Export_srufile>>() {
			@Override
			public List<Export_srufile> extractData(ResultSet rs) throws SQLException, DataAccessException {
				List<Export_srufile> studentList = new ArrayList<Export_srufile>();
				while (rs.next()) {
					Export_srufile student = new Export_srufile(rs.getString(1), rs.getString(2), rs.getString(3),
							rs.getString(4), rs.getString(5), rs.getString(6), rs.getString(7), rs.getString(8),
							rs.getString(9), rs.getString(10), rs.getString(11), rs.getString(12), rs.getString(13),
							rs.getString(14), rs.getString(15), rs.getString(16), rs.getString(17), rs.getString(18),
							rs.getString(19), null);
					studentList.add(student);
				}
				return studentList;
			}
		});
	}

	@Override
	public List<Export_srufile> stopPayment() {

		final String query = "select mailrecdate,assignedby,callid,policyno,clientid,clientname,onersname,productcode,paymentreason,paymentype,finalamt,bankaccno,ifsc,nmcode,paymentmode,onersstatus,remarks,prn,status from [payout].[dbo].[sru_masterfile] where remarks = 'Stop Payment' and onersstatus='One Rs Ok'";

		return jdbcTemplate.query(query, new ResultSetExtractor<List<Export_srufile>>() {
			@Override
			public List<Export_srufile> extractData(ResultSet rs) throws SQLException, DataAccessException {
				List<Export_srufile> studentList = new ArrayList<Export_srufile>();
				while (rs.next()) {
					Export_srufile student = new Export_srufile(rs.getString(1), rs.getString(2), rs.getString(3),
							rs.getString(4), rs.getString(5), rs.getString(6), rs.getString(7), rs.getString(8),
							rs.getString(9), rs.getString(10), rs.getString(11), rs.getString(12), rs.getString(13),
							rs.getString(14), rs.getString(15), rs.getString(16), rs.getString(17), rs.getString(18),
							rs.getString(19), null);
					studentList.add(student);
				}
				return studentList;
			}
		});
	}

	@Override
	public List<Export_srufile> unclaim() {

		final String query = "select mailrecdate,assignedby,callid,policyno,clientid,clientname,onersname,productcode,paymentreason,paymentype,finalamt,bankaccno,ifsc,nmcode,paymentmode,onersstatus,remarks,prn,status from [payout].[dbo].[sru_masterfile] where remarks = 'Unclaim' and onersstatus='One Rs Ok'";

		return jdbcTemplate.query(query, new ResultSetExtractor<List<Export_srufile>>() {
			@Override
			public List<Export_srufile> extractData(ResultSet rs) throws SQLException, DataAccessException {
				List<Export_srufile> studentList = new ArrayList<Export_srufile>();
				while (rs.next()) {
					Export_srufile student = new Export_srufile(rs.getString(1), rs.getString(2), rs.getString(3),
							rs.getString(4), rs.getString(5), rs.getString(6), rs.getString(7), rs.getString(8),
							rs.getString(9), rs.getString(10), rs.getString(11), rs.getString(12), rs.getString(13),
							rs.getString(14), rs.getString(15), rs.getString(16), rs.getString(17), rs.getString(18),
							rs.getString(19), null);
					studentList.add(student);
				}
				return studentList;
			}
		});
	}

	@Override
	public List<Export_srufile> paymentCreation() {

		final String query = "select mailrecdate,assignedby,callid,policyno,clientid,clientname,onersname,productcode,paymentreason,paymentype,finalamt,bankaccno,ifsc,nmcode,paymentmode,onersstatus,remarks,prn,status from [payout].[dbo].[sru_masterfile] where CurrentStatus = 'PAYMENT CREATION DONE'";

		return jdbcTemplate.query(query, new ResultSetExtractor<List<Export_srufile>>() {
			@Override
			public List<Export_srufile> extractData(ResultSet rs) throws SQLException, DataAccessException {
				List<Export_srufile> studentList = new ArrayList<Export_srufile>();
				while (rs.next()) {
					Export_srufile student = new Export_srufile(rs.getString(1), rs.getString(2), rs.getString(3),
							rs.getString(4), rs.getString(5), rs.getString(6), rs.getString(7), rs.getString(8),
							rs.getString(9), rs.getString(10), rs.getString(11), rs.getString(12), rs.getString(13),
							rs.getString(14), rs.getString(15), rs.getString(16), rs.getString(17), rs.getString(18),
							rs.getString(19), null);
					studentList.add(student);
				}
				return studentList;
			}
		});
	}

	@Override
	public List<Export_srufile> bulkAssignment() {

		final String query = "select mailrecdate,assignedby,callid,policyno,clientid,clientname,onersname,productcode,paymentreason,paymentype,finalamt,bankaccno,ifsc,nmcode,paymentmode,onersstatus,remarks,prn,status from [payout].[dbo].[sru_masterfile] where CurrentStatus = 'DISCREPANCY POOL'";

		return jdbcTemplate.query(query, new ResultSetExtractor<List<Export_srufile>>() {
			@Override
			public List<Export_srufile> extractData(ResultSet rs) throws SQLException, DataAccessException {
				List<Export_srufile> studentList = new ArrayList<Export_srufile>();
				while (rs.next()) {
					Export_srufile student = new Export_srufile(rs.getString(1), rs.getString(2), rs.getString(3),
							rs.getString(4), rs.getString(5), rs.getString(6), rs.getString(7), rs.getString(8),
							rs.getString(9), rs.getString(10), rs.getString(11), rs.getString(12), rs.getString(13),
							rs.getString(14), rs.getString(15), rs.getString(16), rs.getString(17), rs.getString(18),
							rs.getString(19), null);
					studentList.add(student);
				}
				return studentList;
			}
		});
	}

	@Override
	public List<Export_srufile> needToBeCheck() {

		final String query = "select mailrecdate,assignedby,callid,policyno,clientid,clientname,onersname,productcode,paymentreason,paymentype,finalamt,bankaccno,ifsc,nmcode,paymentmode,onersstatus,remarks,prn,status from [payout].[dbo].[sru_masterfile] where CurrentStatus = 'NEED TO BE CHECK'";

		return jdbcTemplate.query(query, new ResultSetExtractor<List<Export_srufile>>() {
			@Override
			public List<Export_srufile> extractData(ResultSet rs) throws SQLException, DataAccessException {
				List<Export_srufile> studentList = new ArrayList<Export_srufile>();
				while (rs.next()) {
					Export_srufile student = new Export_srufile(rs.getString(1), rs.getString(2), rs.getString(3),
							rs.getString(4), rs.getString(5), rs.getString(6), rs.getString(7), rs.getString(8),
							rs.getString(9), rs.getString(10), rs.getString(11), rs.getString(12), rs.getString(13),
							rs.getString(14), rs.getString(15), rs.getString(16), rs.getString(17), rs.getString(18),
							rs.getString(19), null);
					studentList.add(student);
				}
				return studentList;
			}
		});
	}

}
