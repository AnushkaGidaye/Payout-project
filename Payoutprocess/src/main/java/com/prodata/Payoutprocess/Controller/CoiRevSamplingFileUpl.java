package com.prodata.Payoutprocess.Controller;

import java.util.ArrayList;
import java.util.List;

import javax.servlet.http.HttpSession;

import org.apache.poi.hssf.usermodel.HSSFRow;
import org.apache.poi.hssf.usermodel.HSSFSheet;
import org.apache.poi.hssf.usermodel.HSSFWorkbook;
import org.apache.poi.ss.usermodel.DataFormatter;
import org.apache.poi.xssf.usermodel.XSSFRow;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.namedparam.MapSqlParameterSource;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import com.prodata.Payoutprocess.Service.CoiReverReprocessService;
import com.prodata.Payoutprocess.Service.UploadProcessor;

@Service
public class CoiRevSamplingFileUpl implements UploadProcessor {

	@Autowired
	CoiReverReprocessService coiReverReprocessService;

	@Override
	public String processFile(MultipartFile file, HttpSession s) {

		try {
//			HSSFWorkbook workbook = new HSSFWorkbook(file.getInputStream());
//			HSSFSheet sheet = workbook.getSheetAt(0);

			XSSFWorkbook workbook = new XSSFWorkbook(file.getInputStream());
			XSSFSheet sheet = workbook.getSheetAt(0);
			List<String> excelColums = new ArrayList<String>();
			XSSFRow headerRow = sheet.getRow(0);
//			HSSFRow headerRow = sheet.getRow(0);

			DataFormatter formatter = new DataFormatter();

			for (int colIndx = 1; colIndx < headerRow.getLastCellNum(); colIndx++) {
				String header = formatter.formatCellValue(headerRow.getCell(colIndx));
				excelColums.add(header);
			}

//			System.out.println("Out");

			List<MapSqlParameterSource> paramList = new ArrayList<MapSqlParameterSource>();
			for (int rowIndx = 1; rowIndx < sheet.getPhysicalNumberOfRows(); rowIndx++) {

//				HSSFRow row = sheet.getRow(rowIndx);
				XSSFRow row = sheet.getRow(rowIndx);

//					String seqno = row.getCell(0) != null ? row.getCell(0).getStringCellValue() : "";

//					DataFormatter formatter = new DataFormatter();

				String paydate = formatter.formatCellValue(row.getCell(1));
				String authdate = formatter.formatCellValue(row.getCell(2));
				String clntnum = formatter.formatCellValue(row.getCell(3));
				String reqnno = formatter.formatCellValue(row.getCell(4));
				String cheqno = formatter.formatCellValue(row.getCell(5));
				String payamt = formatter.formatCellValue(row.getCell(6));
				String reqntype = formatter.formatCellValue(row.getCell(7));
				String chdrnum = formatter.formatCellValue(row.getCell(8));
				String ttmprcno = formatter.formatCellValue(row.getCell(9));
				String salutl = formatter.formatCellValue(row.getCell(10));
				String lgivname = formatter.formatCellValue(row.getCell(11));
				String lsurename = formatter.formatCellValue(row.getCell(12));
				String cltaddr01 = formatter.formatCellValue(row.getCell(13));
				String cltaddr02 = formatter.formatCellValue(row.getCell(14));
				String cltaddr03 = formatter.formatCellValue(row.getCell(15));
				String cltaddr04 = formatter.formatCellValue(row.getCell(16));
				String cltaddr05 = formatter.formatCellValue(row.getCell(17));
				String landmark = formatter.formatCellValue(row.getCell(18));
				String cltpcode = formatter.formatCellValue(row.getCell(19));
				String rmblphone = formatter.formatCellValue(row.getCell(20));
				String stdhome01 = formatter.formatCellValue(row.getCell(21));
				String stdhome02 = formatter.formatCellValue(row.getCell(22));
				String homeph01 = formatter.formatCellValue(row.getCell(23));
				String homeph02 = formatter.formatCellValue(row.getCell(24));
				String description = formatter.formatCellValue(row.getCell(25));
				String cnttype = formatter.formatCellValue(row.getCell(26));
				String ctypedesc = formatter.formatCellValue(row.getCell(27));
				String agntnum = formatter.formatCellValue(row.getCell(28));
				String aggivname = formatter.formatCellValue(row.getCell(29));
				String agsurname = formatter.formatCellValue(row.getCell(30));
				String agntad01 = formatter.formatCellValue(row.getCell(31));
				String agntad02 = formatter.formatCellValue(row.getCell(32));
				String agntad03 = formatter.formatCellValue(row.getCell(33));
				String agntad04 = formatter.formatCellValue(row.getCell(34));
				String agntad05 = formatter.formatCellValue(row.getCell(35));
				String lndmark = formatter.formatCellValue(row.getCell(36));
				String pcode = formatter.formatCellValue(row.getCell(37));
				String grossprem = formatter.formatCellValue(row.getCell(38));
				String pmiscchg = formatter.formatCellValue(row.getCell(39));
				String sduty = formatter.formatCellValue(row.getCell(40));
				String asgnind = formatter.formatCellValue(row.getCell(41));
				String cpdate = formatter.formatCellValue(row.getCell(42));
				String sinstamt = formatter.formatCellValue(row.getCell(43));
				String ptdate = formatter.formatCellValue(row.getCell(44));
				String splindic = formatter.formatCellValue(row.getCell(45));
				String mbnkref = formatter.formatCellValue(row.getCell(46));
				String rstaflag = formatter.formatCellValue(row.getCell(47));
				String rinternet = formatter.formatCellValue(row.getCell(48));
				String emailoff = formatter.formatCellValue(row.getCell(49));
				String agstdhom01 = formatter.formatCellValue(row.getCell(50));
				String agstdhom02 = formatter.formatCellValue(row.getCell(51));
				String aghomeph01 = formatter.formatCellValue(row.getCell(52));
				String aghomeph02 = formatter.formatCellValue(row.getCell(53));
				String agemailoff = formatter.formatCellValue(row.getCell(54));
				String pymtsurc = formatter.formatCellValue(row.getCell(55));
				String adsc01 = formatter.formatCellValue(row.getCell(56));
				String adsc02 = formatter.formatCellValue(row.getCell(57));
				String adsc03 = formatter.formatCellValue(row.getCell(58));
				String adsc04 = formatter.formatCellValue(row.getCell(59));
				String adsc05 = formatter.formatCellValue(row.getCell(60));
				String adsc06 = formatter.formatCellValue(row.getCell(61));
				String adsc07 = formatter.formatCellValue(row.getCell(62));
				String adsc08 = formatter.formatCellValue(row.getCell(63));
				String adsc09 = formatter.formatCellValue(row.getCell(64));
				String adsc10 = formatter.formatCellValue(row.getCell(65));
				String for_att_of = formatter.formatCellValue(row.getCell(66));
				String netamt = formatter.formatCellValue(row.getCell(67));
				String bankacckey = formatter.formatCellValue(row.getCell(68));
				String ifsc = formatter.formatCellValue(row.getCell(69));
				String bankkey = formatter.formatCellValue(row.getCell(70));
				String bankdesc = formatter.formatCellValue(row.getCell(71));
				String branchdesc = formatter.formatCellValue(row.getCell(72));
				String bankaccdsc = formatter.formatCellValue(row.getCell(73));
				String remittype = formatter.formatCellValue(row.getCell(74));
				String recdate = formatter.formatCellValue(row.getCell(75));
				String authcode = formatter.formatCellValue(row.getCell(76));
				String collamt = formatter.formatCellValue(row.getCell(77));
				String vendorName = formatter.formatCellValue(row.getCell(78));
				String acNo = formatter.formatCellValue(row.getCell(79));
				String mailLot = formatter.formatCellValue(row.getCell(80));
				String descr = formatter.formatCellValue(row.getCell(81));
				String ipruRermark = formatter.formatCellValue(row.getCell(82));
				String status = formatter.formatCellValue(row.getCell(83));
				String output = formatter.formatCellValue(row.getCell(84));
				String shift = formatter.formatCellValue(row.getCell(85));
				String statcode = formatter.formatCellValue(row.getCell(86));
				String cownnum = formatter.formatCellValue(row.getCell(87));
				String asgnnum = formatter.formatCellValue(row.getCell(88));
				String bnyclt = formatter.formatCellValue(row.getCell(89));
				String prmdetails = formatter.formatCellValue(row.getCell(90));
				String mlresind = formatter.formatCellValue(row.getCell(91));
				String chdrstcd_e = formatter.formatCellValue(row.getCell(92));
				String noteline01 = formatter.formatCellValue(row.getCell(93));
				String noteline02 = formatter.formatCellValue(row.getCell(94));
				String noteline03 = formatter.formatCellValue(row.getCell(95));
				String noteline04 = formatter.formatCellValue(row.getCell(96));
				String noteline05 = formatter.formatCellValue(row.getCell(97));
				String zisolname = formatter.formatCellValue(row.getCell(98));
				String time = formatter.formatCellValue(row.getCell(99));
				String audit = formatter.formatCellValue(row.getCell(100));
				String auditReason = formatter.formatCellValue(row.getCell(101));
				String finalRemark = formatter.formatCellValue(row.getCell(102));
				String crossRefPolicyNo = formatter.formatCellValue(row.getCell(103));
				String remark = formatter.formatCellValue(row.getCell(104));
				String reason = formatter.formatCellValue(row.getCell(105));
				String customerName = formatter.formatCellValue(row.getCell(106));
				String spoolName = formatter.formatCellValue(row.getCell(107));
				String accountNo = formatter.formatCellValue(row.getCell(108));
				String discrepancyReason = formatter.formatCellValue(row.getCell(109));
				String samplerName = formatter.formatCellValue(row.getCell(109));
				String discrepancyReason1 = formatter.formatCellValue(row.getCell(109));
				String fileName = formatter.formatCellValue(row.getCell(109));
				String ifscCode = formatter.formatCellValue(row.getCell(110));
				String tdstot = formatter.formatCellValue(row.getCell(111));
				String gross = formatter.formatCellValue(row.getCell(112));
				String rs1Name = formatter.formatCellValue(row.getCell(113));
				String oStatus = formatter.formatCellValue(row.getCell(114));
				String remarkOners = formatter.formatCellValue(row.getCell(115));
				String odate = formatter.formatCellValue(row.getCell(116));
				String tfAcno = formatter.formatCellValue(row.getCell(117));
				String tfIfsccode = formatter.formatCellValue(row.getCell(118));
				String trueFalse = formatter.formatCellValue(row.getCell(119));
				String finalRemarkOners = formatter.formatCellValue(row.getCell(120));
				String originalNameRS1 = formatter.formatCellValue(row.getCell(121));
				String sampling = formatter.formatCellValue(row.getCell(122));
				String remark1 = formatter.formatCellValue(row.getCell(123));

				coiReverReprocessService.insertspool(paydate, authdate, clntnum, reqnno, cheqno, payamt, reqntype,
						chdrnum, ttmprcno, salutl, lgivname, lsurename, cltaddr01, cltaddr02, cltaddr03, cltaddr04,
						cltaddr05, landmark, cltpcode, rmblphone, stdhome01, stdhome02, homeph01, homeph02, description,
						cnttype, ctypedesc, agntnum, aggivname, agsurname, agntad01, agntad02, agntad03, agntad04,
						agntad05, lndmark, pcode, grossprem, pmiscchg, sduty, asgnind, cpdate, sinstamt, ptdate,
						splindic, mbnkref, rstaflag, rinternet, emailoff, agstdhom01, agstdhom02, aghomeph01,
						aghomeph02, agemailoff, pymtsurc, adsc01, adsc02, adsc03, adsc04, adsc05, adsc06, adsc07,
						adsc08, adsc09, adsc10, for_att_of, netamt, bankacckey, ifsc, bankkey, bankdesc, branchdesc,
						bankaccdsc, remittype, recdate, authcode, collamt, vendorName, acNo, mailLot, descr,
						ipruRermark, status, output, shift, statcode, cownnum, asgnnum, bnyclt, prmdetails, mlresind,
						chdrstcd_e, noteline01, noteline02, noteline03, noteline04, noteline05, zisolname, time, audit,
						auditReason, finalRemark, crossRefPolicyNo, remark, reason, customerName, spoolName, accountNo,
						discrepancyReason, samplerName, discrepancyReason1, fileName, ifscCode, tdstot, gross, rs1Name,
						oStatus, remarkOners, odate, tfAcno, tfIfsccode, trueFalse, finalRemarkOners, originalNameRS1,
						sampling, remark1, paramList);

			}

			coiReverReprocessService.insertspool(paramList, s);
		}

		catch (Exception e) {
			e.printStackTrace();
			return "column";
		}
		return "sucessspool";
	}

}
