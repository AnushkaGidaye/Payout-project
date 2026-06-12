package com.prodata.Payoutprocess.Service.impl;

import java.util.Date;
import java.util.List;

import javax.servlet.http.HttpSession;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.namedparam.MapSqlParameterSource;
import org.springframework.stereotype.Service;

import com.prodata.Payoutprocess.Service.CoiReverReprocessService;
import com.prodata.Payoutprocess.model.UserModel;
import com.prodata.Payoutprocess.repo.COIReprocessReversalRepo;

@Service
public class CoiRevReproceServiceImpl implements CoiReverReprocessService {

	@Autowired
	JdbcTemplate jdbctemplate;

	@Autowired
	COIReprocessReversalRepo coiReprocessReversalRepo;

	@Override
	public String insertbasicd_file(List<MapSqlParameterSource> paramList, HttpSession s) {

		jdbctemplate.update("truncate table [payout].[dbo].[tbl_CoiRevReprobasic_d]");
		String sql = "insert into [payout].[dbo].[tbl_CoiRevReprobasic_d](contractno,customerclientno,custfullname,policystatus,applicationno) values (:contractno,:customerclientno,:custfullname,:policystatus,:applicationno)";
		return coiReprocessReversalRepo.insertbasicd_file(sql, paramList);
	}

	@Override
	public void insertbasicd_file(String contractno, String customerclientno, String custfullname, String policystatus,
			String applicationno, List<MapSqlParameterSource> paramList) {
		MapSqlParameterSource param = new MapSqlParameterSource();
		param.addValue("contractno", contractno);
		param.addValue("customerclientno", customerclientno);
		param.addValue("custfullname", custfullname);
		param.addValue("policystatus", policystatus);
		param.addValue("applicationno", applicationno);
		paramList.add(param);
	}
	// -------------------------------------------------------------------------------------------------------------------------------------------

	@Override
	public String insertemp_file(List<MapSqlParameterSource> paramList, HttpSession s) {

		UserModel user = (UserModel) s.getAttribute("user");
		String username = user.getEmpid();

		jdbctemplate.update("truncate table [payout].[dbo].[tbl_EpmCOIRev]");

		String sql = "insert into [payout].[dbo].[tbl_EpmCOIRev](policyno,callid,calltype,subtype,calldesc,recvdate,upl_date,upl_name) values(:policyno,:callid,:calltype,:subtype,:calldesc,:recvdate,(SELECT CAST( GETDATE() AS Date )),('"
				+ username + "'))";
		return coiReprocessReversalRepo.insertemp_file(sql, paramList);
	}

	@Override
	public void insertemp_file(String policyno, String callid, String calltype, String subtype, String calldesc,
			Date recvdate, List<MapSqlParameterSource> paramList) {
		MapSqlParameterSource param = new MapSqlParameterSource();
		param.addValue("policyno", policyno);
		param.addValue("callid", callid);
		param.addValue("calltype", calltype);
		param.addValue("subtype", subtype);
		param.addValue("calldesc", calldesc);
		param.addValue("recvdate", recvdate);
		paramList.add(param);
	}

// -------------------------------------------------------------------------------------------------------------------------------------------

	@Override
	public String insertglquery_fileR1(List<MapSqlParameterSource> paramList, HttpSession s) {

		jdbctemplate.update("truncate table [payout].[dbo].[tbl_CoiRevGlregqueryR1]");

		String sql = "insert into [payout].[dbo].[tbl_CoiRevGlregqueryR1](contractno,productcode,statcode,custindicato,deathdate,srcebus) values(:contractno,:productcode,:statcode,:custindicato,:deathdate,:srcebus)";
		return coiReprocessReversalRepo.insertglquery_fileR1(sql, paramList);
	}

	@Override
	public void insertglquery_fileR1(String contractno, String productcode, String statcode, String custindicato,
			String deathdate, String srcebus, List<MapSqlParameterSource> paramList) {
		MapSqlParameterSource param = new MapSqlParameterSource();
		param.addValue("contractno", contractno);
		param.addValue("productcode", productcode);
		param.addValue("statcode", statcode);
		param.addValue("custindicato", custindicato);
		param.addValue("deathdate", deathdate);
		param.addValue("srcebus", srcebus);
		paramList.add(param);
	}

