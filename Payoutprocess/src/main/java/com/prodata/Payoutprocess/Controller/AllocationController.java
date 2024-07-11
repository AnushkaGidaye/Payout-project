package com.prodata.Payoutprocess.Controller;

import javax.servlet.http.HttpSession;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import com.prodata.Payoutprocess.model.ChequeReprocessingModel;
import com.prodata.Payoutprocess.model.Loan;
import com.prodata.Payoutprocess.model.UserModel;
import com.prodata.Payoutprocess.model.allocateTaskModel;
import com.prodata.Payoutprocess.repo.AllocationRepo;



@Controller
@RequestMapping("/task")
public class AllocationController {
	
	@Autowired
	private AllocationRepo allocation ;

	@PostMapping("/allocateTask")
	public String allocateTask(HttpSession s,@ModelAttribute allocateTaskModel allocate,UserModel user,Model m,RedirectAttributes attributes){
		//System.out.println(allocate);
//		String pmode =(String) s.getAttribute("pmode");
//		String oneRsMode =(String) s.getAttribute("oneRsMode");
		Loan loan = new Loan();
	//	String ss = allocation.UserMap(user);
		int l= allocation.assignTask(allocate.getEmployee(), allocate.getAssignee(), allocate.gettransfer());
		if(l!=0)
			attributes.addAttribute("tastsuccess", "Task Allocated Successfully");
			else
			attributes.addAttribute("tastsuccess", "No Task available to allocate");
		return "redirect:/LoanDE/allocateDataEntry";
		//return "user/Success";
	}
	
	@PostMapping("/allocateCheque")
	public String allocateCheque(HttpSession s,@ModelAttribute allocateTaskModel allocate,UserModel user,Model m,RedirectAttributes attributes) {

		ChequeReprocessingModel Cheque=new ChequeReprocessingModel();
		
		int count=allocation.chequeAssignTask(allocate.getEmployee(), allocate.getAssignee(), allocate.gettransfer());
		if (count!=0)
			attributes.addAttribute("tastsuccess", "Task Allocated Successfully");
		  else
		attributes.addAttribute("tastsuccess", "No Task available to allocate");
		return "redirect:/Cheque/allocate";
	}

	
}
