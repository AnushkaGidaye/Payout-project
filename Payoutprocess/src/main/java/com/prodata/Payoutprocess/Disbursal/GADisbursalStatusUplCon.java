package com.prodata.Payoutprocess.Disbursal;

import java.util.ArrayList;
import java.util.List;

import javax.servlet.http.HttpSession;

import org.apache.poi.hssf.usermodel.HSSFRow;
import org.apache.poi.hssf.usermodel.HSSFSheet;
import org.apache.poi.hssf.usermodel.HSSFWorkbook;
import org.apache.poi.ss.usermodel.DataFormatter;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.namedparam.MapSqlParameterSource;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import com.prodata.Payoutprocess.Service.GroupAsiaService;
import com.prodata.Payoutprocess.Service.UploadProcessor;

@Service
public class GADisbursalStatusUplCon implements UploadProcessor {

	@Autowired
	GroupAsiaService groupAsiaService;

	@Override
	public String processFile(MultipartFile file, HttpSession s) {

		try {
			HSSFWorkbook workbook = new HSSFWorkbook(file.getInputStream());
			HSSFSheet sheet = workbook.getSheetAt(0);

//				XSSFWorkbook workbook = new XSSFWorkbook(file.getInputStream());
//				XSSFSheet sheet = workbook.getSheetAt(0);
			List<String> excelColums = new ArrayList<String>();
//				XSSFRow headerRow = sheet.getRow(0);
			HSSFRow headerRow = sheet.getRow(0);

			DataFormatter formatter = new DataFormatter();

			for (int colIndx = 0; colIndx < headerRow.getLastCellNum(); colIndx++) {
				String header = formatter.formatCellValue(headerRow.getCell(colIndx));
				excelColums.add(header);
			}

			List<MapSqlParameterSource> paramList = new ArrayList<MapSqlParameterSource>();
			for (int rowIndx = 1; rowIndx < sheet.getPhysicalNumberOfRows(); rowIndx++) {

				HSSFRow row = sheet.getRow(rowIndx);

//					String seqno = row.getCell(0) != null ? row.getCell(0).getStringCellValue() : "";

//					DataFormatter formatter = new DataFormatter();

				String reqnno = formatter.formatCellValue(row.getCell(0));
				String authdate = formatter.formatCellValue(row.getCell(1));
				String clntnum = formatter.formatCellValue(row.getCell(2));
				String payamt = formatter.formatCellValue(row.getCell(3));
				String tdstot = formatter.formatCellValue(row.getCell(4));
				String gross = formatter.formatCellValue(row.getCell(5));
				String reqntype = formatter.formatCellValue(row.getCell(6));
				String chdrnum = formatter.formatCellValue(row.getCell(7));
				String lgivname = formatter.formatCellValue(row.getCell(8));
				String lsurename = formatter.formatCellValue(row.getCell(9));
				String cnttype = formatter.formatCellValue(row.getCell(10));
				String ctypedes = formatter.formatCellValue(row.getCell(11));
				String pymtsurc = formatter.formatCellValue(row.getCell(12));
				String paymentRefNo = formatter.formatCellValue(row.getCell(13));
				String paymentStatus = formatter.formatCellValue(row.getCell(14));
				String payType = formatter.formatCellValue(row.getCell(15));
				String samplingStatus = formatter.formatCellValue(row.getCell(16));
				String exceptionStatus = formatter.formatCellValue(row.getCell(17));
				String tdsStatus = formatter.formatCellValue(row.getCell(18));
				String pickedForDisbursal = formatter.formatCellValue(row.getCell(19));
				String disbursalDate = formatter.formatCellValue(row.getCell(20));
				String dmsBaseUploadFlag = formatter.formatCellValue(row.getCell(21));
				String dmsDisbursalUploadFlag = formatter.formatCellValue(row.getCell(22));
				String dmsRejectionUploadFlag = formatter.formatCellValue(row.getCell(23));
				String dmsReverseUploadFlag = formatter.formatCellValue(row.getCell(24));
				String dmsAirwayUploadFlag = formatter.formatCellValue(row.getCell(25));
				String reversalStatus = formatter.formatCellValue(row.getCell(26));
				String reversalPrn = formatter.formatCellValue(row.getCell(27));
				String spaarcCallStatus = formatter.formatCellValue(row.getCell(28));
				String bankPaytype = formatter.formatCellValue(row.getCell(29));
				String chequeSortingFlag = formatter.formatCellValue(row.getCell(30));
				String disbursalFinalStatus = formatter.formatCellValue(row.getCell(31));
				String bankAccKey = formatter.formatCellValue(row.getCell(32));
				String rejectionReason = formatter.formatCellValue(row.getCell(33));
				String sequenceNo = formatter.formatCellValue(row.getCell(34));
				String exceptionRemarks = formatter.formatCellValue(row.getCell(35));
				String samplingRemark = formatter.formatCellValue(row.getCell(36));
				String reversalRemarks = formatter.formatCellValue(row.getCell(37));
				String dependentNo = formatter.formatCellValue(row.getCell(38));
				String memberNo = formatter.formatCellValue(row.getCell(39));
				String policyAdminSystem = formatter.formatCellValue(row.getCell(40));

				groupAsiaService.insertDisspoolStatus(reqnno, authdate, clntnum, payamt, tdstot, gross, reqntype,
						chdrnum, lgivname, lsurename, cnttype, ctypedes, pymtsurc, paymentRefNo, paymentStatus, payType,
						samplingStatus, exceptionStatus, tdsStatus, pickedForDisbursal, disbursalDate,
						dmsBaseUploadFlag, dmsDisbursalUploadFlag, dmsRejectionUploadFlag, dmsReverseUploadFlag,
						dmsAirwayUploadFlag, reversalStatus, reversalPrn, spaarcCallStatus, bankPaytype,
						chequeSortingFlag, disbursalFinalStatus, bankAccKey, rejectionReason, sequenceNo,
						exceptionRemarks, samplingRemark, reversalRemarks, dependentNo, memberNo, policyAdminSystem,
						paramList);

			}

			groupAsiaService.insertDisspoolStatus(paramList, s);
		}

		catch (Exception e) {
			e.printStackTrace();
			return "column";
		}
		return "sucessspoolStatus";
	}

}
