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
import com.prodata.Payoutprocess.model.ElectronicModel;
import com.prodata.Payoutprocess.model.FreelookModel;
import com.prodata.Payoutprocess.repo.FreelookRepo;

@Service
public class ElectronicPaymentDataExport implements ExportProcessor{
	
@Autowired
FreelookRepo freelookRepo;
 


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



	XSSFFont font = workbook.createFont();
	font.setFontName("Calibri");
	font.setFontHeightInPoints((short) 11);
	font.setBold(true);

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

	XSSFCellStyle style1 = workbook.createCellStyle();
	style1.setFont(font);
	style1.setDataFormat(fmt2.getFormat("@"));
	style1.setBorderTop(BorderStyle.THIN);
	style1.setBorderBottom(BorderStyle.THIN);
	style1.setBorderRight(BorderStyle.THIN);
	style1.setBorderLeft(BorderStyle.THIN);

	headerCell1.setCellValue("PayDateNew");
	headerCell1.setCellStyle(style);

	headerCell2.setCellValue("AuthDateNew");
	headerCell2.setCellStyle(style);

	headerCell3.setCellValue("ClntNum");
	headerCell3.setCellStyle(style);

	headerCell4.setCellValue("ReqnNo");
	headerCell4.setCellStyle(style);

	headerCell5.setCellValue("PayAmt");
	headerCell5.setCellStyle(style);

	headerCell6.setCellValue("ReqnType");
	headerCell6.setCellStyle(style);

	headerCell7.setCellValue("Mode");
	headerCell7.setCellStyle(style);

	headerCell8.setCellValue("ChdrNum");
	headerCell8.setCellStyle(style);

	headerCell9.setCellValue("TtmPrcNo");
	headerCell9.setCellStyle(style);

	headerCell10.setCellValue("Salutl");
	headerCell10.setCellStyle(style);

	headerCell11.setCellValue("LgivName");
	headerCell11.setCellStyle(style);

	headerCell12.setCellValue("LsurName");
	headerCell12.setCellStyle(style);

	headerCell13.setCellValue("CustomerName");
	headerCell13.setCellStyle(style);

	headerCell14.setCellValue("CltAddr01");
	headerCell14.setCellStyle(style);

	headerCell15.setCellValue("CltAddr02");
	headerCell15.setCellStyle(style);

	headerCell16.setCellValue("CltAddr03");
	headerCell16.setCellStyle(style);

	headerCell17.setCellValue("CltAddr04");
	headerCell17.setCellStyle(style);

	headerCell18.setCellValue("CltAddr05");
	headerCell18.setCellStyle(style);

	headerCell19.setCellValue("Landmark");
	headerCell19.setCellStyle(style);

	headerCell20.setCellValue("CltPCode");
	headerCell20.setCellStyle(style);

	headerCell21.setCellValue("RmblPhone");
	headerCell21.setCellStyle(style);

	headerCell22.setCellValue("CntType");
	headerCell22.setCellStyle(style);

	headerCell23.setCellValue("CtypeDes");
	headerCell23.setCellStyle(style);

	headerCell24.setCellValue("AgntNum");
	headerCell24.setCellStyle(style);

	headerCell25.setCellValue("AgGivName");
	headerCell25.setCellStyle(style);

	headerCell26.setCellValue("AgSurName");
	headerCell26.setCellStyle(style);

	headerCell27.setCellValue("PmiscChg");
	headerCell27.setCellStyle(style);

	headerCell28.setCellValue("SDuty");
	headerCell28.setCellStyle(style);

	headerCell29.setCellValue("SinstAmt");
	headerCell29.setCellStyle(style);

	headerCell30.setCellValue("MbnkRef");
	headerCell30.setCellStyle(style);

	headerCell31.setCellValue("RInternet");
	headerCell31.setCellStyle(style);

	headerCell32.setCellValue("EmailOff");
	headerCell32.setCellStyle(style);

	headerCell33.setCellValue("PymtSurc");
	headerCell33.setCellStyle(style);

	headerCell34.setCellValue("Adsc01");
	headerCell34.setCellStyle(style);

	headerCell35.setCellValue("BankAccKey");
	headerCell35.setCellStyle(style);

