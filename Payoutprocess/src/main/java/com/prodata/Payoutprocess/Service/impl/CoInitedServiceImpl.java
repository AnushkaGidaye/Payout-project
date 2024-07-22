package com.prodata.Payoutprocess.Service.impl;

import java.io.File;
import java.util.List;

import javax.servlet.http.HttpSession;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.namedparam.MapSqlParameterSource;
import org.springframework.jdbc.core.namedparam.NamedParameterJdbcTemplate;
import org.springframework.jdbc.core.namedparam.SqlParameterSource;
import org.springframework.stereotype.Service;

import com.prodata.Payoutprocess.Service.CoInitedService;
import com.prodata.Payoutprocess.model.UserModel;
import com.prodata.Payoutprocess.repo.CoInitedRepo;

@Service
public class CoInitedServiceImpl implements CoInitedService {
	
	@Autowired
	CoInitedRepo coInitedRepo;


	@Autowired
	JdbcTemplate jdbctemplate;
	
	@Autowired
	NamedParameterJdbcTemplate namedJdbcTemplate;
	

	@Override
	public String insertCoInibaseUpload(List<MapSqlParameterSource> paramList, HttpSession s) {
		UserModel user = (UserModel) s.getAttribute("user");
		String username = user.getEmpid();
	
		jdbctemplate.update("truncate table [payout].[dbo].[tbl_CoinitiedbaseFile]");
		String sql = "insert into [payout].[dbo].[tbl_CoinitiedbaseFile] ([Contract],[DATE],[Type],[upl_date],[upl_name]) values (:contractNumber,:date,:type,(SELECT CAST( GETDATE() AS Date )),('"
				+ username + "'))";
		return coInitedRepo.insertCoInibase(sql, paramList);
	}

	@Override
	public void insertCoInibaseUpload(String contractNumber, String date, String type, List<MapSqlParameterSource> paramList) {
		MapSqlParameterSource param = new MapSqlParameterSource();
		param.addValue("contractNumber", contractNumber);
		param.addValue("date", date);
		param.addValue("type", type);
		paramList.add(param);
	}
	// ================================================================================================================================================================================================

	@Override
	public String insertCpdELeUpload(List<MapSqlParameterSource> paramList, HttpSession s) {
		UserModel user = (UserModel) s.getAttribute("user");
		String username = user.getEmpid();
	
		jdbctemplate.update("delete from [payout].[dbo].[tbl_CoiniCpdEle] where upl_date=(SELECT CAST( GETDATE() AS Date ))");
		
		String sql = "insert into [payout].[dbo].[tbl_CoiniCpdEle] ([PAYDATE],[AUTHDATE],[CLNTNUM],[REQNNO],[AMOUNT],[REQNTYPE],[CHDRNUM],[TTMPRCNO],[SAP_NAME],[CNTTYPE],[PYMTSURC],[BANKACCKEY],[IFSC],[BANKDESC],[BANKKEY],[REMARK],[upl_date],[upl_name]) values"
				+ " (:payDate,:authDate,:clntNum,:reqnNo,:amount,:reqnType,:chdrNum,:ttmprcNo,:sapName,:cntType,:pymtSurc,:bankAccKey,:ifsc,:bankDesc,:bankKey,:remark,(SELECT CAST( GETDATE() AS Date )),('"
				+ username + "'))";
		
//		int[] rowAff = namedJdbcTemplate.batchUpdate(sql, paramList.toArray(new SqlParameterSource[paramList.size()]));

		jdbctemplate.update("UPDATE [payout].[dbo].[tbl_CoiniCpdEle] SET updPayDate = FORMAT(CONVERT(DATE, LEFT(PAYDATE, 10), 120), 'dd-MM-yyyy')");
	
		
		return coInitedRepo.insertCpdELE(sql, paramList);
	}
	
	@Override
	public void insertCpdELeUpload(String payDate, String authDate, String clntNum, String reqnNo, String amount,
			String reqnType, String chdrNum, String ttmprcNo, String sapName, String cntType, String pymtSurc,
			String bankAccKey, String ifsc, String bankDesc, String bankKey, String remark,
			List<MapSqlParameterSource> paramList) {
		MapSqlParameterSource param = new MapSqlParameterSource();
		param.addValue("payDate", payDate);
		param.addValue("authDate", authDate);
		param.addValue("clntNum", clntNum);
		param.addValue("reqnNo", reqnNo);
		param.addValue("amount", amount);
		param.addValue("reqnType", reqnType);
		param.addValue("chdrNum", chdrNum);
		param.addValue("ttmprcNo", ttmprcNo);
		param.addValue("sapName", sapName);
		param.addValue("cntType", cntType);
		param.addValue("pymtSurc", pymtSurc);
		param.addValue("bankAccKey", bankAccKey);
		param.addValue("ifsc", ifsc);
		param.addValue("bankDesc", bankDesc);
		param.addValue("bankKey", bankKey);
		param.addValue("remark", remark);
		paramList.add(param);
		
	}


	// ================================================================================================================================================================================================

