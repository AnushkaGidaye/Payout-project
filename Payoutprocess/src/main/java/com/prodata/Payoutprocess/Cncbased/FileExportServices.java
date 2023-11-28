package com.prodata.Payoutprocess.Cncbased;

import java.io.IOException;

import javax.servlet.http.HttpSession;

import org.springframework.stereotype.Service;
import org.springframework.ui.Model;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;
@Service
public interface FileExportServices {
	


	public String filexport(String dropdown, Model model, RedirectAttributes attributes, HttpSession s)
			throws IOException;


}