	@Override
	public String insertglquery_fileR2(List<MapSqlParameterSource> paramList, HttpSession s) {

		jdbctemplate.update("truncate table [payout].[dbo].[tbl_CoiRevglregqueryR2]");

		String sql = "insert into [payout].[dbo].[tbl_CoiRevglregqueryR2](contractno,clntnum,rolediscription) values(:contractno,:clntnum,:rolediscription)";
		return coiReprocessReversalRepo.insertglquery_fileR2(sql, paramList);
	}

	@Override
	public void insertglquery_fileR2(String contractno, String clntnum, String rolediscription,
			List<MapSqlParameterSource> paramList) {
		MapSqlParameterSource param = new MapSqlParameterSource();
		param.addValue("contractno", contractno);
		param.addValue("clntnum", clntnum);
		param.addValue("rolediscription", rolediscription);
		paramList.add(param);
	}

	@Override
	public String insertglquery_fileR3(List<MapSqlParameterSource> paramList, HttpSession s) {

		jdbctemplate.update("truncate table [payout].[dbo].[tbl_CoiRegGlregqueryR3]");

		String sql = "insert into [payout].[dbo].[tbl_CoiRegGlregqueryR3](clientnumber,custfullname) values(:clientnumber,:custfullname)";
		return coiReprocessReversalRepo.insertglquery_fileR3(sql, paramList);
	}

	@Override
	public void insertglquery_fileR3(String clientnumber, String custfullname, List<MapSqlParameterSource> paramList) {
		MapSqlParameterSource param = new MapSqlParameterSource();
		param.addValue("clientnumber", clientnumber);
		param.addValue("custfullname", custfullname);
		paramList.add(param);
	}

	@Override
	public String insertglquery_fileR4(List<MapSqlParameterSource> paramList, HttpSession s) {

		jdbctemplate.update("truncate table [payout].[dbo].[tbl_CoiRegGlregqueryR4]");

		String sql = "insert into [payout].[dbo].[tbl_CoiRegGlregqueryR4](chdrnum,role,clntnum) values(:chdrnum,:role,:clntnum)";
		return coiReprocessReversalRepo.insertglquery_fileR4(sql, paramList);
	}

	@Override
	public void insertglquery_fileR4(String chdrnum, String role, String clntnum,
			List<MapSqlParameterSource> paramList) {
		MapSqlParameterSource param = new MapSqlParameterSource();
		param.addValue("chdrnum", chdrnum);
		param.addValue("role", role);
		param.addValue("clntnum", clntnum);
		paramList.add(param);
	}

	@Override
	public String insertglquery_fileR5(List<MapSqlParameterSource> paramList, HttpSession s) {

		jdbctemplate.update("truncate table [payout].[dbo].[tbl_CoiRegGlregqueryR5]");

		String sql = "insert into [payout].[dbo].[tbl_CoiRegGlregqueryR5](clientnumber,custfullname) values(:clientnumber,:custfullname)";
		return coiReprocessReversalRepo.insertglquery_fileR5(sql, paramList);
	}

	@Override
	public void insertglquery_fileR5(String clientnumber, String custfullname, List<MapSqlParameterSource> paramList) {
		MapSqlParameterSource param = new MapSqlParameterSource();
		param.addValue("clientnumber", clientnumber);
		param.addValue("custfullname", custfullname);
		paramList.add(param);
	}

	// -------------------------------------------------------------------------------------------------------------------------------------------

