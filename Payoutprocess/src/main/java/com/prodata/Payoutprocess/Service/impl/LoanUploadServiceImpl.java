package com.prodata.Payoutprocess.Service.impl;

import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;
import java.util.List;

import javax.servlet.http.HttpSession;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.namedparam.MapSqlParameterSource;
import org.springframework.stereotype.Service;

import com.prodata.Payoutprocess.Service.LoanUploadService;
import com.prodata.Payoutprocess.model.UserModel;
import com.prodata.Payoutprocess.repo.LoanRepo;

@Service
public class LoanUploadServiceImpl implements LoanUploadService {
	
	@Autowired
	JdbcTemplate jdbctemplate;
	
//	@Autowired
//	LoanUploadRepoImpl loanupload;
//	
	
	@Autowired
	LoanRepo loanRepo;
//	
//	@Autowired
//	LoanUploadService loanservice;

	@Override
	public String insertLoanProcess(List<MapSqlParameterSource> paramList, HttpSession s) {

		UserModel user = (UserModel) s.getAttribute("user");
		String username = user.getEmpid();

		jdbctemplate.update("truncate table [payout].[dbo].[tbl_SpaarcAssignmentReportDaily]");
		String sql = "insert into [payout].[dbo].[tbl_SpaarcAssignmentReportDaily] ([CallID],[CustType],[RecvdDate],[RecvdTime],[DateAssign],[TimeAssign],[AssignedBy],[CallCategory],[MasterCallType],[CallType],[SubType],[Owner],[CommitTAT],[EscDate],[Tracker],[CallSourceRef],[State],[AGING],[Aging_HHMM],[HNI],[ProdCode],[NRI],[ApplicationNo],[PolicyNo],[ChannelDescription9],[upl_date],[upl_name]) values"
				+ " (:callID,:custType,:recvdDate,:recvdTime,:dateAssign,:timeAssign,:assignedBy,:callCategory,:masterCallType,"
				+ ":callType,:subType,:owner,:commitTAT,:escDate,:tracker,:callSourceRef,:state,:aging,:agingHHMM,:hni,:prodCode,:nri,:applicationNo,:policyNo,:channelDescription9,(SELECT CAST( GETDATE() AS Date )),('"
				+ username + "'))";
		return loanRepo.insertLoansparrcAssignment(sql, paramList);
	}

	@Override
	public void insertLoanSpaarcAssignment(String callID, String custType, String recvdDate, String recvdTime,
			String dateAssign, String timeAssign, String assignedBy, String callCategory, String masterCallType,
			String callType, String subType, String owner, String commitTAT, String escDate, String tracker,
			String callSourceRef, String state, String aging, String agingHHMM, String hni, String prodCode, String nri,
			String applicationNo, String policyNo, String channelDescription9, List<MapSqlParameterSource> paramList) {
		MapSqlParameterSource param = new MapSqlParameterSource();
		param.addValue("callID", callID);
		param.addValue("custType", custType);
		param.addValue("recvdDate", recvdDate);
		param.addValue("recvdTime", recvdTime);
		param.addValue("dateAssign", dateAssign);
		param.addValue("timeAssign", timeAssign);
		param.addValue("assignedBy", assignedBy);
		param.addValue("callCategory", callCategory);
		param.addValue("masterCallType", masterCallType);
		param.addValue("callType", callType);
		param.addValue("subType", subType);
		param.addValue("owner", owner);
		param.addValue("commitTAT", commitTAT);
		param.addValue("escDate", escDate);
		param.addValue("tracker", tracker);
		param.addValue("callSourceRef", callSourceRef);
		param.addValue("state", state);
		param.addValue("aging", aging);
		param.addValue("agingHHMM", agingHHMM);
		param.addValue("hni", hni);
		param.addValue("prodCode", prodCode);
		param.addValue("nri", nri);
		param.addValue("applicationNo", applicationNo);
		param.addValue("policyNo", policyNo);
		param.addValue("channelDescription9", channelDescription9);
		paramList.add(param);

	}

