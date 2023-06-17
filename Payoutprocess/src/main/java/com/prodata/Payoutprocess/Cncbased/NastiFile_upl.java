package com.prodata.Payoutprocess.Cncbased;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;

import javax.servlet.http.HttpSession;

import org.apache.poi.ss.usermodel.CellStyle;
import org.apache.poi.ss.usermodel.DataFormat;
import org.apache.poi.xssf.usermodel.XSSFCellStyle;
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
public class NastiFile_upl implements FileProcessor {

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
			
				
				String status = row.getCell(0) != null ? row.getCell(0).getStringCellValue() : "";
				String rundate = row.getCell(1) != null ? row.getCell(1).getStringCellValue() : "";
				String starttime = row.getCell(2) != null ? row.getCell(2).getStringCellValue() : "";
				String endtime = row.getCell(3) != null ? row.getCell(3).getStringCellValue() : "";
				String messages = row.getCell(4) != null ? row.getCell(4).getStringCellValue() : "";
				String messagedata = row.getCell(5) != null ? row.getCell(5).getStringCellValue() : "";
				String contno = row.getCell(6) != null ? row.getCell(6).getStringCellValue() : "";
				String policystatus = row.getCell(7) != null ? row.getCell(7).getStringCellValue() : "";
				String ownerid = row.getCell(8) != null ? row.getCell(8).getStringCellValue() : "";
				String status1 = row.getCell(9) != null ? row.getCell(9).getStringCellValue() : "";
				String lpsamount = row.getCell(10) != null ? row.getCell(10).getStringCellValue() : "";
				String payout = row.getCell(11) != null ? row.getCell(11).getStringCellValue() : "";
				String payoutac = row.getCell(12) != null ? row.getCell(12).getStringCellValue() : "";
				String names = row.getCell(13) != null ? row.getCell(13).getStringCellValue() : "";
				String paymethod = row.getCell(14) != null ? row.getCell(14).getStringCellValue() : "";
				String paydate = row.getCell(15) != null ? row.getCell(15).getStringCellValue() : "";
				String payinmicr = row.getCell(16) != null ? row.getCell(16).getStringCellValue() : "";
				String payinacc = row.getCell(17) != null ? row.getCell(17).getStringCellValue() : "";
				String name = row.getCell(18) != null ? row.getCell(18).getStringCellValue() : "";
				String productcode = row.getCell(19) != null ? row.getCell(19).getStringCellValue() : "";
				String assignee = row.getCell(20) != null ? row.getCell(20).getStringCellValue() : "";
				String ownerid1 = row.getCell(21) != null ? row.getCell(21).getStringCellValue() : "";
				String mandateattacheddate = row.getCell(22) != null ? row.getCell(22).getStringCellValue() : "";
				String factoryhouse = row.getCell(23) != null ? row.getCell(23).getStringCellValue() : "";
				String mode = row.getCell(24) != null ? row.getCell(24).getStringCellValue() : "";

				tofuplservices.insertnastifile(status, rundate, starttime, endtime, messages, messagedata, contno,
						policystatus, ownerid, status1, lpsamount, payout, payoutac, names, paymethod, paydate,
						payinmicr, payinacc, name, productcode, assignee, ownerid1, mandateattacheddate, factoryhouse,
						mode, paramList);
			}
			tofuplservices.insertnastifile(paramList, s);
