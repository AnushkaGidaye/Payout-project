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

	public void insertsrufile(String callid, String policyno, String applicationno, String assigneddate,
			String assignedtime, String assignedby, String assigneegroup, String assigneesubgroup, String assignee,
			String notesbyassignor, String notesbyassignee, String recvddate, String calltype, String subtype,
			String tracker, String callstatus, String source, String reference, double tat, String callcategory,
			String owner, String hni, String productname, String prodcode, String agentid, String advisorname,
			String status, String closuretype, String firstname, String lastname, String emailid, String mobileno,
			String phone1, String phone2, String location, List<MapSqlParameterSource> list, HttpSession s);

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

}
