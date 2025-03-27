package com.prodata.Payoutprocess.Service.impl;

import java.io.FileOutputStream;
import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;
import java.util.List;

import javax.servlet.http.HttpSession;

import org.apache.poi.ss.usermodel.BorderStyle;
import org.apache.poi.ss.usermodel.CellStyle;
import org.apache.poi.ss.usermodel.DataFormat;
import org.apache.poi.xssf.usermodel.XSSFCell;
import org.apache.poi.xssf.usermodel.XSSFCellStyle;
import org.apache.poi.xssf.usermodel.XSSFFont;
import org.apache.poi.xssf.usermodel.XSSFRow;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.prodata.Payoutprocess.Service.BaseFileExportService;
import com.prodata.Payoutprocess.model.ExportFC24;
import com.prodata.Payoutprocess.model.ExportHoldBifurcation;
import com.prodata.Payoutprocess.model.ExportIBankManual;
import com.prodata.Payoutprocess.model.ExportMandateVerification;
import com.prodata.Payoutprocess.model.ExportOneRsData;
import com.prodata.Payoutprocess.model.ExportPayoutFile;
import com.prodata.Payoutprocess.model.ExportReferToIpru;
import com.prodata.Payoutprocess.model.ExportSummaryBaseFile;
import com.prodata.Payoutprocess.model.Export_BulkCallCreation;
import com.prodata.Payoutprocess.model.Export_DiscrepancyFile;
import com.prodata.Payoutprocess.model.Export_MandateAttachFile;
import com.prodata.Payoutprocess.model.Export_SamplingFile;
import com.prodata.Payoutprocess.model.Export_SamplingFile_Second;
import com.prodata.Payoutprocess.model.Export_re1uplcordy;
import com.prodata.Payoutprocess.model.ExportcallClosure;
import com.prodata.Payoutprocess.repo.BaseFileExportRepo;

@Service
public class BaseFileExportServiceImpl implements BaseFileExportService {

	@Autowired
	BaseFileExportRepo companyinitiatedexportrepo;

	@Override
	public void exportfc24(String startdate, String enddate) {

		int count = companyinitiatedexportrepo.exportfc24() / 2000;

		int rownum = 0;

		for (int index = 0; index <= count; index++) {

			int offset = index * 2000;
			rownum = rownum + 2000;

			List<ExportFC24> payoutlist = companyinitiatedexportrepo.paymandateatt(startdate, enddate, offset, rownum);

			createexcelfc24(payoutlist, startdate, enddate, index);

		}

	}

