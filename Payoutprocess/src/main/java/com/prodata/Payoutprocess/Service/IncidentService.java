package com.prodata.Payoutprocess.Service;

import java.util.List;

import javax.servlet.http.HttpSession;

import org.springframework.stereotype.Service;

import com.prodata.Payoutprocess.model.ExRefundModel;
import com.prodata.Payoutprocess.model.IncidentModel;


@Service
public interface IncidentService {

	public	List<IncidentModel> getAllIncidents(HttpSession s);
	
//	public	 getAllIncidents();

	
    void saveIncident(IncidentModel incident);

	List<IncidentModel> incidentfile(String startdate, String enddate);
    
	List<String> getReportedByList(HttpSession s);
	
	List<IncidentModel> getIncidentByReportedBy(String reportedBy, HttpSession s);

	public List<IncidentModel> getIncidentByMonthAndReportedBy(
	        String month, String reportedBy, HttpSession s) ;

	



}