//			jdbctemplate.update(
//					"update [payout].[dbo].[Nastie_Output] set rundate = FORMAT(cast(rundate as date),'yyyy-MM-dd')");
			jdbctemplate.update(
					"update a set a.[Target_PolicyHolderName]=b.status1 from  [payout].[dbo].[TI Report] a, [payout].[dbo].[Nastie_Output] b  where a.Target_PolicyHolderName is NULL and a.[Target application no1]=b.contNo and a.upl_date =(SELECT CAST( GETDATE() AS Date ))");

			jdbctemplate.update(
					"update [TI Report] set current_Status='DISCREPANCY', discrepancyflag='Y' where Approver = 'TOF Not Allowed' and upl_date =(SELECT CAST( GETDATE() AS Date ))");

			// -----------------------------Name Match
			// Quries---------------------------------------------------------

			
			jdbctemplate.update(
					"update [payout].[dbo].[TI Report] set Source_PolicyHolderName = replace(replace(replace(replace(replace(replace(replace(replace(replace(replace(replace(replace(replace(replace(replace(replace(replace(replace(replace(replace(replace(replace(replace(replace(replace(replace(replace(Source_PolicyHolderName, '!', ''), '@', ''), '#', ''), '$', ''), '%', ''), '^', '') , '&', ''), '*', ''), '(', ''), ')', ''), '.', ''), ',', ''), '/', ''), '?', ''), ':', ''), ';', ''), ':', '') , '-', ''), '+', ''), '=', ''), '{', ''), '}', ''), '.....', ''), '..', ''), '...', ''), '....', ''), '&amp', '') where Source_PolicyHolderName is not NULL and upl_date =(SELECT CAST( GETDATE() AS Date ))");

			jdbctemplate.update(
					"update [payout].[dbo].[TI Report] set Target_PolicyHolderName = replace(replace(replace(replace(replace(replace(replace(replace(replace(replace(replace(replace(replace(replace(replace(replace(replace(replace(replace(replace(replace(replace(replace(replace(replace(replace(replace(Target_PolicyHolderName, '!', ''), '@', ''), '#', ''), '$', ''), '%', ''), '^', '') , '&', ''), '*', ''), '(', ''), ')', ''), '.', ''), ',', ''), '/', ''), '?', ''), ':', ''), ';', ''), ':', '') , '-', ''), '+', ''), '=', ''), '{', ''), '}', ''), '.....', ''), '..', ''), '...', ''), '....', ''), '&amp', '') where Target_PolicyHolderName is not NULL and upl_date =(SELECT CAST( GETDATE() AS Date ))");

			
			jdbctemplate.update(
					"update [payout].[dbo].[TI Report] set [sname]=Source_PolicyHolderName where Source_PolicyHolderName is not NULL and upl_date =(SELECT CAST( GETDATE() AS Date ))");

			jdbctemplate.update(
					"update [payout].[dbo].[TI Report] set [tname]=Target_PolicyHolderName where Target_PolicyHolderName is not NULL and upl_date =(SELECT CAST( GETDATE() AS Date ))");

		
			jdbctemplate.update(
					"update a set a.[True/False]='True' from [payout].[dbo].[TI Report] a where a.[sname]=a.[tname] and a.sname is not NULL and a.tname is not NULL and upl_date =(SELECT CAST( GETDATE() AS Date ))");

			jdbctemplate.update(
					"update a set a.[True/False]='False' from [payout].[dbo].[TI Report] a where a.[True/False] is NULL and a.Mapp_Flag='Mapped' and upl_date =(SELECT CAST( GETDATE() AS Date ))");

			jdbctemplate.update(
					"update a set a.Name_Match_Status='Name Match' from [payout].[dbo].[TI Report] a where a.[True/False] ='True' and upl_date =(SELECT CAST( GETDATE() AS Date ))");

			jdbctemplate.update(
					"update a set a.Name_Match_Status='Name Mismatch' from [payout].[dbo].[TI Report] a where a.[True/False] ='False' and upl_date =(SELECT CAST( GETDATE() AS Date ))");
			
			jdbctemplate.update(
					"update [TI Report] set current_Status='NAME MISMATCH',  Name_Mismatch_Flag='Y' where Name_Match_Status ='Name Mismatch' and Mapp_Flag='Mapped' and upl_date =(SELECT CAST( GETDATE() AS Date ))");

			
			jdbctemplate.update(
					"update a set a.current_Status='APPROVAL CHECKING', a.approval_Flag='Y' from [payout].[dbo].[TI Report] a where a.Name_Match_Status='Name Match' and upl_date =(SELECT CAST( GETDATE() AS Date ))");
			
			
			jdbctemplate.update(
					"update a set a.current_Status='ASSIGNEE', a.assigneflag='Y' from [payout].[dbo].[TI Report] a where a.[Assignee Tag]='Yes' and upl_date =(SELECT CAST( GETDATE() AS Date ))");
			
			jdbctemplate.update(
					"update a set a.current_Status='MWPA', a.mwpaflag='Y' from [payout].[dbo].[TI Report] a where a.[Source of Business]='MW' and upl_date =(SELECT CAST( GETDATE() AS Date ))");
			
			//-----------------------------file upload summary-----------------------------------------

			jdbctemplate.update(
					"update a set Mapp_Flag ='Mapped' from Nastie_Output a, [TI Report] b where a.contNo=b.[Target application no1] ");
			
			jdbctemplate.update(
					"update a set Mapp_Flag ='Mapped' from Nastie_Output a, [TI Report] b where a.contNo=b.[Target application no2]");
			
			jdbctemplate.update(
					"update a set Mapp_Flag ='Mapped' from Nastie_Output a, [TI Report] b where a.contNo=b.[Target application no3]");
			
			
			Integer totalcount = jdbctemplate.queryForObject(
					"select count(*) from Nastie_Output where upl_date = convert(varchar, getdate(), 23)",Integer.class);

			Integer matchcount = jdbctemplate.queryForObject(
					"select count(*) from Nastie_Output where upl_date = convert(varchar, getdate(), 23) and Mapp_Flag ='Mapped'",Integer.class);

			Integer umatchcount = jdbctemplate.queryForObject(
					"select count(*) from Nastie_Output where upl_date = convert(varchar, getdate(), 23) and Mapp_Flag is NULL",Integer.class);

			jdbctemplate.update(
					"update Tof_FileUpload_Summary set Total_Count=?, Matched_Count=? , Unmatched_Count=? where File_Name='Nastie Output'",totalcount,matchcount,umatchcount);

			jdbctemplate.update("update TOF_FileName set flag='N' where FileName = 'Nastie Output'");

		} catch (Exception e) {
			e.printStackTrace();
			return "column";
		}
		return "nasti sucess";
	}

}