	public void createexcelfc24(List<ExportFC24> transactionList, String startdate, String enddate, int index) {

		XSSFWorkbook workbook = new XSSFWorkbook();
		XSSFSheet sheet = workbook.createSheet("Sheet1");
		XSSFRow rowHeader = sheet.createRow(0);
		XSSFCell headerCell1 = rowHeader.createCell(0);
		XSSFCell headerCell2 = rowHeader.createCell(1);
		XSSFCell headerCell3 = rowHeader.createCell(2);
		XSSFCell headerCell4 = rowHeader.createCell(3);
		XSSFCell headerCell5 = rowHeader.createCell(4);
		XSSFCell headerCell6 = rowHeader.createCell(5);
		XSSFCell headerCell7 = rowHeader.createCell(6);
		XSSFCell headerCell8 = rowHeader.createCell(7);
		XSSFCell headerCell9 = rowHeader.createCell(8);
		XSSFCell headerCell10 = rowHeader.createCell(9);
		XSSFCell headerCell11 = rowHeader.createCell(10);
		XSSFCell headerCell12 = rowHeader.createCell(11);
		XSSFCell headerCell13 = rowHeader.createCell(12);
		XSSFCell headerCell14 = rowHeader.createCell(13);
		XSSFCell headerCell15 = rowHeader.createCell(14);
		XSSFCell headerCell16 = rowHeader.createCell(15);
		XSSFCell headerCell17 = rowHeader.createCell(16);
		XSSFCell headerCell18 = rowHeader.createCell(17);

		XSSFFont font = workbook.createFont();
		font.setFontName("Calibri");
		font.setFontHeightInPoints((short) 11);

		DataFormat fmt2 = workbook.createDataFormat();
		CellStyle cellStyle = workbook.createCellStyle();
		cellStyle.setDataFormat(fmt2.getFormat("@"));

		XSSFCellStyle style = workbook.createCellStyle();
		style.setFont(font);
		style.setDataFormat(fmt2.getFormat("@"));
		style.setBorderTop(BorderStyle.THIN);
		style.setBorderBottom(BorderStyle.THIN);
		style.setBorderRight(BorderStyle.THIN);
		style.setBorderLeft(BorderStyle.THIN);

		headerCell1.setCellValue("ContractNo");
		headerCell1.setCellStyle(style);

		headerCell2.setCellValue("Mode_Of_Payment");
		headerCell2.setCellStyle(style);

		headerCell3.setCellValue("FactoryHouse");
		headerCell3.setCellStyle(style);

		headerCell4.setCellValue("BankBranchCode");
		headerCell4.setCellStyle(style);

		headerCell5.setCellValue("IFSCCode");
		headerCell5.setCellStyle(style);

		headerCell6.setCellValue("AcountNo");
		headerCell6.setCellStyle(style);

		headerCell7.setCellValue("AccountType");
		headerCell7.setCellStyle(style);

		headerCell8.setCellValue("Name");
		headerCell8.setCellStyle(style);

		headerCell9.setCellValue("Amount");
		headerCell9.setCellStyle(style);

		headerCell10.setCellValue("Type");
		headerCell10.setCellStyle(style);

		headerCell11.setCellValue("DispatchBy");
		headerCell11.setCellStyle(style);

		headerCell12.setCellValue("BranchName");
		headerCell12.setCellStyle(style);

		headerCell13.setCellValue("Instructions");
		headerCell13.setCellStyle(style);

		headerCell14.setCellValue("GMID");
		headerCell14.setCellStyle(style);

		headerCell15.setCellValue("SAScode");
		headerCell15.setCellStyle(style);

		headerCell16.setCellValue("SAStype");
		headerCell16.setCellStyle(style);

		headerCell17.setCellValue("ClientId");
		headerCell17.setCellStyle(style);

		headerCell18.setCellValue("OLD_PRN");
		headerCell18.setCellStyle(style);

		for (int row = 1; row <= transactionList.size(); row++) {
			XSSFRow empDataRow = sheet.createRow(row);

			XSSFCell contractno = empDataRow.createCell(0);
			XSSFCell modeofpayment = empDataRow.createCell(1);
			XSSFCell factoryhouse = empDataRow.createCell(2);
			XSSFCell bankbranchcode = empDataRow.createCell(3);
			XSSFCell ifsccode = empDataRow.createCell(4);
			XSSFCell acountno = empDataRow.createCell(5);
			XSSFCell accounttype = empDataRow.createCell(6);
			XSSFCell name = empDataRow.createCell(7);
			XSSFCell amount = empDataRow.createCell(8);
			XSSFCell type = empDataRow.createCell(9);
			XSSFCell dispatchby = empDataRow.createCell(10);
			XSSFCell branchname = empDataRow.createCell(11);
			XSSFCell instructions = empDataRow.createCell(12);
			XSSFCell gmid = empDataRow.createCell(13);
			XSSFCell sascode = empDataRow.createCell(14);
			XSSFCell sastype = empDataRow.createCell(15);
			XSSFCell clientid = empDataRow.createCell(16);
			XSSFCell oldprn = empDataRow.createCell(17);

			contractno.setCellValue(transactionList.get(row - 1).getContractno());
			modeofpayment.setCellValue(transactionList.get(row - 1).getModeofpayment());
			factoryhouse.setCellValue(transactionList.get(row - 1).getFactoryhouse());
			bankbranchcode.setCellValue(transactionList.get(row - 1).getBankbranchcode());
			ifsccode.setCellValue(transactionList.get(row - 1).getIfsccode());
			acountno.setCellValue(transactionList.get(row - 1).getAcountno());
			accounttype.setCellValue(transactionList.get(row - 1).getAccounttype());
			name.setCellValue(transactionList.get(row - 1).getName());
			amount.setCellValue(transactionList.get(row - 1).getAmount());
			type.setCellValue(transactionList.get(row - 1).getType());
			dispatchby.setCellValue(transactionList.get(row - 1).getDispatchby());
			branchname.setCellValue(transactionList.get(row - 1).getBranchname());
			instructions.setCellValue(transactionList.get(row - 1).getInstructions());
			gmid.setCellValue(transactionList.get(row - 1).getGmid());
			sascode.setCellValue(transactionList.get(row - 1).getSascode());
			sastype.setCellValue(transactionList.get(row - 1).getSastype());
			clientid.setCellValue(transactionList.get(row - 1).getClientid());
			oldprn.setCellValue(transactionList.get(row - 1).getOldprn());

			contractno.setCellStyle(style);
			modeofpayment.setCellStyle(style);
			factoryhouse.setCellStyle(style);
			bankbranchcode.setCellStyle(style);
			ifsccode.setCellStyle(style);
			acountno.setCellStyle(style);
			accounttype.setCellStyle(style);
			name.setCellStyle(style);
			amount.setCellStyle(style);
			type.setCellStyle(style);
			dispatchby.setCellStyle(style);
			branchname.setCellStyle(style);
			instructions.setCellStyle(style);
			gmid.setCellStyle(style);
			sascode.setCellStyle(style);
			sastype.setCellStyle(style);
			clientid.setCellStyle(style);
			oldprn.setCellStyle(style);

		}

		Date date = Calendar.getInstance().getTime();
		DateFormat Formatter = new SimpleDateFormat("dd-MM-yyyy");
		String today = Formatter.format(date);

		try (FileOutputStream outputStream = new FileOutputStream(
				"//192.168.6.211//upload/Payout/Coinitiated Export/Payment Creation/Pay_Mandate_ATT_Payment_CR_FC24_"
						+ today + ".xlsx")) {

			workbook.write(outputStream);
			outputStream.flush();
			outputStream.close();

		}

		catch (Exception e) {

			e.printStackTrace();
		}
	}

