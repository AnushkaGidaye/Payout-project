package com.prodata.Payoutprocess.Service;

import java.util.List;

import javax.servlet.http.HttpSession;

import org.springframework.jdbc.core.namedparam.MapSqlParameterSource;
import org.springframework.stereotype.Service;

@Service
public interface LoanUploadService {
	
	public String insertLoanProcess(List<MapSqlParameterSource> paramList, HttpSession s);

	public void insertLoanSpaarcAssignment(String callID, String custType, String recvdDate, String recvdTime,
			String dateAssign, String timeAssign, String assignedBy, String callCategory, String masterCallType,
			String callType, String subType, String owner, String commitTAT, String escDate, String tracker,
			String callSourceRef, String state, String aging, String agingHHMM, String hni, String prodCode, String nri,
			String applicationNo, String policyNo, String channelDescription9, List<MapSqlParameterSource> list);
//=========================================================================================================================
	public String insertLoanContractBo(List<MapSqlParameterSource> paramList, HttpSession s);
	
	public void insertLoanProcessContractBo(String contractno, String assigneId, String assigneName, String clientNumber,
			String policyStatus, Double suspensAmt, String custFullName, String custIndicator, String dateOfDeath,
			List<MapSqlParameterSource> list);
//==================================================================================================================	
	public String insertLoanNameCheckingStatus(List<MapSqlParameterSource> paramList, HttpSession s);

	
//	public void insertLoanNameChecking(String payDate,String authDate ,String clntnum ,String reqnno ,String cheqno ,String payAmt 
//			,String reqnType ,String chdrnum ,String ttmprcno ,String salutl ,String lgivname ,String lsurname ,
//			String cltaddr01 ,String cltaddr02 ,String cltaddr03 ,String cltaddr04  ,String cltaddr05 ,String landmark ,
//			String cltpcode ,String rmblphone ,String stdhome01 ,String stdhome02 ,String homeph01 ,String homeph02 
//			,String description ,String cnttype ,String ctypeDes ,String agntnum ,String aggivname ,String agsurname ,
//			String agntad01 ,String agntad02 ,String agntad03 ,String agntad04 ,String agntad05 ,String lndmark ,String pcode ,
//			String grossPrem ,String pmiscchg ,String sduty ,String asgnind ,String cpdate ,String sinstamt ,String ptdate ,
//			String splindic ,String mbnkref ,String rstaflag ,String rinternet ,String emailoff ,String agstdhom01 ,String agstdhom02 
//			,String aghomeph01 ,String aghomeph02 ,String agemailoff ,String pymtsurc ,String adsc01 ,String adsc02 
//			,String adsc03 ,String adsc04 ,String adsc05 ,String adsc06 ,String adsc07 ,String adsc08 ,String adsc09 
//			,String adsc10 ,String forAttOf ,String netAmt ,String bankAccKey ,String ifsc ,String bankKey ,String bankDesc
//			,String branchDesc ,String bankAccDsc ,String remitType ,String recDate ,String authCode ,String collAmt 
//			,String statCode ,String cownNum ,String asgnNum ,String bnyClt ,String prmDetails ,String mlResInd 
//			,String chdrstcd_e ,String noteLine01 ,String noteLine02 ,String noteLine03 ,String noteLine04 ,String noteLine05 
//			,String zisolName ,String descr ,String tdstot ,String gross ,String discrepancyReason ,String samplerName 
//			,String discrepancyReason1 ,String fileName ,String vendorName ,String acNo ,String mailLot ,String ipruRemark 
//			,String status ,String output ,String shift ,String time ,String audit ,String auditReason ,String finalRemark 
//			,String crossRefPolicyNo ,String remark ,String reason ,String customerName ,String spoolName ,String accountNo 
//			,String ifscCode ,String rs1Name ,String oStatus ,String remarkOners ,String odate ,String tfAcNo 
//			,String tfIfscCode ,String trueFalse ,String finalRemarkOners,String originalNameRS1 ,String remark2,String checkerName, 
//            List<MapSqlParameterSource> paramList);
	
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
            List<MapSqlParameterSource> paramList);
	//==========================================================================================
	public String insertLoanAmountfile(List<MapSqlParameterSource> paramList, HttpSession s);
	
	public void insertLoanAMount(String policyNo,String Callid,String Amt,List<MapSqlParameterSource> list);
	//===========================================================================================
	
	public String insertPrnUploadFile(List<MapSqlParameterSource> paramList, HttpSession s);
	public void insertPrnUpload(String Callid,String policyNo,String prn,List<MapSqlParameterSource> list);


}
