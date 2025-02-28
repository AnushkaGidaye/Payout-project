package com.prodata.Payoutprocess.UploadSP;

import java.io.File;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Service;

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
		
		int flag=0;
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
//		File directory = new File("C:\\ChequeAutomation\\");
		File directory = new File("//192.168.6.211/upload/Payout Upload/");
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
//		File directory = new File("C:\\ChequeAutomation\\");
        File directory = new File("//192.168.6.211/upload/Payout Upload/");
		String[] n = directory.list();

		File file = null;
		for (String string : n) {
			if (string.contains("DisbursalSpoolFile")) {
				file = new File(directory, string);
				if (file.exists()) {
					try {
						boolean f = upldrepo.uplDisSpoolfile(string);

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
	
	
	
	public int uplDisTotSpool() {

		int flag = 0;
//		File directory = new File("C:\\ChequeAutomation\\");
        File directory = new File("//192.168.6.211/upload/Payout Upload/");
		String[] n = directory.list();

		File file = null;
		for (String string : n) {
			if (string.contains("DisbursalTotFile")) {
				file = new File(directory, string);
				if (file.exists()) {
					try {
						boolean f = upldrepo.uplDisTotfile(string);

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
	
	
	
}