	@Override
	public void exportbulkcallcreation(String startdate, String enddate) {

		int count = companyinitiatedexportrepo.exportcount() / 1000;

		int rownum = 0;

		for (int index = 0; index <= count; index++) {

			int offset = index * 1000;
			rownum = rownum + 1000;

			List<Export_BulkCallCreation> payoutlist = companyinitiatedexportrepo.exportbulkcall(startdate, enddate,
					offset, rownum);

			createbulkcall(payoutlist, startdate, enddate, index);

		}

	}

	public void createbulkcall(List<Export_BulkCallCreation> transactionList, String startdate, String enddate,
			int index) {

		XSSFWorkbook workbook = new XSSFWorkbook();
		XSSFSheet sheet = workbook.createSheet("Sheet1");
		XSSFRow rowHeader = sheet.createRow(0);
		XSSFCell headerCell1 = rowHeader.createCell(0);
		XSSFCell headerCell2 = rowHeader.createCell(1);
		XSSFCell headerCell3 = rowHeader.createCell(2);
		XSSFCell headerCell4 = rowHeader.createCell(3);
		XSSFCell headerCell5 = rowHeader.createCell(4);
		XSSFCell headerCell6 = rowHeader.createCell(5);
		XSSFCell headerCell7 = rowHeader.createCell(6);
		XSSFCell headerCell8 = rowHeader.createCell(7);
		XSSFCell headerCell9 = rowHeader.createCell(8);
		XSSFCell headerCell10 = rowHeader.createCell(9);
		XSSFCell headerCell11 = rowHeader.createCell(10);
		XSSFCell headerCell12 = rowHeader.createCell(11);
		XSSFCell headerCell13 = rowHeader.createCell(12);
		XSSFCell headerCell14 = rowHeader.createCell(13);
		XSSFCell headerCell15 = rowHeader.createCell(14);
		XSSFCell headerCell16 = rowHeader.createCell(15);
		XSSFCell headerCell17 = rowHeader.createCell(16);
		XSSFCell headerCell18 = rowHeader.createCell(17);

		XSSFFont font = workbook.createFont();
		font.setFontName("Calibri");
		font.setFontHeightInPoints((short) 11);

		DataFormat fmt2 = workbook.createDataFormat();
		CellStyle cellStyle = workbook.createCellStyle();
		cellStyle.setDataFormat(fmt2.getFormat("@"));

		XSSFCellStyle style = workbook.createCellStyle();
		style.setFont(font);
		style.setDataFormat(fmt2.getFormat("@"));
		style.setBorderTop(BorderStyle.THIN);
		style.setBorderBottom(BorderStyle.THIN);
		style.setBorderRight(BorderStyle.THIN);
		style.setBorderLeft(BorderStyle.THIN);

		headerCell1.setCellValue("Policy No");
		headerCell1.setCellStyle(style);

		headerCell2.setCellValue("App number");
		headerCell2.setCellStyle(style);

		headerCell3.setCellValue("CustType");
		headerCell3.setCellStyle(style);

		headerCell4.setCellValue("CustId");
		headerCell4.setCellStyle(style);

		headerCell5.setCellValue("Agent ID");
		headerCell5.setCellStyle(style);

		headerCell6.setCellValue("Tracker");
		headerCell6.setCellStyle(style);

		headerCell7.setCellValue("Category");
		headerCell7.setCellStyle(style);

		headerCell8.setCellValue("Master Call Type");
		headerCell8.setCellStyle(style);

		headerCell9.setCellValue("Call Type");
		headerCell9.setCellStyle(style);

		headerCell10.setCellValue("Sub Type");
		headerCell10.setCellStyle(style);

		headerCell11.setCellValue("City");
		headerCell11.setCellStyle(style);

		headerCell12.setCellValue("Location");
		headerCell12.setCellStyle(style);

		headerCell13.setCellValue("Client Type");
		headerCell13.setCellStyle(style);

		headerCell14.setCellValue("Call Desc");
		headerCell14.setCellStyle(style);

		headerCell15.setCellValue("Call Source");
		headerCell15.setCellStyle(style);

		headerCell16.setCellValue("CallSourceRef");
		headerCell16.setCellStyle(style);

		headerCell17.setCellValue("FirstName");
		headerCell17.setCellStyle(style);

		headerCell18.setCellValue("LastName");
		headerCell18.setCellStyle(style);

		for (int row = 1; row <= transactionList.size(); row++) {
			XSSFRow empDataRow = sheet.createRow(row);

			XSSFCell policyno = empDataRow.createCell(0);
			XSSFCell appnumber = empDataRow.createCell(1);
			XSSFCell custtype = empDataRow.createCell(2);
			XSSFCell custid = empDataRow.createCell(3);
			XSSFCell agentid = empDataRow.createCell(4);
			XSSFCell tracker = empDataRow.createCell(5);
			XSSFCell category = empDataRow.createCell(6);
			XSSFCell mastercalltype = empDataRow.createCell(7);
			XSSFCell calltype = empDataRow.createCell(8);
			XSSFCell subtype = empDataRow.createCell(9);
			XSSFCell city = empDataRow.createCell(10);
			XSSFCell location = empDataRow.createCell(11);
			XSSFCell clienttype = empDataRow.createCell(12);
			XSSFCell calldesc = empDataRow.createCell(13);
			XSSFCell callsource = empDataRow.createCell(14);
			XSSFCell callsourceref = empDataRow.createCell(15);
			XSSFCell fisrtname = empDataRow.createCell(16);
			XSSFCell lastename = empDataRow.createCell(17);

			policyno.setCellValue(transactionList.get(row - 1).getPolicyno());
			appnumber.setCellValue(transactionList.get(row - 1).getAppnumber());
			custtype.setCellValue(transactionList.get(row - 1).getCusttype());
			custid.setCellValue(transactionList.get(row - 1).getCustid());
			agentid.setCellValue(transactionList.get(row - 1).getAgentid());
			tracker.setCellValue(transactionList.get(row - 1).getTracker());
			category.setCellValue(transactionList.get(row - 1).getCategory());
			mastercalltype.setCellValue(transactionList.get(row - 1).getMastercalltype());
			calltype.setCellValue(transactionList.get(row - 1).getCalltype());
			subtype.setCellValue(transactionList.get(row - 1).getSubtype());
			city.setCellValue(transactionList.get(row - 1).getCity());
			location.setCellValue(transactionList.get(row - 1).getLocation());
			clienttype.setCellValue(transactionList.get(row - 1).getClienttype());
			calldesc.setCellValue(transactionList.get(row - 1).getCalldesc());
			callsource.setCellValue(transactionList.get(row - 1).getCallsource());
			callsourceref.setCellValue(transactionList.get(row - 1).getCallsourceref());
			fisrtname.setCellValue(transactionList.get(row - 1).getFisrtname());
			lastename.setCellValue(transactionList.get(row - 1).getLastename());

			policyno.setCellStyle(style);
			appnumber.setCellStyle(style);
			custtype.setCellStyle(style);
			custid.setCellStyle(style);
			agentid.setCellStyle(style);
			tracker.setCellStyle(style);
			category.setCellStyle(style);
			mastercalltype.setCellStyle(style);
			calltype.setCellStyle(style);
			subtype.setCellStyle(style);
			city.setCellStyle(style);
			location.setCellStyle(style);
			clienttype.setCellStyle(style);
			calldesc.setCellStyle(style);
			callsource.setCellStyle(style);
			callsourceref.setCellStyle(style);
			fisrtname.setCellStyle(style);
			lastename.setCellStyle(style);

		}

		Date date = Calendar.getInstance().getTime();
		DateFormat Formatter = new SimpleDateFormat("dd-MM-yyyy");
		String today = Formatter.format(date);

		try (FileOutputStream outputStream = new FileOutputStream(
				"//192.168.6.211//upload/Payout/Coinitiated Export/Bulkcallcreation/Bulk_call_creation_format_" + today
						+ ".xlsx")) {

			workbook.write(outputStream);
			outputStream.flush();
			outputStream.close();

		}

		catch (Exception e) {

			e.printStackTrace();
		}
	}

