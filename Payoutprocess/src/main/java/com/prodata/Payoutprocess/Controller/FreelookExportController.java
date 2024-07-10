package com.prodata.Payoutprocess.Controller;

import java.io.File;
import java.io.FileInputStream;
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
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.xssf.usermodel.XSSFCellStyle;
import org.apache.poi.xssf.usermodel.XSSFFont;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.ApplicationContext;
import org.springframework.core.io.InputStreamResource;
import org.springframework.http.HttpHeaders;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import com.prodata.Payoutprocess.Cncbased.FreelookBulkAssClosureTppExport;
import com.prodata.Payoutprocess.Cncbased.FreelookBulkAssCreationTPPExport;
import com.prodata.Payoutprocess.Cncbased.FreelookBulkAssignmentClosureExport;
import com.prodata.Payoutprocess.Cncbased.FreelookBulkAssignmentCreationExport;
import com.prodata.Payoutprocess.Cncbased.FreelookBulkCallCloseExport;
import com.prodata.Payoutprocess.Cncbased.FreelookDiscrepancyExport;
import com.prodata.Payoutprocess.Cncbased.FreelookFC24FLExport;
import com.prodata.Payoutprocess.Cncbased.FreelookFC24Export;
import com.prodata.Payoutprocess.Cncbased.FreelookMISExport;
import com.prodata.Payoutprocess.Cncbased.FreelookOtherVendorMISExport;
import com.prodata.Payoutprocess.Cncbased.FreelookOthersCreation;
import com.prodata.Payoutprocess.Cncbased.FreelookRE1Export;
import com.prodata.Payoutprocess.Cncbased.FreelookSPCCreation;
import com.prodata.Payoutprocess.Cncbased.FreelookTppCaseExport;
import com.prodata.Payoutprocess.Service.ExportProcessor;
import com.prodata.Payoutprocess.repo.FreelookRepo;

@Controller
@RequestMapping("/exportfreelook")
public class FreelookExportController {

	@Autowired
	FreelookRepo freelookRepo;
	
	@Autowired
	ApplicationContext context;
	
	@PostMapping("/exportfile")
	public ResponseEntity<InputStreamResource>Exportfile(
		@RequestParam("freelookdropdown")String freelookdropdown, Model model,
		@RequestParam("startdate") String startdate, @RequestParam("enddate") String enddate,
		HttpSession s) throws IOException,IndexOutOfBoundsException	{
		
		
		ResponseEntity<InputStreamResource> response=null;
		
		try {
			ExportProcessor export=null;
			
			if ("Bulk_Assignment_Closure_format".equalsIgnoreCase(freelookdropdown)) {
				
			
				export=context.getBean(FreelookBulkAssignmentClosureExport.class);
			}
			else if ("Bulk_Assignment_Creation_format".equalsIgnoreCase(freelookdropdown)){
				export=context.getBean(FreelookBulkAssignmentCreationExport.class);
				
			}
			else if ("BA Creation SPC".equalsIgnoreCase(freelookdropdown)){
				export=context.getBean(FreelookSPCCreation.class);
				
			}
			else if ("BA Creation Others".equalsIgnoreCase(freelookdropdown)){
				export=context.getBean(FreelookOthersCreation.class);
				
			}
			else if ("TPP_Export".equalsIgnoreCase(freelookdropdown)){
				export=context.getBean(FreelookTppCaseExport.class);
				
			}
			else if ("Re1 Authentication".equalsIgnoreCase(freelookdropdown)){
				export=context.getBean(FreelookRE1Export.class);
				
			}
			else if ("Payment Creation File".equalsIgnoreCase(freelookdropdown)){
				export=context.getBean(FreelookFC24Export.class);
				
			}
			else if ("Payment Creation FL File".equalsIgnoreCase(freelookdropdown)){
				export=context.getBean(FreelookFC24FLExport.class);
				
			}
			else if ("Payment Creation File".equalsIgnoreCase(freelookdropdown)){
				export=context.getBean(FreelookFC24Export.class);
				
			}
			else if ("MIS".equalsIgnoreCase(freelookdropdown)){
				export=context.getBean(FreelookMISExport.class);
				
			}
			else if ("Other Vendor".equalsIgnoreCase(freelookdropdown)){
				export=context.getBean(FreelookOtherVendorMISExport.class);
				
			}
			else if ("Discrepancy".equalsIgnoreCase(freelookdropdown)){
				export=context.getBean(FreelookDiscrepancyExport.class);
				
			}
			else if ("Bulk Call Closure".equalsIgnoreCase(freelookdropdown)){
				export=context.getBean(FreelookBulkCallCloseExport.class);
				
			}
			else if ("Bulk Assignment Creation TPP".equalsIgnoreCase(freelookdropdown)){
				export=context.getBean(FreelookBulkAssCreationTPPExport.class);
				
			}
			else if ("Bulk Assignment Closure TPP".equalsIgnoreCase(freelookdropdown)){
				export=context.getBean(FreelookBulkAssClosureTppExport.class);
				
			}
			
			
			
			
			response = export.fileexport(startdate, enddate, s);
		}
		catch (Exception e) {
			e.printStackTrace();
		}
		return response;
	}
	
	@GetMapping("/exportCountReport")
	public ResponseEntity<InputStreamResource> exportCountReport(Model model, RedirectAttributes rdAttributes
			)
			throws FileNotFoundException, IOException {

		int i;

		//System.out.println("in exportReport.............");

		Date date1 = Calendar.getInstance().getTime();
		DateFormat formatter = new SimpleDateFormat("dd-MM-yyyy");
		String today = formatter.format(date1);

		XSSFWorkbook workbook = new XSSFWorkbook();
		Sheet sheet1 = workbook.createSheet("UserCount");

		XSSFCellStyle style = workbook.createCellStyle();

		style.setAlignment(CellStyle.ALIGN_LEFT);
		XSSFFont headerFont = workbook.createFont();
		headerFont.setFontHeightInPoints((short) 10);
		headerFont.setBoldweight(XSSFFont.BOLDWEIGHT_BOLD);
		style.setWrapText(true);

		CellStyle headerCellStyle = workbook.createCellStyle();
		String columns1[] = new String[3];
		columns1[0] = "policyNo";
		columns1[1] = "callid";
		columns1[2] = "prn";
		
			
		Row headerRow2 = sheet1.createRow(0);

		for (int k1 = 0; k1 <3 ; k1++) {
			Cell cell = headerRow2.createCell(k1);
			cell.setCellValue(columns1[k1]);
			cell.setCellStyle(headerCellStyle);
		}

	
		String fileName1 = "//192.168.6.211/upload/Deepak" + today + ".xlsx";


		File file1 = new File(fileName1);
		file1.delete();


		try (FileOutputStream outputStream = new FileOutputStream(
				"//192.168.6.211/upload/Deepak" + today + ".xlsx")) {



			workbook.write(outputStream);
			String fileName = "//192.168.6.211/upload/Deepak" + today + ".xlsx";

		
			File file = new File(fileName);
			//System.out.println("file name is............. " + file);
			String filename = file.toString();
			//System.out.println("filename is............. " + filename);
			outputStream.flush();
			outputStream.close();

			freelookRepo.PRNExport(fileName);
			rdAttributes.addAttribute("uplmsg", "File Downloaded..'Plz Check");

			InputStreamResource resource = new InputStreamResource(new FileInputStream(file));
			return ResponseEntity.ok().header(HttpHeaders.CONTENT_DISPOSITION, "attachment;filename=" + file.getName())
					.contentLength(file.length()).body(resource);

		}

	}


	
	
}
