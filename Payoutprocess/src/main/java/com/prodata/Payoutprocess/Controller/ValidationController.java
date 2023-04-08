package com.prodata.Payoutprocess.Controller;

import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.EmptyResultDataAccessException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;

import com.prodata.Payoutprocess.Service.ValidationService;
import com.prodata.Payoutprocess.model.Cheque;

@Controller
@RequestMapping("/validation")
public class ValidationController {

	@Autowired
	ValidationService validationservices;

	@GetMapping("/getpaymentmode")
	@ResponseBody
	public Cheque getdcdetail(Cheque assignment, @RequestParam("dc") String dc) {

		Cheque paymentmode;
		try {
			paymentmode = validationservices.getpaymentmode(dc);

			return paymentmode;

		} catch (Exception e) {

			e.printStackTrace();

			return null;
		}

	}

	@GetMapping("/getIfscDetails")
	@ResponseBody
	public Cheque getIfscDetails(Cheque cnc, @RequestParam("ifsc") String ifscCode) {

		Cheque ifscdetails;
		try {
			ifscdetails = validationservices.getifsccode(ifscCode);

			return ifscdetails;

		} catch (EmptyResultDataAccessException e) {

			e.printStackTrace();

			return null;
		}
	}

	@GetMapping("/fetchnonocdata")
	public ResponseEntity<List<Cheque>> getfechdata(@RequestParam("assigneeId") String assigneeid, Model u) {

		List<Cheque> l = new ArrayList<Cheque>();

		l = validationservices.listofnoc(assigneeid);

		ResponseEntity<List<Cheque>> response = new ResponseEntity<List<Cheque>>(l, HttpStatus.OK);

		return response;
	}

	@GetMapping("/fetchlocation")
	public ResponseEntity<List<Cheque>> getfetchlocation(@RequestParam("location") String location, Model u) {

		List<Cheque> l = new ArrayList<Cheque>();

		l = validationservices.listofbranchlocation(location);

		ResponseEntity<List<Cheque>> response = new ResponseEntity<List<Cheque>>(l, HttpStatus.OK);

		return response;
	}

}