	@Override
	public String insertLoanContractBo(List<MapSqlParameterSource> paramList, HttpSession s) {

		UserModel user = (UserModel) s.getAttribute("user");
		String username = user.getEmpid();

		Date date = Calendar.getInstance().getTime();
		DateFormat Formatter = new SimpleDateFormat("dd-MM-yyyy");
		String today = Formatter.format(date);

		jdbctemplate.update("truncate table [payout].[dbo].[tbl_payoutContractLevelBO]");
		String sql = "insert into [payout].[dbo].[tbl_payoutContractLevelBO](contractno,assigneeid,assigneename,clientnumber,policystatus,suspenseamount,custfullname,custindicator,dateofdeath,upl_date,upl_name) values "
				+ "(:contractno,:assigneId,:assigneName,:clientNumber,:policyStatus,:suspensAmt,:custFullName,:custIndicator,:dateOfDeath,'"
				+ today + "',('" + username + "'))";
		return loanRepo.insertLoanContractBo(sql, paramList);
	}

	@Override
	public void insertLoanProcessContractBo(String contractno, String assigneId, String assigneName,
			String clientNumber, String policyStatus, Double suspensAmt, String custFullName, String custIndicator,
			String dateOfDeath, List<MapSqlParameterSource> paramList) {
		MapSqlParameterSource param = new MapSqlParameterSource();
		param.addValue("contractno", contractno);
		param.addValue("assigneId", assigneId);
		param.addValue("assigneName", assigneName);
		param.addValue("clientNumber", clientNumber);
		param.addValue("policyStatus", policyStatus);
		param.addValue("suspensAmt", suspensAmt);
		param.addValue("custFullName", custFullName);
		param.addValue("custIndicator", custIndicator);
		param.addValue("dateOfDeath", dateOfDeath);
		paramList.add(param);
	}
	
