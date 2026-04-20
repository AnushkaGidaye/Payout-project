package com.prodata.Payoutprocess.Disbursal;

import java.io.File;
import java.io.FileInputStream;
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
import org.apache.poi.ss.usermodel.FillPatternType;
import org.apache.poi.ss.usermodel.HorizontalAlignment;
import org.apache.poi.ss.usermodel.IndexedColors;
import org.apache.poi.xssf.usermodel.XSSFCell;
import org.apache.poi.xssf.usermodel.XSSFCellStyle;
import org.apache.poi.xssf.usermodel.XSSFFont;
import org.apache.poi.xssf.usermodel.XSSFRow;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.io.InputStreamResource;
import org.springframework.http.HttpHeaders;
import org.springframework.http.ResponseEntity;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Service;

import com.prodata.Payoutprocess.Service.ExportProcessor;
import com.prodata.Payoutprocess.model.GroupAsiaModel;
import com.prodata.Payoutprocess.repo.GroupAsiaRepo;
import com.prodata.Payoutprocess.repo.impl.GroupAsiaRepoImpl;

@Service
public class GroupAsiaMasterFileExportCont implements ExportProcessor {

	@Autowired
	GroupAsiaRepo groupAsiaRepo;
	
	@Autowired
	GroupAsiaRepoImpl asiaRepoImpl;
	

	@Autowired
	JdbcTemplate jdbcTemplate;
	
	int prorow=0;
	
	 private void gaSummary(XSSFWorkbook workbook, XSSFSheet sheet1,String startdate, String enddate) {

	        int prorow = 0;

	        List<GroupAsiaModel> gaList = asiaRepoImpl.MaseterPivotStatus();

	        // ================= HEADER =================
	        XSSFRow headerRow = sheet1.createRow(++prorow);

	        String[] headers = {"Final Remark", "Count of REQNNO", "Sum of PAYAMT"};

	        XSSFFont fontHeader = workbook.createFont();
	        fontHeader.setFontName("Mulish SemiBold");
	        fontHeader.setColor(IndexedColors.WHITE.getIndex());
	        fontHeader.setBold(true);
	        fontHeader.setFontHeightInPoints((short) 11);

	        XSSFFont fontNormal = workbook.createFont();
	        fontNormal.setFontName("Mulish SemiBold");
	        fontNormal.setFontHeightInPoints((short) 11);

	        XSSFCellStyle styleHeader = workbook.createCellStyle();
	        styleHeader.setFont(fontHeader);
	        styleHeader.setFillForegroundColor(IndexedColors.DARK_BLUE.getIndex());
	        styleHeader.setFillPattern(FillPatternType.SOLID_FOREGROUND);
	        styleHeader.setBorderTop(BorderStyle.THIN);
	        styleHeader.setBorderBottom(BorderStyle.THIN);
	        styleHeader.setBorderLeft(BorderStyle.THIN);
	        styleHeader.setBorderRight(BorderStyle.THIN);

	        XSSFCellStyle styleNormal = workbook.createCellStyle();
	        styleNormal.setFont(fontNormal);
	        styleNormal.setBorderTop(BorderStyle.THIN);
	        styleNormal.setBorderBottom(BorderStyle.THIN);
	        styleNormal.setBorderLeft(BorderStyle.THIN);
	        styleNormal.setBorderRight(BorderStyle.THIN);

	        XSSFCellStyle styleRight = workbook.createCellStyle();
	        styleRight.cloneStyleFrom(styleNormal);
	        styleRight.setAlignment(HorizontalAlignment.RIGHT);

	        XSSFCellStyle styleTotal = workbook.createCellStyle();
	        styleTotal.cloneStyleFrom(styleHeader);
	        styleTotal.setAlignment(HorizontalAlignment.RIGHT);

	        for (int i = 0; i < headers.length; i++) {
	            XSSFCell cell = headerRow.createCell(i);
	            cell.setCellValue(headers[i]);
	            cell.setCellStyle(styleHeader);
	        }

	        
	        
	        // ================= WRITE DATA (CLEAN LOGIC) =================

	        int totalCount = 0;
	        double totalAmount = 0;

	        for (GroupAsiaModel data : gaList) {

	            XSSFRow row = sheet1.createRow(++prorow);

	            row.createCell(0).setCellValue(data.getFinalRemark());
	            row.getCell(0).setCellStyle(styleNormal);

	            row.createCell(1).setCellValue(data.getCount());
	            row.getCell(1).setCellStyle(styleRight);

	            row.createCell(2).setCellValue(data.getGrossAmountSummary());
	            row.getCell(2).setCellStyle(styleRight);

	            // Grand total calculation
	            totalCount += data.getCount();
	            totalAmount += data.getGrossAmountSummary();
	        }
   
	        
	        
	        // ================= GRAND TOTAL =================

	        XSSFRow totalRow = sheet1.createRow(++prorow);

	        totalRow.createCell(0).setCellValue("Grand Total");
	        totalRow.getCell(0).setCellStyle(styleHeader);

	        totalRow.createCell(1).setCellValue(totalCount);
	        totalRow.getCell(1).setCellStyle(styleTotal);

	        totalRow.createCell(2).setCellValue(totalAmount);
	        totalRow.getCell(2).setCellStyle(styleTotal);

	    }
	  

	

