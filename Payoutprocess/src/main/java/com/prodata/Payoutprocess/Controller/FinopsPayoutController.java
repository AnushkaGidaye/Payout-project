package com.prodata.Payoutprocess.Controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import com.prodata.Payoutprocess.repo.FinopsMisRepo;

@Controller
@RequestMapping("/Finops")
public class FinopsPayoutController {
	
	@Autowired
	FinopsMisRepo  finopsMisRepo;
	
	
	
	@GetMapping("/FinopsPage")
	public String FinopsPage(Model m) {
		List<String> uploadList=finopsMisRepo.fetchFileName();
	    m.addAttribute("uploadList",uploadList);
	    return "FinopsMISPage";
	}
	
	@GetMapping("/exportfile")
	public String exportfile(Model m) {
		List<String> downloadfile = finopsMisRepo.exportFetchFile();
		m.addAttribute("downloadfile", downloadfile);
		return "FinopsMISPage";
	}
	
	
	@GetMapping("/excuteQuery")
	public String excuteQuery() {

		finopsMisRepo.executquery();
		return "FinopsMISPage";
	}
	

}
