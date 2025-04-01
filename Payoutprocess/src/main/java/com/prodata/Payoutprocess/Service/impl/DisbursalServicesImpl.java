package com.prodata.Payoutprocess.Service.impl;

import java.io.File;
import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Service;

import com.prodata.Payoutprocess.repo.DisbursalRepo;


@Service
public class DisbursalServicesImpl {

	@Autowired
	DisbursalRepo disbursalRepo;

	@Autowired
	JdbcTemplate jdbcTemplate;

	public String UploadDisbursalSpool() {
		Date date = Calendar.getInstance().getTime();
		DateFormat formatter = new SimpleDateFormat("dd-MM-yyyy");
		String today = formatter.format(date);

		File directory = new File("//192.168.6.211/upload/Web Reversal/ElectronicDisbursal/Input/"); // path thevycha

		String[] n = directory.list();
		File file = null;

		String str = "";
		for (String string : n) {
			if (string.contains("DisbursalSpoolCases") && string.contains(today)) { // file name thevycha jo file
																					// manager

			//	jdbcTemplate.update("truncate table  [payout].[dbo]..[disbursalspoolcases]");
				file = new File(directory, string);
				if (file.exists()) {
					try {

						disbursalRepo.uploadDisbursalSpool(string);
						int count = jdbcTemplate.queryForObject( // query object khutli pn query lihnyasth
								"select count(*) from  [payout].[dbo].[tbl_disbursalspoolcases]", Integer.class);
						if (count > 0) {
							File fileRename = new File(directory, string.replace(today, "_Uploaded"));
							file.renameTo(fileRename);
							str = "sucess_disbursalspool";
						}

					} catch (Exception e) {
						e.printStackTrace();

					}

				}

			} else if (string.contains("DisbursalSpoolCases") && string.contains("Uploaded")) {
				//System.out.println("Inside else if");
				str = "wrong";
			}
		}
		// ha controller la return hoto
		return str;
	}

	public String uploaddisbursaltotfile(String username) {
		Date date = Calendar.getInstance().getTime();
		DateFormat formatter = new SimpleDateFormat("dd-MM-yyyy");
		String today = formatter.format(date);

	File directory = new File("//192.168.6.211/upload/Web Reversal/ElectronicDisbursal/Input/");

		String[] n = directory.list();
		File file = null;
		String str = "";

		for (String string : n) {
			if (string.contains("Disbursal Cordys Tot") && string.contains(today)) {

				// jdbcTemplate.update("truncate table  [payout].[dbo].[Disbursal_TOTFile]");

				file = new File(directory, string);

				if (file.exists()) {
					try {

						disbursalRepo.upldisbursaltotfile(string, username);
						int count = jdbcTemplate.queryForObject(
								"select count(*) from  [payout].[dbo].[tbl_Disbursal_TOTFile]", Integer.class);
						if (count > 0) {
							File fileRename = new File(directory, string.replace(today, "Uploaded"));
							file.renameTo(fileRename);
							str = "sucessDisbursalTot";
						}

					} catch (Exception e) {
						e.printStackTrace();
					}
				}
			} else if (string.contains("Disbursal Cordys TOT") && string.contains("Uploaded")) {
				str = "wrong";
			}
		}
		return str;
	}

	public String uploadbankrejectioncasesreconfile() {
		Date date = Calendar.getInstance().getTime();
		DateFormat formatter = new SimpleDateFormat("dd-MM-yyyy");
		String today = formatter.format(date);

		File directory = new File("//192.168.6.211/upload/Web Reversal/ElectronicDisbursal/Input/");

		String[] n = directory.list();
		File file = null;

		String str = "";

		for (String string : n) {
			if (string.contains("Bank Rejection Cases-Recon") && string.contains(today)) {
				jdbcTemplate.update("truncate table  [payout].[dbo].[tbl_Bank_Rejection]");

				file = new File(directory, string);

				if (file.exists()) {
					try {

						disbursalRepo.uplBankRejectionFile(string);
						int count = jdbcTemplate.queryForObject(
								"select count(*) from [payout].[dbo].[tbl_Bank_Rejection]", Integer.class);
						if (count > 0) {
							File fileRename = new File(directory, string.replace(today, "Uploaded"));
							file.renameTo(fileRename);
							str = "sucessBankRejectionCasesRecon";
						}

					} catch (Exception e) {
						e.printStackTrace();
					}
				}
			} else if (string.contains("Bank Rejection Cases-Recon") && string.contains("Uploaded")) {
				str = "wrong";
			}

		}

		return str;
	}

	public String uploadcancellationfile() {
		Date date = Calendar.getInstance().getTime();
		DateFormat formatter = new SimpleDateFormat("dd-MM-yyyy");
		String today = formatter.format(date);

		File directory = new File("//192.168.6.211/upload/Web Reversal/ElectronicDisbursal/Input/");

		String[] n = directory.list();
		File file = null;

		String str = "";

		for (String string : n) {
			if (string.contains("Cancellation Download") && string.contains(today)) {
				jdbcTemplate.update("truncate table  [payout].[dbo].[tbl_Cancellation]");

				file = new File(directory, string);
				//System.out.println("cancellation file");
				if (file.exists()) {
					try {

						disbursalRepo.uplCancellationFile(string);
						int count = jdbcTemplate.queryForObject("select count(*) from  [payout].[dbo].[tbl_Cancellation]",
								Integer.class);
						//System.out.println("cancellation in");
						if (count > 0) {
							File fileRename = new File(directory, string.replace(today, "_Uploaded"));
							file.renameTo(fileRename);
							//System.out.println("can");
							str = "sucessCancellationFile";
							//System.out.println("success");

						}
					} catch (Exception e) {
						e.printStackTrace();
					}
				}
			} else if (string.contains("Cancellation Download") && string.contains("Uploaded")) {

				//System.out.println("Inside else if");
				str = "wrong";
			}

		}
		return str;
	}

