package com.prodata.Payoutprocess.Cncbased;


import java.util.ArrayList;
import java.util.List;

import javax.servlet.http.HttpSession;

import org.apache.poi.xssf.usermodel.XSSFRow;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.namedparam.MapSqlParameterSource;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import com.prodata.Payoutprocess.Service.FileProcessor;
import com.prodata.Payoutprocess.Service.Tofupl_service;

@Service
public class TofRecieptNoUpload implements FileProcessor{

	
	@Autowired
	Tofupl_service tofuplservices;

	@Autowired
	JdbcTemplate jdbctemplate;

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

			List<MapSqlParameterSource> paramList = new ArrayList<MapSqlParameterSource>();
			for (int rowIndx = 1; rowIndx < sheet.getPhysicalNumberOfRows(); rowIndx++) {
				XSSFRow row = sheet.getRow(rowIndx);
				if (row.getCell(0) == null)
					break;
				String callid = row.getCell(0) != null ? row.getCell(0).getStringCellValue() : "";
				String recieptno = row.getCell(1) != null ? row.getCell(1).getStringCellValue() : "";
				
//				List<String> targetcontractno = tofuplservices.targetcontractno();

//				if (targetcontractno.contains(contractno)) {
//					
//					return "BoMatch";
//					
//				}
				
				

				tofuplservices.recieptnoupl(callid,recieptno, paramList);
			}
			
		
			
			tofuplservices.recieptnoupl(paramList, s);
			
		
			
		
			jdbctemplate.update("update a set a.Reciept_No=b.Reciept_No from [TI Report] a , TOF_RecieptNo b where a.Callid=b.Callid and a.current_Status='OK TO PROCESS'");
			
//			
//			jdbctemplate.update("update a set a.flag='Y'  from  [payout].[dbo].[TargetBoTof] a, [payout].[dbo].[BoTof] b  where a.contractno=b.contractno");
//
//			
//			jdbctemplate.update("update a set a.Target_Clientid = b.clientno, a.[Target_PolicyHolderName]=b.custfullname  from  [payout].[dbo].[TI Report] a, [payout].[dbo].[TargetBoTof] b  where a.Policyno=b.contractno");
//			
//			//-----------------------------file upload summary-----------------------------------------
//
//			jdbctemplate.update(
//					"update a set Mapp_Flag ='Mapped' from TargetBoTof a, [TI Report] b where a.contractno=b.Policyno");
//			
//			
//			Integer totalcount = jdbctemplate.queryForObject(
//					"select count(*) from TargetBoTof where upl_date = convert(varchar, getdate(), 23)",Integer.class);
//
//			Integer matchcount = jdbctemplate.queryForObject(
//					"select count(*) from TargetBoTof where upl_date = convert(varchar, getdate(), 23) and Mapp_Flag ='Mapped'",Integer.class);
//
//			Integer umatchcount = jdbctemplate.queryForObject(
//					"select count(*) from TargetBoTof where upl_date = convert(varchar, getdate(), 23) and Mapp_Flag is NULL",Integer.class);
//
//			jdbctemplate.update(
//					"update Tof_FileUpload_Summary set Total_Count=?, Matched_Count=? , Unmatched_Count=? where File_Name='Target Bo Output'",totalcount,matchcount,umatchcount);
//
//			jdbctemplate.update("update TOF_FileName set flag='N' where FileName = 'Target Bo Output'");

		} catch (Exception e) {
			e.printStackTrace();
			return "column";
		}
		return "reciept sucess";
	}

}
