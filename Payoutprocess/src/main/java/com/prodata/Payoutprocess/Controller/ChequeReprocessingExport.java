package com.prodata.Payoutprocess.Controller;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;

import javax.servlet.http.HttpSession;

import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.CellStyle;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.xssf.usermodel.XSSFCellStyle;
import org.apache.poi.xssf.usermodel.XSSFFont;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.ApplicationContext;
import org.springframework.core.io.InputStreamResource;
import org.springframework.http.HttpHeaders;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import com.prodata.Payoutprocess.Cncbased.AssigneeAttachedChequeExport;
import com.prodata.Payoutprocess.Cncbased.CSUClosureExportCont;
import com.prodata.Payoutprocess.Cncbased.CallCloseChequeExport;
import com.prodata.Payoutprocess.Cncbased.ChequeMisExport;
import com.prodata.Payoutprocess.Cncbased.ChequePaymentAuthorizationExport;
import com.prodata.Payoutprocess.Cncbased.ChequePaymentCreationExport;
import com.prodata.Payoutprocess.Cncbased.ChequeScwfReversalExport;
import com.prodata.Payoutprocess.Cncbased.ChequeStaleReversalExport;
import com.prodata.Payoutprocess.Cncbased.ChequeStopPayment01072023JCR;
import com.prodata.Payoutprocess.Cncbased.ChequeStoppayment01072023Export;
import com.prodata.Payoutprocess.Cncbased.DeathCaseExportChequeExport;
import com.prodata.Payoutprocess.Cncbased.HoldReasonChequeExport;
import com.prodata.Payoutprocess.Service.ExportProcessor;
import com.prodata.Payoutprocess.repo.ChequeRepo;

@Controller
@RequestMapping("/exportcheque")
public class ChequeReprocessingExport {

	@Autowired
	ApplicationContext context;
	
	@Autowired
	ChequeRepo chequeRepo;
	
	
	@PostMapping("/exportfile")
	public ResponseEntity<InputStreamResource> Exportfile(
			@RequestParam("chequeddropdown") String chequeddropdown, Model model,
			@RequestParam("startdate") String startdate, @RequestParam("enddate") String enddate, HttpSession s)
			throws IOException, IndexOutOfBoundsException {

		ResponseEntity<InputStreamResource> response = null;
		try {

			
			ExportProcessor export = null;
		
			if ("Unclaim Reinstatement".equalsIgnoreCase(chequeddropdown)) {   // done

				export = context.getBean(UnclaimReinstatementChequeExport.class);

			} else if ("Stale Reversal".equalsIgnoreCase(chequeddropdown)) { // done (Check Query Condition)

				export = context.getBean(ChequeStaleReversalExport.class);

			} else if ("SCWF Reversal".equalsIgnoreCase(chequeddropdown)) { // done (Check Query Condition)


				export = context.getBean(ChequeScwfReversalExport.class);

			}
			else if ("1Rs Authentication".equalsIgnoreCase(chequeddropdown)) {  // done

				export = context.getBean(RsAuthenticatiionChequeExport.class);

			} else if ("5k SCWF".equalsIgnoreCase(chequeddropdown)) {  // done 

				export = context.getBean(SCWF5kChequeExport.class);

			} else if ("StopPayment01072023NewAc".equalsIgnoreCase(chequeddropdown)) { // done

				export = context.getBean(ChequeStoppayment01072023Export.class);

			} else if ("Stop_payment_01072023JCR_New ac".equalsIgnoreCase(chequeddropdown)) { // done

				export = context.getBean(ChequeStopPayment01072023JCR.class);  //temprorary close

			}else if ("Payment Authourization".equalsIgnoreCase(chequeddropdown)) { // remaining const and query and repoimpl

				export = context.getBean(ChequePaymentAuthorizationExport.class);

			} else if ("Payment Creation".equalsIgnoreCase(chequeddropdown)) { // done

				export = context.getBean(ChequePaymentCreationExport.class);
			}else if ("Hold Release".equalsIgnoreCase(chequeddropdown)) { // done

				export = context.getBean(HoldReasonChequeExport.class);
			}else if ("Death Case".equalsIgnoreCase(chequeddropdown)) { //done

				export = context.getBean(DeathCaseExportChequeExport.class);  
			}else if ("Assignee Attached".equalsIgnoreCase(chequeddropdown)) {   //done

				export = context.getBean(AssigneeAttachedChequeExport.class);
			}else if ("Call close".equalsIgnoreCase(chequeddropdown)) { //Query Reamining

				export = context.getBean(CallCloseChequeExport.class);
			}else if ("Recon Team".equalsIgnoreCase(chequeddropdown)) {

				export = context.getBean(ReconTeamChequeExport.class);   //done 
			}else if ("Screen Capture File".equalsIgnoreCase(chequeddropdown)) {

				export = context.getBean(UnclaimStaleScwfScreenCaptureConExport.class);   //done 
			}
			else if ("Assign To Branch".equalsIgnoreCase(chequeddropdown)) {

				export = context.getBean(ChequeAssignToBranchExport.class);    //done
			}else if ("Assign To SPC".equalsIgnoreCase(chequeddropdown)) {

				export = context.getBean(ChequeAssignToSPCController.class);    //done
			}else if ("Assign To CSU".equalsIgnoreCase(chequeddropdown)) { 

				export = context.getBean(ChequeAssignToCSUExport.class);   //done
			}else if ("Bulk Assignment Closure".equalsIgnoreCase(chequeddropdown)) {

				export = context.getBean(ChequeBulkAssignmentClosureController.class);   //done 
			}else if ("Bulk Call Closure".equalsIgnoreCase(chequeddropdown)) {

				export = context.getBean(ChequeBulkCallClosureController.class);    
			}else if ("Bulk Assignment Creation".equalsIgnoreCase(chequeddropdown)) {

				export = context.getBean(ChequeBulkAssignmentCreaExport.class);    
			}else if ("CHQ DONE DATA ENTRY".equalsIgnoreCase(chequeddropdown)) {

				export = context.getBean(ChqDataEntryExportController.class);    
			}else if ("Re1UploadSampleFile".equalsIgnoreCase(chequeddropdown)) {

				export = context.getBean(ChqReOneExportController.class);    
			}else if ("Risk Declined Export".equalsIgnoreCase(chequeddropdown)) {

				export = context.getBean(RiskDeclinedChqExpotController.class);    
			}else if ("MIS".equalsIgnoreCase(chequeddropdown)) { 

				export = context.getBean(ChequeMisExport.class);
			}else if ("Assignment Checking".equalsIgnoreCase(chequeddropdown)) { 

				export = context.getBean(AssignmentCheckingExportCon.class);
			}else if ("CSU Closure Export".equalsIgnoreCase(chequeddropdown)) { 

				export = context.getBean(CSUClosureExportCont.class);
			}

		
			response = export.fileexport(startdate, enddate, s);

		} catch (Exception e) {

			e.printStackTrace();
		}
		return response;

	}