	@Override
	public String insertLoanNameCheckingStatus(List<MapSqlParameterSource> paramList, HttpSession s) {
		UserModel user = (UserModel) s.getAttribute("user");
		String username = user.getEmpid();

		jdbctemplate.update("truncate table [payout].[dbo].[tbl_LoanNameCheckingStatus]");
//		String sql = "INSERT INTO [payout].[dbo].[tbl_LoanNameCheckingStatus] ([PAYDATE],[AUTHDATE],[CLNTNUM],[REQNNO],[CHEQNO],[PAYAMT],[REQNTYPE],[CHDRNUM],[TTMPRCNO],[SALUTL],[LGIVNAME],[LSURNAME],[CLTADDR01],[CLTADDR02],[CLTADDR03],[CLTADDR04],[CLTADDR05],[LANDMARK],[CLTPCODE],[RMBLPHONE],[STDHOME01],[STDHOME02],[HOMEPH01],[HOMEPH02],[DESCRIPTION],[CNTTYPE],[CTYPEDES],[AGNTNUM],[AGGIVNAME],[AGSURNAME],[AGNTAD01],[AGNTAD02],[AGNTAD03],[AGNTAD04],[AGNTAD05],[LNDMARK],[PCODE],[GROSSPREM],[PMISCCHG],[SDUTY],[ASGNIND],[CPDATE],[SINSTAMT],[PTDATE],[SPLINDIC],[MBNKREF],[RSTAFLAG],[RINTERNET],[EMAILOFF],[AGSTDHOM01],[AGSTDHOM02],[AGHOMEPH01],[AGHOMEPH02],[AGEMAILOFF],[PYMTSURC],[ADSC01],[ADSC02],[ADSC03],[ADSC04],[ADSC05],[ADSC06],[ADSC07],[ADSC08],[ADSC09],[ADSC10],[FOR_ATT_OF],[NETAMT],[BANKACCKEY],[IFSC],[BANKKEY],[BANKDESC],[BRANCHDESC],[BANKACCDSC],[REMITTYPE],[RECDATE],[AUTHCODE],[COLLAMT],[STATCODE],[COWNNUM],[ASGNNUM],[BNYCLT],[PRMDETAILS],[MLRESIND],[CHDRSTCD_E],[NOTELINE01],[NOTELINE02],[NOTELINE03],[NOTELINE04],[NOTELINE05],[ZISOLNAME],[DESCR],[TDSTOT],[GROSS],[DiscrepancyReason],[SamplerName],[DiscrepancyReason1],[FileNames],[VendorName],[AcNo],[MailLot],[ipruRermark],[Status],[Output],[Shift],[Time],[Audit],[AuditReason],[FinalRemark],[CrossRefPolicyNo],[Remark],[Reason],[CustomerName],[Spool_Name],[AccountNo],[IFSC_Code],[RS1_Name],[oStatus],[RemarkOners],[odate],[TF_acno],[TF_ifsccode],[TrueFalse],[FinalRemarkOners],[OriginalNameRS1],[Remark_DU],[CheckerName])\r\n"
//				+ "VALUES (:paydate,:authdate,:clntnum,:reqnno,:cheqno,:payamt,:reqntype,:chdrnum,:ttmprcno,:salutl,:lgivname,:lsurname,:cltaddr01,:cltaddr02,:cltaddr03,:cltaddr04,:cltaddr05,:landmark,:cltpcode,:rmblphone,:stdhome01,:stdhome02,:homeph01,:homeph02,:description,:cnttype,:ctypedes,:agntnum,:aggivname,:agsurname,:agntad01,:agntad02,:agntad03,:agntad04,:agntad05,:lndmark,:pcode,:grossprem,:pmiscchg,:sduty,:asgnind,:cpdate,:sinstamt,:ptdate,:splindic,:mbnkref,:rstaflag,:rinternet,:emailoff,:agstdhom01,:agstdhom02,:aghomeph01,:aghomeph02,:agemailoff,:pymtsurc,:adsc01,:adsc02,:adsc03,:adsc04,:adsc05,:adsc06,:adsc07,:adsc08,:adsc09,:adsc10,:for_att_of,:netamt,:bankacckey,:ifsc,:bankkey,:bankdesc,:branchdesc,:bankaccdsc,:remittype,:recdate,:authcode,:collamt,:statcode,:cownnum,:asgnnum,:bnyclt,:prmdetails,:mlresind,:chdrstcd_e,:noteline01,:noteline02,:noteline03,:noteline04,:noteline05,:zisolname,:descr,:tdstot,:gross,:discrepancyreason,:samplername,:discrepancyreason1,:filenames,:vendorname,:acno,:maillot,:iprurermark,:status,:output,:shift,:time,:audit,:auditreason,:finalremark,:crossrefpolicyno,:remark,:reason,:customername,:spool_name,:accountno,:ifsc_code,:rs1_name,:ostatus,:remarkoners,:odate,:tf_acno,:tf_ifsccode,:truefalse,:finalremarkoners,:originalnamers1,:remark_du,:checkername";

		String sql = "	INSERT INTO [payout].[dbo].[tbl_LoanNameCheckingStatus] ([PAYDATE],[AUTHDATE],[CLNTNUM],[REQNNO],[CHEQNO],[PAYAMT],[REQNTYPE],[CHDRNUM],[TTMPRCNO],[SALUTL],\r\n" + 
				"				  [LGIVNAME],[LSURNAME],[CLTADDR01],[CLTADDR02],[CLTADDR03],[CLTADDR04],[CLTADDR05],[LANDMARK],[CLTPCODE],[RMBLPHONE],[STDHOME01],[STDHOME02],[HOMEPH01],[HOMEPH02],[DESCRIPTION],[CNTTYPE],[CTYPEDES],[AGNTNUM],[AGGIVNAME],[AGSURNAME],[AGNTAD01],[AGNTAD02],[AGNTAD03],[AGNTAD04],[AGNTAD05],[LNDMARK],[PCODE],[GROSSPREM],[PMISCCHG],[SDUTY],[ASGNIND],[CPDATE],[SINSTAMT],[PTDATE],[SPLINDIC],[MBNKREF],[RSTAFLAG],[RINTERNET],[EMAILOFF],[AGSTDHOM01],[AGSTDHOM02],[AGHOMEPH01],[AGHOMEPH02],[AGEMAILOFF],[PYMTSURC],[ADSC01],[ADSC02],[ADSC03],[ADSC04],[ADSC05],[ADSC06],[ADSC07],[ADSC08],[ADSC09],[ADSC10],[FOR_ATT_OF],[NETAMT],[BANKACCKEY],[IFSC],[BANKKEY],[BANKDESC],[BRANCHDESC],[BANKACCDSC],[REMITTYPE],[RECDATE],[AUTHCODE],[COLLAMT],[STATCODE],[COWNNUM],[ASGNNUM],[BNYCLT],[PRMDETAILS],[MLRESIND],[CHDRSTCD_E],[NOTELINE01],[NOTELINE02],[NOTELINE03], [NOTELINE04],[NOTELINE05],[ZISOLNAME],[DESCR],[TDSTOT],[GROSS],[DiscrepancyReason],[SamplerName],[DiscrepancyReason1],[FileNames],[VendorName],[AcNo],[MailLot],[ipruRermark],[Status],[Output],[Shift],[Time],[Audit],[AuditReason],[FinalRemark],[CrossRefPolicyNo],[Remark],[Reason],[CustomerName],[Spool_Name],[AccountNo],[IFSC_Code],[RS1_Name],[oStatus],[RemarkOners],[odate],[TF_acno],[TF_ifsccode],[TrueFalse],[FinalRemarkOners],[OriginalNameRS1],[Remark_DU],[CheckerName])\r\n" + 
				"				VALUES(:paydate,:authdate,:clntnum,:reqnno,:cheqno,:payamt,:reqntype,:chdrnum,:ttmprcno,:salutl,:lgivname,:lsurname,:cltaddr01,:cltaddr02,:cltaddr03,:cltaddr04,:cltaddr05,:landmark,:cltpcode,:rmblphone,:stdhome01,:stdhome02,:homeph01,:homeph02,:description,:cnttype,:ctypedes,:agntnum,:aggivname,:agsurname,:agntad01,:agntad02,:agntad03,:agntad04,:agntad05,:lndmark,:pcode,:grossprem,:pmiscchg,:sduty,:asgnind,:cpdate,:sinstamt,:ptdate,:splindic,:mbnkref,:rstaflag,:rinternet, :emailoff,:agstdhom01,:agstdhom02,:aghomeph01,:aghomeph02,:agemailoff,:pymtsurc,:adsc01,:adsc02,:adsc03,:adsc04,:adsc05,:adsc06,:adsc07,:adsc08,:adsc09,:adsc10,:for_att_of,:netamt,:bankacckey,:ifsc,:bankkey,:bankdesc,:branchdesc,:bankaccdsc,:remittype,:recdate,:authcode,:collamt,:statcode,:cownnum,:asgnnum,:bnyclt,:prmdetails,:mlresind,:chdrstcd_e,:noteline01,:noteline02,:noteline03, :noteline04,:noteline05,:zisolname,:descr,:tdstot,:gross,:discrepancyreason,:samplername,:discrepancyreason1,:filenames,:vendorname,:acno,:maillot,:iprurermark,:status,:output,:shift,:time,:audit,:auditreason,:finalremark,:crossrefpolicyno,:remark,:reason,:customername,:spool_name,:accountno,:ifsc_code,:rs1_name,:ostatus,:remarkoners,:odate,:tf_acno,:tf_ifsccode,:truefalse,:finalremarkoners,:originalnamers1,:remark_du,:checkername)";

		
//		INSERT INTO [payout].[dbo].[tbl_LoanNameCheckingStatus] ([PAYDATE],[AUTHDATE],[CLNTNUM],[REQNNO],[CHEQNO],[PAYAMT],[REQNTYPE],[CHDRNUM],[TTMPRCNO],[SALUTL],
//				  [LGIVNAME],[LSURNAME],[CLTADDR01],[CLTADDR02],[CLTADDR03],[CLTADDR04],[CLTADDR05],[LANDMARK],[CLTPCODE],[RMBLPHONE],[STDHOME01],[STDHOME02],[HOMEPH01],[HOMEPH02],[DESCRIPTION],[CNTTYPE],[CTYPEDES],[AGNTNUM],[AGGIVNAME],[AGSURNAME],[AGNTAD01],[AGNTAD02],[AGNTAD03],[AGNTAD04],[AGNTAD05],[LNDMARK],[PCODE],[GROSSPREM],[PMISCCHG],[SDUTY],[ASGNIND],[CPDATE],[SINSTAMT],[PTDATE],[SPLINDIC],[MBNKREF],[RSTAFLAG],[RINTERNET],[EMAILOFF],[AGSTDHOM01],[AGSTDHOM02],[AGHOMEPH01],[AGHOMEPH02],[AGEMAILOFF],[PYMTSURC],[ADSC01],[ADSC02],[ADSC03],[ADSC04],[ADSC05],[ADSC06],[ADSC07],[ADSC08],[ADSC09],[ADSC10],[FOR_ATT_OF],[NETAMT],[BANKACCKEY],[IFSC],[BANKKEY],[BANKDESC],[BRANCHDESC],[BANKACCDSC],[REMITTYPE],[RECDATE],[AUTHCODE],[COLLAMT],[STATCODE],[COWNNUM],[ASGNNUM],[BNYCLT],[PRMDETAILS],[MLRESIND],[CHDRSTCD_E],[NOTELINE01],[NOTELINE02],[NOTELINE03], [NOTELINE04],[NOTELINE05],[ZISOLNAME],[DESCR],[TDSTOT],[GROSS],[DiscrepancyReason],[SamplerName],[DiscrepancyReason1],[FileNames],[VendorName],[AcNo],[MailLot],[ipruRermark],[Status],[Output],[Shift],[Time],[Audit],[AuditReason],[FinalRemark],[CrossRefPolicyNo],[Remark],[Reason],[CustomerName],[Spool_Name],[AccountNo],[IFSC_Code],[RS1_Name],[oStatus],[RemarkOners],[odate],[TF_acno],[TF_ifsccode],[TrueFalse],[FinalRemarkOners],[OriginalNameRS1],[Remark_DU],[CheckerName])
//				VALUES(:paydate,:authdate,:clntnum,:reqnno,:cheqno,:payamt,:reqntype,:chdrnum,:ttmprcno,:salutl,:lgivname,:lsurname,:cltaddr01,:cltaddr02,:cltaddr03,:cltaddr04,:cltaddr05,:landmark,:cltpcode,:rmblphone,:stdhome01,:stdhome02,:homeph01,:homeph02,:description,:cnttype,:ctypedes,:agntnum,:aggivname,:agsurname,:agntad01,:agntad02,:agntad03,:agntad04,:agntad05,:lndmark,:pcode,:grossprem,:pmiscchg,:sduty,:asgnind,:cpdate,:sinstamt,:ptdate,:splindic,:mbnkref,:rstaflag,:rinternet, :emailoff,:agstdhom01,:agstdhom02,:aghomeph01,:aghomeph02,:agemailoff,:pymtsurc,:adsc01,:adsc02,:adsc03,:adsc04,:adsc05,:adsc06,:adsc07,:adsc08,:adsc09,:adsc10,:for_att_of,:netamt,:bankacckey,:ifsc,:bankkey,:bankdesc,:branchdesc,:bankaccdsc,:remittype,:recdate,:authcode,:collamt,:statcode,:cownnum,:asgnnum,:bnyclt,:prmdetails,:mlresind,:chdrstcd_e,:noteline01,:noteline02,:noteline03, :noteline04,:noteline05,:zisolname,:descr,:tdstot,:gross,:discrepancyreason,:samplername,:discrepancyreason1,:filenames,:vendorname,:acno,:maillot,:iprurermark,:status,:output,:shift,:time,:audit,:auditreason,:finalremark,:crossrefpolicyno,:remark,:reason,:customername,:spool_name,:accountno,:ifsc_code,:rs1_name,:ostatus,:remarkoners,:odate,:tf_acno,:tf_ifsccode,:truefalse,:finalremarkoners,:originalnamers1,:remark_du,:checkername);


		return loanRepo.insertLoanOneRs(sql, paramList);

	}
	
