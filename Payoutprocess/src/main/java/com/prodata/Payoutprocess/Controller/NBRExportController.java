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
import com.prodata.Payoutprocess.Cncbased.FreelookFC24Export;
import com.prodata.Payoutprocess.Cncbased.FreelookFC24FLExport;
import com.prodata.Payoutprocess.Cncbased.FreelookMISExport;
import com.prodata.Payoutprocess.Cncbased.FreelookOtherVendorMISExport;
import com.prodata.Payoutprocess.Cncbased.FreelookOthersCreation;
import com.prodata.Payoutprocess.Cncbased.FreelookRE1Export;
import com.prodata.Payoutprocess.Cncbased.FreelookSPCCreation;
import com.prodata.Payoutprocess.Cncbased.FreelookTppCaseExport;
import com.prodata.Payoutprocess.Cncbased.NbrBulkAssignmentClosureExport;
import com.prodata.Payoutprocess.Cncbased.NbrBulkAssignmentCreationExport;
import com.prodata.Payoutprocess.Cncbased.NbrBulkCallCloseExport;
import com.prodata.Payoutprocess.Cncbased.NbrMISExport;
import com.prodata.Payoutprocess.Cncbased.NBR_MIS;
import com.prodata.Payoutprocess.Cncbased.NBR_Freshcases_Holdrelease;
import com.prodata.Payoutprocess.Cncbased.NBR_Split;
import com.prodata.Payoutprocess.Service.ExportProcessor;
import com.prodata.Payoutprocess.repo.FreelookRepo;
import com.prodata.Payoutprocess.repo.NbrRepo;

@Controller
@RequestMapping("/exportNbr")
public class NBRExportController {

	@Autowired
	NbrRepo NbrRepo;;

	@Autowired
	ApplicationContext context;

	@PostMapping("/exportfile")
	public ResponseEntity<InputStreamResource> Exportfile(@RequestParam("freelookdropdown") String freelookdropdown,
			Model model, @RequestParam("startdate") String startdate, @RequestParam("enddate") String enddate,
			HttpSession s) throws IOException, IndexOutOfBoundsException {

		ResponseEntity<InputStreamResource> response = null;

		try {
			ExportProcessor export = null;

			if ("MIS".equalsIgnoreCase(freelookdropdown)) {
				
				export = context.getBean(NbrMISExport.class);

			} else if ("Bulk_Assignment_Closure_format".equalsIgnoreCase(freelookdropdown)) {

				export = context.getBean(NbrBulkAssignmentClosureExport.class);
				
			} else if ("Bulk_Assignment_Creation_format".equalsIgnoreCase(freelookdropdown)) {
				
				export = context.getBean(NbrBulkAssignmentCreationExport.class);

			}else if ("Bulk Call Closure".equalsIgnoreCase(freelookdropdown)) {
				
				export=context.getBean(NbrBulkCallCloseExport.class);
            
			}else if ("NBR MIS File".equalsIgnoreCase(freelookdropdown)) {                  
				
				export=context.getBean(NBR_MIS.class);
            
			}else if ("NBR Freshcases File".equalsIgnoreCase(freelookdropdown)) {                  
				
				export=context.getBean(NBR_Freshcases_Holdrelease.class);
            
			}else if ("NBR Split File".equalsIgnoreCase(freelookdropdown)) {                  
				
				export=context.getBean(NBR_Split.class);
         	}

			response = export.fileexport(startdate, enddate, s);
		} catch (Exception e) {
			e.printStackTrace();
		}
		return response;
	}

}
