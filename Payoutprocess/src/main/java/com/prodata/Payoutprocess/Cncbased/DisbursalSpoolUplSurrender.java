//package com.prodata.Payoutprocess.Cncbased;
//
//import java.io.File;
//import java.text.DateFormat;
//import java.text.SimpleDateFormat;
//import java.util.Calendar;
//import java.util.Date;
//
//import javax.servlet.http.HttpSession;
//
//import org.springframework.beans.factory.annotation.Autowired;
//import org.springframework.jdbc.core.JdbcTemplate;
//import org.springframework.stereotype.Service;
//import org.springframework.web.multipart.MultipartFile;
//
//import com.prodata.Payoutprocess.Service.SurrenderUploadService;
//import com.prodata.Payoutprocess.Service.UploadProcessor;
//import com.prodata.Payoutprocess.model.UserModel;
//
//@Service
//public class DisbursalSpoolUplSurrender implements UploadProcessor {
//
//	@Autowired
//	SurrenderUploadService surrenderUploadService;
//
//	@Autowired
//	JdbcTemplate jdbctemplate;
//
//	@Override
//	public String processFile(MultipartFile file, HttpSession s) {
//		String j = "";
//
//		UserModel user = (UserModel) s.getAttribute("user");
//		String userName = user.getEmpid();
//
//		Date date = Calendar.getInstance().getTime();
//		DateFormat formatter = new SimpleDateFormat("dd-MM-yyyy");
//		String today = formatter.format(date);
//
//		File directory = new File("\\\\192.168.6.211\\upload\\Payout Upload\\");
//
//		String[] n = directory.list();
//		File file1 = null;
//		String str = "";
//
//		for (String string : n) {
////			if (string.contains("Hold File") && string.contains(today)) {
//			if (string.contains("Disbursal Spool")) {
//
//				// jdbcTemplate.update("truncate table [payout].[dbo].[cncfile]");
//
//				file1 = new File(directory, string);
//
//				if (file1.exists()) {
//					try {
//
//						surrenderUploadService.uplDisbursalSpoolfile(string);
////						
//						str = "Disbursal sucess";
////						
//						jdbctemplate.update(
//								"update [payout].[dbo].[SurrenderDisbursalSpool] set upl_name = '" + userName + "'");
//
//						jdbctemplate.update(
//								"update [payout].[dbo].[SurrenderDisbursalSpool] set  [upl_date] =(SELECT CAST( GETDATE() AS Date) ) where [upl_date] is null");
//
////						}
//
//					} catch (Exception e) {
//						e.printStackTrace();
//						str = "column";
//					}
//				}
//			}
//
//		}
//		return str;
//
////		return str;
//
//	}
//
//}