	@Override
	public String insertspool(List<MapSqlParameterSource> paramList, HttpSession s) {

		jdbctemplate.update("truncate table [payout].[dbo].[tbl_CoiRegGlregqueryR5]");

		String sql = "insert into [payout].[dbo].[tbl_CoiRevSamplingSpool]([paydate],[authdate],[clntnum],[reqnno],[cheqno],[payamt],[reqntype],"
				+ "[chdrnum],[ttmprcno],[salutl],[lgivname],[lsurename],[cltaddr01],[cltaddr02],[cltaddr03],[cltaddr04],[cltaddr05],[landmark],"
				+ "[cltpcode],[rmblphone],[stdhome01],[stdhome02],[homeph01],[homeph02],[description],[cnttype],[ctypedesc],[agntnum],[aggivname],"
				+ "[agsurname],[agntad01],[agntad02],[agntad03],[agntad04],[agntad05],[lndmark],[pcode],[grossprem],[pmiscchg],[sduty],[asgnind],"
				+ "[cpdate],[sinstamt],[ptdate],[splindic],[mbnkref],[rstaflag],[rinternet],[emailoff],[agstdhom01],[agstdhom02],[aghomeph01],"
				+ "[aghomeph02],[agemailoff],[pymtsurc],[adsc01],[adsc02],[adsc03],[adsc04],[adsc05],[adsc06],[adsc07],[adsc08],[adsc09],"
				+ "[adsc10],[forAttOf],[netamt],[bankacckey],[ifsc],[bankkey],[bankdesc],[branchdesc],[bankaccdsc],[remittype],[recdate],"
				+ "[authcode],[collamt],[vendorName],[acNo],[mailLot],[descr],[ipruRermark],[status],[output],[shift],[statcode],[cownnum],"
				+ "[asgnnum],[bnyclt],[prmdetails],[mlresind],[chdrstcdE],[noteline01],[noteline02],[noteline03],[noteline04],[noteline05],"
				+ "[zisolname],[time],[audit],[auditReason],[finalRemark],[crossRefPolicyNo],[remark],[reason],[customerName],[spoolName],"
				+ "[accountNo],[discrepancyReason],[samplerName],[discrepancyReason1],[fileName],[ifscCode],[tdstot],[gross],[rs1Name],[oStatus],"
				+ "[remarkOners],[odate],[tfAcno],[tfIfsccode],[trueFalse],[finalRemarkOners],[originalNameRS1],[sampling],[remark1]) "
				+ "values(:paydate, :authdate, :clntnum, :reqnno, :cheqno, :payamt, :reqntype, :chdrnum, :ttmprcno, :salutl, :lgivname, "
				+ ":lsurename, :cltaddr01, :cltaddr02, :cltaddr03, :cltaddr04, :cltaddr05, :landmark, :cltpcode, :rmblphone, :stdhome01, "
				+ ":stdhome02, :homeph01, :homeph02, :description, :cnttype, :ctypedesc, :agntnum, :aggivname, :agsurname, :agntad01, "
				+ ":agntad02, :agntad03, :agntad04, :agntad05, :lndmark, :pcode, :grossprem, :pmiscchg, :sduty, :asgnind, :cpdate, :sinstamt, "
				+ ":ptdate, :splindic, :mbnkref, :rstaflag, :rinternet, :emailoff, :agstdhom01, :agstdhom02, :aghomeph01, :aghomeph02,"
				+ " :agemailoff, :pymtsurc, :adsc01, :adsc02, :adsc03, :adsc04, :adsc05, :adsc06, :adsc07, :adsc08, :adsc09, :adsc10,"
				+ " :for_att_of, :netamt, :bankacckey, :ifsc, :bankkey, :bankdesc, :branchdesc, :bankaccdsc, :remittype, :recdate, :authcode, "
				+ ":collamt, :vendorName, :acNo, :mailLot, :descr, :ipruRermark, :status, :output, :shift, :statcode, :cownnum, :asgnnum, :bnyclt, "
				+ ":prmdetails, :mlresind, :chdrstcd_e, :noteline01, :noteline02, :noteline03, :noteline04, :noteline05, :zisolname, :time, :audit,"
				+ " :auditReason, :finalRemark, :crossRefPolicyNo, :remark, :reason, :customerName, :spoolName, :accountNo, :discrepancyReason,"
				+ " :samplerName, :discrepancyReason1, :fileName, :ifscCode, :tdstot, :gross, :rs1Name, :oStatus, :remarkOners, :odate, :tfAcno,"
				+ " :tfIfsccode, :trueFalse, :finalRemarkOners, :originalNameRS1, :sampling, :remark1)";
		return coiReprocessReversalRepo.insertSpool(sql, paramList);
	}