	public String uploadinstrumentalissuedreportfile() {
		Date date = Calendar.getInstance().getTime();
		DateFormat formatter = new SimpleDateFormat("dd-MM-yyyy");
		String today = formatter.format(date);

//		File directory = new File("//192.168.6.211/upload/Web Reversal/ElectronicDisbursal/Input/");

		File directory = new File("C://ElectronicDisbursal/");

		String[] n = directory.list();
		File file = null;
		String str = "";

		for (String string : n) {
			if (string.contains("Instrument Issued Report") && string.contains(today)) {
				jdbcTemplate.update("truncate table [payout].[dbo].[tbl_Instrument_Report]");

				file = new File(directory, string);

				if (file.exists()) {
					try {

						disbursalRepo.uplInstrumentalIssuedReportFile(string);
						int count = jdbcTemplate.queryForObject(
								"select count(*) from [payout].[dbo].[tbl_Instrument_Report]", Integer.class);
						if (count > 0) {
							File fileRename = new File(directory, string.replace(today, "_Uploaded"));
							file.renameTo(fileRename);
							str = "sucessInstrumentalIssuedReportFile";
						}
					} catch (Exception e) {
						e.printStackTrace();
					}
				}
			} else if (string.contains("Instrument Issued Report") && string.contains("Uploaded")) {
				str = "wrong";
			}
		}

		return str;
	}

	public String uploadExcelNotepadfile() {
		Date date = Calendar.getInstance().getTime();
		DateFormat formatter = new SimpleDateFormat("dd-MM-yyyy");
		String today = formatter.format(date);

		File directory = new File("//192.168.6.211/upload/Web Reversal/ElectronicDisbursal/Input/");

		String[] n = directory.list();
		File file = null;

		String str = "";

		for (String string : n) {
			if (string.contains("Excel Notepad") && string.contains(today)) {
				jdbcTemplate.update("truncate table [payout].[dbo].[tbl_NOTEPAD]");

				file = new File(directory, string);

				if (file.exists()) {
					try {

						disbursalRepo.uplExcelNotepadFile(string);
						int count = jdbcTemplate.queryForObject("select count(*) from [payout].[dbo].[tbl_NOTEPAD]",
								Integer.class);
						if (count > 0) {
							File fileRename = new File(directory, string.replace(today, "_Uploaded"));
							file.renameTo(fileRename);
							str = "sucessExcelNotepad";

						}
					} catch (Exception e) {
						e.printStackTrace();
					}
				}
			} else if (string.contains("Excel Notepad") && string.contains("Uploaded")) {
				str = "wrong";
			}

		}

		return str;
	}

	public String uploadWebReversalMasterFile() {
		Date date = Calendar.getInstance().getTime();
		DateFormat formatter = new SimpleDateFormat("dd-MM-yyyy");
		String today = formatter.format(date);

		File directory = new File("//192.168.6.211/upload/Web Reversal/ElectronicDisbursal/Input/");

		String[] n = directory.list();
		File file = null;

		String str = "";

		for (String string : n) {
			if (string.contains("Web Reversal Master") && string.contains(today)) {
				jdbcTemplate.update("truncate table [payout].[dbo].[tbl_Web_Reversal_Master]");

				file = new File(directory, string);

				if (file.exists()) {
					try {

						disbursalRepo.uploadWebReversalMaster(string);
						int count = jdbcTemplate.queryForObject(
								"select count(*) from [payout].[dbo].[tbl_Web_Reversal_Master]", Integer.class);
						if (count > 0) {
							File fileRename = new File(directory, string.replace(today, "_Uploaded"));
							file.renameTo(fileRename);
							str = "sucessWebReversal";

						}
					} catch (Exception e) {
						e.printStackTrace();
					}
				}
			} else if (string.contains("Web Reversal Master") && string.contains("Uploaded")) {
				str = "wrong";
			}

		}

		return str;
	}

	public String uploadNatureofRefundFile() {
		Date date = Calendar.getInstance().getTime();
		DateFormat formatter = new SimpleDateFormat("dd-MM-yyyy");
		String today = formatter.format(date);

		File directory = new File("//192.168.6.211/upload/Web Reversal/ElectronicDisbursal/Input/");

		String[] n = directory.list();
		File file = null;

		String str = "";

		for (String string : n) {
			if (string.contains("Nature of Refund") && string.contains(today)) {
				jdbcTemplate.update("truncate table [payout].[dbo].[tbl_Nature_OF_Refund]");

				file = new File(directory, string);

				if (file.exists()) {
					try {

						disbursalRepo.uploadNatureofRefund(string);
						int count = jdbcTemplate.queryForObject(
								"select count(*) from [payout].[dbo].[tbl_Nature_OF_Refund]", Integer.class);
						if (count > 0) {
							File fileRename = new File(directory, string.replace(today, "_Uploaded"));
							file.renameTo(fileRename);
							str = "sucessNatureRefund";

						}
					} catch (Exception e) {
						e.printStackTrace();
					}
				}
			} else if (string.contains("Nature of Refund") && string.contains("Uploaded")) {
				str = "wrong";
			}

		}

		return str;
	}

}