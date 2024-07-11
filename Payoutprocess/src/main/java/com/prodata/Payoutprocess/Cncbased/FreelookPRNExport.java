package com.prodata.Payoutprocess.Cncbased;

import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;

import javax.servlet.http.HttpSession;

import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.CellStyle;
import org.apache.poi.ss.usermodel.FillPatternType;
import org.apache.poi.ss.usermodel.IndexedColors;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.xssf.usermodel.XSSFCellStyle;
import org.apache.poi.xssf.usermodel.XSSFFont;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Service;
import org.springframework.ui.Model;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import com.prodata.Payoutprocess.Service.FileExportServices;
import com.prodata.Payoutprocess.repo.FreelookRepo;
@Service
public class FreelookPRNExport implements FileExportServices {

	@Autowired
	private JdbcTemplate jdbcTemplate;

	@Autowired
	FreelookRepo freelookRepo;

	@Override
	public String filexport(String dropdown, Model model, RedirectAttributes attributes, HttpSession s)
			throws IOException {
		//System.out.println("=================inn++++++++++++export===========");
		Date date = Calendar.getInstance().getTime();
		DateFormat formatter1 = new SimpleDateFormat("dd.MMM.yyyy");
		String today1 = formatter1.format(date);

		//System.out.println("today1 is..........." + today1);

		XSSFWorkbook workbook = new XSSFWorkbook();
		Sheet sheet = workbook.createSheet("PRN");
		XSSFFont font1 = workbook.createFont();
		font1.setFontName("Calibri");

		XSSFCellStyle style1 = workbook.createCellStyle();
		style1.setFont(font1);
		style1.setFillForegroundColor(IndexedColors.LIGHT_ORANGE.getIndex());
		style1.setFillPattern(FillPatternType.FINE_DOTS);

		CellStyle headerCellStyle = workbook.createCellStyle();
		String columns[] = new String[3];
		columns[0] = "policyno";
		columns[1] = "prn";
		columns[2] = "callid";
		 
		Row headerRow = sheet.createRow(0);
		sheet.autoSizeColumn(19);
		sheet.autoSizeColumn(20);

		for (int i1 = 0; i1 < 3; i1++) {
			Cell cell = headerRow.createCell(i1);
			cell.setCellValue(columns[i1]);
			cell.setCellStyle(headerCellStyle);
			cell.setCellStyle(style1);

		}

		String fileName1 = "//192.168.6.211/Upload/Deepak/PRNEXPORT_" + today1 + ".xlsx";
		File file111 = new File(fileName1);
		file111.delete();

		try (FileOutputStream outputStream = new FileOutputStream(
				"//192.168.6.211/Upload/Deepak/PRNEXPORT_" + today1 + ".xlsx")) {
			workbook.write(outputStream);
			outputStream.flush();
			outputStream.close();
			String fileName = "//192.168.6.211/Upload/Deepak/PRNEXPORT_" + today1 + ".xlsx";
			File file = new File(fileName);
			String filename = file.toString();

			freelookRepo.PRNExport(filename);

			model.addAttribute("uploadmsg",
					"File Downloaded..//192.168.6.211/Upload/macro/Direct Debit/DD PAYMENT REPORT/OUTPUT/DIRECT DEBIT NSDL-DD PAYMENT REPORT_/'Plz Check");

		} catch (FileNotFoundException e) {
			attributes.addAttribute("errormsg", "Report Not Downloaded..");
			e.printStackTrace();
		}

		//System.out.println("PTDFile");
		return "Freelook";

	}

}
