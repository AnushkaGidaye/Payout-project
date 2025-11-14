package com.prodata.Payoutprocess.Cncbased;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;
import java.util.List;

import javax.servlet.http.HttpSession;

import org.apache.poi.ss.usermodel.BorderStyle;
import org.apache.poi.ss.usermodel.CellStyle;
import org.apache.poi.ss.usermodel.DataFormat;
import org.apache.poi.ss.usermodel.Font;
import org.apache.poi.ss.usermodel.IndexedColors;
import org.apache.poi.xssf.usermodel.XSSFCell;
import org.apache.poi.xssf.usermodel.XSSFCellStyle;
import org.apache.poi.xssf.usermodel.XSSFFont;
import org.apache.poi.xssf.usermodel.XSSFRow;
import org.apache.poi.xssf.usermodel.XSSFSheet;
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

import com.prodata.Payoutprocess.Controller.TOFMasterExportCont;
import com.prodata.Payoutprocess.Service.Exportprocess;
import com.prodata.Payoutprocess.Service.TOFExportService;
import com.prodata.Payoutprocess.model.BoDuplicateExport;

@Controller
@RequestMapping("/exporttof")
public class TOFExportController {

	@Autowired
	ApplicationContext context;

	@Autowired
	TOFExportService tofexportservice;

	@PostMapping("/exportfile")
	public ResponseEntity<InputStreamResource> Exportfile(@RequestParam("tofdropdown") String tofdropdown, Model model,
			HttpSession s, @RequestParam("startdate") String startdate, @RequestParam("enddate") String enddate)
			throws IOException, IndexOutOfBoundsException {

		ResponseEntity<InputStreamResource> response = null;
		try {

			Exportprocess export = null;

			if ("Payment Authorization File".equalsIgnoreCase(tofdropdown)) {

				export = context.getBean(TOFPaymentAuthorizationExport.class);

			} else if ("Payment Creation FC24 File".equalsIgnoreCase(tofdropdown)) {

				export = context.getBean(TOFPaymentCreationExport.class);

			} else if ("Bulk Assignment Creation".equalsIgnoreCase(tofdropdown)) {

				export = context.getBean(TOFExportBulkAssignmentCreation.class);

			} else if ("Bulk Assignment Closure".equalsIgnoreCase(tofdropdown)) {

				export = context.getBean(TOFExportBulkAssignmentClosure.class);

			} else if ("TOF Receipting File".equalsIgnoreCase(tofdropdown)) {

				export = context.getBean(TOFRecieptingExport.class);
			}

			else if ("Contract TOF Receipting File".equalsIgnoreCase(tofdropdown)) {

				export = context.getBean(TOFContractRecieptingExport.class);
			}

			else if ("Bulk Call Closure".equalsIgnoreCase(tofdropdown)) {

				export = context.getBean(TOFBulkCallClosure.class);

			} else if ("TOF Stop Payment".equalsIgnoreCase(tofdropdown)) {

				export = context.getBean(TofStopPaymentExport.class);

			} else if ("Unclaim Amount".equalsIgnoreCase(tofdropdown)) {

				export = context.getBean(TofUnclaimAmountExport.class);

			} else if ("SCWF".equalsIgnoreCase(tofdropdown)) {

				export = context.getBean(TofScwfExport.class);

			} else if ("Stale PRN Entry".equalsIgnoreCase(tofdropdown)) {

				export = context.getBean(TofStalePrnEntry.class);

			} else if ("MWPA".equalsIgnoreCase(tofdropdown)) {

				export = context.getBean(TofMwpa.class);
			}
			else if ("Payment Reversal".equalsIgnoreCase(tofdropdown)) {

				export = context.getBean(TofPaymentReversalExport.class);
				
			}else if ("Master File Export".equalsIgnoreCase(tofdropdown)) {

				export = context.getBean(TOFMasterExportCont.class);
			}else if ("TOF Hold".equalsIgnoreCase(tofdropdown)) {

				export = context.getBean(TofHoldExportCont.class);
			}

           else if ("TOF OUTPUT".equalsIgnoreCase(tofdropdown)) {

				export = context.getBean(TOFMainOutput.class);
			}
			response = export.fileexport(startdate, enddate);

		} catch (Exception e) {

			e.printStackTrace();
		}
		return response;

	}

