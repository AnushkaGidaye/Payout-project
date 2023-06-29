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
import java.util.List;

import javax.servlet.http.HttpSession;

import org.apache.poi.ss.usermodel.BorderStyle;
import org.apache.poi.ss.usermodel.CellStyle;
import org.apache.poi.ss.usermodel.DataFormat;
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
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

import com.prodata.Payoutprocess.Service.DisBANKRepo;
import com.prodata.Payoutprocess.model.BaseFileModel;
import com.prodata.Payoutprocess.repo.DisREVRepo;
import com.prodata.Payoutprocess.repo.DisbursalRepo;
import com.prodata.Payoutprocess.repo.ExportProcess;


@Controller
@RequestMapping("/ExportWebFile")
public class DisExportController {

	@Autowired
	ApplicationContext context; // full class anyasthi ha autowired karva lagat

	@Autowired
	JdbcTemplate jdbctemplate;

	@Autowired
	DisbursalRepo disbursalRepo;

	@PostMapping("/Exportfile")
	public ResponseEntity<InputStreamResource> Exportfile(
			@RequestParam("DisbursalElcDropdown") String DisbursalElcDropdown, Model model, HttpSession s,
			@RequestParam(value = "startdate", defaultValue = "") String startdate,
			@RequestParam(value = "enddate", defaultValue = "") String enddate,
			@RequestParam(value = "disdate", defaultValue = "") String disdate,
			@RequestParam(value = "revdate", defaultValue = "") String revdate)

			throws IOException, IndexOutOfBoundsException {

		System.out.println("start disdate " + startdate);

		ResponseEntity<InputStreamResource> response = null;
		try {

			ExportProcess export = null;

			DisBANKRepo exportIBANK = null;

			DisREVRepo exportBREX = null;

			if ("Bank Rejection Cases".equalsIgnoreCase(DisbursalElcDropdown)) {

				export = context.getBean(BankRejectionCasesExport.class);
				response = export.fileexport(startdate, enddate, s);

			} else if ("Bank Rejection Cases conso".equalsIgnoreCase(DisbursalElcDropdown)) {

				export = context.getBean(BankRejectionCasesConsoExport.class);
				response = export.fileexport(startdate, enddate, s);

			} else if ("IBANK".equalsIgnoreCase(DisbursalElcDropdown)) {

				exportIBANK = context.getBean(IBANKExport.class);
				response = exportIBANK.fileExportWithDisdate(startdate, enddate, s, disdate);

			} else if ("NEFT_DC_ECS Master Conso".equalsIgnoreCase(DisbursalElcDropdown)) {

				export = context.getBean(NEFTDcEcsMasterConsoExport.class);
				response = export.fileexport(startdate, enddate, s);

			} else if ("Tot Electronic Month".equalsIgnoreCase(DisbursalElcDropdown)) {

				export = context.getBean(TotElectronicMonthExport.class);
				response = export.fileexport(startdate, enddate, s);

			} else if ("Tot Electronic Payment data".equalsIgnoreCase(DisbursalElcDropdown)) {

				export = context.getBean(TotElectronicPaymentDataExport.class);
				response = export.fileexport(startdate, enddate, s);

			} else if ("Web Reversal Master".equalsIgnoreCase(DisbursalElcDropdown)) {

				export = context.getBean(WebReversalMasterExport.class);
				response = export.fileexport(startdate, enddate, s);

			} else if ("BARE".equalsIgnoreCase(DisbursalElcDropdown)) {

				System.out.println("in  ============");

				exportBREX = context.getBean(BankRejectionReversalExport.class);
				response = exportBREX.fileExportWithDisREVRepo(startdate, enddate, s, revdate);

			} else if ("EXSampling".equalsIgnoreCase(DisbursalElcDropdown)) {

				exportBREX = context.getBean(ExceptionSamplingReversalExport.class);
				response = exportBREX.fileExportWithDisREVRepo(startdate, enddate, s, revdate);

			}

		} catch (Exception e) {

			e.printStackTrace();
		}
		return response;

	}

