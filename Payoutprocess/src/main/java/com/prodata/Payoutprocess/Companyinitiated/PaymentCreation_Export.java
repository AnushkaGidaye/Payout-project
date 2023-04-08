package com.prodata.Payoutprocess.Companyinitiated;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.List;
import java.util.zip.ZipEntry;
import java.util.zip.ZipOutputStream;

import javax.servlet.http.HttpSession;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.io.InputStreamResource;
import org.springframework.http.HttpHeaders;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import com.prodata.Payoutprocess.Service.BaseFileExportService;
import com.prodata.Payoutprocess.Service.ExportProcessor;

@Service
public class PaymentCreation_Export implements ExportProcessor {

	@Autowired
	BaseFileExportService companyinitiateexportservice;

	List<String> filesListInDir = new ArrayList<String>();

	@Override
	public ResponseEntity<InputStreamResource> fileexport(String startdate, String enddate, HttpSession s) throws IOException {

		companyinitiateexportservice.exportfc24(startdate, enddate);

		File dir = new File("//192.168.6.211//upload/Payout/Coinitiated Export/PayMandateATTPayment");
		zipDirectory(dir,
				"//192.168.6.211//upload/Payout/Coinitiated Export/PayMandateATTPayment/Pay_Mandate_ATT_Payment_CR_FC24.zip");
		File zipfile = new File(
				"//192.168.6.211//upload/Payout/Coinitiated Export/PayMandateATTPayment/Pay_Mandate_ATT_Payment_CR_FC24.zip");
		InputStreamResource resource = new InputStreamResource(new FileInputStream(zipfile));

		return ResponseEntity.ok().header(HttpHeaders.CONTENT_DISPOSITION, "attachment;filename=" + zipfile.getName())
				.contentLength(zipfile.length()).body(resource);
	}

	private void zipDirectory(File dir, String zipDirName) {
		try {
			populateFilesList(dir);
			FileOutputStream fos = new FileOutputStream(zipDirName);
			ZipOutputStream zos = new ZipOutputStream(fos);
			for (String filePath : filesListInDir) {
				ZipEntry ze = new ZipEntry(filePath.substring(dir.getAbsolutePath().length() + 1, filePath.length()));
				zos.putNextEntry(ze);
				FileInputStream fis = new FileInputStream(filePath);
				byte[] buffer = new byte[1024];
				int len;
				while ((len = fis.read(buffer)) > 0) {
					zos.write(buffer, 0, len);
				}
				zos.closeEntry();
				fis.close();
			}
			zos.close();
			fos.close();
		} catch (IOException e) {
			e.printStackTrace();
		}
	}

	private void populateFilesList(File dir) throws IOException {
		File[] files = dir.listFiles();
		for (File file : files) {
			if (file.isFile()) {
				Date date = Calendar.getInstance().getTime();
				DateFormat Formatter = new SimpleDateFormat("dd-MM-yyyy");
				String today = Formatter.format(date);
				if (file.getName().contains("Pay_Mandate_ATT_Payment_CR_FC24_" + today + "")) {

					filesListInDir.add(file.getAbsolutePath());
				}

			} else
				populateFilesList(file);
		}
	}

}
