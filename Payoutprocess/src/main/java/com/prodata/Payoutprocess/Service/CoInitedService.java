package com.prodata.Payoutprocess.Service;

import java.util.List;

import javax.servlet.http.HttpSession;

import org.springframework.jdbc.core.namedparam.MapSqlParameterSource;
import org.springframework.stereotype.Service;

@Service
public interface CoInitedService {
	
	public String insertCoInibaseUpload(List<MapSqlParameterSource> paramList,HttpSession s);
	
   public void insertCoInibaseUpload(String contractNumber,String date ,String type, List<MapSqlParameterSource> paramList);

//========================================================================================================================

   public String insertCoIniProductUpload(List<MapSqlParameterSource> paramList,HttpSession s);
	
   public void insertCoIniProductUpload(String productCode,String productName , List<MapSqlParameterSource> paramList);

 //========================================================================================================================

   public String insertCpdELeUpload(List<MapSqlParameterSource> paramList,HttpSession s);
	
   public void insertCpdELeUpload(String payDate,String authDate,String clntNum,String reqnNo,String amount,
		   String reqnType,	String chdrNum,String ttmprcNo,
		   String sapName, String cntType ,String pymtSurc,
		   String bankAccKey ,	String ifsc ,  String bankDesc,
		   String bankKey,	String remark ,   List<MapSqlParameterSource> paramList);
   //========================================================================================================================

   
   public String insert_payoutContractLevel(List<MapSqlParameterSource> paramList, HttpSession s);

	public void insert_payoutContractLevel(String contractno, String assigneId, String assigneName, String clientNumber,
			String policyStatus, Double suspensAmt, String custFullName, String custIndicator, String dateOfDeath,
			List<MapSqlParameterSource> list);
	   //========================================================================================================================
	   public String insertReversal(List<MapSqlParameterSource> paramList, HttpSession s);


		public void insertReversal(String clntnum, String reqnno, String payamt, String reqntype,
				String chdrnum, String ttmprcno, String pymtsurc, String netamt, String bankacckey,
				String ifsc, String bankkey, String bankdesc, String branchdesc,String bankaccdsc, String CustomerName, String SpoolName, String AccountNo, String IFSCCode,
				String RS1Name, String oStatus, String RemarkOners, String sampling,String checker, String EPMDate, String EPMCallDIS, String assigneeDetails, String paymentType,
				String reason, String approvalbyIPRU, String newACNo, String newIFSCCode,String nMCode, String oneRsName, String remark, String oneRsStatus, String paymentCreatioinDate,
				String finalRemark, String delayRemark,String reprocessPRN,
				List<MapSqlParameterSource> list); 
		
//================================================================================================================================================
		 public String insertClientMargerBo(List<MapSqlParameterSource> paramList, HttpSession s);

		  public void insertClientMargerBo(String customerClientNumber, String contractNumber,List<MapSqlParameterSource> list);
		//================================================================================================================================================
			 public String insertBFSFRegisterBo(List<MapSqlParameterSource> paramList, HttpSession s);

			  public void insertBFSFRegisterBo(String contract, String clntnum,String roledescription ,List<MapSqlParameterSource> list);

}