	@Override
	public ResponseEntity<InputStreamResource> fileexport(String startdate, String enddate, HttpSession s)
			throws IOException {

		XSSFWorkbook workbook = new XSSFWorkbook();
		
		   XSSFSheet sheet1=workbook.createSheet("Summary");
		   
	        gaSummary(workbook,sheet1, startdate,  enddate);

		   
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
		XSSFCell headerCell19 = rowHeader.createCell(18);
		XSSFCell headerCell20 = rowHeader.createCell(19);
		XSSFCell headerCell21 = rowHeader.createCell(20);
		XSSFCell headerCell22 = rowHeader.createCell(21);
		XSSFCell headerCell23 = rowHeader.createCell(22);
		XSSFCell headerCell24 = rowHeader.createCell(23);
		XSSFCell headerCell25 = rowHeader.createCell(24);
		XSSFCell headerCell26 = rowHeader.createCell(25);
		XSSFCell headerCell27 = rowHeader.createCell(26);
		XSSFCell headerCell28 = rowHeader.createCell(27);
		XSSFCell headerCell29 = rowHeader.createCell(28);
		XSSFCell headerCell30 = rowHeader.createCell(29);
		XSSFCell headerCell31 = rowHeader.createCell(30);
		XSSFCell headerCell32 = rowHeader.createCell(31);
		XSSFCell headerCell33 = rowHeader.createCell(32);
		XSSFCell headerCell34 = rowHeader.createCell(33);
		XSSFCell headerCell35 = rowHeader.createCell(34);
		XSSFCell headerCell36 = rowHeader.createCell(35);
		XSSFCell headerCell37 = rowHeader.createCell(36);
		XSSFCell headerCell38 = rowHeader.createCell(37);
		XSSFCell headerCell39 = rowHeader.createCell(38);
		XSSFCell headerCell40 = rowHeader.createCell(39);
		XSSFCell headerCell41 = rowHeader.createCell(40);
		XSSFCell headerCell42 = rowHeader.createCell(41);
		XSSFCell headerCell43 = rowHeader.createCell(42);
		XSSFCell headerCell44 = rowHeader.createCell(43);
		XSSFCell headerCell45 = rowHeader.createCell(44);
		XSSFCell headerCell46 = rowHeader.createCell(45);
		XSSFCell headerCell47 = rowHeader.createCell(46);
		XSSFCell headerCell48 = rowHeader.createCell(47);
		XSSFCell headerCell49 = rowHeader.createCell(48);
		XSSFCell headerCell50 = rowHeader.createCell(49);
		XSSFCell headerCell51 = rowHeader.createCell(50);
		XSSFCell headerCell52 = rowHeader.createCell(51);
		XSSFCell headerCell53 = rowHeader.createCell(52);
		XSSFCell headerCell54 = rowHeader.createCell(53);
		XSSFCell headerCell55 = rowHeader.createCell(54);
		XSSFCell headerCell56 = rowHeader.createCell(55);
		XSSFCell headerCell57 = rowHeader.createCell(56);
		

		XSSFFont font = workbook.createFont();
		font.setFontName("Mulish SemiBold");
		font.setFontHeightInPoints((short) 11);
		font.setBold(false);

		XSSFFont font1 = workbook.createFont();
		font1.setFontName("Mulish SemiBold");
		font1.setColor(IndexedColors.WHITE.getIndex());
		font1.setFontHeightInPoints((short) 11);
		font1.setBold(true);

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

		headerCell1.setCellValue("Date");
		headerCell1.setCellStyle(style);
		
	

		headerCell2.setCellValue("Master/1rs_a/c");
		headerCell2.setCellStyle(style);

		headerCell3.setCellValue("T/f");
		headerCell3.setCellStyle(style);

		headerCell4.setCellValue("Master/1rs_ifsc");
		headerCell4.setCellStyle(style);

		headerCell5.setCellValue("T/f");
		headerCell5.setCellStyle(style);

		headerCell6.setCellValue("Master/1rs_Name");
		headerCell6.setCellStyle(style);

		headerCell7.setCellValue("T/f");
		headerCell7.setCellStyle(style);
		

		headerCell8.setCellValue("BANK_STATUS");
		headerCell8.setCellStyle(style);

		headerCell9.setCellValue("IBANK_UPLOAD_TIME");
		headerCell9.setCellStyle(style);

		headerCell10.setCellValue("Final status");
		headerCell10.setCellStyle(style);

		headerCell11.setCellValue("Confirmation Received");
		headerCell11.setCellStyle(style);

		headerCell12.setCellValue("Cordys");
		headerCell12.setCellStyle(style);

		headerCell13.setCellValue("Cordys Disbursal date_21");
		headerCell13.setCellStyle(style);
		
		headerCell14.setCellValue("Cordys Reversal_27");
		headerCell14.setCellStyle(style);
		
		headerCell15.setCellValue("Cordys status_32");
		headerCell15.setCellStyle(style);

		
		
		
		
		headerCell16.setCellValue("REJECTION_REASON_34");
		headerCell16.setCellStyle(style);

		headerCell17.setCellValue("Disbursal Date");
		headerCell17.setCellStyle(style);

	

	

		headerCell18.setCellValue("Status/Decision");
		headerCell18.setCellStyle(style);

		headerCell19.setCellValue("Remarks");
		headerCell19.setCellStyle(style);

		headerCell20.setCellValue("Status");
		headerCell20.setCellStyle(style);

		headerCell21.setCellValue("UTRN");
		headerCell21.setCellStyle(style);

		headerCell22.setCellValue("countif");
		headerCell22.setCellStyle(style);

		headerCell23.setCellValue("Customer Name");
		headerCell23.setCellStyle(style);

		headerCell24.setCellValue("PAYDATE");
		headerCell24.setCellStyle(style);

		headerCell25.setCellValue("AUTHDATE");
		headerCell25.setCellStyle(style);

		headerCell26.setCellValue("CLNTNUM");
		headerCell26.setCellStyle(style);

		headerCell27.setCellValue("REQNNO");
		headerCell27.setCellStyle(style);

		headerCell28.setCellValue("CHEQNO");
		headerCell28.setCellStyle(style);

		headerCell29.setCellValue("PAYAMT");
		headerCell29.setCellStyle(style);

		headerCell30.setCellValue("REQNTYPE");
		headerCell30.setCellStyle(style);

		headerCell31.setCellValue("CHDRNUM");
		headerCell31.setCellStyle(style);

		headerCell32.setCellValue("TTMPRCNO");
		headerCell32.setCellStyle(style);

		headerCell33.setCellValue("SALUTL");
		headerCell33.setCellStyle(style);

		headerCell34.setCellValue("LGIVNAME");
		headerCell34.setCellStyle(style);

		headerCell35.setCellValue("LSURNAME");
		headerCell35.setCellStyle(style);

		headerCell36.setCellValue("CNTTYPE");
		headerCell36.setCellStyle(style);

		headerCell37.setCellValue("CTYPEDES");
		headerCell37.setCellStyle(style);

		headerCell38.setCellValue("AGNTNUM");
		headerCell38.setCellStyle(style);

		headerCell39.setCellValue("LANNO");
		headerCell39.setCellStyle(style);

		headerCell40.setCellValue("PYMTSURC");
		headerCell40.setCellStyle(style);

		headerCell41.setCellValue("NETAMT");
		headerCell41.setCellStyle(style);

		headerCell42.setCellValue("BANKACCKEY");
		headerCell42.setCellStyle(style);

		headerCell43.setCellValue("BANKDESC");
		headerCell43.setCellStyle(style);

		headerCell44.setCellValue("BANKKEY");
		headerCell44.setCellStyle(style);

		headerCell45.setCellValue("IFSC");
		headerCell45.setCellStyle(style);

		headerCell46.setCellValue("DESCR");
		headerCell46.setCellStyle(style);

		headerCell47.setCellValue("COWNNUM");
		headerCell47.setCellStyle(style);

		headerCell48.setCellValue("TDSTOT");
		headerCell48.setCellStyle(style);

		headerCell49.setCellValue("GROSS");
		headerCell49.setCellStyle(style);

		headerCell50.setCellValue("REQNBCDE");
		headerCell50.setCellStyle(style);

		headerCell51.setCellValue("DEPENDENT_NO");
		headerCell51.setCellStyle(style);

		headerCell52.setCellValue("MEMBER_NO");
		headerCell52.setCellStyle(style);

		headerCell53.setCellValue("Policy number");
		headerCell53.setCellStyle(style);

		headerCell54.setCellValue("Master code");
		headerCell54.setCellStyle(style);

		headerCell55.setCellValue("SUBSNUM");
		headerCell55.setCellStyle(style);

		headerCell56.setCellValue("spool");
		headerCell56.setCellStyle(style);

	
		List<GroupAsiaModel> transactionList = groupAsiaRepo.groupAsiaMasterfileConso(startdate, enddate);
		for (int row = 1; row <= transactionList.size(); row++) {
			XSSFRow empDataRow = sheet.createRow(row);

			XSSFCell spoolDate = empDataRow.createCell(0);
			XSSFCell master1rsAc = empDataRow.createCell(1);
			XSSFCell aCTf = empDataRow.createCell(2);
			XSSFCell master1rsifsc = empDataRow.createCell(3);
			XSSFCell ifscTf = empDataRow.createCell(4);
			XSSFCell master1rsName = empDataRow.createCell(5);
			XSSFCell oneRsNametf = empDataRow.createCell(6);
            XSSFCell bankStatus = empDataRow.createCell(7);
			XSSFCell ibankUploadTime = empDataRow.createCell(8);
			XSSFCell finalStatus = empDataRow.createCell(9);
			XSSFCell confirmationReceived = empDataRow.createCell(10);
			XSSFCell cordys = empDataRow.createCell(11);
			XSSFCell cordysDisbursalDate21 = empDataRow.createCell(12);
			XSSFCell cordysReversal27 = empDataRow.createCell(13);
			XSSFCell cordysStatus32 = empDataRow.createCell(14);
			XSSFCell rejectionReason34 = empDataRow.createCell(15);
			XSSFCell disbursalDate = empDataRow.createCell(16);
			XSSFCell statusDecision = empDataRow.createCell(17);
			XSSFCell remarks = empDataRow.createCell(18);
			XSSFCell status = empDataRow.createCell(19);
			XSSFCell utrn = empDataRow.createCell(20);
			XSSFCell countif = empDataRow.createCell(21);
			XSSFCell customerName = empDataRow.createCell(22);
			XSSFCell paydate = empDataRow.createCell(23);
			XSSFCell authdate = empDataRow.createCell(24);
			XSSFCell clntNum = empDataRow.createCell(25);
			XSSFCell reqnno = empDataRow.createCell(26);
			XSSFCell cheqno = empDataRow.createCell(27);
			XSSFCell payamt = empDataRow.createCell(28);
			XSSFCell reqntype = empDataRow.createCell(29);
			XSSFCell chdrnum = empDataRow.createCell(30);
			XSSFCell ttmprcno = empDataRow.createCell(31);
			XSSFCell salutl = empDataRow.createCell(32);
			XSSFCell lgiVName = empDataRow.createCell(33);
			XSSFCell lSurname = empDataRow.createCell(34);
			XSSFCell cnttype = empDataRow.createCell(35);
			XSSFCell ctypedes = empDataRow.createCell(36);
			XSSFCell agntnum = empDataRow.createCell(37);
			XSSFCell lanno = empDataRow.createCell(38);
			XSSFCell pymtsurc = empDataRow.createCell(39);
			XSSFCell netamt = empDataRow.createCell(40);
			XSSFCell bankacckey = empDataRow.createCell(41);
			XSSFCell bankdesc = empDataRow.createCell(42);
			XSSFCell bankkey = empDataRow.createCell(43);
			XSSFCell ifsc = empDataRow.createCell(44);
			XSSFCell descr = empDataRow.createCell(45);
			XSSFCell cownnum = empDataRow.createCell(46);
			XSSFCell tdstot = empDataRow.createCell(47);
			XSSFCell gross = empDataRow.createCell(48);
			XSSFCell reqnbcde = empDataRow.createCell(49);
			XSSFCell dependentNo = empDataRow.createCell(50);
			XSSFCell memberNo = empDataRow.createCell(51);
			XSSFCell policyNumber = empDataRow.createCell(52);
			XSSFCell masterCode = empDataRow.createCell(53);
			XSSFCell subsnum = empDataRow.createCell(54);
			XSSFCell spool = empDataRow.createCell(55);



			spoolDate.setCellValue(transactionList.get(row - 1).getSpoolDate());
			master1rsAc.setCellValue(transactionList.get(row - 1).getMaster1rsAc());
			aCTf.setCellValue(transactionList.get(row - 1).getaCTf());
			master1rsifsc.setCellValue(transactionList.get(row - 1).getMaster1rsifsc());
			ifscTf.setCellValue(transactionList.get(row - 1).getIfscTf());
			master1rsName.setCellValue(transactionList.get(row - 1).getMaster1rsName());
			oneRsNametf.setCellValue(transactionList.get(row - 1).getOneRsNametf());
			bankStatus.setCellValue(transactionList.get(row - 1).getBankStatus());
			ibankUploadTime.setCellValue(transactionList.get(row - 1).getIbankUploadTime());
			finalStatus.setCellValue(transactionList.get(row - 1).getFinalStatus());
			confirmationReceived.setCellValue(transactionList.get(row - 1).getConfirmationReceived());
			cordys.setCellValue(transactionList.get(row - 1).getCordys());
			cordysDisbursalDate21.setCellValue(transactionList.get(row - 1).getCordysDisbursaldate20());
			cordysReversal27.setCellValue(transactionList.get(row - 1).getCordysReversal26());
			cordysStatus32.setCellValue(transactionList.get(row - 1).getCordysStatus31());
			rejectionReason34.setCellValue(transactionList.get(row - 1).getRejectionReason33());
			disbursalDate.setCellValue(transactionList.get(row - 1).getDisbursalDate());
			statusDecision.setCellValue(transactionList.get(row - 1).getStatusDecision());
			remarks.setCellValue(transactionList.get(row - 1).getRemarks());
			status.setCellValue(transactionList.get(row - 1).getStatus());
			utrn.setCellValue(transactionList.get(row - 1).getUtrn());
			countif.setCellValue(transactionList.get(row - 1).getCount());
			customerName.setCellValue(transactionList.get(row - 1).getCustomerName());
			paydate.setCellValue(transactionList.get(row - 1).getPayDate());
			authdate.setCellValue(transactionList.get(row - 1).getAuthDate());
			clntNum.setCellValue(transactionList.get(row - 1).getClntnum());
			reqnno.setCellValue(transactionList.get(row - 1).getReqnno());
			cheqno.setCellValue(transactionList.get(row - 1).getCheqno());
			payamt.setCellValue(transactionList.get(row - 1).getPayamt());
			reqntype.setCellValue(transactionList.get(row - 1).getReqntype());
			chdrnum.setCellValue(transactionList.get(row - 1).getChdrnum());
			ttmprcno.setCellValue(transactionList.get(row - 1).getTtmprcno());
			salutl.setCellValue(transactionList.get(row - 1).getSalutl());
			lgiVName.setCellValue(transactionList.get(row - 1).getLgivname());
			lSurname.setCellValue(transactionList.get(row - 1).getLsurname());
			cnttype.setCellValue(transactionList.get(row - 1).getCnttype());
			ctypedes.setCellValue(transactionList.get(row - 1).getCtypedes());
			agntnum.setCellValue(transactionList.get(row - 1).getAgntnum());
			lanno.setCellValue(transactionList.get(row - 1).getLanno());
			pymtsurc.setCellValue(transactionList.get(row - 1).getPymtsurc());
			netamt.setCellValue(transactionList.get(row - 1).getNetamt());
			bankacckey.setCellValue(transactionList.get(row - 1).getBankacckey());
			bankdesc.setCellValue(transactionList.get(row - 1).getBankdesc());
			bankkey.setCellValue(transactionList.get(row - 1).getBankkey());
			ifsc.setCellValue(transactionList.get(row - 1).getIfsc());
			descr.setCellValue(transactionList.get(row - 1).getDescr());
			cownnum.setCellValue(transactionList.get(row - 1).getCownnum());
			tdstot.setCellValue(transactionList.get(row - 1).getTdstot());
			gross.setCellValue(transactionList.get(row - 1).getGross());
			reqnbcde.setCellValue(transactionList.get(row - 1).getReqnbcde());
			dependentNo.setCellValue(transactionList.get(row - 1).getDependentNo());
			memberNo.setCellValue(transactionList.get(row - 1).getMemberNo());
			policyNumber.setCellValue(transactionList.get(row - 1).getPolicyNumber());
			masterCode.setCellValue(transactionList.get(row - 1).getMasterCode());
			subsnum.setCellValue(transactionList.get(row - 1).getSubsnum());
			spool.setCellValue(transactionList.get(row - 1).getSpoolName());
			
			
			spoolDate.setCellStyle(style1);
			master1rsAc.setCellStyle(style1);
			aCTf.setCellStyle(style1);
			master1rsifsc.setCellStyle(style1);
			ifscTf.setCellStyle(style1);
			master1rsName.setCellStyle(style1);
			oneRsNametf.setCellStyle(style1);
			bankStatus.setCellStyle(style1);
			ibankUploadTime.setCellStyle(style1);
			finalStatus.setCellStyle(style1);
			confirmationReceived.setCellStyle(style1);
			cordys.setCellStyle(style1);
			cordysDisbursalDate21.setCellStyle(style1);
			cordysReversal27.setCellStyle(style1);
			cordysStatus32.setCellStyle(style1);
			rejectionReason34.setCellStyle(style1);
			disbursalDate.setCellStyle(style1);
			statusDecision.setCellStyle(style1);
			remarks.setCellStyle(style1);
			status.setCellStyle(style1);
			utrn.setCellStyle(style1);
			countif.setCellStyle(style1);
			customerName.setCellStyle(style1);
			paydate.setCellStyle(style1);
			authdate.setCellStyle(style1);
			clntNum.setCellStyle(style1);
			reqnno.setCellStyle(style1);
			cheqno.setCellStyle(style1);
			payamt.setCellStyle(style1);
			reqntype.setCellStyle(style1);
			chdrnum.setCellStyle(style1);
			ttmprcno.setCellStyle(style1);
			salutl.setCellStyle(style1);
			lgiVName.setCellStyle(style1);
			lSurname.setCellStyle(style1);
			cnttype.setCellStyle(style1);
			ctypedes.setCellStyle(style1);
			agntnum.setCellStyle(style1);
			lanno.setCellStyle(style1);
			pymtsurc.setCellStyle(style1);
			netamt.setCellStyle(style1);
			bankacckey.setCellStyle(style1);
			bankdesc.setCellStyle(style1);
			bankkey.setCellStyle(style1);
			ifsc.setCellStyle(style1);
			descr.setCellStyle(style1);
			cownnum.setCellStyle(style1);
			tdstot.setCellStyle(style1);
			gross.setCellStyle(style1);
			reqnbcde.setCellStyle(style1);
			dependentNo.setCellStyle(style1);
			memberNo.setCellStyle(style1);
			policyNumber.setCellStyle(style1);
			masterCode.setCellStyle(style1);
			subsnum.setCellStyle(style1);
			spool.setCellStyle(style1);
			
		}

		Date date = Calendar.getInstance().getTime();
		DateFormat Formatter = new SimpleDateFormat("dd-MM-yyyy");
		String today = Formatter.format(date);

		try (FileOutputStream outputStream = new FileOutputStream(

				"//192.168.6.211//upload/GROUP ASIA Disbursal automation/Output/Group Asia Master File" + today + ".xlsx")) {
			workbook.write(outputStream);
			String fileName = "//192.168.6.211//upload/GROUP ASIA Disbursal automation/Output/Group Asia Master File" + today
					+ ".xlsx";
			File file = new File(fileName);
			//System.out.println("file name is............. " + file);
			String filename = file.toString();
			//System.out.println("filename is............. " + filename);
			outputStream.flush();
			outputStream.close();
			InputStreamResource resource = new InputStreamResource(new FileInputStream(file));
			return ResponseEntity.ok().header(HttpHeaders.CONTENT_DISPOSITION, "attachment;filename=" + file.getName())
					.contentLength(file.length()).body(resource);
		}

	}

}