	@Override
	public List<ExportMandateVerification> mandateverification(String startdate, String enddate, HttpSession s) {
		return companyinitiatedexportrepo.mandateverification(startdate, enddate, s);
	}

	@Override
	public List<Export_re1uplcordy> Re1uplcordy(String startdate, String enddate) {
		return companyinitiatedexportrepo.Re1uplcordy(startdate, enddate);
	}

	@Override
	public List<ExportIBankManual> ibankmanual(String startdate, String enddate) {
		return companyinitiatedexportrepo.ibankmanual(startdate, enddate);
	}

	@Override
	public List<ExportHoldBifurcation> holdbifurcation(String startdate, String enddate) {
		return companyinitiatedexportrepo.holdbifurcation(startdate, enddate);
	}

	@Override
	public List<ExportSummaryBaseFile> summaryformat(String startdate, String enddate) {
		return companyinitiatedexportrepo.summaryformat(startdate, enddate);
	}

	@Override
	public List<ExportPayoutFile> exportpayoutfile(String startdate, String enddate) {
		return companyinitiatedexportrepo.exportpayoutfile(startdate, enddate);
	}

	@Override
	public List<Export_SamplingFile> productivityOkCases(String startdate, String enddate) {
		return companyinitiatedexportrepo.productivityOkCases(startdate, enddate);
	}

