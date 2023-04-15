package com.prodata.Payoutprocess.Assignmentbased;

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

import com.prodata.Payoutprocess.Service.SruUploadService;
import com.prodata.Payoutprocess.Service.UploadProcessor;

@Service
public class SRUMaterFile_Upload implements UploadProcessor {

	@Autowired
	SruUploadService assignmentbasedservice;

	@Autowired
	JdbcTemplate jdbctemplate;

	String fileHeaders[] = { "CallID", "PolicyNo", "ApplicationNo", "AssignedDate", "AssignedTime", "AssignedBy",
			"AssigneeGroup" };

	@Override
	public String processFile(MultipartFile file, HttpSession s) {

		try {

			// readXsl(file);

			XSSFWorkbook workbook = new XSSFWorkbook(file.getInputStream());
			XSSFSheet sheet = workbook.getSheetAt(0);
			List<String> excelColums = new ArrayList<String>();
			XSSFRow headerRow = sheet.getRow(0);
			for (int colIndx = 0; colIndx < headerRow.getPhysicalNumberOfCells(); colIndx++) {
				excelColums.add(headerRow.getCell(colIndx).getStringCellValue());
			}

			if (!validateHeader(excelColums)) {
				return "failed";
			}

			List<MapSqlParameterSource> paramList = new ArrayList<MapSqlParameterSource>();
			for (int rowIndx = 1; rowIndx < sheet.getPhysicalNumberOfRows(); rowIndx++) {

				XSSFRow row = sheet.getRow(rowIndx);
				if (row.getCell(0) == null)
					break;
				String callid = row.getCell(0) != null ? row.getCell(0).getStringCellValue() : "";
				String policyno = row.getCell(1) != null ? row.getCell(1).getStringCellValue() : "";
				String applicationno = row.getCell(2) != null ? row.getCell(2).getStringCellValue() : "";
				String assigneddate = row.getCell(3) != null ? row.getCell(3).getStringCellValue() : "";
				String assignedtime = row.getCell(4) != null ? row.getCell(4).getStringCellValue() : "";
				String assignedby = row.getCell(5) != null ? row.getCell(5).getStringCellValue() : "";
				String assigneegroup = row.getCell(6) != null ? row.getCell(6).getStringCellValue() : "";
				String assigneesubgroup = row.getCell(7) != null ? row.getCell(7).getStringCellValue() : "";
				String assignee = row.getCell(8) != null ? row.getCell(8).getStringCellValue() : "";
				String notesbyassignor = row.getCell(9) != null ? row.getCell(9).getStringCellValue() : "";
				String notesbyassignee = row.getCell(10) != null ? row.getCell(10).getStringCellValue() : "";
				String recvddate = row.getCell(11) != null ? row.getCell(11).getStringCellValue() : "";
				String calltype = row.getCell(12) != null ? row.getCell(12).getStringCellValue() : "";
				String subtype = row.getCell(13) != null ? row.getCell(13).getStringCellValue() : "";
				String tracker = row.getCell(14) != null ? row.getCell(14).getStringCellValue() : "";
				String callstatus = row.getCell(15) != null ? row.getCell(15).getStringCellValue() : "";
				String source = row.getCell(16) != null ? row.getCell(16).getStringCellValue() : "";
				String reference = row.getCell(17) != null ? row.getCell(17).getStringCellValue() : "";
				Double tat = row.getCell(18) != null ? row.getCell(18).getNumericCellValue() : 0;
				String callcategory = row.getCell(19) != null ? row.getCell(19).getStringCellValue() : "";
				String owner = row.getCell(20) != null ? row.getCell(20).getStringCellValue() : "";
				String hni = row.getCell(21) != null ? row.getCell(21).getStringCellValue() : "";
				String productname = row.getCell(22) != null ? row.getCell(22).getStringCellValue() : "";
				String prodcode = row.getCell(23) != null ? row.getCell(23).getStringCellValue() : "";
				String agentid = row.getCell(24) != null ? row.getCell(24).getStringCellValue() : "";
				String advisorname = row.getCell(25) != null ? row.getCell(25).getStringCellValue() : "";
				String status = row.getCell(26) != null ? row.getCell(26).getStringCellValue() : "";
				String closuretype = row.getCell(27) != null ? row.getCell(27).getStringCellValue() : "";
				String firstname = row.getCell(28) != null ? row.getCell(28).getStringCellValue() : "";
				String lastname = row.getCell(29) != null ? row.getCell(29).getStringCellValue() : "";
				String emailid = row.getCell(30) != null ? row.getCell(30).getStringCellValue() : "";
				String mobileno = row.getCell(31) != null ? row.getCell(31).getStringCellValue() : "";
				String phone1 = row.getCell(32) != null ? row.getCell(32).getStringCellValue() : "";
				String phone2 = row.getCell(33) != null ? row.getCell(33).getStringCellValue() : "";
				String location = row.getCell(34) != null ? row.getCell(34).getStringCellValue() : "";

				if (assignee.equalsIgnoreCase("Finops - Payouts")
						|| assignee.equalsIgnoreCase("Finops-Payouts Escalation")) {

					if (source.equalsIgnoreCase("Central Misselling")) {

						if (!(subtype.contains("Hold") || subtype.contains("hold"))
								&& !subtype.contains("Refund of premiums") && !subtype.contains("Freelook")
								&& !subtype.contains("freelook")) {

							assignmentbasedservice.insertsrufile(callid, policyno, applicationno, assigneddate,
									assignedtime, assignedby, assigneegroup, assigneesubgroup, assignee,
									notesbyassignor, notesbyassignee, recvddate, calltype, subtype, tracker, callstatus,
									source, reference, tat, callcategory, owner, hni, productname, prodcode, agentid,
									advisorname, status, closuretype, firstname, lastname, emailid, mobileno, phone1,
									phone2, location, paramList, s);
						}

					} else if (source.equalsIgnoreCase("SRU")) {

						assignmentbasedservice.insertsrufile(callid, policyno, applicationno, assigneddate,
								assignedtime, assignedby, assigneegroup, assigneesubgroup, assignee, notesbyassignor,
								notesbyassignee, recvddate, calltype, subtype, tracker, callstatus, source, reference,
								tat, callcategory, owner, hni, productname, prodcode, agentid, advisorname, status,
								closuretype, firstname, lastname, emailid, mobileno, phone1, phone2, location,
								paramList, s);

					} else if (source.equalsIgnoreCase("IMGS")) {

						assignmentbasedservice.insertsrufile(callid, policyno, applicationno, assigneddate,
								assignedtime, assignedby, assigneegroup, assigneesubgroup, assignee, notesbyassignor,
								notesbyassignee, recvddate, calltype, subtype, tracker, callstatus, source, reference,
								tat, callcategory, owner, hni, productname, prodcode, agentid, advisorname, status,
								closuretype, firstname, lastname, emailid, mobileno, phone1, phone2, location,
								paramList, s);

					}

				}

			}

			assignmentbasedservice.insertSruUploadFile(paramList, s);
			assignmentbasedservice.queryExe(s);

		}

		catch (Exception e) {
			e.printStackTrace();
			return "column";
		}

		return "Sru sucess";
	}

	public boolean validateHeader(List<String> allHeader) {
		for (String header : fileHeaders) {
			if (!allHeader.contains(header)) {
				return false;
			}
		}
		return true;
	}

//	public void readXsl(MultipartFile file) throws InvalidFormatException, IOException {
//
//		Workbook workbook = WorkbookFactory.create(file.getInputStream());
//		Sheet sheet = workbook.getSheetAt(0);
//		Row row = sheet.getRow(1);
//		Cell cell = row.getCell(1);
//		System.out.println(cell.getStringCellValue());
//	}

}