	@Override
	public void insertLoanNameChecking(String paydate, String authdate, String clntnum, String reqnno, String cheqno,
			String payamt, String reqntype, String chdrnum, String ttmprcno, String salutl, String lgivname,
			String lsurname, String cltaddr01, String cltaddr02, String cltaddr03, String cltaddr04, String cltaddr05,
			String landmark, String cltpcode, String rmblphone, String stdhome01, String stdhome02, String homeph01,
			String homeph02, String description, String cnttype, String ctypedes, String agntnum, String aggivname,
			String agsurname, String agntad01, String agntad02, String agntad03, String agntad04, String agntad05,
			String lndmark, String pcode, String grossprem, String pmiscchg, String sduty, String asgnind,
			String cpdate, String sinstamt, String ptdate, String splindic, String mbnkref, String rstaflag,
			String rinternet, String emailoff, String agstdhom01, String agstdhom02, String aghomeph01,
			String aghomeph02, String agemailoff, String pymtsurc, String adsc01, String adsc02, String adsc03,
			String adsc04, String adsc05, String adsc06, String adsc07, String adsc08, String adsc09, String adsc10,
			String for_att_of, String netamt, String bankacckey, String ifsc, String bankkey, String bankdesc,
			String branchdesc, String bankaccdsc, String remittype, String recdate, String authcode, String collamt,
			String statcode, String cownnum, String asgnnum, String bnyclt, String prmdetails, String mlresind,
			String chdrstcd_e, String noteline01, String noteline02, String noteline03, String noteline04,
			String noteline05, String zisolname, String descr, String tdstot, String gross, String discrepancyreason,
			String samplername, String discrepancyreason1, String filenames, String vendorname, String acno,
			String maillot, String iprurermark, String status, String output, String shift, String time, String audit,
			String auditreason, String finalremark, String crossrefpolicyno, String remark, String reason,
			String customername, String spool_name, String accountno, String ifsc_code, String rs1_name, String ostatus,
			String remarkoners, String odate, String tf_acno, String tf_ifsccode, String truefalse,
			String finalremarkoners, String originalnamers1, String remark_du, String checkername,
			List<MapSqlParameterSource> paramList) {
	
		MapSqlParameterSource param = new MapSqlParameterSource();
		param.addValue("paydate", paydate);
		param.addValue("authdate", authdate);
		param.addValue("clntnum", clntnum);
		param.addValue("reqnno", reqnno);
		param.addValue("cheqno", cheqno);
		param.addValue("payamt", payamt);
		param.addValue("reqntype", reqntype);
		param.addValue("chdrnum", chdrnum);
		param.addValue("ttmprcno", ttmprcno);
		param.addValue("salutl", salutl);
		param.addValue("lgivname", lgivname);
		param.addValue("lsurname", lsurname);
		param.addValue("cltaddr01", cltaddr01);
		param.addValue("cltaddr02", cltaddr02);
		param.addValue("cltaddr03", cltaddr03);
		param.addValue("cltaddr04", cltaddr04);
		param.addValue("cltaddr05", cltaddr05);
		param.addValue("landmark", landmark);
		param.addValue("cltpcode", cltpcode);
		param.addValue("rmblphone", rmblphone);
		param.addValue("stdhome01", stdhome01);
		param.addValue("stdhome02", stdhome02);
		param.addValue("homeph01", homeph01);
		param.addValue("homeph02", homeph02);
		param.addValue("description", description);
		param.addValue("cnttype", cnttype);
		param.addValue("ctypedes", ctypedes);
		param.addValue("agntnum", agntnum);
		param.addValue("aggivname", aggivname);
		param.addValue("agsurname", agsurname);
		param.addValue("agntad01", agntad01);
		param.addValue("agntad02", agntad02);
		param.addValue("agntad03", agntad03);
		param.addValue("agntad04", agntad04);
		param.addValue("agntad05", agntad05);
		param.addValue("lndmark", lndmark);
		param.addValue("pcode", pcode);
		param.addValue("grossprem", grossprem);
		param.addValue("pmiscchg", pmiscchg);
		param.addValue("sduty", sduty);
		param.addValue("asgnind", asgnind);
		param.addValue("cpdate", cpdate);
		param.addValue("sinstamt", sinstamt);
		param.addValue("ptdate", ptdate);
		param.addValue("splindic", splindic);
		param.addValue("mbnkref", mbnkref);
		param.addValue("rstaflag", rstaflag);
		param.addValue("rinternet", rinternet);
		param.addValue("emailoff", emailoff);
		param.addValue("agstdhom01", agstdhom01);
		param.addValue("agstdhom02", agstdhom02);
		param.addValue("aghomeph01", aghomeph01);
		param.addValue("aghomeph02", aghomeph02);
		param.addValue("agemailoff", agemailoff);
		param.addValue("pymtsurc", pymtsurc);
		param.addValue("adsc01", adsc01);
		param.addValue("adsc02", adsc02);
		param.addValue("adsc03", adsc03);
		param.addValue("adsc04", adsc04);
		param.addValue("adsc05", adsc05);
		param.addValue("adsc06", adsc06);
		param.addValue("adsc07", adsc07);
		param.addValue("adsc08", adsc08);
		param.addValue("adsc09", adsc09);
		param.addValue("adsc10", adsc10);
		param.addValue("for_att_of", for_att_of);
		param.addValue("netamt", netamt);
		param.addValue("bankacckey", bankacckey);
		param.addValue("ifsc", ifsc);
		param.addValue("bankkey", bankkey);
		param.addValue("bankdesc", bankdesc);
		param.addValue("branchdesc", branchdesc);
		param.addValue("bankaccdsc", bankaccdsc);
		param.addValue("remittype", remittype);
		param.addValue("recdate", recdate);
		param.addValue("authcode", authcode);
		param.addValue("collamt", collamt);
		param.addValue("statcode", statcode);
		param.addValue("cownnum", cownnum);
		param.addValue("asgnnum", asgnnum);
		param.addValue("bnyclt", bnyclt);
		param.addValue("prmdetails", prmdetails);
		param.addValue("mlresind", mlresind);
		param.addValue("chdrstcd_e", chdrstcd_e);
		param.addValue("noteline01", noteline01);
		param.addValue("noteline02", noteline02);
		param.addValue("noteline03", noteline03);
		param.addValue("noteline04", noteline04);
		param.addValue("noteline05", noteline05);
		param.addValue("zisolname", zisolname);
		param.addValue("descr", descr);
		param.addValue("tdstot", tdstot);
		param.addValue("gross", gross);
		param.addValue("discrepancyreason", discrepancyreason);
		param.addValue("samplername", samplername);
		param.addValue("discrepancyreason1", discrepancyreason1);
		param.addValue("filenames", filenames);
		param.addValue("vendorname", vendorname);
		param.addValue("acno", acno);
		param.addValue("maillot", maillot);
		param.addValue("iprurermark", iprurermark);
		param.addValue("status", status);
		param.addValue("output", output);
		param.addValue("shift", shift);
		param.addValue("time", time);
		param.addValue("audit", audit);
		param.addValue("auditreason", auditreason);
		param.addValue("finalremark", finalremark);
		param.addValue("crossrefpolicyno", crossrefpolicyno);
		param.addValue("remark", remark);
		param.addValue("reason", reason);
		param.addValue("customername", customername);
		param.addValue("spool_name", spool_name);
		param.addValue("accountno", accountno);
		param.addValue("ifsc_code", ifsc_code);
		param.addValue("rs1_name", rs1_name);
		param.addValue("ostatus", ostatus);
		param.addValue("remarkoners", remarkoners);
		param.addValue("odate", odate);
		param.addValue("tf_acno", tf_acno);
		param.addValue("tf_ifsccode", tf_ifsccode);
		param.addValue("truefalse", truefalse);
		param.addValue("finalremarkoners", finalremarkoners);
		param.addValue("originalnamers1", originalnamers1);
		param.addValue("remark_du", remark_du);
		param.addValue("checkername", checkername);
		paramList.add(param);

		
	}

	

	@Override
	public String insertLoanAmountfile(List<MapSqlParameterSource> paramList, HttpSession s) {

		UserModel user = (UserModel) s.getAttribute("user");
		String username = user.getEmpid();

		Date date = Calendar.getInstance().getTime();
		DateFormat Formatter = new SimpleDateFormat("dd-MM-yyyy");
		String today = Formatter.format(date);

		jdbctemplate.update("truncate table [payout].[dbo].[tbl_LoanAmount]");
		String sql = "insert into [payout].[dbo].[tbl_LoanAmount]([policyno],[Callid],[Amt]) values "
				+ "(:policyNo,:Callid,:Amt)";
		return loanRepo.insertLoanAmount(sql, paramList);
	}

	@Override
	public void insertLoanAMount(String policyNo, String Callid, String Amt, List<MapSqlParameterSource> paramList) {
		MapSqlParameterSource param = new MapSqlParameterSource();
		param.addValue("policyNo", policyNo);
		param.addValue("Callid", Callid);
		param.addValue("Amt", Amt);
		paramList.add(param);

	}

}