	@GetMapping("/exportbounmatch")
	public ResponseEntity<InputStreamResource> exportbounmatch() throws FileNotFoundException, IOException {

		//System.out.println("in exportbounmatch.............");

		Date date1 = Calendar.getInstance().getTime();
		DateFormat formatter = new SimpleDateFormat("dd-MM-yyyy");
		String today = formatter.format(date1);

		XSSFWorkbook workbook = new XSSFWorkbook();
		XSSFSheet sheet = workbook.createSheet("BO Duplicate Cases");
		XSSFRow rowHeader = sheet.createRow(0);
		XSSFCell headerCell = rowHeader.createCell(0);
		XSSFCell headerCell1 = rowHeader.createCell(1);
		XSSFCell headerCell2 = rowHeader.createCell(2);
		XSSFCell headerCell3 = rowHeader.createCell(3);

		XSSFFont font = workbook.createFont();
		font.setFontName("Calibri");
		font.setFontHeightInPoints((short) 11);

		DataFormat fmt2 = workbook.createDataFormat();
		CellStyle cellStyle = workbook.createCellStyle();
		cellStyle.setDataFormat(fmt2.getFormat("@"));

		XSSFCellStyle style = workbook.createCellStyle();
		style.setFont(font);
		style.setDataFormat(fmt2.getFormat("@"));
		style.setFillForegroundColor(IndexedColors.DARK_BLUE.getIndex());
		style.setFillPattern(CellStyle.SOLID_FOREGROUND);
		Font font1 = workbook.createFont();
		font1.setColor(IndexedColors.WHITE.getIndex());
		font1.setBoldweight(XSSFFont.BOLDWEIGHT_BOLD);
		style.setFont(font1);
		style.setBorderTop(BorderStyle.THIN);
		style.setBorderBottom(BorderStyle.THIN);
		style.setBorderRight(BorderStyle.THIN);
		style.setBorderLeft(BorderStyle.THIN);

		headerCell.setCellValue("Contract No");
		headerCell.setCellStyle(style);

		headerCell1.setCellValue("Client No");
		headerCell1.setCellStyle(style);

		headerCell2.setCellValue("Policy Status");
		headerCell2.setCellStyle(style);

		headerCell3.setCellValue("Customer Name");
		headerCell3.setCellStyle(style);

		List<BoDuplicateExport> transactionList = tofexportservice.exportBoDuplicate();
		for (int row = 1; row <= transactionList.size(); row++) {
			XSSFRow empDataRow = sheet.createRow(row);

			XSSFCell contractno = empDataRow.createCell(0);
			XSSFCell clientno = empDataRow.createCell(1);
			XSSFCell policystatus = empDataRow.createCell(2);
			XSSFCell customername = empDataRow.createCell(3);

			contractno.setCellValue(transactionList.get(row - 1).getContractno());
			clientno.setCellValue(transactionList.get(row - 1).getClientno());
			policystatus.setCellValue(transactionList.get(row - 1).getPolicystatus());
			customername.setCellValue(transactionList.get(row - 1).getCustomername());

		}

//		try (FileOutputStream outputStream = new FileOutputStream(
//				"//192.168.6.211/upload/Payout/TOF Export/BO Duplicate Cases/BoDuplicateCases " + today
//						+ ".xlsx")) {

		try (FileOutputStream outputStream = new FileOutputStream(
				"//C:/Payout (TOF)/BO Duplicate Cases/BoDuplicateCases " + today + ".xlsx")) {

			workbook.write(outputStream);
			String fileName = "//C:/Payout (TOF)/BO Duplicate Cases/BoDuplicateCases " + today + ".xlsx";

//			String fileName = "//192.168.6.211/upload/Payout/TOF Export/BO Duplicate Cases/BoDuplicateCases "
//					+ today + ".xlsx";
			File file1 = new File(fileName);
			//System.out.println("file name is............. " + file1);
			String filename = file1.toString();
			//System.out.println("filename is............. " + filename);
			outputStream.flush();
			outputStream.close();

			InputStreamResource resource = new InputStreamResource(new FileInputStream(file1));
			return ResponseEntity.ok().header(HttpHeaders.CONTENT_DISPOSITION, "attachment;filename=" + file1.getName())
					.contentLength(file1.length()).body(resource);

		}
	}
}
