package com.prodata.Payoutprocess.Disbursal;

import java.util.ArrayList;
import java.util.List;

import javax.servlet.http.HttpSession;

import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.DataFormatter;
import org.apache.poi.xssf.usermodel.XSSFRow;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.namedparam.MapSqlParameterSource;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import com.prodata.Payoutprocess.Service.GroupAsiaService;
import com.prodata.Payoutprocess.Service.UploadProcessor;

@Service
public class GroupAsiaChequeMasterController implements UploadProcessor{

	
	@Autowired
	GroupAsiaService groupAsiaService;
	
	@Override
	public String processFile(MultipartFile file, HttpSession s) {
		try {

			XSSFWorkbook workbook = new XSSFWorkbook(file.getInputStream());
			XSSFSheet sheet = workbook.getSheetAt(0);
			List<String> excelColums = new ArrayList<String>();
			XSSFRow headerRow = sheet.getRow(0);
			for (int colIndx = 0; colIndx < headerRow.getPhysicalNumberOfCells(); colIndx++) {
				excelColums.add(headerRow.getCell(colIndx).getStringCellValue());
			}
//			if (!validateHeader(excelColums)) {
//				return "failed";
//			}

			List<MapSqlParameterSource> paramList = new ArrayList<MapSqlParameterSource>();
			for (int rowIndx = 1; rowIndx < sheet.getPhysicalNumberOfRows(); rowIndx++) {
				XSSFRow row = sheet.getRow(rowIndx);
//				if (row.getCell(0) == null)
//					break;
				
				DataFormatter formatter = new DataFormatter();

				String date = row.getCell(0) == null ? "" : row.getCell(0).getStringCellValue();
				String master1rs_ac = row.getCell(1) == null ? "" : row.getCell(1).getStringCellValue();
				String tf1 = row.getCell(2) == null ? "" : row.getCell(2).getStringCellValue();
				String master1rs_ifsc = row.getCell(3) == null ? "" : row.getCell(3).getStringCellValue();
				String tf2 = row.getCell(4) == null ? "" : row.getCell(4).getStringCellValue();
				String master1rs_name = row.getCell(5) == null ? "" : row.getCell(5).getStringCellValue();
				String tf3 = row.getCell(6) == null ? "" : row.getCell(6).getStringCellValue();
				String bank_status = row.getCell(7) == null ? "" : row.getCell(7).getStringCellValue();
				String ibank_upload_time = row.getCell(8) == null ? "" : row.getCell(8).getStringCellValue();
				String final_status = row.getCell(9) == null ? "" : row.getCell(9).getStringCellValue();
				String confirmation_received = row.getCell(10) == null ? "" : row.getCell(10).getStringCellValue();
				String cordys = row.getCell(11) == null ? "" : row.getCell(11).getStringCellValue();
//				String cordys_disbursal_date_21 = row.getCell(12) == null ? "" : row.getCell(12).getStringCellValue();
				
				
				Cell cell3 = row.getCell(12);

				String cordys_disbursal_date_21 = (cell3 == null || cell3.getCellType() == Cell.CELL_TYPE_ERROR)
				        ? ""
				        : formatter.formatCellValue(cell3);
				
				
//				String cordys_reversal_27 = row.getCell(13) == null ? "" : row.getCell(13).getStringCellValue();
				
				Cell cell = row.getCell(13);
				String cordys_reversal_27 = "";

				if (cell != null) {
				    int type = cell.getCellType();

				    if (type == Cell.CELL_TYPE_STRING) {
				        cordys_reversal_27 = cell.getStringCellValue();
				    } else if (type == Cell.CELL_TYPE_NUMERIC) {
				        cordys_reversal_27 = String.valueOf(cell.getNumericCellValue());
				    } else if (type == Cell.CELL_TYPE_BOOLEAN) {
				        cordys_reversal_27 = String.valueOf(cell.getBooleanCellValue());
				    } else if (type == Cell.CELL_TYPE_ERROR) {
				        cordys_reversal_27 = "";
				    } else {
				        cordys_reversal_27 = "";
				    }
				}
				
				String cordys_status_32 = row.getCell(14) == null ? "" : row.getCell(14).getStringCellValue();
//				String rejection_reason_34 = row.getCell(15) == null ? "" : row.getCell(15).getStringCellValue();
				
//				DataFormatter formatter = new DataFormatter();
				Cell cell2 = row.getCell(15);

				String rejection_reason_34 = (cell2 == null || cell2.getCellType() == Cell.CELL_TYPE_ERROR)
				        ? ""
				        : formatter.formatCellValue(cell2);
				
				
//				String disbursal_date = row.getCell(16) == null ? "" : row.getCell(16).getStringCellValue();
				
				String disbursal_date = formatter.formatCellValue(row.getCell(16));
				
			
				
				
				String status_decision = row.getCell(17) == null ? "" : row.getCell(17).getStringCellValue();
				String remarks = row.getCell(18) == null ? "" : row.getCell(18).getStringCellValue();
				String status = row.getCell(19) == null ? "" : row.getCell(19).getStringCellValue();
				
//				DataFormatter formatter = new DataFormatter();

				Cell cell1 = row.getCell(20);

				String aWBNo = "";

				if (cell1 != null && cell1.getCellType() != Cell.CELL_TYPE_ERROR) {
					aWBNo = formatter.formatCellValue(cell1);
				}
				
				String dispatchdate = row.getCell(21) == null ? "" : formatter.formatCellValue(row.getCell(21));
				String countif = row.getCell(22) == null ? "" : formatter.formatCellValue(row.getCell(22));
				String customer_name = row.getCell(23) == null ? "" : row.getCell(23).getStringCellValue();
				String paydate = row.getCell(24) == null ? "" : row.getCell(24).getStringCellValue();
				String authdate = row.getCell(25) == null ? "" : row.getCell(25).getStringCellValue();
				String clntnum = row.getCell(26) == null ? "" : row.getCell(26).getStringCellValue();
				String reqnno = row.getCell(27) == null ? "" : row.getCell(27).getStringCellValue();
				String cheqno = row.getCell(28) == null ? "" : row.getCell(28).getStringCellValue();
				String payamt = row.getCell(29) == null ? "" : row.getCell(29).getStringCellValue();
				String reqntype = row.getCell(30) == null ? "" : row.getCell(30).getStringCellValue();
				String chdrnum = row.getCell(31) == null ? "" : row.getCell(31).getStringCellValue();
				String ttmprcno = row.getCell(32) == null ? "" : row.getCell(32).getStringCellValue();
				String salutl = row.getCell(33) == null ? "" : row.getCell(33).getStringCellValue();
				String lgivname = row.getCell(34) == null ? "" : row.getCell(34).getStringCellValue();
				String lsurname = row.getCell(35) == null ? "" : row.getCell(35).getStringCellValue();
				String cnttype = row.getCell(36) == null ? "" : row.getCell(36).getStringCellValue();
				String ctypedes = row.getCell(37) == null ? "" : row.getCell(37).getStringCellValue();
				String agntnum = row.getCell(38) == null ? "" : row.getCell(38).getStringCellValue();
				String lanno = row.getCell(39) == null ? "" : row.getCell(39).getStringCellValue();
				String pymtsurc = row.getCell(40) == null ? "" : row.getCell(40).getStringCellValue();
				String netamt = row.getCell(41) == null ? "" : row.getCell(41).getStringCellValue();
				String bankacckey = row.getCell(42) == null ? "" : row.getCell(42).getStringCellValue();
				String bankdesc = row.getCell(43) == null ? "" : row.getCell(43).getStringCellValue();
				String bankkey = row.getCell(44) == null ? "" : row.getCell(44).getStringCellValue();
				String ifsc = row.getCell(45) == null ? "" : row.getCell(45).getStringCellValue();
				String descr = row.getCell(46) == null ? "" : row.getCell(46).getStringCellValue();
				String cownnum = row.getCell(47) == null ? "" : row.getCell(47).getStringCellValue();
				String tdstot = row.getCell(48) == null ? "" : row.getCell(48).getStringCellValue();
				String gross = row.getCell(49) == null ? "" : row.getCell(49).getStringCellValue();
				String reqnbcde = row.getCell(50) == null ? "" : row.getCell(50).getStringCellValue();
				String dependent_no = row.getCell(51) == null ? "" : row.getCell(51).getStringCellValue();
				String member_no = row.getCell(52) == null ? "" : row.getCell(52).getStringCellValue();
				String policy_number = row.getCell(53) == null ? "" : row.getCell(53).getStringCellValue();
				String master_code = row.getCell(54) == null ? "" : row.getCell(54).getStringCellValue();
				String subsnum = row.getCell(55) == null ? "" : row.getCell(55).getStringCellValue();
				String spool = row.getCell(56) == null ? "" : row.getCell(56).getStringCellValue();

				groupAsiaService.insertChequeMasterFileConso(date, master1rs_ac, tf1, master1rs_ifsc, tf2, master1rs_name, tf3, 
						bank_status,ibank_upload_time, final_status,confirmation_received, cordys, cordys_disbursal_date_21, cordys_reversal_27, 
						cordys_status_32, rejection_reason_34, disbursal_date, status_decision, remarks, status, aWBNo, dispatchdate, countif, customer_name,
						paydate, authdate, clntnum, reqnno, cheqno, payamt, reqntype, chdrnum, ttmprcno, salutl, lgivname, 
						lsurname, cnttype, ctypedes, agntnum, lanno, pymtsurc, netamt, bankacckey, bankdesc, bankkey, ifsc,
						descr, cownnum, tdstot, gross, reqnbcde, dependent_no, member_no, policy_number, master_code, subsnum,
						spool, paramList);


			}

			groupAsiaService.insertChequeMasterFileConso(paramList, s);

		} catch (Exception e) {
			e.printStackTrace();
			return "column";
		}
		return "masterConso";
	}

}
