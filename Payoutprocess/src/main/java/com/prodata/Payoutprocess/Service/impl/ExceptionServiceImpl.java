package com.prodata.Payoutprocess.Service.impl;

import java.io.File;
import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Service;

import com.prodata.Payoutprocess.repo.ExceptionRepo;

    


@Service
public class ExceptionServiceImpl {
    
	@Autowired
	ExceptionRepo exceptionRepo;
	
	@Autowired
	JdbcTemplate jdbcTemplate;
	
	public String UploadDisbursalSpool() {
		Date date = Calendar.getInstance().getTime();
		DateFormat formatter = new SimpleDateFormat("dd-MM-yyyy");
		String today = formatter.format(date);

		File directory = new File("//192.168.6.211/Upload/Exception automation file/input"); // path thevycha

		String[] n = directory.list();
		File file = null;

		String str = "";
		for (String string : n) {
			if (string.contains("DisbursalSpoolCases") && string.contains(today)) { // file name thevycha jo file
																					// manager

			//	jdbcTemplate.update("truncate table [payout].[dbo].[disbursalspoolcases]");
				file = new File(directory, string);
				if (file.exists()) {
					try {

						exceptionRepo.uploadDisbursalSpool(string);
						int count = jdbcTemplate.queryForObject( // query object khutli pn query lihnyasth
								"select count(*) from [payout].[dbo].[disbursalspoolcases]", Integer.class);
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
				System.out.println("Inside else if");
				str = "wrong";
			}
		}
		// ha controller la return hoto
		return str;
	}
	public String Uploaddisbursaltotfile() {
		Date date = Calendar.getInstance().getTime();
		DateFormat formatter = new SimpleDateFormat("dd-MM-yyyy");
		String today = formatter.format(date);

		File directory = new File("//192.168.6.211/Upload/Exception automation file/input/");

		String[] n = directory.list();
		File file = null;
		String str = "";

		for (String string : n) {
			if (string.contains("Disbursal Cordys TOT") && string.contains(today)) {

				jdbcTemplate.update("truncate table [payout].[dbo].[Disbursal_TOTFile]");

				file = new File(directory, string);

				if (file.exists()) {
					try {

						exceptionRepo.upldisbursaltotfile(string);
						int count = jdbcTemplate.queryForObject(
								"select count(*) from  [payout].[dbo].[Disbursal_TOTFile]", Integer.class);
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
	
	public String uplBulkExptCasefile() {
		Date date = Calendar.getInstance().getTime();
		DateFormat formatter = new SimpleDateFormat("dd-MM-yyyy");
		String today = formatter.format(date);

		File directory = new File("//192.168.6.211/Upload/Exception automation file/input/");

		String[] n = directory.list();
		File file = null;
		String str = "";

		for (String string : n) {
			if (string.contains("BulkSingleExptProcessingPoolCases") && string.contains(today)) {

			//	jdbcTemplate.update("truncate table [Disbursal].[dbo].[Disbursal_TOTFile]");

				file = new File(directory, string);

				if (file.exists()) {
					try {

						exceptionRepo.uplBulkExptProcessPoolCase(string);
						int count = jdbcTemplate.queryForObject(
								"select count(*) from  [payout].[dbo].[Bulk_Single_EXCP_Cases]", Integer.class);
						if (count > 0) {
							File fileRename = new File(directory, string.replace(today, "Uploaded"));
							file.renameTo(fileRename);
							str = "sucessBulkSingle";
						}

					} catch (Exception e) {
						e.printStackTrace();
					}
				}
			} else if (string.contains("BulkSingleExptProcessingPoolCases") && string.contains("Uploaded")) {
				str = "wrong";
			}
		}
		return str;
	}

	public String uplExceptionQueryfile() {
		Date date = Calendar.getInstance().getTime();
		DateFormat formatter = new SimpleDateFormat("dd-MM-yyyy");
		String today = formatter.format(date);

		File directory = new File("//192.168.6.211/Upload/Exception automation file/input/");

		String[] n = directory.list();
		File file = null;
		String str = "";

		for (String string : n) {
			if (string.contains("Exception Query") && string.contains(today)) {

			jdbcTemplate.update("truncate table [payout].[dbo].[Exception_Query]");
			jdbcTemplate.update("truncate table [payout].[dbo].[Exception_Query_LPPS]");
			jdbcTemplate.update("truncate table [payout].[dbo].[Exception_Query_LPS]");
			jdbcTemplate.update("truncate table [payout].[dbo].[Exception_Query_LPMU]");
			jdbcTemplate.update("truncate table [payout].[dbo].[Exception_Query_Loan]");
			jdbcTemplate.update("truncate table [payout].[dbo].[Exception_Query_TDSCases]");
            jdbcTemplate.update("truncate table [payout].[dbo].[Exception_Query_LCAP]");
            jdbcTemplate.update("truncate table [payout].[dbo].[Exception_Query_LEBR]");


				file = new File(directory, string);

				if (file.exists()) {
					try {

						exceptionRepo.uplExceptionQuery(string);
						int count = jdbcTemplate.queryForObject(
								"select count(*) from  [payout].[dbo].[Exception_Query]", Integer.class);
						if (count > 0) {
							File fileRename = new File(directory, string.replace(today, "Uploaded"));
							file.renameTo(fileRename);
							str = "sucessExceptionQuery";
						}

					} catch (Exception e) {
						e.printStackTrace();
					}
				}
				break;
			} else if (string.contains("Exception Query") && string.contains("Uploaded")) {
				str = "wrong";
			}
			continue;
		}
		return str;
	}


	public String uplMedicalTriggerCasesfile() {
		Date date = Calendar.getInstance().getTime();
		DateFormat formatter = new SimpleDateFormat("dd-MM-yyyy");
		String today = formatter.format(date);

		File directory = new File("//192.168.6.211/Upload/Exception automation file/input");

		String[] n = directory.list();
		File file = null;
		String str = "";

		for (String string : n) {
			if (string.contains("Medical Trigger Cases") && string.contains(today)) {

				jdbcTemplate.update("truncate table [payout].[dbo].[Medical_Trigger]");

				file = new File(directory, string);

				if (file.exists()) {
					try {

						exceptionRepo.uplMedicalTriggerCases(string);
						int count = jdbcTemplate.queryForObject(
								"select count(*) from  [payout].[dbo].[Medical_Trigger_Cases]", Integer.class);
						if (count > 0) {
							File fileRename = new File(directory, string.replace(today, "Uploaded"));
							file.renameTo(fileRename);
							str = "sucessMedicalTrigger";
						}

					} catch (Exception e) {
						e.printStackTrace();
					}
				}
			} else if (string.contains("Medical Trigger Cases") && string.contains("Uploaded")) {
				str = "wrong";
			}
		}
		return str;
	}


	
	public String uplPayoutCollectionPromptfile() {
		Date date = Calendar.getInstance().getTime();
		DateFormat formatter = new SimpleDateFormat("dd-MM-yyyy");
		String today = formatter.format(date);

		File directory = new File("//192.168.6.211/Upload/Exception automation file/input");

		String[] n = directory.list();
		File file = null;
		String str = "";

		for (String string : n) {
			if (string.contains("Payout Collection Prompt") && string.contains(today)) {

			jdbcTemplate.update("truncate table  [payout].[dbo].[Payout_Collection_Prompt]");

				file = new File(directory, string);

				if (file.exists()) {
					try {

						exceptionRepo.uplPayoutCollectionPrompt(string);
						int count = jdbcTemplate.queryForObject(
								"select count(*)  FROM [payout].[dbo].[Payout_Collection_Prompt]", Integer.class);
						if (count > 0) {
							File fileRename = new File(directory, string.replace(today, "Uploaded"));
							file.renameTo(fileRename);
							str = "sucessPayoutCollection";
						}

					} catch (Exception e) {
						e.printStackTrace();
					}
				}
			} else if (string.contains("Payout Collection Prompt") && string.contains("Uploaded")) {
				str = "wrong";
			}
		}
		return str;
	}
  
	



	
	public String uploadNatureofRefundfile() {
		Date date = Calendar.getInstance().getTime();
		DateFormat formatter = new SimpleDateFormat("dd-MM-yyyy");
		String today = formatter.format(date);

		File directory = new File("//192.168.6.211/Upload/Exception automation file/input");

		String[] n = directory.list();
		File file = null;
		String str = "";

		for (String string : n) {
			if (string.contains("Nature of Refund") && string.contains(today)) {

				jdbcTemplate.update("truncate table [payout].[dbo].[Nature_OF_Refund]");

				file = new File(directory, string);

				if (file.exists()) {
					try {

						exceptionRepo.uploadNatureofRefund(string);
						int count = jdbcTemplate.queryForObject(
								"select count(*) from [payout].[dbo].[Nature_OF_Refund]", Integer.class);
						if (count > 0) {
							File fileRename = new File(directory, string.replace(today, "Uploaded"));
							file.renameTo(fileRename);
							str = "sucessNatureofRefund";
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
	public String uplBoPayTypefile() {
		Date date = Calendar.getInstance().getTime();
		DateFormat formatter = new SimpleDateFormat("dd-MM-yyyy");
		String today = formatter.format(date);

		File directory = new File("//192.168.6.211/Upload/Exception automation file/input");

		String[] n = directory.list();
		File file = null;
		String str = "";

		for (String string : n) {
			if (string.contains("BO PAY TYPE") && string.contains(today)) {

				jdbcTemplate.update("truncate table [payout].[dbo].[BO_PAY_TYPE]");

				file = new File(directory, string);

				if (file.exists()) {
					try {

						exceptionRepo.uplBoPayType(string);
						int count = jdbcTemplate.queryForObject(
								"select count(*) from [payout].[dbo].[BO_PAY_TYPE]", Integer.class);
						if (count > 0) {
							File fileRename = new File(directory, string.replace(today, "Uploaded"));
							file.renameTo(fileRename);
							str = "sucessbopaytype";
						}

					} catch (Exception e) {
						e.printStackTrace();
					}
				}
			} else if (string.contains("BO PAY TYPE") && string.contains("Uploaded")) {
				str = "wrong";
			}
		}
		return str;
	}
	
	
	public String uploadConfirmationOkfile() {
		Date date = Calendar.getInstance().getTime();
		DateFormat formatter = new SimpleDateFormat("dd-MM-yyyy");
		String today = formatter.format(date);

		File directory = new File("//192.168.6.211/Upload/Exception automation file/input");

		String[] n = directory.list();
		File file = null;
		String str = "";

		for (String string : n) {
			if (string.contains("CONFIRMATION OK") && string.contains(today)) {

				jdbcTemplate.update("truncate table  [payout].[dbo].[CONFIRMATION_OK]");

				file = new File(directory, string);

				if (file.exists()) {
					try {

						exceptionRepo.uploadConfirmationOk(string);
						int count = jdbcTemplate.queryForObject(
								"select count(*) from [payout].[dbo].[CONFIRMATION_OK]", Integer.class);
						if (count > 0) {
							File fileRename = new File(directory, string.replace(today, "Uploaded"));
							file.renameTo(fileRename);
							str = "sucessconfirmationok";
						}

					} catch (Exception e) {
						e.printStackTrace();
					}
				}
			} else if (string.contains("CONFIRMATION OK") && string.contains("Uploaded")) {
				str = "wrong";
			}
		}
		return str;
	}
  
	
	public String uploadPolicyStatusfile() {
		Date date = Calendar.getInstance().getTime();
		DateFormat formatter = new SimpleDateFormat("dd-MM-yyyy");
		String today = formatter.format(date);

		File directory = new File("//192.168.6.211/Upload/Exception automation file/input");

		String[] n = directory.list();
		File file = null;
		String str = "";

		for (String string : n) {
			if (string.contains("Policy Status") && string.contains(today)) {

				jdbcTemplate.update("truncate table [payout].[dbo].[Policy_status]");

				file = new File(directory, string);

				if (file.exists()) {
					try {

						exceptionRepo.uploadPolicyStatus(string);
						int count = jdbcTemplate.queryForObject(
								"select count(*) from [payout].[dbo].[Policy_status]", Integer.class);
						if (count > 0) {
							File fileRename = new File(directory, string.replace(today, "Uploaded"));
							file.renameTo(fileRename);
							str = "sucessPolicystatus";
						}

					} catch (Exception e) {
						e.printStackTrace();
					}
				}
			} else if (string.contains("Policy Status") && string.contains("Uploaded")) {
				str = "wrong";
			}
		}
		return str;
	}
  

	public String uploadExceptionMasterCheckListfile() {
		Date date = Calendar.getInstance().getTime();
		DateFormat formatter = new SimpleDateFormat("dd-MM-yyyy");
		String today = formatter.format(date);

		File directory = new File("//192.168.6.211/Upload/Exception automation file/input");

		String[] n = directory.list();
		File file = null;
		String str = "";

		for (String string : n) {
			if (string.contains("Exception Master Check List") && string.contains(today)) {

				jdbcTemplate.update("truncate table [payout].[dbo].[Excep_Master_Check_List]");

				file = new File(directory, string);

				if (file.exists()) {
					try {

						exceptionRepo.uploadExceptionMasterCheckList(string);
						int count = jdbcTemplate.queryForObject(
								"select count(*) from [payout].[dbo].[Excep_Master_Check_List]", Integer.class);
						if (count > 0) {
							File fileRename = new File(directory, string.replace(today, "Uploaded"));
							file.renameTo(fileRename);
							str = "sucessExceptionCheckList";
						}

					} catch (Exception e) {
						e.printStackTrace();
					}
				}
			} else if (string.contains("Exception Master Check List") && string.contains("Uploaded")) {
				str = "wrong";
			}
		}
		return str;
	}
  
	public String UploadExceptionDiscrepancyReport(String username) {
		Date date = Calendar.getInstance().getTime();
		DateFormat formatter = new SimpleDateFormat("dd-MM-yyyy");
		String today = formatter.format(date);

		File directory = new File("//192.168.6.211/Upload/Exception automation file/Discrepancy"); // path thevycha

		String[] n = directory.list();
		File file = null;

		String str = "";
		for (String string : n) {
			if (string.contains("Exception Discrepancy Report PRODATA") && string.contains(today)) { // file name thevycha jo file
																					// manager

				file = new File(directory, string);
				if (file.exists()) {
					try {

						exceptionRepo.uploadExceptionDiscrepancyReport(string, username);
						int count = jdbcTemplate.queryForObject( // query object khutli pn query lihnyasth
								"select count(*) from [payout].[dbo].[Exception_Discrepancy_Report_PRODATA]", Integer.class);
						if (count > 0) {
							File fileRename = new File(directory, string.replace(today, "_Uploaded"));
							file.renameTo(fileRename);
							str = "sucess_ExceptionDiscrepancy";
						}

					} catch (Exception e) {
						e.printStackTrace();

					}

				}

			} else if (string.contains("Exception Discrepancy Report PRODATA") && string.contains("Uploaded")) {
				System.out.println("Inside else if");
				str = "wrong";
			}
		}
		// ha controller la return hoto
		return str;
	}
	public String  ExceptionMailAction(String username) {
		Date date = Calendar.getInstance().getTime();
		DateFormat formatter = new SimpleDateFormat("dd-MM-yyyy");
		String today = formatter.format(date);

		File directory = new File("//192.168.6.211/Upload/Exception automation file/Discrepancy"); // path thevycha

		String[] n = directory.list();
		File file = null;

		String str = "";
		for (String string : n) {
			if (string.contains("Exception Mail Action File") && string.contains(today)) { // file name thevycha jo file
																					// manager

			//	jdbcTemplate.update("truncate table [payout].[dbo].[Exception_Mail_Action_File]");
				file = new File(directory, string);
				if (file.exists()) {
					try {

						exceptionRepo.uploadExceptionMailActionFile(string, username);
						int count = jdbcTemplate.queryForObject( // query object khutli pn query lihnyasth
								"select count(*) from [payout].[dbo].[Exception_Mail_Action_File]", Integer.class);
						if (count > 0) {
							File fileRename = new File(directory, string.replace(today, "_Uploaded"));
							file.renameTo(fileRename);
							str = "sucess_ExceptionMail";
						}

					} catch (Exception e) {
						e.printStackTrace();

					}

				}

			} else if (string.contains("Exception Mail Action File") && string.contains("Uploaded")) {
				System.out.println("Inside else if");
				str = "wrong";
			}
		}
		// ha controller la return hoto
		return str;
	}
	public String MailRequestReversalPRN(String username) {
		Date date = Calendar.getInstance().getTime();
		DateFormat formatter = new SimpleDateFormat("dd-MM-yyyy");
		String today = formatter.format(date);

		File directory = new File("//192.168.6.211/Upload/Exception automation file/Discrepancy"); // path thevycha

		String[] n = directory.list();
		File file = null;

		String str = "";
		for (String string : n) {
			if (string.contains("Mail Request Reversal PRN File") && string.contains(today)) { // file name thevycha jo file
																					// manager

		//		jdbcTemplate.update("truncate table [payout].[dbo].[Mail_Request_Reversal_PRN]");
				file = new File(directory, string);
				if (file.exists()) {
					try {

						exceptionRepo.uploadMailRequestReversalPRNFile(string, string);
						int count = jdbcTemplate.queryForObject( // query object khutli pn query lihnyasth
								"select count(*) from [payout].[dbo].[Mail_Request_Reversal_PRN]", Integer.class);
						if (count > 0) {
							File fileRename = new File(directory, string.replace(today, "_Uploaded"));
							file.renameTo(fileRename);
							str = "sucess_MailRequestReversal";
						}

					} catch (Exception e) {
						e.printStackTrace();

					}

				}

			} else if (string.contains("Mail Request Reversal PRN File") && string.contains("Uploaded")) {
				System.out.println("Inside else if");
				str = "wrong";
			}
		}
		return str;
	}
	
    
	public String UploadTotElectronic() {
		Date date = Calendar.getInstance().getTime();
		DateFormat formatter = new SimpleDateFormat("dd-MM-yyyy");
		String today = formatter.format(date);

		File directory = new File("//192.168.6.211/Upload/Exception automation file/Assignee & MWPA input"); 

		String[] n = directory.list();
		File file = null;

		String str = "";
		for (String string : n) {
			if (string.contains("TOT Electronic") && string.contains(today)) { 
				
			//	jdbcTemplate.update("truncate table [payout].[dbo].[tbl_TotElectronic]");
				file = new File(directory, string);
				if (file.exists()) {
					try {

						exceptionRepo.uploadTOTElectronicFile(string);
						int count = jdbcTemplate.queryForObject( // query object khutli pn query lihnyasth
								"select count(*) from [payout].[dbo].[tbl_TotElectronic]", Integer.class);
						if (count > 0) {
							File fileRename = new File(directory, string.replace(today, "_Uploaded"));
							file.renameTo(fileRename);
							str = "TOTElectronicsucess";
						}

					} catch (Exception e) {
						e.printStackTrace();

					}

				}

			} else if (string.contains("TOT Electronic") && string.contains("Uploaded")) {
				System.out.println("Inside else if");
				str = "wrong";
			}
		}
		return str;
	}

	
	public String UploadAssigneeBO() {
		Date date = Calendar.getInstance().getTime();
		DateFormat formatter = new SimpleDateFormat("dd-MM-yyyy");
		String today = formatter.format(date);

		File directory = new File("//192.168.6.211/Upload/Exception automation file/Assignee & MWPA input"); 

		String[] n = directory.list();
		File file = null;

		String str = "";
		for (String string : n) {
			if (string.contains("Assignee BO") && string.contains(today)) { 
				
				System.out.println("Assignee BO file");
			//	jdbcTemplate.update("truncate table [payout].[dbo].[tbl_BoAssignee]");
				file = new File(directory, string);
				if (file.exists()) {
					try {

						exceptionRepo.uploadAssigneeBoFile(string);
						int count = jdbcTemplate.queryForObject( 
								"select count(*) from [payout].[dbo].[tbl_BoAssignee]", Integer.class);
						if (count > 0) {
							File fileRename = new File(directory, string.replace(today, "_Uploaded"));
							file.renameTo(fileRename);
							str = "AssigneeBOsucess";
						}

					} catch (Exception e) {
						e.printStackTrace();

					}

				}

			} else if (string.contains("Assignee BO") && string.contains("Uploaded")) {
				System.out.println("Inside else if");
				str = "wrong";
			}
		}
		return str;
	}


	public String UploadFinopsPayoutClosureMIS() {
		Date date = Calendar.getInstance().getTime();
		DateFormat formatter = new SimpleDateFormat("dd-MM-yyyy");
		String today = formatter.format(date);

		File directory = new File("//192.168.6.211/Upload/Exception automation file/Assignee & MWPA input"); 

		String[] n = directory.list();
		File file = null;

		String str = "";
		for (String string : n) {
			if (string.contains("Finops Payout Closure MIS") && string.contains(today)) { 
				
			//	jdbcTemplate.update("truncate table [payout].[dbo].[tbl_FinopsPayoutClosureMIS] ");
				file = new File(directory, string);
				if (file.exists()) {
					try {

						exceptionRepo.uploadFinopsPayoutClosureMISFile(string);
						int count = jdbcTemplate.queryForObject( 
								"select count(*) from [payout].[dbo].[tbl_FinopsPayoutClosureMIS] ", Integer.class);
						if (count > 0) {
							File fileRename = new File(directory, string.replace(today, "_Uploaded"));
							file.renameTo(fileRename);
							str = "Finopssucess";
						}

					} catch (Exception e) {
						e.printStackTrace();

					}

				}

			} else if (string.contains("Finops Payout Closure MIS") && string.contains("Uploaded")) {
				System.out.println("Inside else if");
				str = "wrong";
			}
		}
		return str;
	}

	public String UploadNeedToCheckDE() {
		Date date = Calendar.getInstance().getTime();
		DateFormat formatter = new SimpleDateFormat("dd-MM-yyyy");
		String today = formatter.format(date);

		File directory = new File("//192.168.6.211/Upload/Exception automation file/Assignee & MWPA input"); 

		String[] n = directory.list();
		File file = null;

		String str = "";
		for (String string : n) {
			if (string.contains("Need To Check DE") && string.contains(today)) { 
				
			//	jdbcTemplate.update("truncate table [payout].[dbo].[TBL_NeedCheckDE]");
				file = new File(directory, string);
				if (file.exists()) {
					try {

						exceptionRepo.uploadNeedCheckDEFile(string);
						int count = jdbcTemplate.queryForObject( 
								"select count(*) from [payout].[dbo].[TBL_NeedCheckDE]", Integer.class);
						if (count > 0) {
							File fileRename = new File(directory, string.replace(today, "_Uploaded"));
							file.renameTo(fileRename);
							str = "NeedToChecksucess";
						}

					} catch (Exception e) {
						e.printStackTrace();

					}

				}

			} else if (string.contains("Need To Check DE") && string.contains("Uploaded")) {
				str = "wrong";
			}
		}
		return str;
	}
	
	
	public String UploadCordysVendor() {
		Date date = Calendar.getInstance().getTime();
		DateFormat formatter = new SimpleDateFormat("dd-MM-yyyy");
		String today = formatter.format(date);

		File directory = new File("//192.168.6.211/Upload/Exception automation file/Assignee & MWPA input"); 

		String[] n = directory.list();
		File file = null;

		String str = "";
		for (String string : n) {
			if (string.contains("CordysVendor") && string.contains(today)) { 
				
			//	jdbcTemplate.update("truncate table [payout].[dbo].[CordysVendor]");
				file = new File(directory, string);
				if (file.exists()) {
					try {

						exceptionRepo.uploadCordysVendorFile(string);
						int count = jdbcTemplate.queryForObject( 
								"select count(*) from [payout].[dbo].[CordysVendor]", Integer.class);
						if (count > 0) {
							File fileRename = new File(directory, string.replace(today, "_Uploaded"));
							file.renameTo(fileRename);
							str = "CordysVendorsucess";
						}

					} catch (Exception e) {
						e.printStackTrace();

					}

				}

			} else if (string.contains("CordysVendor") && string.contains("Uploaded")) {
				System.out.println("Inside else if");
				str = "wrong";
			}
		}
		return str;
	}

}