	@Override
	public void insertspool(String paydate, String authdate, String clntnum, String reqnno, String cheqno,
			String payamt, String reqntype, String chdrnum, String ttmprcno, String salutl, String lgivname,
			String lsurename, String cltaddr01, String cltaddr02, String cltaddr03, String cltaddr04, String cltaddr05,
			String landmark, String cltpcode, String rmblphone, String stdhome01, String stdhome02, String homeph01,
			String homeph02, String description, String cnttype, String ctypedesc, String agntnum, String aggivname,
			String agsurname, String agntad01, String agntad02, String agntad03, String agntad04, String agntad05,
			String lndmark, String pcode, String grossprem, String pmiscchg, String sduty, String asgnind,
			String cpdate, String sinstamt, String ptdate, String splindic, String mbnkref, String rstaflag,
			String rinternet, String emailoff, String agstdhom01, String agstdhom02, String aghomeph01,
			String aghomeph02, String agemailoff, String pymtsurc, String adsc01, String adsc02, String adsc03,
			String adsc04, String adsc05, String adsc06, String adsc07, String adsc08, String adsc09, String adsc10,
			String forAttOf, String netamt, String bankacckey, String ifsc, String bankkey, String bankdesc,
			String branchdesc, String bankaccdsc, String remittype, String recdate, String authcode, String collamt,
			String vendorName, String acNo, String mailLot, String descr, String ipruRermark, String status,
			String output, String shift, String statcode, String cownnum, String asgnnum, String bnyclt,
			String prmdetails, String mlresind, String chdrstcdE, String noteline01, String noteline02,
			String noteline03, String noteline04, String noteline05, String zisolname, String time, String audit,
			String auditReason, String finalRemark, String crossRefPolicyNo, String remark, String reason,
			String customerName, String spoolName, String accountNo, String discrepancyReason, String samplerName,
			String discrepancyReason1, String fileName, String ifscCode, String tdstot, String gross, String rs1Name,
			String oStatus, String remarkOners, String odate, String tfAcno, String tfIfsccode, String trueFalse,
			String finalRemarkOners, String originalNameRS1, String sampling, String remark1,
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
		param.addValue("lsurename", lsurename);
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
		param.addValue("ctypedesc", ctypedesc);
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
		param.addValue("forAttOf", forAttOf);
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
		param.addValue("vendorName", vendorName);
		param.addValue("acNo", acNo);
		param.addValue("mailLot", mailLot);
		param.addValue("descr", descr);
		param.addValue("ipruRermark", ipruRermark);
		param.addValue("status", status);
		param.addValue("output", output);
		param.addValue("shift", shift);
		param.addValue("statcode", statcode);
		param.addValue("cownnum", cownnum);
		param.addValue("asgnnum", asgnnum);
		param.addValue("bnyclt", bnyclt);
		param.addValue("prmdetails", prmdetails);
		param.addValue("mlresind", mlresind);
		param.addValue("chdrstcdE", chdrstcdE);
		param.addValue("noteline01", noteline01);
		param.addValue("noteline02", noteline02);
		param.addValue("noteline03", noteline03);
		param.addValue("noteline04", noteline04);
		param.addValue("noteline05", noteline05);
		param.addValue("zisolname", zisolname);
		param.addValue("time", time);
		param.addValue("audit", audit);
		param.addValue("auditReason", auditReason);
		param.addValue("finalRemark", finalRemark);
		param.addValue("crossRefPolicyNo", crossRefPolicyNo);
		param.addValue("remark", remark);
		param.addValue("reason", reason);
		param.addValue("customerName", customerName);
		param.addValue("spoolName", spoolName);
		param.addValue("accountNo", accountNo);
		param.addValue("discrepancyReason", discrepancyReason);
		param.addValue("samplerName", samplerName);
		param.addValue("discrepancyReason1", discrepancyReason1);
		param.addValue("fileName", fileName);
		param.addValue("ifscCode", ifscCode);
		param.addValue("tdstot", tdstot);
		param.addValue("gross", gross);
		param.addValue("rs1Name", rs1Name);
		param.addValue("oStatus", oStatus);
		param.addValue("remarkOners", remarkOners);
		param.addValue("odate", odate);
		param.addValue("tfAcno", tfAcno);
		param.addValue("tfIfsccode", tfIfsccode);
		param.addValue("trueFalse", trueFalse);
		param.addValue("finalRemarkOners", finalRemarkOners);
		param.addValue("originalNameRS1", originalNameRS1);
		param.addValue("sampling", sampling);
		param.addValue("remark1", remark1);
		paramList.add(param);

	}

	// -------------------------------------------------------------------------------------------------------------------------------------------

}
