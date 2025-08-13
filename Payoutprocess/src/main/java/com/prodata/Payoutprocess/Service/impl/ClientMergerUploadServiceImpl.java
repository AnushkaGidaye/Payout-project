package com.prodata.Payoutprocess.Service.impl;

import java.io.File;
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

import com.prodata.Payoutprocess.Service.ClientMergerUploadService;
import com.prodata.Payoutprocess.model.UserModel;
import com.prodata.Payoutprocess.repo.ClientMergerUploadRepo;

@Service
public class ClientMergerUploadServiceImpl implements ClientMergerUploadService {

	
	@Autowired
	JdbcTemplate jdbctemplate;

	@Autowired
	ClientMergerUploadRepo clientMergerUploadRepo;

	
	@Override
	public void insertconsoRawData(String policyNo, String type, Date maturitydate, String xx, Date recDate,
			String fy, String fileName, List<MapSqlParameterSource> paramList) {
		MapSqlParameterSource param = new MapSqlParameterSource();
		param.addValue("policyNo", policyNo);
		param.addValue("type", type);
		param.addValue("maturitydate", maturitydate);
		param.addValue("xx", xx);
		param.addValue("recDate", recDate);
		param.addValue("fy", fy);
		param.addValue("fileName", fileName);
		 
		paramList.add(param);

	}

	@Override
	public String insertconsoRawData(List<MapSqlParameterSource> paramList, HttpSession s) {

		
		UserModel user = (UserModel) s.getAttribute("user");
		String username = user.getEmpid();

//		jdbctemplate.update("truncate table [payout].[dbo].[ClientMergerRawData]");

		String sql = "INSERT INTO [payout].[dbo].[ClientMergerRawData] (policyNo, type, payoutdate, xx, recDate, fy, fileName,[upl_date],[upl_name]) "
				+ "VALUES (:policyNo, :type, :maturitydate, :xx, :recDate, :fy, :fileName,(SELECT CAST( GETDATE() AS Date )),('"+ username + "'))";

		return clientMergerUploadRepo.insertconsoRawData(sql, paramList);

	}