	@Override
	public List<Export_SamplingFile> productivityDiscrepancyCases(String startdate, String enddate) {
		return companyinitiatedexportrepo.productivityDiscrepancyCases(startdate, enddate);
	}

	@Override
	public List<Export_SamplingFile> okToProcessStatusFile() {
		return companyinitiatedexportrepo.okToProcessStatusFile();
	}

	@Override
	public List<Export_SamplingFile> partialOkStatusFile() {
		return companyinitiatedexportrepo.partialOkStatusFile();
	}

	@Override
	public List<Export_SamplingFile> needToBeCheckStatusFile() {
		return companyinitiatedexportrepo.needToBeCheckStatusFile();
	}

	@Override
	public List<Export_SamplingFile> oneRsNotDoneStatusFile() {
		return companyinitiatedexportrepo.oneRsNotDoneStatusFile();
	}

	@Override
	public List<Export_SamplingFile> discrepancyCaseStatusFile() {
		return companyinitiatedexportrepo.discrepancyCaseStatusFile();
	}

	@Override
	public List<Export_SamplingFile> noMandate() {
		return companyinitiatedexportrepo.noMandate();
	}

	@Override
	public List<Export_SamplingFile> CheckingOkCases() {
		return companyinitiatedexportrepo.CheckingOkCases();
	}

