package com.prodata.Payoutprocess.Service;

import java.util.Date;
import java.util.List;

import javax.servlet.http.HttpSession;

import org.springframework.jdbc.core.namedparam.MapSqlParameterSource;

public interface CoiReverReprocessService {

	public String insertbasicd_file(List<MapSqlParameterSource> paramList, HttpSession s);

	public void insertbasicd_file(String contractno, String customerclientno, String custfullname, String policystatus,
			String applicationno, List<MapSqlParameterSource> list);

	// --------------------------------------------------------------------------------------------------------------------------------------------

	public String insertemp_file(List<MapSqlParameterSource> paramList, HttpSession s);

	public void insertemp_file(String policyno, String callid, String calltype, String subtype, String calldesc,
			Date recvdate, List<MapSqlParameterSource> list);

	// --------------------------------------------------------------------------------------------------------------------------------------------

	public String insertglquery_fileR1(List<MapSqlParameterSource> paramList, HttpSession s);

	public void insertglquery_fileR1(String contractno, String productcode, String statcode, String custindicato,
			String deathdate, String srcebus, List<MapSqlParameterSource> list);

	public String insertglquery_fileR2(List<MapSqlParameterSource> paramList, HttpSession s);

	public void insertglquery_fileR2(String contractno, String clntnum, String rolediscription,
			List<MapSqlParameterSource> list);

	public String insertglquery_fileR3(List<MapSqlParameterSource> paramList, HttpSession s);

	public void insertglquery_fileR3(String clientnumber, String custfullname, List<MapSqlParameterSource> list);

	public String insertglquery_fileR4(List<MapSqlParameterSource> paramList, HttpSession s);

	public void insertglquery_fileR4(String chdrnum, String role, String clntnum, List<MapSqlParameterSource> list);

	public String insertglquery_fileR5(List<MapSqlParameterSource> paramList, HttpSession s);

	public void insertglquery_fileR5(String clientnumber, String custfullname, List<MapSqlParameterSource> list);

	// -------------------------------------------------------------------------------------------------------------------------------------------

	public String insertspool(List<MapSqlParameterSource> paramList, HttpSession s);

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
			List<MapSqlParameterSource> list);
}
