package com.prodata.Payoutprocess.Controller;

import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.Calendar;
import java.util.Date;
import java.util.List;

import org.apache.poi.hssf.usermodel.HSSFWorkbook;
import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.CellStyle;
import org.apache.poi.ss.usermodel.Font;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.ApplicationContext;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import com.prodata.Payoutprocess.Disbursal.WebRevExp;
import com.prodata.Payoutprocess.electroniDisbursalImpl.WebReversalRepoimpl;
import com.prodata.Payoutprocess.electronicDisbursalRepo.WebReversalRepo;

@Controller
@RequestMapping("/webexport")
public class WebReversalExport {

	@Autowired
	ApplicationContext context;
	
	@Autowired
	WebReversalRepo webRepo;
	
	@Autowired
	WebReversalRepoimpl webrepoimpl;
	
	@Autowired
	WebRevExp webexp;
	
	@Autowired
	JdbcTemplate jdbctemplate;
	
	@GetMapping("/exportfiles")
	public String exportfile(Model m) {
		List<String> downloadfile = webRepo.exportFetchFile();
		m.addAttribute("downloadfile", downloadfile);
		return "WebReversal";
	}
	
//	@PostMapping("/exportfile")
//	public ResponseEntity<InputStreamResource> Exportfile(@RequestParam("chequeddropdown") String chequeddropdown,
//			Model model, @RequestParam("startdate") String startdate, @RequestParam("enddate") String enddate,
//			HttpSession s) throws IOException, IndexOutOfBoundsException {
//		
//		ResponseEntity<InputStreamResource> response = null;
//		try {
//			ExportProcessor export = null;
//			if ("Web Wroking".equalsIgnoreCase(chequeddropdown)) { // done
//				export = context.getBean(WebRevExp.class);
//			}
//			response = export.fileexport(startdate, enddate, s);
//		} catch (Exception e) {
//			e.printStackTrace();
//		}
//		return response;
//	}
	
//	@PostMapping("/exportfile")
//	public ResponseEntity<InputStreamResource> exportCountReport(Model model, RedirectAttributes rdAttributes, @RequestParam("startdate") String startdate,
//		@RequestParam("enddate") String enddate) throws FileNotFoundException, IOException {
//	
//		Date date1 = Calendar.getInstance().getTime();
//		DateFormat formatter = new SimpleDateFormat("dd-MM-yyyy");
//		String today = formatter.format(date1);
//
//		System.out.println("Sdate "+ startdate);
//		System.out.println("edate "+ enddate);
//		
//		String columns1[] = new String[5];
//		columns1[0] = "PRN_NO";
//		columns1[1] = "DISBURSAL_FLAG";
//		columns1[2] = "AUTH_CODE";
//		columns1[3] = "CHEQUE_TYPE";
//		columns1[4] = "REMARKS";
//		
//		
//		int count = jdbctemplate.queryForObject("select count(*) from Webreversalexports where flags is null",Integer.class);
//		int filecounter = 1;
//		while(count>0) {
//		XSSFWorkbook workbook = new XSSFWorkbook();
//		Sheet sheet1 = workbook.createSheet("CC WEBREVERSAL");
//
//		XSSFCellStyle style = workbook.createCellStyle();
//
//		style.setAlignment(CellStyle.ALIGN_LEFT);
//		XSSFFont headerFont = workbook.createFont();
//		headerFont.setFontHeightInPoints((short) 10);
//		headerFont.setBoldweight(XSSFFont.BOLDWEIGHT_BOLD);
//		style.setWrapText(true);
//		CellStyle headerCellStyle = workbook.createCellStyle();
//		
//		Row headerRow2 = sheet1.createRow(0);
//
//		for (int k1 = 0; k1 <5 ; k1++) {
//			Cell cell = headerRow2.createCell(k1);
//			cell.setCellValue(columns1[k1]);
//			cell.setCellStyle(headerCellStyle);
//		}
//		jdbctemplate.update("truncate table Webreversalexports");
//		jdbctemplate.update("INSERT INTO Webreversalexports (PRN, flag, AuthCode1, ChequeType1, remark) SELECT PRN, 'Y' AS DISBURSAL_FLAG, AuthCode1, ChequeType1, 'Done' AS REMARKS FROM WebreversalContractLevel WHERE Remark LIKE '%Done%' AND Date1 BETWEEN ? AND ?",startdate,enddate);
//		jdbctemplate.update("INSERT INTO Webreversalexports (PRN, flag, AuthCode1, ChequeType1, remark) SELECT PRN, 'N' AS DISBURSAL_FLAG, AuthCode1, ChequeType1, REPLACE(Remark,'Reversed_','') AS REMARKS FROM WebreversalContractLevel WHERE Remark LIKE '%Reversed%' AND Date1 BETWEEN ? AND ?",startdate,enddate);
//		
//		
//		
//		jdbctemplate.update("update top(900) Webreversalexports set flags='Y'");
//		
//		String fileName1 = "//192.168.6.211/upload/disbursal/WebReversal/Output" + today +"_" + filecounter +".xlsx";
//		File file1 = new File(fileName1);
//		file1.delete();
//
//		try (FileOutputStream outputStream = new FileOutputStream(fileName1)) {
//			workbook.write(outputStream);
//			String fileName =fileName1;
//
//			File file = new File(fileName);
//			//System.out.println("file name is............. " + file);
//			String filename = file.toString();
//			//System.out.println("filename is............. " + filename);
//			outputStream.flush();
//			outputStream.close();
//
//			webRepo.exportwebreport(fileName);
//			jdbctemplate.update("update Webreversalexports set flags='N' where flags='Y'");
//			
//			rdAttributes.addAttribute("uplmsg", "File Downloaded..'Plz Check");
//
//			InputStreamResource resource = new InputStreamResource(new FileInputStream(file));
//			return ResponseEntity.ok().header(HttpHeaders.CONTENT_DISPOSITION, "attachment;filename=" + file.getName())
//					.contentLength(file.length()).body(resource);
//
//			}
//		    filecounter++;
//		}
//	}
	
	
//	@PostMapping("/exportfile")
//	public String expRecipjuspaysamesplitadv(Model model, RedirectAttributes rdAttributes, @RequestParam("startdate") String startdate,
//			@RequestParam("enddate") String enddate) throws FileNotFoundException, IOException{
	
