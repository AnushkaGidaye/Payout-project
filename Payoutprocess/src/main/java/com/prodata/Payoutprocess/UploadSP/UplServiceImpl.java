package com.prodata.Payoutprocess.UploadSP;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Propagation;
import org.springframework.transaction.annotation.Transactional;

@Service
public class UplServiceImpl {

	@Autowired
	public JdbcTemplate jdbctemplate;

	@Autowired
	UploadRepo upldrepo;

	public int uplhld() {

		int flag = 0;
//		File directory = new File("C:\\ChequeAutomation\\");
		File directory = new File("//192.168.6.211/upload/Payout Upload/");
		String[] n = directory.list();

		File file = null;
		for (String string : n) {
			if (string.contains("Hold File")) {
				file = new File(directory, string);
				if (file.exists()) {
					try {
						boolean f = upldrepo.uplhldFile(string);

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

	public int uplIBankcnc() {

		int flag = 0;
//		File directory = new File("C:\\ChequeAutomation\\");
		File directory = new File("//192.168.6.211/upload/Payout Upload/");
		String[] n = directory.list();

		File file = null;
		for (String string : n) {
			if (string.contains("CNC I BANK")) {
				file = new File(directory, string);
				if (file.exists()) {
					try {
						boolean f = upldrepo.uplIBankcncfile(string);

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

	public int uplcnc() {

		int flag = 0;
//		File directory = new File("C:/ChequeAutomation/");
		File directory = new File("//192.168.6.211/upload/Payout Upload/");
		//File directory1 = new File("//Desktop/");

		String[] n = directory.list();

		File file = null;
		for (String string : n) {
			if (string.contains("CNC")) {
				file = new File(directory, string);
				if (file.exists()) {
					try {
						boolean f = upldrepo.uplcncFile(string);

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

	public int upltotElec() {

		int flag = 0;
//		File directory = new File("C:\\ChequeAutomation\\");
		File directory = new File("//192.168.6.211/upload/Payout Upload/");
		String[] n = directory.list();

		File file = null;
		for (String string : n) {
			if (string.contains("TOT Electronic")) {
				file = new File(directory, string);
				if (file.exists()) {
					try {
						boolean f = upldrepo.upltotElecFile(string);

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

	public int upltotcheq() {

		int flag = 0;
//		File directory = new File("C:\\ChequeAutomation\\");
		File directory = new File("//192.168.6.211/upload/Payout Upload/");
		String[] n = directory.list();

		File file = null;
		for (String string : n) {
			if (string.contains("Cheque TOT")) {
				file = new File(directory, string);
				if (file.exists()) {
					try {
						boolean f = upldrepo.upltotchequefile(string);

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

	public int uplDisSpool() {

		int flag = 0;
		 boolean fileFound = false;

//		File directory = new File("C:\\ChequeAutomation\\");
		File directory = new File("//192.168.6.211/upload/Payout Upload/");
		String[] n = directory.list();
		
		File file = null;
		for (String string : n) {
			if (string.contains("DisbursalSpoolFile9AM")) {
				fileFound = true;

				file = new File(directory, string);
				if (file.exists()) {
					try {
						boolean f = upldrepo.uplDisSpool9AMfile(string);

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
		 if (!fileFound) {
		        return 2;  
		    }
		return flag;
	}

	public int uplDis4PMSpool() {

		int flag = 0;
		  boolean fileFound = false;

//		File directory = new File("C:\\ChequeAutomation\\");
		File directory = new File("//192.168.6.211/upload/Payout Upload/");
		String[] n = directory.list();

		File file = null;
		for (String string : n) {
			if (string.contains("DisbursalSpoolFile4PM")) {
				fileFound = true;

				file = new File(directory, string);
				if (file.exists()) {
					try {
						boolean f = upldrepo.uplDisSpool4PMfile(string);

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
		 if (!fileFound) {
		        return 2;  
		    }
		return flag;
	}

	public int uplDis6PMSpool() {

		int flag = 0;
		  boolean fileFound = false;
//		File directory = new File("C:\\ChequeAutomation\\");
		File directory = new File("//192.168.6.211/upload/Payout Upload/");
		String[] n = directory.list();

		File file = null;
		for (String string : n) {
			if (string.contains("DisbursalSpoolFile6PM")) {
				
				fileFound = true;

				file = new File(directory, string);
				if (file.exists()) {
					try {
						boolean f = upldrepo.uplDisSpool6PMile(string);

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
		 if (!fileFound) {
		        return 2;  
		    
		 }
		return flag;
	}

	public int uplDis8PMSpool() {

		int flag = 0;
		
	    boolean fileFound = false;

//		File directory = new File("C:\\ChequeAutomation\\");
		File directory = new File("//192.168.6.211/upload/Payout Upload/");
		String[] n = directory.list();
		
		 
		File file = null;
		for (String string : n) {

			if (string.contains("DisbursalSpoolFile8PM")) {
	            
				fileFound = true;

				file = new File(directory, string);
				if (file.exists()) {
					try {
						boolean f = upldrepo.uplDisSpool8PMfile(string);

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
		
		 if (!fileFound) {
		        return 2;  
		    }
		return flag;
	}

//	public int uplDisSpool() {
//
//		int flag = 0;
//		File directory = new File("C:\\ChequeAutomation\\");
////        File directory = new File("//192.168.6.211/upload/Payout Upload/");
//		String[] n = directory.list();
//
//		File file = null;
//		for (String string : n) {
//			if (string.contains("DisbursalSpoolFile9AM")) {
//				file = new File(directory, string);
//				if (file.exists()) {
//					try {
//						boolean f = upldrepo.uplDisSpool9AMfile(string);
//
//						if (f == true) {
//
//							flag = 1;
//
//						}
//
//					}
//
//					catch (Exception e) {
//						flag = 0;
//						e.printStackTrace();
//
//					}
//				}
//			}else if (string.contains("DisbursalSpoolFile4PM")) {
//				file = new File(directory, string);
//				if (file.exists()) {
//					try {
//						boolean f = upldrepo.uplDisSpool4PMfile(string);
//
//						if (f == true) {
//
//							flag = 2;
//
//						}
//
//					}
//
//					catch (Exception e) {
//						flag = 0;
//						e.printStackTrace();
//
//					}
//				}
//			}else if (string.contains("DisbursalSpoolFile6PM")) {
//				file = new File(directory, string);
//				if (file.exists()) {
//					try {
//						boolean f = upldrepo.uplDisSpool6PMile(string);
//
//						if (f == true) {
//
//							flag = 3;
//
//						}
//
//					}
//
//					catch (Exception e) {
//						flag = 0;
//						e.printStackTrace();
//
//					}
//				}
//			}else if (string.contains("DisbursalSpoolFile8PM")) {
//				file = new File(directory, string);
//				if (file.exists()) {
//					try {
//						boolean f = upldrepo.uplDisSpool8PMfile(string);
//
//						if (f == true) {
//
//							flag = 3;
//
//						}
//
//					}
//
//					catch (Exception e) {
//						flag = 0;
//						e.printStackTrace();
//
//					}
//				}
//			}
//		}
//		return flag;
//	}
//	

//	public int uplDisTotSpool() {
//
//		int flag = 0;
////		File directory = new File("C:\\ChequeAutomation\\");
//        File directory = new File("//192.168.6.211/upload/Payout Upload/");
//		String[] n = directory.list();
//
//		File file = null;
//		for (String string : n) {
//			if (string.contains("DisbursalTotFile")) {
//				file = new File(directory, string);
//				if (file.exists()) {
//					try {
//						boolean f = upldrepo.uplDisTotfile(string);
//
//						if (f == true) {
//
//							flag = 1;
//
//						}
//
//					}
//
//					catch (Exception e) {
//						flag = 0;
//						e.printStackTrace();
//
//					}
//				}
//			}
//		}
//		return flag;
//	}

	// multiple sheet apply

	public int uplDisTotSpool() {
		int flag = 0;
		File directoryPath = new File("//192.168.6.211/upload/Payout Upload/");
		String[] files = directoryPath.list();

		if (files == null)
			return flag; // Return if no files found

		for (String fileName : files) {
			if (fileName.contains("DisbursalTotFile")) {
				File file = new File(directoryPath, fileName);
				try {
					// Read all sheet names
					List<String> sheetNames = getSheetNames(file.getAbsolutePath());
					System.out.println("Printing sheet names: " + String.join(", ", sheetNames));

					for (String sheetName : sheetNames) {
						boolean success = upldrepo.uplDisTotfile(fileName, sheetName);
						System.out.println("Printing sheet" + sheetName);
						if (success)
							flag = 1;
					}
				} catch (Exception e) {
					e.printStackTrace();
				}
			}
		}
		return flag;
	}

	public static List<String> getSheetNames(String filePath) {
		List<String> sheetNames = new ArrayList<>();
		FileInputStream fis = null;
		XSSFWorkbook workbook = null;

		try {
			fis = new FileInputStream(new File(filePath));
			workbook = new XSSFWorkbook(fis); // No need to close in older POI versions

			int sheetCount = workbook.getNumberOfSheets();
			for (int i = 0; i < sheetCount; i++) {
				sheetNames.add(workbook.getSheetName(i));
			}
		} catch (Exception e) {
			e.printStackTrace();
		} finally {
			try {
				if (fis != null)
					fis.close(); // Close only the FileInputStream
			} catch (IOException e) {
				e.printStackTrace();
			}
		}
		return sheetNames;
	}

	public int uplcncSPC() {

		int flag = 0;
//		File directory = new File("C:\\ChequeAutomation\\");
		File directory = new File("//192.168.6.211/upload/Payout Upload/");
		String[] n = directory.list();

		File file = null;
		for (String string : n) {
			if (string.contains("SPC_File")) {
				file = new File(directory, string);
				if (file.exists()) {
					try {
						boolean f = upldrepo.uplcncSPCFile(string);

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

	public int uplReconBase() {

		int flag = 0;
//		File directory = new File("C:\\ChequeAutomation\\");
		File directory = new File("//192.168.6.211/upload/Payout Upload/");
		String[] n = directory.list();

		File file = null;
		for (String string : n) {
			if (string.contains("Base file")) {
				file = new File(directory, string);
				if (file.exists()) {
					try {
						boolean f = upldrepo.uplReconBasefile(string);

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

//	@Transactional(propagation = Propagation.REQUIRES_NEW)
    public void insertSpoolData(String tableName, String spoolDate, String spool) {

//		String sql = "INSERT INTO " + tableName + " (SpoolDate, Spool) VALUES (CAST(? AS DATE), ?)";
		
//		Jdbctemplate.update("update [payout].[dbo].[tbl_disbursalspool8PM] set upl_name = '" + userName + "'");

		
		jdbctemplate.update(
				"UPDATE payout.dbo." + tableName + " SET Spooldate ='" + spoolDate + "',Spool='" + spool + "'");


//		jdbctemplate.update(sql, spoolDate, spool);
		
//		System.out.println("Inserted rows = " + spoolDate);
//		System.out.println("Inserted rows = " + spool);
	}

}