	headerCell36.setCellValue("IFSC");
	headerCell36.setCellStyle(style);

	headerCell37.setCellValue("BankKey");
	headerCell37.setCellStyle(style);

	headerCell38.setCellValue("BankDesc");
	headerCell38.setCellStyle(style);

	headerCell39.setCellValue("BranchDesc");
	headerCell39.setCellStyle(style);

	headerCell40.setCellValue("BankAccDsc");
	headerCell40.setCellStyle(style);

	headerCell41.setCellValue("RemitType");
	headerCell41.setCellStyle(style);

	headerCell42.setCellValue("ZisolName");
	headerCell42.setCellStyle(style);

	headerCell43.setCellValue("Descr");
	headerCell43.setCellStyle(style);

	headerCell44.setCellValue("TdsTot");
	headerCell44.setCellStyle(style);

	headerCell45.setCellValue("Gross");
	headerCell45.setCellStyle(style);


	
	List<ElectronicModel> transactionList = freelookRepo.ElectronicPaymentDatafile(startdate, enddate);
	for (int row = 1; row <= transactionList.size(); row++) {
		XSSFRow empDataRow = sheet.createRow(row);

		XSSFCell payDateNew = empDataRow.createCell(0);
		XSSFCell authDateNew = empDataRow.createCell(1);
		XSSFCell clntNum = empDataRow.createCell(2);
		XSSFCell reqnNo = empDataRow.createCell(3);
		XSSFCell payAmt = empDataRow.createCell(4);
		XSSFCell reqnType = empDataRow.createCell(5);
		XSSFCell mode = empDataRow.createCell(6);
		XSSFCell chdrNum = empDataRow.createCell(7);
		XSSFCell ttmPrcNo = empDataRow.createCell(8);
		XSSFCell salutl = empDataRow.createCell(9);
		XSSFCell lgivName = empDataRow.createCell(10);
		XSSFCell lSurname = empDataRow.createCell(11);
		XSSFCell customerName = empDataRow.createCell(12);
		XSSFCell cltAddr01 = empDataRow.createCell(13);
		XSSFCell cltAddr02 = empDataRow.createCell(14);
		XSSFCell cltAddr03 = empDataRow.createCell(15);
		XSSFCell cltAddr04 = empDataRow.createCell(16);
		XSSFCell cltAddr05 = empDataRow.createCell(17);
		XSSFCell landmark = empDataRow.createCell(18);
		XSSFCell cltPCode = empDataRow.createCell(19);
		XSSFCell rmblPhone = empDataRow.createCell(20);
		XSSFCell cntType = empDataRow.createCell(21);
		XSSFCell cTypeDes = empDataRow.createCell(22);
		XSSFCell agntNum = empDataRow.createCell(23);
		XSSFCell agGivName = empDataRow.createCell(24);
		XSSFCell agSurname = empDataRow.createCell(25);
		XSSFCell pMiscChg = empDataRow.createCell(26);
		XSSFCell sDuty = empDataRow.createCell(27);
		XSSFCell sInstAmt = empDataRow.createCell(28);
		XSSFCell mBnkRef = empDataRow.createCell(29);
		XSSFCell rInternet = empDataRow.createCell(30);
		XSSFCell emailOff = empDataRow.createCell(31);
		XSSFCell pymtSurc = empDataRow.createCell(32);
		XSSFCell adSc01 = empDataRow.createCell(33);
		XSSFCell bankAccKey = empDataRow.createCell(34);
		XSSFCell ifsc = empDataRow.createCell(35);
		XSSFCell bankKey = empDataRow.createCell(36);
		XSSFCell bankDesc = empDataRow.createCell(37);
		XSSFCell branchDesc = empDataRow.createCell(38);
		XSSFCell bankAccDsc = empDataRow.createCell(39);
		XSSFCell remitType = empDataRow.createCell(40);
		XSSFCell zIsolName = empDataRow.createCell(41);
		XSSFCell descr = empDataRow.createCell(42);
		XSSFCell tdsTot = empDataRow.createCell(43);
		XSSFCell gross = empDataRow.createCell(44);

					
	 	payDateNew.setCellValue(transactionList.get(row - 1).getPayDateNew());
		authDateNew.setCellValue(transactionList.get(row - 1).getAuthDateNew());
		clntNum.setCellValue(transactionList.get(row - 1).getClntNum());
		reqnNo.setCellValue(transactionList.get(row - 1).getReqnNo());
		payAmt.setCellValue(transactionList.get(row - 1).getPayAmt());
		reqnType.setCellValue(transactionList.get(row - 1).getReqnType());
		mode.setCellValue(transactionList.get(row - 1).getMode());
		chdrNum.setCellValue(transactionList.get(row - 1).getChdrNum());
		ttmPrcNo.setCellValue(transactionList.get(row - 1).getTtmPrcNo());
		salutl.setCellValue(transactionList.get(row - 1).getSalutl());
		lgivName.setCellValue(transactionList.get(row - 1).getLgivName());
		lSurname.setCellValue(transactionList.get(row - 1).getlSurname());
		customerName.setCellValue(transactionList.get(row - 1).getCustomerName());
		cltAddr01.setCellValue(transactionList.get(row - 1).getCltAddr01());
		cltAddr02.setCellValue(transactionList.get(row - 1).getCltAddr02());
		cltAddr03.setCellValue(transactionList.get(row - 1).getCltAddr03());
		cltAddr04.setCellValue(transactionList.get(row - 1).getCltAddr04());
		cltAddr05.setCellValue(transactionList.get(row - 1).getCltAddr05());
		landmark.setCellValue(transactionList.get(row - 1).getLandmark());
		cltPCode.setCellValue(transactionList.get(row - 1).getCltPCode());
		rmblPhone.setCellValue(transactionList.get(row - 1).getRmblPhone());
		cntType.setCellValue(transactionList.get(row - 1).getCntType());
		cTypeDes.setCellValue(transactionList.get(row - 1).getcTypeDes());
		agntNum.setCellValue(transactionList.get(row - 1).getAgntNum());
		agGivName.setCellValue(transactionList.get(row - 1).getAgGivName());
		agSurname.setCellValue(transactionList.get(row - 1).getAgSurname());
		pMiscChg.setCellValue(transactionList.get(row - 1).getpMiscChg());
		sDuty.setCellValue(transactionList.get(row - 1).getsDuty());
		sInstAmt.setCellValue(transactionList.get(row - 1).getsInstAmt());
		mBnkRef.setCellValue(transactionList.get(row - 1).getmBnkRef());
		rInternet.setCellValue(transactionList.get(row - 1).getrInternet());
		emailOff.setCellValue(transactionList.get(row - 1).getEmailOff());
		pymtSurc.setCellValue(transactionList.get(row - 1).getPymtSurc());
		adSc01.setCellValue(transactionList.get(row - 1).getAdSc01());
		bankAccKey.setCellValue(transactionList.get(row - 1).getBankAccKey());
		ifsc.setCellValue(transactionList.get(row - 1).getIfsc());
		bankKey.setCellValue(transactionList.get(row - 1).getBankKey());
		bankDesc.setCellValue(transactionList.get(row - 1).getBankDesc());
		branchDesc.setCellValue(transactionList.get(row - 1).getBranchDesc());
		bankAccDsc.setCellValue(transactionList.get(row - 1).getBankAccDsc());
		remitType.setCellValue(transactionList.get(row - 1).getRemitType());
		zIsolName.setCellValue(transactionList.get(row - 1).getzIsolName());
		descr.setCellValue(transactionList.get(row - 1).getDescr());
		tdsTot.setCellValue(transactionList.get(row - 1).getTdsTot());
		gross.setCellValue(transactionList.get(row - 1).getGross());

		 
	  	}
	

	Date date = Calendar.getInstance().getTime();
	DateFormat Formatter = new SimpleDateFormat("dd-MM-yyyy");
	String today = Formatter.format(date);

	try (FileOutputStream outputStream = new FileOutputStream(

			"//192.168.6.211//upload/payout/Cncbased Export/FL-CFI/Electronic Payment Data" + today + ".xls")) {
	
		workbook.write(outputStream);
		String fileName = "//192.168.6.211//upload/payout/Cncbased Export/FL-CFI/Electronic Payment Data" + today
				+ ".xls";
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