	@PostMapping("/exportfile")
	public String expRecipjuspaysamesplitadv(Model model, RedirectAttributes rdAttributes) throws FileNotFoundException, IOException{
		
		 DateTimeFormatter inputFormat = DateTimeFormatter.ofPattern("yyyy-MM-dd");
		    DateTimeFormatter outputFormat = DateTimeFormatter.ofPattern("dd-MM-yyyy");

//		    LocalDate start = LocalDate.parse(startdate, inputFormat);
//		    LocalDate end = LocalDate.parse(enddate, inputFormat);
//
//		    String formattedStart = start.format(outputFormat);
//		    String formattedEnd = end.format(outputFormat);
//
//		    System.out.println("Sdate " + formattedStart);
//		    System.out.println("edate " + formattedEnd);
		    
		Date date1 = Calendar.getInstance().getTime();
		DateFormat formatter = new SimpleDateFormat("dd-MM-yyyy");
		String today = formatter.format(date1);

//		System.out.println("Sdate "+ startdate);
//		System.out.println("edate "+ enddate);
		
		String columns[] = new String[5];
		columns[0] = "PRN_NO";
		columns[1] = "DISBURSAL_FLAG";
		columns[2] = "AUTH_CODE";
		columns[3] = "CHEQUE_TYPE";
		columns[4] = "REMARKS";
		
		jdbctemplate.update("truncate table Webreversalexports");
//		jdbctemplate.update("INSERT INTO Webreversalexports (PRN, flag, AuthCode1, ChequeType1, remark) SELECT PRN, 'Y' AS DISBURSAL_FLAG, AuthCode1, ChequeType1, 'OK' AS REMARKS FROM WebreversalContractLevel WHERE Remark LIKE '%Done%' AND Date1 BETWEEN ? AND ?",formattedStart,formattedEnd);
//		jdbctemplate.update("INSERT INTO Webreversalexports (PRN, flag, AuthCode1, ChequeType1, remark) SELECT PRN, 'N' AS DISBURSAL_FLAG, AuthCode1, ChequeType1, REPLACE(Remark,'Reversed_','') AS REMARKS FROM WebreversalContractLevel WHERE Remark LIKE '%Reversed%' AND Date1 BETWEEN ? AND ?",formattedStart,formattedEnd);
		jdbctemplate.update("INSERT INTO Webreversalexports (PRN, flag, AuthCode1, ChequeType1, remark) SELECT PRN, 'Y' AS DISBURSAL_FLAG, AuthCode1, ChequeType1, 'OK' AS REMARKS FROM WebreversalContractLevel WHERE Remark LIKE '%Done%' and ChequeType1!='0' ");
		jdbctemplate.update("INSERT INTO Webreversalexports (PRN, flag, AuthCode1, ChequeType1, remark) SELECT PRN, 'N' AS DISBURSAL_FLAG, AuthCode1, ChequeType1, REPLACE(Remark,'Reversed_','') AS REMARKS FROM WebreversalContractLevel WHERE Remark LIKE '%Reversed%'");
		
		
		int m;
		m=webrepoimpl.countofdata();
		int fileCounter = 1;
		while(m>0) {
			
			jdbctemplate.update("update top(900) Webreversalexports set flags='Y'  where (flags=null or flags is null)");
			
		    int countdata;
			countdata=webrepoimpl.count();
//			XSSFWorkbook workbook = new XSSFWorkbook();
			HSSFWorkbook workbook = new HSSFWorkbook();
			Sheet sheet = workbook.createSheet("CC WEBREVERSAL");
			Font headerFont = workbook.createFont();
			headerFont.setFontHeightInPoints((short) 14);
			CellStyle headerCellStyle = workbook.createCellStyle();
		
			Row headerRow = sheet.createRow(0);
			for (int i = 0; i < 5; i++) {
				Cell cell = headerRow.createCell(i);
				cell.setCellValue(columns[i]);
				cell.setCellStyle(headerCellStyle);
			}
		
			String fileName1 = "//192.168.6.211/upload/disbursal/WebReversal/Output/CCandWebReversalSampleFile_"+ today +"_"+ countdata +"_"+ fileCounter +".xls";
			File file1 = new File(fileName1);
			file1.delete();
	
			try (FileOutputStream outputStream = new FileOutputStream(fileName1)) {
				workbook.write(outputStream);
				outputStream.flush();
				outputStream.close();
				String fileName = "CCandWebReversalSampleFile_"+ today +"_"+ countdata +"_"+ fileCounter +".xls";
				File file = new File(fileName);
				String filename = file.toString();
				
				webRepo.exportwebreport(fileName1);
				
				model.addAttribute("validationMessage", "File Downloaded Successfully... Please Check in");
			} catch (FileNotFoundException e) {
				model.addAttribute("notvalidationMessage", "File Not Downloaded.. please check");
				e.printStackTrace();
			}
			fileCounter++;
			m=webrepoimpl.countofdata();
		}		
		
		return "WebReversal";
	}
	
	
	
	
	@PostMapping("/bkpexportfile")
	public String bkpexportfile(Model model, RedirectAttributes rdAttributes, @RequestParam("startdate") String startdate,
			@RequestParam("enddate") String enddate) throws FileNotFoundException, IOException{
	
		DateTimeFormatter inputFormat = DateTimeFormatter.ofPattern("yyyy-MM-dd");
		DateTimeFormatter outputFormat = DateTimeFormatter.ofPattern("dd-MM-yyyy");

		LocalDate start = LocalDate.parse(startdate, inputFormat);
		LocalDate end = LocalDate.parse(enddate, inputFormat);

		String formattedStart = start.format(outputFormat);
		String formattedEnd = end.format(outputFormat);

		System.out.println("Sdate " + formattedStart);
		System.out.println("edate " + formattedEnd);

		Date date1 = Calendar.getInstance().getTime();
		DateFormat formatter = new SimpleDateFormat("dd-MM-yyyy");
		String today = formatter.format(date1);

		String columns[] = new String[5];
		columns[0] = "PRN_NO";
		columns[1] = "DISBURSAL_FLAG";
		columns[2] = "AUTH_CODE";
		columns[3] = "CHEQUE_TYPE";
		columns[4] = "REMARKS";
		
		jdbctemplate.update("truncate table Webreversalexports");
		jdbctemplate.update("INSERT INTO Webreversalexports (PRN, flag, AuthCode1, ChequeType1, remark) SELECT PRN, 'Y' AS DISBURSAL_FLAG, AuthCode1, ChequeType1, 'OK' AS REMARKS FROM WebreversalContractLevel_bkp WHERE Remark LIKE '%Done%' AND UplDate BETWEEN ? AND ?",formattedStart,formattedEnd);
		jdbctemplate.update("INSERT INTO Webreversalexports (PRN, flag, AuthCode1, ChequeType1, remark) SELECT PRN, 'N' AS DISBURSAL_FLAG, AuthCode1, ChequeType1, REPLACE(Remark,'Reversed_','') AS REMARKS FROM WebreversalContractLevel_bkp WHERE Remark LIKE '%Reversed%' AND UplDate BETWEEN ? AND ?",formattedStart,formattedEnd);

		int m;
		m=webrepoimpl.countofdata();
		int fileCounter = 1;
		while(m>0) {
			
			jdbctemplate.update("update top(900) Webreversalexports set flags='Y'  where (flags=null or flags is null)");
			
		    int countdata;
			countdata=webrepoimpl.count();
			XSSFWorkbook workbook = new XSSFWorkbook();
			Sheet sheet = workbook.createSheet("CC WEBREVERSAL");
			Font headerFont = workbook.createFont();
			headerFont.setFontHeightInPoints((short) 14);
			CellStyle headerCellStyle = workbook.createCellStyle();
		
			Row headerRow = sheet.createRow(0);
			for (int i = 0; i < 5; i++) {
				Cell cell = headerRow.createCell(i);
				cell.setCellValue(columns[i]);
				cell.setCellStyle(headerCellStyle);
			}
		
			String fileName1 = "//192.168.6.211/upload/disbursal/WebReversal/Output/CCandWebReversalSampleFile_"+ today +"_"+ countdata +"_"+ fileCounter +".xls";
			File file1 = new File(fileName1);
			file1.delete();
	
			try (FileOutputStream outputStream = new FileOutputStream(fileName1)) {
				workbook.write(outputStream);
				outputStream.flush();
				outputStream.close();
				String fileName = "CCandWebReversalSampleFile_"+ today +"_"+ countdata +"_"+ fileCounter +".xls";
				File file = new File(fileName);
				String filename = file.toString();
				
				webRepo.exportwebreport(fileName1);
				
				model.addAttribute("validationMessage", "File Downloaded Successfully... Please Check in");
			} catch (FileNotFoundException e) {
				model.addAttribute("notvalidationMessage", "File Not Downloaded.. please check");
				e.printStackTrace();
			}
			fileCounter++;
			m=webrepoimpl.countofdata();
		}		
		
		return "WebReversal";
	}
	
}

