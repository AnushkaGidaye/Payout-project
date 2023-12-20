package com.prodata.Payoutprocess.Service.impl;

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
	
	
//	@Override
//	public String insertCoInibaseUpload(List<MapSqlParameterSource> paramList, HttpSession s) {
//		UserModel user = (UserModel) s.getAttribute("user");
//		String username = user.getEmpid();
//	
//	//	jdbctemplate.update("truncate table [payout].[dbo].[tbl_CoinitiedbaseFile]");
//		String sql = "insert into [payout].[dbo].[tbl_CoinitiedbaseFile] ([Contract],[DATE],[Type],[upl_date],[upl_name]) values (:contractNumber,:date,:type,(SELECT CAST( GETDATE() AS Date )),('"
//				+ username + "'))";
//		return null;
//	}
//
//	@Override
//	public void insertCoInibaseUpload(String contractNumber, String date, String type, List<MapSqlParameterSource> paramList) {
//		MapSqlParameterSource param = new MapSqlParameterSource();
//		param.addValue("contractNumber", contractNumber);
//		param.addValue("date", date);
//		param.addValue("type", type);
//		paramList.add(param);
//	}
//	// ================================================================================================================================================================================================
//
//	@Override
//	public String insertCpdELeUpload(List<MapSqlParameterSource> paramList, HttpSession s) {
//		UserModel user = (UserModel) s.getAttribute("user");
//		String username = user.getEmpid();
//	
//	//	jdbctemplate.update("truncate table [payout].[dbo].[tbl_CoinitiedbaseFile]");
//		String sql = "insert into [payout].[dbo].[tbl_CoinitiedProductFile] ([ProductCode],[ProductName],[upl_date],[upl_name]) values (:contractNumber,:date,:type,(SELECT CAST( GETDATE() AS Date )),('"
//				+ username + "'))";
//		return null;
//	}
//
//	@Override
//	public void insertCpdELeUpload(String productCode, String productName,List<MapSqlParameterSource> paramList) {
//		MapSqlParameterSource param = new MapSqlParameterSource();
//		param.addValue("productCode", productCode);
//		param.addValue("productName", productName);
//		paramList.add(param);	
//		}
//	// ================================================================================================================================================================================================
//
//	@Override
//	public String insertCoIniProductUpload(List<MapSqlParameterSource> paramList, HttpSession s) {
//		UserModel user = (UserModel) s.getAttribute("user");
//		String username = user.getEmpid();
//	
//	//	jdbctemplate.update("truncate table [payout].[dbo].[tbl_CoinitiedbaseFile]");
//		String sql = "insert into [payout].[dbo].[tbl_CoinitiedProductFile] ([ProductCode],[ProductName],[upl_date],[upl_name]) values (:contractNumber,:date,:type,(SELECT CAST( GETDATE() AS Date )),('"
//				+ username + "'))";
//		return null;
//	}

//	@Override
//	public void insertCoIniProductUpload(String payDate, String authDate, String clntNum, String reqnNo, String amount,
//			String reqnType, String chdrNum, String ttmprcNo, String sapName, String cntType, String pymtSurc,
//			String bankAccKey, String ifsc, String bankDesc, String bankKey, String remark,
//			List<MapSqlParameterSource> paramList) {
//		// TODO Auto-generated method stub
//		
//	}

	@Override
	public void insertCoIniProductUpload(String productCode, String productName,
			List<MapSqlParameterSource> paramList) {
		// TODO Auto-generated method stub
		
	}

	@Override
	public void insertCpdELeUpload(String payDate, String authDate, String clntNum, String reqnNo, String amount,
			String reqnType, String chdrNum, String ttmprcNo, String sapName, String cntType, String pymtSurc,
			String bankAccKey, String ifsc, String bankDesc, String bankKey, String remark,
			List<MapSqlParameterSource> paramList) {
		// TODO Auto-generated method stub
		
	}

	@Override
	public String insertCoInibaseUpload(List<MapSqlParameterSource> paramList, HttpSession s) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public void insertCoInibaseUpload(String contractNumber, String date, String type,
			List<MapSqlParameterSource> paramList) {
		// TODO Auto-generated method stub
		
	}

	@Override
	public String insertCoIniProductUpload(List<MapSqlParameterSource> paramList, HttpSession s) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public String insertCpdELeUpload(List<MapSqlParameterSource> paramList, HttpSession s) {
		// TODO Auto-generated method stub
		return null;
	}

	
	
}


