package com.prodata.Payoutprocess.Companyinitiated;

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
import com.prodata.Payoutprocess.repo.RegisterRepo;

@Service
public class RegisterCOIBaseFileUpload implements FileProcessor {

	@Autowired
	RegisterRepo registerRepo;

	@Autowired
	JdbcTemplate jdbcTemplate;

	@Override
	public String processFile(MultipartFile file, HttpSession s) {
	 	File directory = new File("\\\\192.168.6.211\\upload\\Payout Upload\\");
  		String[] n = directory.list();
		File file1 = null;
		String str = "";
 		for (String string : n) {
 			if (string.contains("COI Base File")) {
 				file1 = new File(directory, string);

				if (file1.exists()) {
					try {

						registerRepo.uplRegisterBasefile(string);
 						str = "Base File sucess";
 
					} catch (Exception e) {
						e.printStackTrace();
						str = "column";
					}
				}
			}

		}
		return str;

 
	}

	public int uplCOIBaseFile() {	
		File directory = new File("\\\\192.168.6.211\\upload\\COI Register and MIS\\");
		String[] n = directory.list();
	File file1 = null;
	int flag = 0;
  		for (String string : n) {
			if (string.contains("COI Base File")) {
				file1 = new File(directory, string);

			if (file1.exists()) {
				try {

					registerRepo.uplRegisterBasefile(string);
						flag = 1;

				} catch (Exception e) {
					e.printStackTrace();
					flag = 0;
				}
			}
		}

	}
	return flag;
	}

	public int uplEpmCallLogFile() {	
		File directory = new File("\\\\192.168.6.211\\upload\\COI Register and MIS\\");
		String[] n = directory.list();
	File file1 = null;
	int flag = 0;
  		for (String string : n) {
			if (string.contains("EPM CALL LOG File")) {
				file1 = new File(directory, string);

			if (file1.exists()) {
				try {

					registerRepo.uplEpmCallLogFile(string);
						flag = 1;

				} catch (Exception e) {
					e.printStackTrace();
					flag = 0;
				}
			}
		}

	}
	return flag;
	}

	public int uplSamplingStatusConso() {	
		File directory = new File("\\\\192.168.6.211\\upload\\COI Register and MIS\\");
		String[] n = directory.list();
	File file1 = null;
	int flag = 0;
  		for (String string : n) {
			if (string.contains("Sampling Status Conso")) {
				file1 = new File(directory, string);

			if (file1.exists()) {
				try {

					registerRepo.uplSamplingStatusConso(string);
						flag = 1;

				} catch (Exception e) {
					e.printStackTrace();
					flag = 0;
				}
			}
		}

	}
	return flag;
	}

	public int RegisterTOF() {	
		File directory = new File("\\\\192.168.6.211\\upload\\COI Register and MIS\\");
		String[] n = directory.list();
	File file1 = null;
	int flag = 0;
  		for (String string : n) {
			if (string.contains("TOF")) {
				file1 = new File(directory, string);

			if (file1.exists()) {
				try {

					registerRepo.uplRegisterTOF(string);
						flag = 1;

				} catch (Exception e) {
					e.printStackTrace();
					flag = 0;
				}
			}
		}

	}
	return flag;
	}

	public int RegisterMIS() {	
		File directory = new File("\\\\192.168.6.211\\upload\\COI Register and MIS\\");
		String[] n = directory.list();
	File file1 = null;
	int flag = 0;
  		for (String string : n) {
			if (string.contains("RegisterMIS")) {
				file1 = new File(directory, string);

			if (file1.exists()) {
				try {

					registerRepo.uplRegisterMIS(string);
						flag = 1;

				} catch (Exception e) {
					e.printStackTrace();
					flag = 0;
				}
			}
		}

	}
	return flag;
	}

	 

}

