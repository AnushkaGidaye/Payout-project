package com.prodata.Payoutprocess.Cncbased;

import java.io.File;
import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;

import javax.servlet.http.HttpSession;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import com.prodata.Payoutprocess.Service.FileProcessor;
import com.prodata.Payoutprocess.model.UserModel;
import com.prodata.Payoutprocess.repo.FreelookRepo;
@Service
public class CentrallyIBankCNCUpload implements FileProcessor {

	@Autowired
	FreelookRepo freelookRepo;

	@Autowired
	JdbcTemplate jdbcTemplate;

	@Override
	public String processFile(MultipartFile file, HttpSession s) {
		String j = "";

		UserModel user = (UserModel) s.getAttribute("user");
		String userName = user.getEmpid();
		//System.out.println("userName" + userName);

		Date date = Calendar.getInstance().getTime();
		DateFormat formatter = new SimpleDateFormat("dd-MM-yyyy");
		String today = formatter.format(date);
		//	File directory = new File("\\\\192.168.6.211\\upload\\Payout Upload\\");
 
			File directory = new File("//192.168.6.211/upload/Payout Upload/");

		
		//File directory = new File("D://CNC//");
		

		String[] n = directory.list();
		File file1 = null;
		String str = "";

		for (String string : n) {
//			if (string.contains("Hold File") && string.contains(today)) {
			if (string.contains("CNC I BANK")) {

				// jdbcTemplate.update("truncate table [payout].[dbo].[cncfile]");

				file1 = new File(directory, string);

				if (file1.exists()) {
					try {

						freelookRepo.uplIBankcncfile(string);
//						int count = jdbcTemplate.queryForObject(
//								"select count(*) from  [payout].[dbo].[cncfile]", Integer.class);
//						if (count > 0) {
//							File fileRename = new File(directory, string.replace(today, "Uploaded"));
//							file1.renameTo(fileRename);
						str = "cnc sucess";
//							jdbcTemplate.update("update [payout].[dbo].[holdfile] set upl_name = '" + userName + "'");
//							jdbcTemplate.update(
//									"update [payout].[dbo].[holdfile] set  upl_date  =(SELECT ( GETDATE() )) where upl_date is null");
//
//						}

					} catch (Exception e) {
						e.printStackTrace();
						str = "column";
					}
				}
			}

		}
		return str;

//		return str;

	}

}