	@Override
	public List<Export_SamplingFile> CheckingDiscrepancyCases() {
		return companyinitiatedexportrepo.CheckingDiscrepancyCases();
	}

	@Override
	public List<Export_SamplingFile_Second> samplingConsoReport(String startdate, String enddate) {
		return companyinitiatedexportrepo.samplingConsoReport(startdate, enddate);
	}

	@Override
	public List<Export_SamplingFile> partialOkPendingStatusFile() {
		return companyinitiatedexportrepo.partialOkPendingStatusFile();
	}

	@Override
	public List<Export_SamplingFile> needToBeCheckPendingStatusFile() {
		return companyinitiatedexportrepo.needToBeCheckPendingStatusFile();
	}
	@Override
	public List<Export_SamplingFile> dataEntryStatusFile() {
		return companyinitiatedexportrepo.dataEntryStatusFile();
		}


	@Override
	public List<Export_SamplingFile> dataEntryPendingStatusFile() {
		return companyinitiatedexportrepo.dataEntryPendingStatusFile();
		}


	@Override
	public List<Export_SamplingFile> SamplingConsoReport() {
		return companyinitiatedexportrepo.SamplingConsoReport();
	}
	
	@Override
	public List<Export_SamplingFile> okToProcessStatusFileT04() {
		return companyinitiatedexportrepo.okToProcessStatusFileT04();
	}

	@Override
	public List<Export_SamplingFile> CheckingOkCasesT04() {
		return companyinitiatedexportrepo.CheckingOkCasesT04();

	}

	@Override
	public List<Export_SamplingFile> CheckingDiscrepancyCasesT04() {
		return companyinitiatedexportrepo.CheckingDiscrepancyCasesT04();
	}

	@Override
	public List<Export_SamplingFile> partialOkStatusFileT04() {
		return companyinitiatedexportrepo.partialOkStatusFileT04();
	}

	@Override
	public List<Export_SamplingFile> partialOkPendingStatusFileT04() {
		return companyinitiatedexportrepo.partialOkPendingStatusFileT04();
	}

	@Override
	public List<Export_SamplingFile> needToBeCheckStatusFileT04() {
		return companyinitiatedexportrepo.needToBeCheckStatusFileT04();
	}

	@Override
	public List<Export_SamplingFile> needToBeCheckPendingStatusFileT04() {
		return companyinitiatedexportrepo.needToBeCheckPendingStatusFileT04();
	}

	@Override
	public List<Export_SamplingFile> oneRsNotDoneStatusFileT04() {
		return companyinitiatedexportrepo.oneRsNotDoneStatusFileT04();
	}

	@Override
	public List<Export_SamplingFile> discrepancyCaseStatusFileT04() {
		return companyinitiatedexportrepo.discrepancyCaseStatusFileT04();
	}

	@Override
	public List<Export_SamplingFile> noMandateT04() {
		return companyinitiatedexportrepo.noMandateT04();
	}

	@Override
	public List<Export_SamplingFile> SamplingConsoReportT04() {
		return companyinitiatedexportrepo.SamplingConsoReportT04();
	}

	@Override
	public List<Export_SamplingFile> referToIpruT04() {
		return companyinitiatedexportrepo.referToIpruT04();
		}

	@Override
	public List<Export_SamplingFile> co_InitiatedExportOKCase(String startdate, String enddate) {
		return companyinitiatedexportrepo.co_InitiatedExportOKCase(startdate, enddate);
	}

	@Override
	public List<Export_DiscrepancyFile> co_InitiatedExportDiscrepancyCase(String startdate, String enddate) {
		return companyinitiatedexportrepo.co_InitiatedExportDiscrepancyCase(startdate, enddate);
	}

	@Override
	public List<Export_SamplingFile> co_Initiated_EpmExportOkCase(String startdate, String enddate) {
		return companyinitiatedexportrepo.co_Initiated_EpmExportOkCase(startdate, enddate);
	}

