package com.prodata.Payoutprocess.Service.impl;

import java.io.File;
import java.util.List;

import javax.servlet.http.HttpSession;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.namedparam.MapSqlParameterSource;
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
	

	@Override
	public String insertCoInibaseUpload(List<MapSqlParameterSource> paramList, HttpSession s) {
		UserModel user = (UserModel) s.getAttribute("user");
		String username = user.getEmpid();
	
	//	jdbctemplate.update("truncate table [payout].[dbo].[tbl_CoinitiedbaseFile]");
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
	
	//	jdbctemplate.update("truncate table [payout].[dbo].[tbl_CoinitiedbaseFile]");
		String sql = "insert into [payout].[dbo].[tbl_CoiniCpdEle] ([PAYDATE],[AUTHDATE],[CLNTNUM],[REQNNO],[AMOUNT],[REQNTYPE],[CHDRNUM],[TTMPRCNO],[SAP_NAME],[CNTTYPE],[PYMTSURC],[BANKACCKEY],[IFSC],[BANKDESC],[BANKKEY],[REMARK],[upl_date],[upl_name]) values"
				+ " (:payDate,:authDate,:clntNum,:reqnNo,:amount,:reqnType,:chdrNum,:ttmprcNo,:sapName,:cntType,:pymtSurc,:bankAccKey,:ifsc,:bankDesc,:bankKey,:remark,(SELECT CAST( GETDATE() AS Date )),('"
				+ username + "'))";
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
	



	
	
	
}