	@GetMapping("/exportCountReport")
	public ResponseEntity<InputStreamResource> exportCountReport(Model model, RedirectAttributes rdAttributes
			)
			throws FileNotFoundException, IOException {

		int i;

		//System.out.println("in exportReport.............");

		Date date1 = Calendar.getInstance().getTime();
		DateFormat formatter = new SimpleDateFormat("dd-MM-yyyy");
		String today = formatter.format(date1);

		XSSFWorkbook workbook = new XSSFWorkbook();
		Sheet sheet1 = workbook.createSheet("UserCount");

		XSSFCellStyle style = workbook.createCellStyle();

		style.setAlignment(CellStyle.ALIGN_LEFT);
		XSSFFont headerFont = workbook.createFont();
		headerFont.setFontHeightInPoints((short) 10);
		headerFont.setBoldweight(XSSFFont.BOLDWEIGHT_BOLD);
		style.setWrapText(true);

		CellStyle headerCellStyle = workbook.createCellStyle();
		String columns1[] = new String[3];
		columns1[0] = "policyNo";
		columns1[1] = "callid";
		columns1[2] = "prn";
		
			
		Row headerRow2 = sheet1.createRow(0);

		for (int k1 = 0; k1 <3 ; k1++) {
			Cell cell = headerRow2.createCell(k1);
			cell.setCellValue(columns1[k1]);
			cell.setCellStyle(headerCellStyle);
		}

	
		String fileName1 = "//192.168.6.211/upload/ChequeReprocessingAutomation/Output" + today + ".xlsx";


		File file1 = new File(fileName1);
		file1.delete();


		try (FileOutputStream outputStream = new FileOutputStream(
				"//192.168.6.211/upload/ChequeReprocessingAutomation/Output" + today + ".xlsx")) {



			workbook.write(outputStream);
			String fileName = "//192.168.6.211/upload/ChequeReprocessingAutomation/Output" + today + ".xlsx";

		
			File file = new File(fileName);
			//System.out.println("file name is............. " + file);
			String filename = file.toString();
			//System.out.println("filename is............. " + filename);
			outputStream.flush();
			outputStream.close();

			chequeRepo.exportUserCount(fileName);
			rdAttributes.addAttribute("uplmsg", "File Downloaded..'Plz Check");

			InputStreamResource resource = new InputStreamResource(new FileInputStream(file));
			return ResponseEntity.ok().header(HttpHeaders.CONTENT_DISPOSITION, "attachment;filename=" + file.getName())
					.contentLength(file.length()).body(resource);

		}

	}

	
	
	
}