	@Override
	public List<Export_SamplingFile> co_Initiated_EpmExportDiscrepancyCase(String startdate, String enddate) {
		return companyinitiatedexportrepo.co_Initiated_EpmExportDiscrepancyCase(startdate, enddate);
	}

	@Override
	public List<ExportPayoutFile> co_initiatedAllData(String startdate, String enddate) {
		return companyinitiatedexportrepo.co_initiatedAllData(startdate, enddate);
	}

	@Override
	public List<ExportOneRsData> co_initiatedAllOneRsData(String startdate, String enddate) {
		return companyinitiatedexportrepo.co_initiatedOneRsData(startdate, enddate);
	}

	@Override
	public List<ExportPayoutFile> co_Initiated_EpmExportConsoT01(String startdate, String enddate) {
		return companyinitiatedexportrepo.co_Initiated_EpmExportConsoT01(startdate, enddate);

	}

	@Override
	public List<ExportOneRsData> co_initiatedAllOneRsDataT01(String startdate, String enddate) {
		return companyinitiatedexportrepo.co_initiatedOneRsDataT01(startdate, enddate);
	}

	@Override
	public List<Export_MandateAttachFile> MandateAttached(String startdate, String enddate) {
		return companyinitiatedexportrepo.MandateAttached(startdate, enddate);
		}

	@Override
	public List<Export_SamplingFile> MandateDetachedReport(String startdate, String enddate) {
		return companyinitiatedexportrepo.MandateDetachedReport(startdate, enddate);
		}

	@Override
	public List<ExportReferToIpru> refertoIpru(String startdate, String enddate) {
		return companyinitiatedexportrepo.refertoIpru(startdate, enddate);
		}

	@Override
	public List<ExportcallClosure> BulkCallCreationReport(String startdate, String enddate) {
		return companyinitiatedexportrepo.BulkCallCreationReport(startdate, enddate);
		}

	@Override
	public List<Export_MandateAttachFile> MandateAttachedT180(String startdate, String enddate) {
		return companyinitiatedexportrepo.MandateAttachedT180(startdate, enddate);
		}

	@Override
	public List<Export_SamplingFile> DiscrepancyStatusReport(String startdate, String enddate) {
		return companyinitiatedexportrepo.DiscrepancyStatusReport(startdate, enddate);
		}

	@Override
	public List<Export_SamplingFile> co_InitiatedMISSummary(String startdate, String enddate) {
		return companyinitiatedexportrepo.co_InitiatedMISSummary(startdate, enddate);
		}

	@Override
	public List<Export_SamplingFile> co_InitiatedExportOKCaseT30(String startdate, String enddate) {
		return companyinitiatedexportrepo.co_InitiatedExportOKCaseT30(startdate, enddate);
		}

	@Override
	public List<Export_DiscrepancyFile> co_InitiatedExportDiscrepancyCaseT30(String startdate, String enddate) {
		return companyinitiatedexportrepo.co_InitiatedExportDiscrepancyCaseT30(startdate, enddate);
		}

	@Override
	public List<ExportPayoutFile> co_initiatedAllDataT30(String startdate, String enddate) {
		return companyinitiatedexportrepo.co_initiatedAllDataT30(startdate, enddate);
		}

	@Override
	public List<ExportOneRsData> co_initiatedAllOneRsDataT30(String startdate, String enddate) {
		return companyinitiatedexportrepo.co_initiatedAllOneRsDataT30(startdate, enddate);
		}

	@Override
	public List<ExportReferToIpru> refertoIpruT30(String startdate, String enddate) {
		return companyinitiatedexportrepo.refertoIpruT30(startdate, enddate);
		}

	@Override
	public List<Export_MandateAttachFile> MandateAttachedT190(String startdate, String enddate) {
		return companyinitiatedexportrepo.MandateAttachedT190(startdate, enddate);
		}

	@Override
	public List<Export_SamplingFile> MandateDetachedReportT90(String startdate, String enddate) {
		return companyinitiatedexportrepo.MandateDetachedReportT90(startdate, enddate);
		}

	@Override
	public List<Export_SamplingFile_Second> samplingMonthlyConsoReport(String startdate, String enddate) {
		return companyinitiatedexportrepo.samplingMonthlyConsoReport(startdate, enddate);
		}

	


	
}