	@Override
	public String insertCoIniProductUpload(List<MapSqlParameterSource> paramList, HttpSession s) {
		UserModel user = (UserModel) s.getAttribute("user");
		String username = user.getEmpid();
	
	//	jdbctemplate.update("truncate table [payout].[dbo].[tbl_CoinitiedbaseFile]");
		String sql = "insert into [payout].[dbo].[tbl_CoinitiedProductFile] ([ProductCode],[ProductName],[upl_date],[upl_name]) values (:productCode,:productName,(SELECT CAST( GETDATE() AS Date )),('"
				+ username + "'))";
		return coInitedRepo.insertProCode(sql, paramList);
	}

	@Override
	public void insertCoIniProductUpload(String productCode, String productName,
			List<MapSqlParameterSource> paramList) {
		MapSqlParameterSource param = new MapSqlParameterSource();
		param.addValue("productCode", productCode);
		param.addValue("productName", productName);
		paramList.add(param);
	}

	// ================================================================================================================================================================================================

	@Override
	public String insert_payoutContractLevel(List<MapSqlParameterSource> paramList, HttpSession s) {
	
		UserModel user = (UserModel) s.getAttribute("user");
		String username = user.getEmpid();
		
		jdbctemplate.update("truncate table [payout].[dbo].[tbl_CoIniContractBO]");

		String sql = "insert into [payout].[dbo].[tbl_CoIniContractBO](contractno,assigneeid,assigneename,clientnumber,policystatus,suspenseamount,custfullname,custindicator,dateofdeath,upl_date,upl_name) values "
				+ "(:contractno,:assigneId,:assigneName,:clientNumber,:policyStatus,:suspensAmt,:custFullName,:custIndicator,:dateOfDeath,(SELECT CAST( GETDATE() AS Date )),('"
				 + username + "'))";
		return coInitedRepo.insert_payoutContractLevel(sql, paramList);
	}

