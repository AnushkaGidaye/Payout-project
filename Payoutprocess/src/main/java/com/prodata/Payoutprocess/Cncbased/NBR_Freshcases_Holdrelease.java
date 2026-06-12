package com.prodata.Payoutprocess.Cncbased;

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
import org.springframework.stereotype.Service;

import com.prodata.Payoutprocess.Service.ExportProcessor;
import com.prodata.Payoutprocess.model.NbrModel;
import com.prodata.Payoutprocess.repo.NbrRepo;

@Service
public class NBR_Freshcases_Holdrelease implements ExportProcessor {

	@Autowired
	NbrRepo NbrRepo;
	
	@Override
	public ResponseEntity<InputStreamResource> fileexport(String startdate, String enddate, HttpSession s)
			throws IOException {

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
		
        rowHeader.setHeightInPoints(17);          //

		XSSFFont font = workbook.createFont();
		font.setFontName("Calibri");
		font.setFontHeightInPoints((short) 11);
		font.setBold(false);

		XSSFFont font1 = workbook.createFont();
		font1.setFontName("Calibri");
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
        style.setWrapText(false);              //
		
		XSSFCellStyle style1 = workbook.createCellStyle();
		style1.setFont(font);
		style1.setDataFormat(fmt2.getFormat("@"));
		style1.setBorderTop(BorderStyle.THIN);
		style1.setBorderBottom(BorderStyle.THIN);
		style1.setBorderRight(BorderStyle.THIN);
		style1.setBorderLeft(BorderStyle.THIN);
		
		headerCell1.setCellValue("Recd date");
		headerCell1.setCellStyle(style);

		headerCell2.setCellValue("Call log date");
		headerCell2.setCellStyle(style);

		headerCell3.setCellValue("Call type");
		headerCell3.setCellStyle(style);

		headerCell4.setCellValue("Subtype");
		headerCell4.setCellStyle(style);

		headerCell5.setCellValue("Call category");
		headerCell5.setCellStyle(style);

		headerCell6.setCellValue("Call id");
		headerCell6.setCellStyle(style);

		headerCell7.setCellValue("Policy no");
		headerCell7.setCellStyle(style);

		headerCell8.setCellValue("Owner");
		headerCell8.setCellStyle(style);

		headerCell9.setCellValue("Call source");
		headerCell9.setCellStyle(style);

		headerCell10.setCellValue("Location1");
		headerCell10.setCellStyle(style);

		headerCell11.setCellValue("State");
		headerCell11.setCellStyle(style);

		headerCell12.setCellValue("Cust id");
		headerCell12.setCellStyle(style);

		headerCell13.setCellValue("Application no");
		headerCell13.setCellStyle(style);

		headerCell14.setCellValue("Days");
		headerCell14.setCellStyle(style);

		headerCell15.setCellValue("Day Ageing");
		headerCell15.setCellStyle(style);

		headerCell16.setCellValue("Agent_Id");
		headerCell16.setCellStyle(style);

		headerCell17.setCellValue("Final Remarks");
		headerCell17.setCellStyle(style);

		headerCell18.setCellValue("Third party");
		headerCell18.setCellStyle(style);

		headerCell19.setCellValue("PB");
		headerCell19.setCellStyle(style);

		headerCell20.setCellValue("Owner Name");
		headerCell20.setCellStyle(style);

		headerCell21.setCellValue("Receipt Number");
		headerCell21.setCellStyle(style);

		headerCell22.setCellValue("Pay Type");
		headerCell22.setCellStyle(style);

		headerCell23.setCellValue("Receipt Date");
		headerCell23.setCellStyle(style);

		headerCell24.setCellValue("Col amount");
		headerCell24.setCellStyle(style);

		headerCell25.setCellValue("Cheque no");
		headerCell25.setCellStyle(style);

		headerCell26.setCellValue("Cheque type");
		headerCell26.setCellStyle(style);

		headerCell27.setCellValue("BankCode");
		headerCell27.setCellStyle(style);

		headerCell28.setCellValue("Policy amount");
		headerCell28.setCellStyle(style);

		headerCell29.setCellValue("Final Amount");
		headerCell29.setCellStyle(style);

		headerCell30.setCellValue("Medical charges");
		headerCell30.setCellStyle(style);

		headerCell31.setCellValue("Medical flag");
		headerCell31.setCellStyle(style);

		headerCell32.setCellValue("Medical");
		headerCell32.setCellStyle(style);

		headerCell33.setCellValue("Policy Status");
		headerCell33.setCellStyle(style);

		headerCell34.setCellValue("Authcode");
		headerCell34.setCellStyle(style);

		headerCell35.setCellValue("NM_code");
		headerCell35.setCellStyle(style);

		headerCell36.setCellValue("Call desc");
		headerCell36.setCellStyle(style);

		headerCell37.setCellValue("Hold Reason");
		headerCell37.setCellStyle(style);

		headerCell38.setCellValue("PRN");
		headerCell38.setCellStyle(style);

		headerCell39.setCellValue("Remarks");
		headerCell39.setCellStyle(style);

		headerCell40.setCellValue("Assignment Remark");
		headerCell40.setCellStyle(style);

		headerCell41.setCellValue("Cordy_PRN");
		headerCell41.setCellStyle(style);

		headerCell42.setCellValue("Status");
		headerCell42.setCellStyle(style);

		headerCell43.setCellValue("Vendor");
		headerCell43.setCellStyle(style);

		headerCell44.setCellValue("Vendor2");
		headerCell44.setCellStyle(style);

		headerCell45.setCellValue("Account no");
		headerCell45.setCellStyle(style);

		headerCell46.setCellValue("IFSC code");
		headerCell46.setCellStyle(style);

		headerCell47.setCellValue("Cordy_NM_code");
		headerCell47.setCellStyle(style);

		headerCell48.setCellValue("Mode");
		headerCell48.setCellStyle(style);

		headerCell49.setCellValue("Re.1 checking");
		headerCell49.setCellStyle(style);

		headerCell50.setCellValue("STP");
		headerCell50.setCellStyle(style);
		
		List<NbrModel> transactionList = NbrRepo.NBRFreshcasesFile(startdate, enddate);
        for (int row = 1; row <= transactionList.size(); row++) {
            XSSFRow empDataRow = sheet.createRow(row);

		    NbrModel data = transactionList.get(row - 1);
		    
		    XSSFCell recdate = empDataRow.createCell(0);
		    XSSFCell calllogdate = empDataRow.createCell(1);
		    XSSFCell calltype = empDataRow.createCell(2);
		    XSSFCell subtype = empDataRow.createCell(3);
		    XSSFCell callcategory = empDataRow.createCell(4);
		    XSSFCell callid = empDataRow.createCell(5);
		    XSSFCell policyno = empDataRow.createCell(6);
		    XSSFCell owner = empDataRow.createCell(7);
		    XSSFCell callsource = empDataRow.createCell(8);
		    XSSFCell location1 = empDataRow.createCell(9);
		    XSSFCell state = empDataRow.createCell(10);
		    XSSFCell custid = empDataRow.createCell(11);
		    XSSFCell applicationno = empDataRow.createCell(12);
		    XSSFCell days = empDataRow.createCell(13);
		    XSSFCell dayageing = empDataRow.createCell(14);
		    XSSFCell agentid = empDataRow.createCell(15);
		    XSSFCell finalremarks = empDataRow.createCell(16);
		    XSSFCell thirdparty = empDataRow.createCell(17);
		    XSSFCell pb = empDataRow.createCell(18);
		    XSSFCell ownername = empDataRow.createCell(19);
		    XSSFCell receiptnumber = empDataRow.createCell(20);
		    XSSFCell paytype = empDataRow.createCell(21);
		    XSSFCell receiptdate = empDataRow.createCell(22);
		    XSSFCell colamount = empDataRow.createCell(23);
		    XSSFCell chequeno = empDataRow.createCell(24);
		    XSSFCell chequetype = empDataRow.createCell(25);
		    XSSFCell bankcode = empDataRow.createCell(26);
		    XSSFCell policyamount = empDataRow.createCell(27);
		    XSSFCell finalamount = empDataRow.createCell(28);
		    XSSFCell medicalcharges = empDataRow.createCell(29);
		    XSSFCell medicalflag = empDataRow.createCell(30);
		    XSSFCell medical = empDataRow.createCell(31);
		    XSSFCell policystatus = empDataRow.createCell(32);
		    XSSFCell authcode = empDataRow.createCell(33);
		    XSSFCell nmcode1 = empDataRow.createCell(34);
		    XSSFCell calldesc = empDataRow.createCell(35);
		    XSSFCell holdreason = empDataRow.createCell(36);
		    XSSFCell prn = empDataRow.createCell(37);
		    XSSFCell remark = empDataRow.createCell(38);
		    XSSFCell assignmentremark = empDataRow.createCell(39);
		    XSSFCell cordyprn = empDataRow.createCell(40);
		    XSSFCell status = empDataRow.createCell(41);
		    XSSFCell vendor = empDataRow.createCell(42);
		    XSSFCell vendor2 = empDataRow.createCell(43);
		    XSSFCell accountno = empDataRow.createCell(44);
		    XSSFCell ifsccode = empDataRow.createCell(45);
		    XSSFCell nmcode2 = empDataRow.createCell(46);
		    XSSFCell mode = empDataRow.createCell(47);
		    XSSFCell re1checking = empDataRow.createCell(48);
		    XSSFCell stp = empDataRow.createCell(49);
		    
		    
		    recdate.setCellValue(data.getRecvddatedateformat());
		    calllogdate.setCellValue(data.getCalllogDate());
		    calltype.setCellValue(data.getCalltype());
		    subtype.setCellValue(data.getSubtype());
		    callcategory.setCellValue(data.getCallcategory());
		    callid.setCellValue(data.getCallid());
		    policyno.setCellValue(data.getPolicyno());
		    owner.setCellValue(data.getOwner());
		    callsource.setCellValue(data.getCallsource());
		    location1.setCellValue(data.getLocation1());
		    state.setCellValue(data.getState());
		    custid.setCellValue(data.getCustid());
		    applicationno.setCellValue(data.getApplicationno());
		    days.setCellValue(data.getDays());
		    dayageing.setCellValue(data.getDayAgeing());
		    agentid.setCellValue(data.getAgentid());
		    finalremarks.setCellValue(data.getFinalRemark());   
		    thirdparty.setCellValue(data.getThirdPartyCase()); 
		    pb.setCellValue(data.getPbCases());                
		    ownername.setCellValue(data.getAssigneeName());   
		    receiptnumber.setCellValue(data.getCollectionReceipt_Number()); 
		    paytype.setCellValue(data.getpAY_TYPE());                       
		    receiptdate.setCellValue(data.getCollectionReceipt_Date());     
		    colamount.setCellValue(data.getCollectionOrig_Amount());        
		    chequeno.setCellValue(data.getCollection_cheque_number());      
		    chequetype.setCellValue(data.getCollectionCheque_Type());       
		    bankcode.setCellValue(data.getBankcode());                     
		    policyamount.setCellValue(data.getAmount());                    
		    finalamount.setCellValue(data.getFinalAmount());
		    medicalcharges.setCellValue(data.getMedicalCharges());
		    medicalflag.setCellValue(data.getMedicalFlag());
		    medical.setCellValue(data.getMedical());
		    policystatus.setCellValue(data.getContractPolicy_status());    
		    authcode.setCellValue(data.getAuthDate());                      
		    nmcode1.setCellValue(data.getNmCode());
		    calldesc.setCellValue(data.getCloseDesc());                     
		    holdreason.setCellValue(data.getHoldReason());
		    prn.setCellValue(data.getPrn());
		    remark.setCellValue(data.getRemark());
		    assignmentremark.setCellValue(data.getAssignmentRemark());
		    cordyprn.setCellValue(data.getCordyprn());                  
		    status.setCellValue(data.getCurrent_Status());                  
		    vendor.setCellValue(data.getVendor());                       
		    vendor2.setCellValue(data.getVendor2());              
		    accountno.setCellValue(data.getAccountNo());
		    ifsccode.setCellValue(data.getIfscCode());
		    nmcode2.setCellValue(data.getCordyNmCode());
		    mode.setCellValue(data.getMode());
		    re1checking.setCellValue(data.getRe1Checking());
		    stp.setCellValue(data.getStp());
		    
		    
		    recdate.setCellStyle(style1);
		    calllogdate.setCellStyle(style1);
		    calltype.setCellStyle(style1);
		    subtype.setCellStyle(style1);
		    callcategory.setCellStyle(style1);
		    callid.setCellStyle(style1);
		    policyno.setCellStyle(style1);
		    owner.setCellStyle(style1);
		    callsource.setCellStyle(style1);
		    location1.setCellStyle(style1);
		    state.setCellStyle(style1);
		    custid.setCellStyle(style1);
		    applicationno.setCellStyle(style1);
		    days.setCellStyle(style1);
		    dayageing.setCellStyle(style1);
		    agentid.setCellStyle(style1);
		    finalremarks.setCellStyle(style1);
		    thirdparty.setCellStyle(style1);
		    pb.setCellStyle(style1);
		    ownername.setCellStyle(style1);
		    receiptnumber.setCellStyle(style1);
		    paytype.setCellStyle(style1);
		    receiptdate.setCellStyle(style1);
		    colamount.setCellStyle(style1);
		    chequeno.setCellStyle(style1);
		    chequetype.setCellStyle(style1);
		    bankcode.setCellStyle(style1);
		    policyamount.setCellStyle(style1);
		    finalamount.setCellStyle(style1);
		    medicalcharges.setCellStyle(style1);
		    medicalflag.setCellStyle(style1);
		    medical.setCellStyle(style1);
		    policystatus.setCellStyle(style1);
		    authcode.setCellStyle(style1);
		    nmcode1.setCellStyle(style1);
		    calldesc.setCellStyle(style1);
		    holdreason.setCellStyle(style1);
		    prn.setCellStyle(style1);
		    remark.setCellStyle(style1);
		    assignmentremark.setCellStyle(style1);
		    cordyprn.setCellStyle(style1);
		    status.setCellStyle(style1);
		    vendor.setCellStyle(style1);
		    vendor2.setCellStyle(style1);
		    accountno.setCellStyle(style1);
		    ifsccode.setCellStyle(style1);
		    nmcode2.setCellStyle(style1);
		    mode.setCellStyle(style1);
		    re1checking.setCellStyle(style1);
		    stp.setCellStyle(style1);
	  	}


for (int i = 0; i <= 50; i++) {             //added
    sheet.autoSizeColumn(i);
}

//   workbook.write(fileOut);

	Date date = Calendar.getInstance().getTime();
	DateFormat Formatter = new SimpleDateFormat("dd-MM-yyyy");
	String today = Formatter.format(date);

	try (FileOutputStream outputStream = new FileOutputStream(
			 
//			"//C://Users/DELL/Desktop/branch/MISNBR" + today + ".xlsx")) {

			"//192.168.6.211//upload/payout/Cncbased Export/FL-CFI/MISNBR" + today + ".xlsx")) {
		
	//	"C:\\NBROUTPUT\\NBR_Freshcases_Holdrelease_" + today + ".xlsx")) {
		workbook.write(outputStream);
		
	//	String fileName ="C:\\\\NBROUTPUT\\\\NBR_Freshcases_Holdrelease_" + today 
		String fileName = "//192.168.6.211//upload/payout/Cncbased Export/FL-CFI/MISNBR" + today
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