	@Override
	public void insertCMConsoReportUpload(String payDate, String authDate, String clntNum, String reqnNo, String amount,
			String reqnType, String chdrNum, String ttmPrcNo, String sapName, String cntType, String pymtSurc,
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
		param.addValue("ttmPrcNo", ttmPrcNo);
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

	@Override
	public String insertCMConsoReportUpload(List<MapSqlParameterSource> paramList, HttpSession s) {

//		jdbctemplate.update("truncate table [payout].[dbo].[ClientMergerConsoReport]");

		
		
		UserModel user = (UserModel) s.getAttribute("user");
		String username = user.getEmpid();

		Date date = Calendar.getInstance().getTime();
		DateFormat Formatter = new SimpleDateFormat("dd-MM-yyyy");
		String today = Formatter.format(date);
		
		
		
		String sql = "INSERT INTO [payout].[dbo].[ClientMergerConsoReport] (payDate, authDate, clntNum, reqnNo, amount, reqnType, chdrNum, ttmPrcNo, sapName, cntType, pymtSurc, bankAccKey, ifsc, bankDesc, bankKey, remark,upl_date,upl_name) "
				+ "VALUES (:payDate, :authDate, :clntNum, :reqnNo, :amount, :reqnType, :chdrNum, :ttmPrcNo, :sapName, :cntType, :pymtSurc, :bankAccKey, :ifsc, :bankDesc, :bankKey, :remark,'" + today + "',('" + username + "'))";

		return clientMergerUploadRepo.insertCMConsoReportUpload(sql, paramList);

	}
 

	@Override
	public String insertCMCopyOfBaseUpload(List<MapSqlParameterSource> paramList, HttpSession s) {

//		jdbctemplate.update("truncate table [payout].[dbo].[ClientMergerCopyOfConso]");

		String sql = "INSERT INTO [payout].[dbo].[ClientMergerCopyOfConso] (months, policyNo, applicationNo, prodCode, policyStatus, payoutAmount, payoutDate) "
				+ "VALUES (:month,:policyNo,:applicationNo,:prodCode,:policyStatus,:payoutAmount,:payoutDate)";

		return clientMergerUploadRepo.insertCMCopyOfBaseUpload(sql, paramList);

	}

	@Override
	public void insertCMCopyOfBaseUpload(String month, String policyNo, String applicationNo, String prodCode,
			String policyStatus, String payoutAmount, Date payoutDate, List<MapSqlParameterSource> paramList) {
		MapSqlParameterSource param = new MapSqlParameterSource();
		param.addValue("month", month);
		param.addValue("policyNo", policyNo);
		param.addValue("applicationNo", applicationNo);
		param.addValue("prodCode", prodCode);
		param.addValue("policyStatus", policyStatus);
		param.addValue("payoutAmount", payoutAmount);
		param.addValue("payoutDate", payoutDate); 
		
		paramList.add(param);

	}

	@Override
	public String insertCMGCBConsoUpload(List<MapSqlParameterSource> paramList, HttpSession s) {

//		jdbctemplate.update("truncate table [payout].[dbo].[ClientMergerGCBConso]");

		String sql = "INSERT INTO [payout].[dbo].[ClientMergerGCBConso] ( policyNo) "
				+ "VALUES (:policyNo)";

		return clientMergerUploadRepo.insertCMGCBConsoUpload(sql, paramList);

	}

	@Override
	public void insertCMGCBConsoUpload(String policyNo, List<MapSqlParameterSource> paramList) {
		MapSqlParameterSource param = new MapSqlParameterSource();
	 	param.addValue("policyNo", policyNo);
	  	paramList.add(param);

	}

	@Override
	public String insertCMGCBConsoPayoutUpload(List<MapSqlParameterSource> paramList, HttpSession s) {

//		jdbctemplate.update("truncate table [payout].[dbo].[ClientMergerGCBConsoPayoutFile]");

		String sql = "INSERT INTO [payout].[dbo].[ClientMergerGCBConsoPayoutFile] ( policyno) "
				+ "VALUES (:policyno)";

		return clientMergerUploadRepo.insertCMGCBConsoPayoutUpload(sql, paramList);

	}
	

	@Override
	public void insertCMGCBConsoPayoutUpload(String policyno, List<MapSqlParameterSource> paramList) {
		MapSqlParameterSource param = new MapSqlParameterSource();
	 	param.addValue("policyno", policyno);
	  	paramList.add(param);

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
	public String insertglquery_fileR1(List<MapSqlParameterSource> paramList, HttpSession s) {

		jdbctemplate.update("truncate table [payout].[dbo].[glregqueryR1CM]");

		String sql = "insert into [payout].[dbo].[glregqueryR1CM](contractno,productcode,statcode,custindicato,deathdate,srcebus) values(:contractno,:productcode,:statcode,:custindicato,:deathdate,:srcebus)";
		return clientMergerUploadRepo.insertglquery_fileR1(sql, paramList);
	}

	@Override
	public void insertglquery_fileR2(String contractno, String clntnum, String rolediscription,
			List<MapSqlParameterSource> paramList1) {
		MapSqlParameterSource param = new MapSqlParameterSource();
		param.addValue("contractno", contractno);
		param.addValue("clntnum", clntnum);
		param.addValue("rolediscription", rolediscription);
		paramList1.add(param);
	}

	@Override
	public String insertglquery_fileR2(List<MapSqlParameterSource> paramList1, HttpSession s) {

		jdbctemplate.update("truncate table [payout].[dbo].[glregqueryR2CM]");

		String sql = "insert into [payout].[dbo].[glregqueryR2CM](contractno,clntnum,rolediscription) values(:contractno,:clntnum,:rolediscription)";
		return clientMergerUploadRepo.insertglquery_fileR2(sql, paramList1);
	}

	@Override
	public void insertglquery_fileR3(String clientnumber, String custfullname, List<MapSqlParameterSource> paramList2) {
		MapSqlParameterSource param = new MapSqlParameterSource();
		param.addValue("clientnumber", clientnumber);
		param.addValue("custfullname", custfullname);
		paramList2.add(param);
	}

	@Override
	public String insertglquery_fileR3(List<MapSqlParameterSource> paramList2, HttpSession s) {

		jdbctemplate.update("truncate table [payout].[dbo].[glregqueryR3CM]");

		String sql = "insert into [payout].[dbo].[glregqueryR3CM](clientnumber,custfullname) values(:clientnumber,:custfullname)";
		return clientMergerUploadRepo.insertglquery_fileR3(sql, paramList2);
	}

	@Override
	public void insertglquery_fileR4(String chdrnum, String role, String clntnum,
			List<MapSqlParameterSource> paramList3) {
		MapSqlParameterSource param = new MapSqlParameterSource();
		param.addValue("chdrnum", chdrnum);
		param.addValue("role", role);
		param.addValue("clntnum", clntnum);
		paramList3.add(param);
	}

	@Override
	public String insertglquery_fileR4(List<MapSqlParameterSource> paramList3, HttpSession s) {

		jdbctemplate.update("truncate table [payout].[dbo].[glregqueryR4CM]");

		String sql = "insert into [payout].[dbo].[glregqueryR4CM](chdrnum,role,clntnum) values(:chdrnum,:role,:clntnum)";
		return clientMergerUploadRepo.insertglquery_fileR4(sql, paramList3);
	}

	@Override
	public void insertglquery_fileR5(String clientnumber, String custfullname, List<MapSqlParameterSource> paramList4) {
		MapSqlParameterSource param = new MapSqlParameterSource();
		param.addValue("clientnumber", clientnumber);
		param.addValue("custfullname", custfullname);
		paramList4.add(param);
	}

	@Override
	public String insertglquery_fileR5(List<MapSqlParameterSource> paramList4, HttpSession s) {

		jdbctemplate.update("truncate table [payout].[dbo].[glregqueryR5CM]");

		String sql = "insert into [payout].[dbo].[glregqueryR5CM](clientnumber,custfullname) values(:clientnumber,:custfullname)";
		return clientMergerUploadRepo.insertglquery_fileR5(sql, paramList4);
	}

	@Override
	public void insertCMEpmFileUpload(String custclient, String contractno, List<MapSqlParameterSource> paramList) {
		MapSqlParameterSource param = new MapSqlParameterSource();
		param.addValue("custclient", custclient);
		param.addValue("contractno", contractno);
		paramList.add(param);
	}

	@Override
	public String insertCMEpmFileUpload(List<MapSqlParameterSource> paramList, HttpSession s) {


		UserModel user = (UserModel) s.getAttribute("user");
		String username = user.getEmpid();

		Date date = Calendar.getInstance().getTime();
		DateFormat Formatter = new SimpleDateFormat("dd-MM-yyyy");
		String today = Formatter.format(date);
		
		jdbctemplate.update("truncate table [payout].[dbo].[ClientMergerEpmFile]");

		String sql = "insert into [payout].[dbo].[ClientMergerEpmFile](custclient,contractno,upl_date,upl_name) values(:custclient,:contractno,'" + today + "',('" + username + "'))";
		return clientMergerUploadRepo.insertCMEpmFileUpload(sql, paramList);
	}

	@Override
	public void insertBaseConsolidateUpload(String applicationNumberGcb, String policyNoGcb,
	        Date riskCommencementDate, double billingFrequency, String custFullName, String productCode,
	        String policyStatus, double payoutAmount, Date payoutDate, String month, String customerClientNumber,
	        Date firstIssuanceDate, String sourceOfBusiness, List<MapSqlParameterSource> paramList) {
	    
	    MapSqlParameterSource param = new MapSqlParameterSource();
	    param.addValue("applicationNumberGcb", applicationNumberGcb);
	    param.addValue("policyNoGcb", policyNoGcb);
	    param.addValue("riskCommencementDate", riskCommencementDate);
	    param.addValue("billingFrequency", billingFrequency);
	    param.addValue("custFullName", custFullName);
	    param.addValue("productCode", productCode);
	    param.addValue("policyStatus", policyStatus);
	    param.addValue("payoutAmount", payoutAmount);
	    param.addValue("payoutDate", payoutDate);
	    param.addValue("month", month);
	    param.addValue("customerClientNumber", customerClientNumber);
	    param.addValue("firstIssuanceDate", firstIssuanceDate);
	    param.addValue("sourceOfBusiness", sourceOfBusiness);
	    
	    paramList.add(param);
	}


	@Override
	public String insertBaseConsolidateUpload(List<MapSqlParameterSource> paramList, HttpSession s) {
		

 		jdbctemplate.update("truncate table [payout].[dbo].[BaseToConsolidateDataV2]");
		

	    String sql = "INSERT INTO [payout].[dbo].[BaseToConsolidateDataV2] (applicationNumberGcb, policyNoGcb, "
	               + "riskCommencementDate, billingFrequency, custFullName, productCode, policyStatus, payoutAmount, "
	               + "payoutDate, month, customerClientNumber, firstIssuanceDate, sourceOfBusiness) "
	               + "VALUES (:applicationNumberGcb, :policyNoGcb, :riskCommencementDate, :billingFrequency, "
	               + ":custFullName, :productCode, :policyStatus, :payoutAmount, :payoutDate, :month, "
	               + ":customerClientNumber, :firstIssuanceDate, :sourceOfBusiness)";
 

		
		 return clientMergerUploadRepo.insertBaseConsolidateUpload(sql, paramList);
	}

	public int uplDisSpool() {

		int flag = 0;
//		File directory = new File("C:\\ChequeAutomation\\");
        File directory = new File("//192.168.6.211/upload/ClientMargerAutomation/");
		String[] n = directory.list();

		File file = null;
		for (String string : n) {
			if (string.contains("ClientMergerDisbursalSpoolFile")) {
				file = new File(directory, string);
				if (file.exists()) {
					try {
						boolean f = clientMergerUploadRepo.uplDisSpoolFile(string);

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

}