	@Override
	public void insert_payoutContractLevel(String contractno, String assigneId, String assigneName, String clientNumber,
			String policyStatus, Double suspensAmt, String custFullName, String custIndicator, String dateOfDeath,
			List<MapSqlParameterSource> paramList) {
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
	
	
	// ================================================================================================================================================================================================

	
	@Override
	public String insertReversal(List<MapSqlParameterSource> paramList, HttpSession s) {
		UserModel user = (UserModel) s.getAttribute("user");
		String username = user.getEmpid();
		jdbctemplate.update("truncate table [payout].[dbo].[tbl_CoiniReversalReprocess]");
        String sql = "insert into [payout].[dbo].[tbl_CoiniReversalReprocess]([CLNTNUM],[REQNNO],[PAYAMT],[REQNTYPE],[CHDRNUM],[TTMPRCNO],[PYMTSURC],[NETAMT],[BANKACCKEY],[IFSC],[BANKKEY],[BANKDESC],[BRANCHDESC],[BANKACCDSC],[CustomerName],[Spool_Name],[AccountNo],[IFSC_Code],[RS1_Name],[oStatus],[RemarkOners],[SAMPLING],[Checker],[EPMDate],[EPMCallDIS],[AssigneeDetails],[PaymentType],[Reason],[ApprovalbyIPRU],[NewACNo],[NewIFSCCode],[NMCode],[Rs1Name],[Remark],[Rs1Status],[PaymentCreationDate],[FinalRemark],[DelayRemark],[ReprocessPRN],[upl_date],[upl_name]) values "
				+ "(:clntnum,:reqnno,:payamt,:reqntype,:chdrnum,:ttmprcno,:pymtsurc,:netamt,:bankacckey,:ifsc,:bankkey,"
				+ ":bankdesc,:branchdesc,:bankaccdsc,:CustomerName,:SpoolName,:AccountNo,:IFSCCode,:RS1Name,:oStatus,:RemarkOners,:sampling,"
				+ ":checker,:EPMDate,:EPMCallDIS,:assigneeDetails,:paymentType,:reason,:approvalbyIPRU,:newACNo,:newIFSCCode,:nMCode,:oneRsName,:remark,:oneRsStatus,"
				+ ":paymentCreatioinDate,:finalRemark,:delayRemark,:reprocessPRN,(SELECT CAST( GETDATE() AS Date )),('"
				 + username + "'))";
		return coInitedRepo.insertReversalReprocess(sql, paramList);
	}

	@Override
	public void insertReversal(String clntnum, String reqnno, String payamt, String reqntype, String chdrnum,
			String ttmprcno, String pymtsurc, String netamt, String bankacckey, String ifsc, String bankkey,
			String bankdesc, String branchdesc, String bankaccdsc, String CustomerName, String SpoolName,
			String AccountNo, String IFSCCode, String RS1Name, String oStatus, String RemarkOners, String sampling,
			String checker, String EPMDate, String EPMCallDIS, String assigneeDetails, String paymentType,
			String reason, String approvalbyIPRU, String newACNo, String newIFSCCode, String nMCode, String oneRsName,
			String remark, String oneRsStatus, String paymentCreatioinDate, String finalRemark, String delayRemark,
			String reprocessPRN, List<MapSqlParameterSource> paramList) {
		MapSqlParameterSource param = new MapSqlParameterSource();
		param.addValue("clntnum", clntnum);
		param.addValue("reqnno", reqnno);
		param.addValue("payamt", payamt);
		param.addValue("reqntype", reqntype);
		param.addValue("chdrnum", chdrnum);
		param.addValue("ttmprcno", ttmprcno);
		param.addValue("pymtsurc", pymtsurc);
		param.addValue("netamt", netamt);
		param.addValue("bankacckey", bankacckey);
		param.addValue("ifsc", ifsc);
		param.addValue("bankkey", bankkey);
		param.addValue("bankdesc",bankdesc);
		param.addValue("branchdesc", branchdesc);
        param.addValue("bankaccdsc", bankaccdsc);
		param.addValue("CustomerName", CustomerName);
		param.addValue("SpoolName", SpoolName);
		param.addValue("AccountNo", IFSCCode);
		param.addValue("IFSCCode", IFSCCode);
		param.addValue("RS1Name", RS1Name);
		param.addValue("oStatus", oStatus);
		param.addValue("RemarkOners", RemarkOners);
		param.addValue("sampling", sampling);
		param.addValue("checker", checker);
		param.addValue("EPMDate", EPMDate);
		param.addValue("EPMCallDIS", EPMCallDIS);
		param.addValue("assigneeDetails", assigneeDetails);
		param.addValue("paymentType", paymentType);
		param.addValue("reason", reason);
		param.addValue("approvalbyIPRU", approvalbyIPRU);
		param.addValue("newACNo", newACNo);
		param.addValue("newIFSCCode", newIFSCCode);
		param.addValue("nMCode", nMCode);
		param.addValue("oneRsName", oneRsName);
		param.addValue("remark", remark);
		param.addValue("oneRsStatus", oneRsStatus);
		param.addValue("paymentCreatioinDate", paymentCreatioinDate);
		param.addValue("finalRemark", finalRemark);
		param.addValue("delayRemark", delayRemark);
		param.addValue("reprocessPRN", reprocessPRN);
		paramList.add(param);
		

		
	}

	
	// ================================================================================================================================================================================================

	@Override
	public String insertClientMargerBo(List<MapSqlParameterSource> paramList, HttpSession s) {
		UserModel user = (UserModel) s.getAttribute("user");
		String username = user.getEmpid();
		jdbctemplate.update("truncate table [payout].[dbo].[tbl_ClientMargerBo]");
        String sql = "insert into [payout].[dbo].[tbl_ClientMargerBo]([CustomerClientNumber],[ContractNumber],[upl_date],[upl_name]) values "
				+ "(:customerClientNumber,:contractNumber,(SELECT CAST( GETDATE() AS Date )),('"+ username + "'))";
		return coInitedRepo.insertReversalReprocess(sql, paramList);
	}

	@Override
	public void insertClientMargerBo(String customerClientNumber, String contractNumber,
			List<MapSqlParameterSource> paramList) {
		MapSqlParameterSource param = new MapSqlParameterSource();
		param.addValue("customerClientNumber", customerClientNumber);
		param.addValue("contractNumber", contractNumber);
		paramList.add(param);

	}
	
	// ================================================================================================================================================================================================

	public int uplSamplingStatus() {

		int flag = 0;
//		File directory = new File("C:\\ChequeAutomation\\");
        File directory = new File("//192.168.6.211/upload/Payout Upload/");
		String[] n = directory.list();

		File file = null;
		for (String string : n) {
			if (string.contains("SamplingStatus")) {
				file = new File(directory, string);
				if (file.exists()) {
					try {
						boolean f = coInitedRepo.uploadSamplingStatus(string);

						if (f == true) {

							flag = 1;

						}

					}

					catch (Exception e) {
						flag = 0;
						e.printStackTrace();

					}
				}
			}
		}
		return flag;
	}
	// ================================================================================================================================================================================================

	@Override
	public String insertBFSFRegisterBo(List<MapSqlParameterSource> paramList, HttpSession s) {
		UserModel user = (UserModel) s.getAttribute("user");
		String username = user.getEmpid();
		jdbctemplate.update("truncate table [payout].[dbo].[tbl_RegisterBoBFSF]");
        String sql = "insert into [payout].[dbo].[tbl_RegisterBoBFSF]([Contract],[Clntnum],[Roledescription],[upl_date],[upl_name]) values "
				+ "(:contract,:clntnum,:roledescription,(SELECT CAST( GETDATE() AS Date )),('"+ username + "'))";
		return coInitedRepo.insertClientMargerBo(sql, paramList);
	}

	@Override
	public void insertBFSFRegisterBo(String contract, String clntnum, String roledescription,
			List<MapSqlParameterSource> paramList) {
		MapSqlParameterSource param = new MapSqlParameterSource();
		param.addValue("contract", contract);
		param.addValue("clntnum", clntnum);
		param.addValue("roledescription", roledescription);
        paramList.add(param);

	}








	
	
	
}


