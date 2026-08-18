package com.prodata.Payoutprocess.Disbursal;

import java.io.IOException;

import javax.servlet.http.HttpSession;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.ApplicationContext;
import org.springframework.core.io.InputStreamResource;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

import com.prodata.Payoutprocess.Cncbased.ChequeScwfReversalExport;
import com.prodata.Payoutprocess.Cncbased.ChequeStaleReversalExport;
import com.prodata.Payoutprocess.Controller.UnclaimReinstatementChequeExport;
import com.prodata.Payoutprocess.Service.ExportProcessor;
import com.prodata.Payoutprocess.repo.GroupAsiaRepo;

@Controller
@RequestMapping("/exportGrpAsia")
public class GroupAsiaExportController {
	
	@Autowired
	GroupAsiaRepo groupAsiaRepo;

	
	
	@Autowired
	ApplicationContext context;
	
	
	@PostMapping("/exportfile")
	public ResponseEntity<InputStreamResource> Exportfile(
			@RequestParam("groupAsiadropdown") String groupAsiadropdown, Model model,
			@RequestParam("startdate") String startdate, @RequestParam("enddate") String enddate, HttpSession s)
			throws IOException, IndexOutOfBoundsException {

		ResponseEntity<InputStreamResource> response = null;
		try {

			
			ExportProcessor export = null;
		
			if ("Need to check Master code".equalsIgnoreCase(groupAsiadropdown)) {   // done

				export = context.getBean(GANeedToCheckMasterCodeExport.class);

//			} else if ("TOT Group Asia Month".equalsIgnoreCase(groupAsiadropdown)) { 
//
//				export = context.getBean(GroupAsiaTotExport.class);
//
			} else if ("GroupAsiaMasterfile".equalsIgnoreCase(groupAsiadropdown)) { 


				export = context.getBean(GroupAsiaMasterFileExportCont.class);

			} else if ("TOT Group Asia Month".equalsIgnoreCase(groupAsiadropdown)) { 


				export = context.getBean(GroupAsiaMonthExportCont.class);

			}else if ("Master required".equalsIgnoreCase(groupAsiadropdown)) { 


				export = context.getBean(MasterRequiredExportController.class);

			}else if ("GroupAsiaChequeTotFile".equalsIgnoreCase(groupAsiadropdown)) { 


				export = context.getBean(GroupAsiaCHQMasterExportCont.class);

			}
					
			response = export.fileexport(startdate, enddate, s);

		} catch (Exception e) {

			e.printStackTrace();
		}
		return response;

	}

	
		

}