	@GetMapping("/exportFile")
	public ResponseEntity<InputStreamResource> exportFile(Model m, @RequestParam("policyNo") String policyNo,
			@RequestParam("reqno") String reqno, @RequestParam("utrNo") String utrNo)
			throws FileNotFoundException, IOException {

		try {

			if (policyNo != "") {

				jdbctemplate
						.update("update [Disbursal].[dbo].[working_Base_file] set exportflag = 'Y' where CHDRNUM = '"
								+ policyNo + "'");

			} else if (reqno != "") {

				jdbctemplate.update("update [Disbursal].[dbo].[working_Base_file] set exportflag = 'Y' where REQNNO = '"
						+ reqno + "'");

			} else if (utrNo != "") {

				jdbctemplate.update("update [Disbursal].[dbo].[working_Base_file] set exportflag = 'Y' where UTR_No = '"
						+ utrNo + "'");

			}

			XSSFWorkbook workbook = new XSSFWorkbook();
			XSSFSheet sheet = workbook.createSheet("Sheet1");
			XSSFRow rowHeader = sheet.createRow(0);
			XSSFCell headerCell1 = rowHeader.createCell(0); // jevde file header asel tevde ghyche
			XSSFCell headerCell2 = rowHeader.createCell(1);
			XSSFCell headerCell3 = rowHeader.createCell(2);
			XSSFCell headerCell4 = rowHeader.createCell(3);
			XSSFCell headerCell5 = rowHeader.createCell(4);
			XSSFCell headerCell6 = rowHeader.createCell(5);
			XSSFCell headerCell7 = rowHeader.createCell(6);
			XSSFCell headerCell8 = rowHeader.createCell(7);
			XSSFCell headerCell9 = rowHeader.createCell(8);
			XSSFCell headerCell10 = rowHeader.createCell(9); // jevde file header asel tevde ghyche
			XSSFCell headerCell11 = rowHeader.createCell(10);
			XSSFCell headerCell12 = rowHeader.createCell(11);
			XSSFCell headerCell13 = rowHeader.createCell(12);
			XSSFCell headerCell14 = rowHeader.createCell(13);
			XSSFCell headerCell15 = rowHeader.createCell(14);
			XSSFCell headerCell16 = rowHeader.createCell(15);

			XSSFFont font = workbook.createFont();
			font.setFontName("Calibri");
			font.setFontHeightInPoints((short) 11);
			font.setBold(true);

			XSSFFont font1 = workbook.createFont();
			font1.setFontName("Calibri");
			font1.setColor(IndexedColors.WHITE.getIndex());
			font1.setFontHeightInPoints((short) 11);

			DataFormat fmt2 = workbook.createDataFormat();
			CellStyle cellStyle = workbook.createCellStyle();
			cellStyle.setDataFormat(fmt2.getFormat("@"));

			XSSFCellStyle style = workbook.createCellStyle();
			style.setFont(font1);
			style.setDataFormat(fmt2.getFormat("@"));
			style.setFillForegroundColor(IndexedColors.DARK_BLUE.getIndex());
			style.setFillPattern(CellStyle.SOLID_FOREGROUND);
			style.setBorderTop(BorderStyle.THIN);
			style.setBorderBottom(BorderStyle.THIN);
			style.setBorderRight(BorderStyle.THIN);
			style.setBorderLeft(BorderStyle.THIN);

			XSSFCellStyle style1 = workbook.createCellStyle();
			style1.setFont(font);
			style1.setDataFormat(fmt2.getFormat("@"));
			style1.setBorderTop(BorderStyle.THIN);
			style1.setBorderBottom(BorderStyle.THIN);
			style1.setBorderRight(BorderStyle.THIN);
			style1.setBorderLeft(BorderStyle.THIN);

			headerCell1.setCellValue("Auth_Date"); // xl vale header takvae
			headerCell1.setCellStyle(style);

			headerCell2.setCellValue("REQNNO");
			headerCell2.setCellStyle(style);

			headerCell3.setCellValue("PAYAMT");
			headerCell3.setCellStyle(style);

			headerCell4.setCellValue("REQNTYPE");
			headerCell4.setCellStyle(style);

			headerCell5.setCellValue("CHDRNUM");
			headerCell5.setCellStyle(style);

			headerCell6.setCellValue("TTMPRCNO");
			headerCell6.setCellStyle(style);

			headerCell7.setCellValue("Customer_Name");
			headerCell7.setCellStyle(style);

			headerCell8.setCellValue("CNTTYPE");
			headerCell8.setCellStyle(style);

			headerCell9.setCellValue("PYMTSURC1");
			headerCell9.setCellStyle(style);

			headerCell10.setCellValue("DESCR");
			headerCell10.setCellStyle(style);

			headerCell11.setCellValue("UTR_No");
			headerCell11.setCellStyle(style);

			headerCell12.setCellValue("Disbursal_Date");
			headerCell12.setCellStyle(style);

			headerCell13.setCellValue("Status_Decision");
			headerCell13.setCellStyle(style);

			headerCell14.setCellValue("Remarks");
			headerCell14.setCellStyle(style);

			headerCell15.setCellValue("Status");
			headerCell15.setCellStyle(style);

			headerCell16.setCellValue("Final_Remark");
			headerCell16.setCellStyle(style);

			List<BaseFileModel> transactionList = disbursalRepo.workingbasefile(); // model name ligycha ani repository
			for (int row = 1; row <= transactionList.size(); row++) {
				XSSFRow empDataRow = sheet.createRow(row);

				XSSFCell authDate = empDataRow.createCell(0); // model madhli name yat save hoto data eg policy no madhe
																// 10 //asel tr yeil
				XSSFCell reqno1 = empDataRow.createCell(1); // yachat list ahe
				XSSFCell payamt = empDataRow.createCell(2);
				XSSFCell reqnType = empDataRow.createCell(3);
				XSSFCell chdrnum = empDataRow.createCell(4);
				XSSFCell ttmprcno = empDataRow.createCell(5);
				XSSFCell custName = empDataRow.createCell(6);
				XSSFCell cnttype = empDataRow.createCell(7);
				XSSFCell pymtsurc1 = empDataRow.createCell(8);
				XSSFCell descr = empDataRow.createCell(9); // yachat list ahe
				XSSFCell utrNo1 = empDataRow.createCell(10); // yachat list ahe
				XSSFCell disbursalDate = empDataRow.createCell(11);
				XSSFCell statusDecision = empDataRow.createCell(12);
				XSSFCell remarks = empDataRow.createCell(13);
				XSSFCell status = empDataRow.createCell(14);
				XSSFCell finalRemark = empDataRow.createCell(15);

				authDate.setCellValue(transactionList.get(row - 1).getAuthDate()); // data value yete get karun
				reqno1.setCellValue(transactionList.get(row - 1).getReqno());
				payamt.setCellValue(transactionList.get(row - 1).getPayamt());
				reqnType.setCellValue(transactionList.get(row - 1).getReqnType());
				chdrnum.setCellValue(transactionList.get(row - 1).getChdrnum());
				ttmprcno.setCellValue(transactionList.get(row - 1).getTtmprcno());
				custName.setCellValue(transactionList.get(row - 1).getCustName());
				cnttype.setCellValue(transactionList.get(row - 1).getCnttype());
				pymtsurc1.setCellValue(transactionList.get(row - 1).getPymtsurc1());
				descr.setCellValue(transactionList.get(row - 1).getDescr());
				utrNo1.setCellValue(transactionList.get(row - 1).getUtrNo());
				disbursalDate.setCellValue(transactionList.get(row - 1).getDisbursalDate());
				statusDecision.setCellValue(transactionList.get(row - 1).getStatusDecision());
				remarks.setCellValue(transactionList.get(row - 1).getRemarks());
				status.setCellValue(transactionList.get(row - 1).getStatus());
				finalRemark.setCellValue(transactionList.get(row - 1).getFinalRemark());

				authDate.setCellStyle(style1); // style vala yeto call
				reqno1.setCellStyle(style1);
				payamt.setCellStyle(style1);
				reqnType.setCellStyle(style1);
				chdrnum.setCellStyle(style1);
				ttmprcno.setCellStyle(style1);
				custName.setCellStyle(style1);
				cnttype.setCellStyle(style1);
				pymtsurc1.setCellStyle(style1);
				descr.setCellStyle(style1); // style vala yeto call
				utrNo1.setCellStyle(style1);
				disbursalDate.setCellStyle(style1);
				statusDecision.setCellStyle(style1);
				remarks.setCellStyle(style1);
				status.setCellStyle(style1);
				finalRemark.setCellStyle(style1);

			}

			jdbctemplate.update(
					"update [Disbursal].[dbo].[working_Base_file] set exportflag = NULL where exportflag = 'Y'");

			Date date = Calendar.getInstance().getTime();
			DateFormat Formatter = new SimpleDateFormat("dd-MM-yyyy");
			String today = Formatter.format(date);

			try (FileOutputStream outputStream = new FileOutputStream(
					"//192.168.6.211/upload/Web Reversal/ElectronicDisbursal/Output/Searchdatafile" + today
							+ ".xlsx")) {
				workbook.write(outputStream);
				String fileName = "//192.168.6.211/upload/Web Reversal/ElectronicDisbursal/Output/Searchdatafile"
						+ today + ".xlsx";
				File file = new File(fileName);
				System.out.println("file name is............. " + file);
				String filename = file.toString();
				System.out.println("filename is............. " + filename);
				outputStream.flush();
				outputStream.close();
				InputStreamResource resource = new InputStreamResource(new FileInputStream(file)); // ha ui vr responce
																									// yeto
																									// to ahe
				return ResponseEntity.ok()
						.header(HttpHeaders.CONTENT_DISPOSITION, "attachment;filename=" + file.getName())
						.contentLength(file.length()).body(resource);
			}

		} catch (Exception e) {

			e.printStackTrace();
		}
		return null;

	}
}
