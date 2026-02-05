package com.prodata.Payoutprocess.Service;

import java.util.List;

import javax.servlet.http.HttpSession;

import org.springframework.jdbc.core.namedparam.MapSqlParameterSource;
import org.springframework.stereotype.Service;

import com.prodata.Payoutprocess.model.SruModel;

@Service
public interface SruUploadService {

	// public void insertsrufile(List<MapSqlParameterSource> paramList, HttpSession
	// s);

	public String insertSruUploadFile(List<MapSqlParameterSource> paramList, HttpSession s);

	public void insertsrufile(String callid, String custType, String recvddate, String recvdTime, String assigneddate,
			String assignedtime, String assignedby, String callcategory, String masterCallType, String calltype,
			String subtype, String owner, int commitTat, String escDate, String tracker, String CallSourceRef,
			String status, String aging, String agingHHMM, String hni, String prodcode, String nri,
			String applicationno, String policyno, String channelDiscreption, String notesByAssignor,String chequeType,
			List<MapSqlParameterSource> list, HttpSession s);

	public String queryExe(HttpSession s);

	// -------------------------------------------------------------------------------------------------------------------------------------------

	public String insertEmailData(List<MapSqlParameterSource> paramList, HttpSession s);

	public void insertEmailData(String callid, String policyno, List<MapSqlParameterSource> list, HttpSession s);

	// -------------------------------------------------------------------------------------------------------------------------------------------

	public String insertsruoners(List<MapSqlParameterSource> paramList, HttpSession s);

	public void insertsruoners(String policyno, String lifeasianame, String accountno, String ifsccode,
			String paymentreason, String uploadedby, String uploadedon, String ibankuploadtime, String bankbenename,
			String bankstatus, String bankrefno, String bankremark, String namematchstatus, String finalstatus,
			String statusremarks, String finalstatusby, String finalstatustime, List<MapSqlParameterSource> list);

	// -------------------------------------------------------------------------------------------------------------------------------------------

	public String insertbo_sap(List<MapSqlParameterSource> paramList, HttpSession s);

	public void insertbo_sap(String contractno, String applicationno, String assignename, String clientnumber,
			String policystatus, double suspenseamt, String custfullname, String custindicator, String dateofdeath,
			List<MapSqlParameterSource> list);

	// -------------------------------------------------------------------------------------------------------------------------------------------

	public String insertpaymadate(List<MapSqlParameterSource> paramList, HttpSession s);

	public void insertpaymadate(String contractno, String modeofpayment, String factoryhouse, String bankbranchcode,
			String ifsccode, String accountno, String accounttype, String name, String amount, String type,
			String dispatchby, String branchname, String instruction, String gmid, String sascode, String sastype,
			String clientid, String bankdetailsremarks, String pmmremarks, String minoraltrremark, String remark,
			List<MapSqlParameterSource> list);

	// -------------------------------------------------------------------------------------------------------------------------------------------

	public String prnnoquery();

	public List<SruModel> sruFileCount();

	public String insertpaymentData(List<MapSqlParameterSource> paramList, HttpSession s);

	public void insertpaymentData(String callid, String policyno, String prn, List<MapSqlParameterSource> paramList,
			HttpSession s);

	public String prnmanualExe(HttpSession s);


	public String insertNMCodeData(List<MapSqlParameterSource> paramList, HttpSession s);


	public void insertNMCodeData(String ChequeType, String nmcode, List<MapSqlParameterSource> list, HttpSession s);
}
