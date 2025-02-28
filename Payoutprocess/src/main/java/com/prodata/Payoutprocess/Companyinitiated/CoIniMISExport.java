package com.prodata.Payoutprocess.Companyinitiated;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.math.RoundingMode;
import java.text.DateFormat;
import java.text.DecimalFormat;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;
import java.util.List;
import java.math.*;

import javax.servlet.http.HttpSession;

import org.apache.poi.ss.usermodel.BorderStyle;
import org.apache.poi.ss.usermodel.CellStyle;
import org.apache.poi.ss.usermodel.DataFormat;
import org.apache.poi.ss.usermodel.IndexedColors;
import org.apache.poi.ss.util.CellRangeAddress;
import org.apache.poi.xssf.usermodel.XSSFCell;
import org.apache.poi.xssf.usermodel.XSSFCellStyle;
import org.apache.poi.xssf.usermodel.XSSFFont;
import org.apache.poi.xssf.usermodel.XSSFRow;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.io.InputStreamResource;
import org.springframework.http.HttpHeaders;
import org.springframework.http.ResponseEntity;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Service;

import com.prodata.Payoutprocess.Service.ExportProcessor;
import com.prodata.Payoutprocess.model.CoIniModel;
import com.prodata.Payoutprocess.repo.CoInitedRepo;

@Service
public class CoIniMISExport implements ExportProcessor {
	
	@Autowired
	CoInitedRepo coInitedRepo;
	
	@Autowired
	JdbcTemplate jdbcTemplate;

	@Override
	public ResponseEntity<InputStreamResource> fileexport(String startdate, String enddate, HttpSession s)
			throws IOException {

		XSSFWorkbook workbook = new XSSFWorkbook();
		
		
		String duedate=jdbcTemplate.queryForObject("select distinct TOP 1 authdate  from [payout].[dbo].[tbl_CoInitiatedMis]", String.class);
	
		int MU=jdbcTemplate.queryForObject("select COUNT(*) from [payout].[dbo].[tbl_CoInitiatedMis] where Type='MU'  and upl_date  between '" + startdate + "' and '" + enddate + "'",Integer.class);
         

		
		int EO=jdbcTemplate.queryForObject("select COUNT(*) from [payout].[dbo].[tbl_CoInitiatedMis] where Type='EO' and  upl_date  between '" + startdate + "' and '" + enddate + "'",Integer.class);
		
		
		int GCB=jdbcTemplate.queryForObject("select COUNT(*) from [payout].[dbo].[tbl_CoInitiatedMis] where Type='GCB' and upl_date  between '" + startdate + "' and '" + enddate + "'",Integer.class);

		int FRULIP=jdbcTemplate.queryForObject("select COUNT(*) from [payout].[dbo].[tbl_CoInitiatedMis] where Type='FRULIP' and upl_date  between '" + startdate + "' and '" + enddate + "'",Integer.class);

		int IA=jdbcTemplate.queryForObject("select COUNT(*) from [payout].[dbo].[tbl_CoInitiatedMis] where Type='IA' and upl_date  between '" + startdate + "' and '" + enddate + "'",Integer.class);
		
        int totaltype=jdbcTemplate.queryForObject("select COUNT(*) from [payout].[dbo].[tbl_CoInitiatedMis] where Type in ('Mu','EO','GCB','FRULIP','IA') and upl_date  between '" + startdate + "' and '" + enddate + "'", Integer.class);
		
		
        
		int Smu=jdbcTemplate.queryForObject("select coalesce( SUM(Amount),0 )   from [payout].[dbo].[tbl_CoInitiatedMis] where Type='MU' and upl_date  between '" + startdate + "' and '" + enddate + "'",Integer.class);
		
		int Seo=jdbcTemplate.queryForObject("select coalesce( SUM(Amount),0 )   from [payout].[dbo].[tbl_CoInitiatedMis] where Type='EO' and upl_date  between '" + startdate + "' and '" + enddate + "'",Integer.class);

		int Sgcb=jdbcTemplate.queryForObject("select coalesce( SUM(Amount),0 )   from [payout].[dbo].[tbl_CoInitiatedMis] where Type='GCB' and upl_date  between '" + startdate + "' and '" + enddate + "'",Integer.class);

		int Sfrulip=jdbcTemplate.queryForObject("select coalesce( SUM(Amount),0 )   from [payout].[dbo].[tbl_CoInitiatedMis] where Type='FRULIP' and upl_date  between '" + startdate + "' and '" + enddate + "'",Integer.class);

		int Sia=jdbcTemplate.queryForObject("select coalesce( SUM(Amount),0 )   from [payout].[dbo].[tbl_CoInitiatedMis] where Type='IA' and upl_date  between '" + startdate + "' and '" + enddate + "'",Integer.class);
		
		float decmu= (float)(Smu)/(1000000);
		float deceo=(float)(Seo)/(1000000);
		float decgcb=(float)(Sgcb)/(1000000);
		float decfrulip=(float)(Sfrulip)/(1000000);
		float decia=(float)(Sia)/(1000000);
		float totType=(decmu+deceo+decgcb+decfrulip+decia);
		
		
		DecimalFormat format = new DecimalFormat();
		format.setMaximumFractionDigits(1);
		format.setRoundingMode(RoundingMode.DOWN);
		String decSmu = format.format(decmu);
		String decSeo = format.format(deceo);
		String decSgcb = format.format(decgcb);
		String decSfrulip = format.format(decfrulip);
		String decSia =format.format(decia);
		String totValType =format.format(totType);

		
		
		
		
		
		
		
		int MUpro=jdbcTemplate.queryForObject("select COUNT(*) from [payout].[dbo].[tbl_CoInitiatedMis] where Type='MU' and FinalRemark='Processed' and upl_date  between '" + startdate + "' and '" + enddate + "'",Integer.class);
	
		int EOpro=jdbcTemplate.queryForObject("select COUNT(*) from [payout].[dbo].[tbl_CoInitiatedMis] where Type='EO' and FinalRemark='Processed' and upl_date between '" + startdate + "' and '" + enddate + "'",Integer.class);

		int GCBpro=jdbcTemplate.queryForObject("select COUNT(*) from [payout].[dbo].[tbl_CoInitiatedMis] where Type='GCB' and FinalRemark='Processed' and upl_date  between '" + startdate + "' and '" + enddate + "'",Integer.class);

		int FRULIPpro=jdbcTemplate.queryForObject("select COUNT(*) from [payout].[dbo].[tbl_CoInitiatedMis] where Type='FRULIP' and FinalRemark='Processed' and upl_date  between '" + startdate + "' and '" + enddate + "'",Integer.class);

		int IApro=jdbcTemplate.queryForObject("select COUNT(*) from [payout].[dbo].[tbl_CoInitiatedMis] where Type='IA' and FinalRemark='Processed' and upl_date between '" + startdate + "' and '" + enddate + "'",Integer.class);
	
        int totalpro=jdbcTemplate.queryForObject("select COUNT(*) from [payout].[dbo].[tbl_CoInitiatedMis] where Type in ('Mu','EO','GCB','FRULIP','IA')  and FinalRemark='Processed' and upl_date  between '" + startdate + "' and '" + enddate + "'", Integer.class);

		
		
		
		int MUproS=jdbcTemplate.queryForObject("select coalesce( SUM(Amount),0 )   from [payout].[dbo].[tbl_CoInitiatedMis] where Type='MU' and FinalRemark='Processed' and upl_date  between '" + startdate + "' and '" + enddate + "'",Integer.class);
		
		int EOproS=jdbcTemplate.queryForObject("select coalesce( SUM(Amount),0 )   from [payout].[dbo].[tbl_CoInitiatedMis] where Type='EO' and FinalRemark='Processed' and upl_date between '" + startdate + "' and '" + enddate + "'",Integer.class);

		int GCBproS=jdbcTemplate.queryForObject("select coalesce( SUM(Amount),0 )   from [payout].[dbo].[tbl_CoInitiatedMis] where Type='GCB' and FinalRemark='Processed' and upl_date between '" + startdate + "' and '" + enddate + "'",Integer.class);

		int FRULIPproS=jdbcTemplate.queryForObject("select coalesce( SUM(Amount),0 )   from [payout].[dbo].[tbl_CoInitiatedMis] where Type='FRULIP' and FinalRemark='Processed' and upl_date  between '" + startdate + "' and '" + enddate + "'",Integer.class);

		int IAproS=jdbcTemplate.queryForObject("select coalesce( SUM(Amount),0 )   from [payout].[dbo].[tbl_CoInitiatedMis] where Type='IA' and FinalRemark='Processed' and upl_date  between '" + startdate + "' and '" + enddate + "'",Integer.class);
		

		
		float decmupro= (float)(MUproS)/(1000000);
		float deceopro=(float)(EOproS)/(1000000);
		float decgcbpro=(float)(GCBproS)/(1000000);
		float decfrulippro=(float)(FRULIPproS)/(1000000);
		float deciapro=(float)(IAproS)/(1000000);
		float totValdecpro=(decmupro+deceopro+decgcbpro+decfrulippro+deciapro);

		
		
		String sMUpro = format.format(decmupro);
		String sEOpro = format.format(deceopro);
		String sGCBpro = format.format(decgcbpro);
		String sFRULIPpro = format.format(decfrulippro);
		String sIApro =format.format(deciapro);
		String totdecpro =format.format(totValdecpro);

		
		int MUrev=jdbcTemplate.queryForObject("select COUNT(*) from [payout].[dbo].[tbl_CoInitiatedMis] where Type='MU' and FinalRemark='Reversed' and upl_date  between '" + startdate + "' and '" + enddate + "'",Integer.class);
		
		int EOrev=jdbcTemplate.queryForObject("select COUNT(*) from [payout].[dbo].[tbl_CoInitiatedMis] where Type='EO' and FinalRemark='Reversed' and upl_date  between '" + startdate + "' and '" + enddate + "'",Integer.class);

		int GCBrev=jdbcTemplate.queryForObject("select COUNT(*) from [payout].[dbo].[tbl_CoInitiatedMis] where Type='GCB' and FinalRemark='Reversed' and upl_date  between '" + startdate + "' and '" + enddate + "'",Integer.class);

		int FRULIPrev=jdbcTemplate.queryForObject("select COUNT(*) from [payout].[dbo].[tbl_CoInitiatedMis] where Type='FRULIP' and FinalRemark='Reversed' and upl_date  between '" + startdate + "' and '" + enddate + "'",Integer.class);

		int IArev=jdbcTemplate.queryForObject("select COUNT(*) from [payout].[dbo].[tbl_CoInitiatedMis] where Type='IA' and FinalRemark='Reversed' and upl_date  between '" + startdate + "' and '" + enddate + "'",Integer.class);
	
        int totalrev=jdbcTemplate.queryForObject("select COUNT(*) from [payout].[dbo].[tbl_CoInitiatedMis] where Type in ('Mu','EO','GCB','FRULIP','IA')  and FinalRemark='Reversed' and upl_date between '" + startdate + "' and '" + enddate + "'", Integer.class);

		
		
		int MUrevS=jdbcTemplate.queryForObject("select coalesce( SUM(Amount),0 )   from [payout].[dbo].[tbl_CoInitiatedMis] where Type='MU' and FinalRemark='Reversed' and upl_date between '" + startdate + "' and '" + enddate + "'",Integer.class);
		
		int EOrevS=jdbcTemplate.queryForObject("select coalesce( SUM(Amount),0 )   from [payout].[dbo].[tbl_CoInitiatedMis] where Type='EO' and FinalRemark='Reversed' and upl_date  between '" + startdate + "' and '" + enddate + "'",Integer.class);

		int GCBrevS=jdbcTemplate.queryForObject("select coalesce( SUM(Amount),0 )   from [payout].[dbo].[tbl_CoInitiatedMis] where Type='GCB' and FinalRemark='Reversed' and upl_date  between '" + startdate + "' and '" + enddate + "'",Integer.class);

		int FRULIPrevS=jdbcTemplate.queryForObject("select coalesce( SUM(Amount),0 )   from [payout].[dbo].[tbl_CoInitiatedMis] where Type='FRULIP' and FinalRemark='Reversed' and upl_date  between '" + startdate + "' and '" + enddate + "'",Integer.class);

		int IArevS=jdbcTemplate.queryForObject("select coalesce( SUM(Amount),0 )   from [payout].[dbo].[tbl_CoInitiatedMis] where Type='IA' and FinalRemark='Reversed' and upl_date  between '" + startdate + "' and '" + enddate + "'",Integer.class);
		

		float decmurev= (float)(MUrevS)/(1000000);
		float deceorev=(float)(EOrevS)/(1000000);
		float decgcbrev=(float)(GCBrevS)/(1000000);
		float decfruliprev=(float)(FRULIPrevS)/(1000000);
		float deciaprev=(float)(IArevS)/(1000000);
		float totValdecrev=(decmurev+deceorev+decgcbrev+decfruliprev+deciaprev);

		
		
		String sMUrev = format.format(decmurev);
		String sEOrev = format.format(deceorev);
		String sGCBrev = format.format(decgcbrev);
		String sFRULIPrev = format.format(decfruliprev);
		String sIArev = format.format(deciaprev);
		String totvalrev = format.format(totValdecrev);

		
		
		int MUelec=jdbcTemplate.queryForObject("select COUNT(*) from [payout].[dbo].[tbl_CoInitiatedMis] where Type='MU' and Mode='Electronic'  and upl_date  between '" + startdate + "' and '" + enddate + "'",Integer.class);
		
		int EOelec=jdbcTemplate.queryForObject("select COUNT(*) from [payout].[dbo].[tbl_CoInitiatedMis] where Type='EO' and Mode='Electronic' and  upl_date  between '" + startdate + "' and '" + enddate + "'",Integer.class);

		int GCBelec=jdbcTemplate.queryForObject("select COUNT(*) from [payout].[dbo].[tbl_CoInitiatedMis] where Type='GCB' and Mode='Electronic' and upl_date  between '" + startdate + "' and '" + enddate + "'",Integer.class);

		int FRULIPelec=jdbcTemplate.queryForObject("select COUNT(*) from [payout].[dbo].[tbl_CoInitiatedMis] where Type='FRULIP' and Mode='Electronic' and upl_date between '" + startdate + "' and '" + enddate + "'",Integer.class);

		int IAelec=jdbcTemplate.queryForObject("select COUNT(*) from [payout].[dbo].[tbl_CoInitiatedMis] where Type='IA' and Mode='Electronic' and upl_date  between '" + startdate + "' and '" + enddate + "'",Integer.class);
       
		int totalelec=jdbcTemplate.queryForObject("select COUNT(*) from [payout].[dbo].[tbl_CoInitiatedMis] where Type in ('Mu','EO','GCB','FRULIP','IA')  and Mode='Electronic' and upl_date between '" + startdate + "' and '" + enddate + "'", Integer.class);
	
      
		
		int MUchq=jdbcTemplate.queryForObject("select COUNT(*) from [payout].[dbo].[tbl_CoInitiatedMis] where Type='MU' and Mode='Cheque'  and upl_date  between '" + startdate + "' and '" + enddate + "'",Integer.class);
		
		int EOchq=jdbcTemplate.queryForObject("select COUNT(*) from [payout].[dbo].[tbl_CoInitiatedMis] where Type='EO' and Mode='Cheque' and  upl_date  between '" + startdate + "' and '" + enddate + "'",Integer.class);

		int GCBchq=jdbcTemplate.queryForObject("select COUNT(*) from [payout].[dbo].[tbl_CoInitiatedMis] where Type='GCB' and Mode='Cheque' and upl_date between '" + startdate + "' and '" + enddate + "'",Integer.class);

		int FRULIPchq=jdbcTemplate.queryForObject("select COUNT(*) from [payout].[dbo].[tbl_CoInitiatedMis] where Type='FRULIP' and Mode='Cheque' and upl_date  between '" + startdate + "' and '" + enddate + "'",Integer.class);

		int IAchq=jdbcTemplate.queryForObject("select COUNT(*) from [payout].[dbo].[tbl_CoInitiatedMis] where Type='IA' and Mode='Cheque' and upl_date  between '" + startdate + "' and '" + enddate + "'",Integer.class);
		
		int totalchq=jdbcTemplate.queryForObject("select COUNT(*) from [payout].[dbo].[tbl_CoInitiatedMis] where Type in ('Mu','EO','GCB','FRULIP','IA')  and Mode='Cheque' and upl_date  between '" + startdate + "' and '" + enddate + "'", Integer.class);

	
		
     	double PerModMudec=((double)(MUelec)/(MU)*100);
     	double PerModEOdec=((double)(EOelec)/(EO)*100);
     	double PerModGCBdec=((double)(GCBelec)/(GCB)*100);
     	double PerModFRULIPdec=((double)(FRULIPelec)/(FRULIP)*100);
     	double PerModIAdec=((double)(IAelec)/(IA)*100);
     	double totmodelec=((double)(totalelec)/(totaltype)*100);

//     	double totmodelec=(PerModMudec+PerModEOdec+PerModGCBdec+PerModFRULIPdec+PerModIAdec);

     	
    	
		String PerModMu = format.format(PerModMudec);
		String PerModEO = format.format(PerModEOdec);
		String PerModGCB = format.format(PerModGCBdec);
		String PerModFRULIP = format.format(PerModFRULIPdec);
		String PerModIA = format.format(PerModIAdec);
		String totValmodelec = format.format(totmodelec);


     	
     	
     	double PerChqMudec=((double)(MUchq)/(MU)*100);
     	double PerChqEOdec=((double)(EOchq)/(EO))*100;
     	double PerChqGCBdec=((double)(GCBchq)/(GCB))*100;
     	double PerChqFRULIPdec=((double)(FRULIPchq)/(FRULIP))*100;
     	double PerChqIAdec=((double)(IAchq)/(IA))*100;
     	double totmodechq=((double)(totalchq)/(totaltype)*100);

//     	double totmodechq=(PerChqMudec+PerChqEOdec+PerChqGCBdec+PerChqFRULIPdec+PerChqIAdec);


     	String PerChqMu = format.format(PerChqMudec);
		String PerChqEO = format.format(PerChqEOdec);
		String PerChqGCB = format.format(PerChqGCBdec);
		String PerChqFRULIP = format.format(PerChqFRULIPdec);
		String PerChqIA = format.format(PerChqIAdec);
		String totValmodechq = format.format(totmodechq);

		
		
     	double PerTATMudec=((double)(MUelec)/(MU)*100);
     	double PerTATEOdec=((double)(EOpro)/(EO)*100);
     	double PerTATGCBdec=((double)(GCBpro)/(GCB)*100);
     	double PerTATFRULIPdec=((double)(FRULIPpro)/(FRULIP)*100);
     	double PerTATIAdec=((double)(IApro)/(IA)*100);
     	double totTAT=((double)(totalpro)/(totaltype)*100);

//     	double totTAT=(PerTATMudec+PerTATEOdec+PerTATGCBdec+PerTATFRULIPdec+PerTATIAdec);

     	
      	String PerTATMu = format.format(PerTATMudec);
    	String PerTATEO = format.format(PerTATEOdec);
    	String PerTATGCB = format.format(PerTATGCBdec);
    	String PerTATFRULIP = format.format(PerTATFRULIPdec);
    	String PerTATIA = format.format(PerTATIAdec);
		String totValTAT = format.format(totTAT);


     	double PerTATValMu=((double)(MUproS)/(Smu)*100);
     	double PerTATValEO=((double)(EOproS)/(Seo)*100);
     	double PerTATValGCB=((double)(GCBproS)/(Sgcb)*100);
     	double PerTATValFRULIP=((double)(FRULIPproS)/(Sfrulip)*100);
     	double PerTATValIA=((double)(IAproS)/(Sia)*100);
     	double totDecProDouble = Double.parseDouble(totdecpro);
     	double totValTypeDouble = Double.parseDouble(totValType);
     	double totTATval=((totDecProDouble)/(totValTypeDouble)*100);

//     	double totTATval=(PerTATValMu+PerTATValEO+PerTATValGCB+PerTATValFRULIP+PerTATValIA);


     	
     	String PerTATvalMu = format.format(PerTATValMu);
    	String PerTATvalEO = format.format(PerTATValEO);
    	String PerTATvalGCB = format.format(PerTATValGCB);
    	String PerTATvalFRULIP = format.format(PerTATValFRULIP);
    	String PerTATvalIA = format.format(PerTATValIA);
		String totValueTAT = format.format(totTATval);
		
		
		  int muTday=jdbcTemplate.queryForObject("select COUNT(*) from [payout].[dbo].[tbl_CoInitiatedMis] where Type='MU' and HoldReason is  null  and FinalRemark='REVERSED' and upl_date  between '" + startdate + "' and '" + enddate + "'",Integer.class);
			
			int EOTday=jdbcTemplate.queryForObject("select COUNT(*) from [payout].[dbo].[tbl_CoInitiatedMis] where Type='EO' and HoldReason is  null  and FinalRemark='REVERSED' and  upl_date  between '" + startdate + "' and '" + enddate + "'",Integer.class);

			int GCBTday=jdbcTemplate.queryForObject("select COUNT(*) from [payout].[dbo].[tbl_CoInitiatedMis] where Type='GCB' and HoldReason is  null  and FinalRemark='REVERSED' and upl_date  between '" + startdate + "' and '" + enddate + "'",Integer.class);

			int FRULIPTday=jdbcTemplate.queryForObject("select COUNT(*) from [payout].[dbo].[tbl_CoInitiatedMis] where Type='FRULIP' and HoldReason is  null and FinalRemark='REVERSED' and upl_date between '" + startdate + "' and '" + enddate + "'",Integer.class);

			int IATday=jdbcTemplate.queryForObject("select COUNT(*) from [payout].[dbo].[tbl_CoInitiatedMis] where Type='IA' and HoldReason is  null and FinalRemark='REVERSED' and upl_date  between '" + startdate + "' and '" + enddate + "'",Integer.class);
			
			int totalTday=jdbcTemplate.queryForObject("select COUNT(*) from [payout].[dbo].[tbl_CoInitiatedMis] where Type in ('Mu','EO','GCB','FRULIP','IA')  and HoldReason is  null and FinalRemark='REVERSED' and upl_date  between '" + startdate + "' and '" + enddate + "'", Integer.class);

		 
			int MUTdayS=jdbcTemplate.queryForObject("select coalesce( SUM(Amount),0 )  from [payout].[dbo].[tbl_CoInitiatedMis] where Type='MU' and HoldReason is  null and FinalRemark='REVERSED' and upl_date  between '" + startdate + "' and '" + enddate + "'",Integer.class);
			
			int EOTdayS=jdbcTemplate.queryForObject("select coalesce( SUM(Amount),0 )  from [payout].[dbo].[tbl_CoInitiatedMis] where Type='EO' and HoldReason is  null and FinalRemark='REVERSED' and upl_date between '" + startdate + "' and '" + enddate + "'",Integer.class);

			int GCBTdayS=jdbcTemplate.queryForObject("select coalesce( SUM(Amount),0 ) from [payout].[dbo].[tbl_CoInitiatedMis] where Type='GCB' and HoldReason is  null and FinalRemark='REVERSED' and upl_date  between '" + startdate + "' and '" + enddate + "'",Integer.class);

			int FRULIPTdayS=jdbcTemplate.queryForObject("select coalesce( SUM(Amount),0 )  from [payout].[dbo].[tbl_CoInitiatedMis] where Type='FRULIP' and HoldReason is  null and FinalRemark='REVERSED' and  upl_date  between '" + startdate + "' and '" + enddate + "'",Integer.class);

			int IATdayS=jdbcTemplate.queryForObject("select  coalesce( SUM(Amount),0 )  from [payout].[dbo].[tbl_CoInitiatedMis] where Type='IA' and HoldReason is  null and FinalRemark='REVERSED' and upl_date  between '" + startdate + "' and '" + enddate + "'",Integer.class);
			
			float decmuday= (float)(MUTdayS)/(1000000);
			float deceoday=(float)(EOTdayS)/(1000000);
			float decgcbday=(float)(GCBTdayS)/(1000000);
			float decfrulipday=(float)(FRULIPTdayS)/(1000000);
			float deciaday=(float)(IATdayS)/(1000000);
			float totTday=(decmuday+deceoday+decgcbday+decfrulipday+deciaday);

			
			
			String sumTdayMUrev = format.format(decmuday);
			String sumTdayEOrev = format.format(deceoday);
			String sumTdayGCBrev = format.format(decgcbday);
			String sumTdayFRULIPrev = format.format(decfrulipday);
			String sumTdayIArev =format.format(deciaday);
			String totsumTdayrev =format.format(totTday);

		
		int MUhld=jdbcTemplate.queryForObject("select COUNT(*) from [payout].[dbo].[tbl_CoInitiatedMis] where Type='MU' and HoldReason is not null  and upl_date  between '" + startdate + "' and '" + enddate + "'",Integer.class);
		
		int EOhld=jdbcTemplate.queryForObject("select COUNT(*) from [payout].[dbo].[tbl_CoInitiatedMis] where Type='EO' and HoldReason is not null and  upl_date  between '" + startdate + "' and '" + enddate + "'",Integer.class);

		int GCBhld=jdbcTemplate.queryForObject("select COUNT(*) from [payout].[dbo].[tbl_CoInitiatedMis] where Type='GCB' and HoldReason is not null and upl_date between '" + startdate + "' and '" + enddate + "'",Integer.class);

		int FRULIPhld=jdbcTemplate.queryForObject("select COUNT(*) from [payout].[dbo].[tbl_CoInitiatedMis] where Type='FRULIP' and HoldReason is not null and upl_date  between '" + startdate + "' and '" + enddate + "'",Integer.class);

		int IAhld=jdbcTemplate.queryForObject("select COUNT(*) from [payout].[dbo].[tbl_CoInitiatedMis] where Type='IA' and HoldReason is not null and upl_date  between '" + startdate + "' and '" + enddate + "'",Integer.class);
		
		int totalhld=jdbcTemplate.queryForObject("select COUNT(*) from [payout].[dbo].[tbl_CoInitiatedMis] where Type in ('Mu','EO','GCB','FRULIP','IA')  and HoldReason is not null and upl_date  between '" + startdate + "' and '" + enddate + "'", Integer.class);

	  
		
		int MUholdS=jdbcTemplate.queryForObject("select coalesce( SUM(Amount),0 )   from [payout].[dbo].[tbl_CoInitiatedMis] where Type='MU' and HoldReason is not null and upl_date  between '" + startdate + "' and '" + enddate + "'",Integer.class);
		
		int EOholdS=jdbcTemplate.queryForObject("select coalesce( SUM(Amount),0 )   from [payout].[dbo].[tbl_CoInitiatedMis] where Type='EO' and HoldReason is not null and upl_date  between '" + startdate + "' and '" + enddate + "'",Integer.class);

		int GCBholdS=jdbcTemplate.queryForObject("select coalesce( SUM(Amount),0 )   from [payout].[dbo].[tbl_CoInitiatedMis] where Type='GCB' and HoldReason is not null and upl_date  between '" + startdate + "' and '" + enddate + "'",Integer.class);

		int FRULIPholdS=jdbcTemplate.queryForObject("select coalesce( SUM(Amount),0 )   from [payout].[dbo].[tbl_CoInitiatedMis] where Type='FRULIP' and HoldReason is not null and  upl_date  between '" + startdate + "' and '" + enddate + "'",Integer.class);

		int IAhldholdS=jdbcTemplate.queryForObject("select coalesce( SUM(Amount),0 )   from [payout].[dbo].[tbl_CoInitiatedMis] where Type='IA' and HoldReason is not null and upl_date  between '" + startdate + "' and '" + enddate + "'",Integer.class);

		float decmuhld= (float)(MUholdS)/(1000000);
		float deceohld=(float)(EOholdS)/(1000000);
		float decgcbhld=(float)(GCBholdS)/(1000000);
		float decfruliphld=(float)(FRULIPholdS)/(1000000);
		float deciahld=(float)(IAhldholdS)/(1000000);
		float tothold=(decmuhld+deceohld+decgcbhld+decfruliphld+deciahld);

		String MUhldS = format.format(decmuhld);
		String EOhldS = format.format(deceohld);
		String GCBhldS = format.format(decgcbhld);
		String FRULIPhldS = format.format(decfruliphld);
		String IAhldS =format.format(deciahld);
		String totValhold = format.format(tothold);


	
		XSSFSheet sheet1 = workbook.createSheet("Summery");
		XSSFRow rowHeader01 = sheet1.createRow(3);
		XSSFCell headerCell01 = rowHeader01.createCell(0);
        XSSFCell headerCell02 = rowHeader01.createCell(1);
        XSSFCell headerCell03 = rowHeader01.createCell(2);
		XSSFCell headerCell05 = rowHeader01.createCell(4);
		XSSFCell headerCell07 = rowHeader01.createCell(6);
		XSSFCell headerCell09 = rowHeader01.createCell(8);
		XSSFCell headerCell011 = rowHeader01.createCell(10);
		XSSFCell headerCell013 = rowHeader01.createCell(12);
		XSSFCell headerCell015 = rowHeader01.createCell(14);
	
		XSSFRow rowHeader02 = sheet1.createRow(4);
		XSSFCell headerCell023 = rowHeader02.createCell(2);
		XSSFCell headerCell024 = rowHeader02.createCell(3);
		XSSFCell headerCell025 = rowHeader02.createCell(4);
		XSSFCell headerCell026 = rowHeader02.createCell(5);
		XSSFCell headerCell027 = rowHeader02.createCell(6);
		XSSFCell headerCell028 = rowHeader02.createCell(7);
		XSSFCell headerCell029 = rowHeader02.createCell(8);
		XSSFCell headerCell030 = rowHeader02.createCell(9);
		XSSFCell headerCell031 = rowHeader02.createCell(10);
		XSSFCell headerCell032 = rowHeader02.createCell(11);
		XSSFCell headerCell033 = rowHeader02.createCell(12);
		XSSFCell headerCell034 = rowHeader02.createCell(13);
		XSSFCell headerCell100 = rowHeader02.createCell(14);

	
		XSSFRow rowHeader03 = sheet1.createRow(5);
		XSSFCell headerCell200 = rowHeader03.createCell(0);
        XSSFCell headerCell035 = rowHeader03.createCell(1);
		XSSFCell headerCellv1 = rowHeader03.createCell(2);
		XSSFCell headerCellv6 = rowHeader03.createCell(3);
		XSSFCell headerCellv11 = rowHeader03.createCell(4);
		XSSFCell headerCellv16 = rowHeader03.createCell(5);
		XSSFCell headerCellv21 = rowHeader03.createCell(6);
		XSSFCell headerCellv26 = rowHeader03.createCell(7);
		XSSFCell headerCellv31 = rowHeader03.createCell(8);
		XSSFCell headerCellv36 = rowHeader03.createCell(9);
		XSSFCell headerCellv41 = rowHeader03.createCell(10);
		XSSFCell headerCellv46 = rowHeader03.createCell(11);
		XSSFCell headerCellv51 = rowHeader03.createCell(12);
		XSSFCell headerCellv56 = rowHeader03.createCell(13);
		XSSFCell headerCell101 = rowHeader03.createCell(14);


		
		XSSFRow rowHeader04 = sheet1.createRow(6);
		XSSFCell headerCell036 = rowHeader04.createCell(1);
		XSSFCell headerCellv2 = rowHeader04.createCell(2);
		XSSFCell headerCellv7 = rowHeader04.createCell(3);
		XSSFCell headerCellv12 = rowHeader04.createCell(4);
		XSSFCell headerCellv17 = rowHeader04.createCell(5);
		XSSFCell headerCellv22 = rowHeader04.createCell(6);
		XSSFCell headerCellv27 = rowHeader04.createCell(7);
		XSSFCell headerCellv32 = rowHeader04.createCell(8);
		XSSFCell headerCellv37 = rowHeader04.createCell(9);
		XSSFCell headerCellv42 = rowHeader04.createCell(10);
		XSSFCell headerCellv47 = rowHeader04.createCell(11);
		XSSFCell headerCellv52 = rowHeader04.createCell(12);
		XSSFCell headerCellv57 = rowHeader04.createCell(13);
		XSSFCell headerCell102 = rowHeader04.createCell(14);



		
		XSSFRow rowHeader05 = sheet1.createRow(7);
		XSSFCell headerCell037 = rowHeader05.createCell(1);
		XSSFCell headerCellv3 = rowHeader05.createCell(2);
		XSSFCell headerCellv8 = rowHeader05.createCell(3);
		XSSFCell headerCellv13 = rowHeader05.createCell(4);
		XSSFCell headerCellv18 = rowHeader05.createCell(5);
		XSSFCell headerCellv23 = rowHeader05.createCell(6);
		XSSFCell headerCellv28 = rowHeader05.createCell(7);
		XSSFCell headerCellv33 = rowHeader05.createCell(8);
		XSSFCell headerCellv38 = rowHeader05.createCell(9);
		XSSFCell headerCellv43 = rowHeader05.createCell(10);
		XSSFCell headerCellv48 = rowHeader05.createCell(11);
		XSSFCell headerCellv53 = rowHeader05.createCell(12);
		XSSFCell headerCellv58 = rowHeader05.createCell(13);
		XSSFCell headerCell103 = rowHeader05.createCell(14);

		
		
		XSSFRow rowHeader06 = sheet1.createRow(8);
		XSSFCell headerCell038 = rowHeader06.createCell(1);
		XSSFCell headerCellv4 = rowHeader06.createCell(2);
		XSSFCell headerCellv9 = rowHeader06.createCell(3);
		XSSFCell headerCellv14 = rowHeader06.createCell(4);
		XSSFCell headerCellv19 = rowHeader06.createCell(5);
		XSSFCell headerCellv24 = rowHeader06.createCell(6);
		XSSFCell headerCellv29 = rowHeader06.createCell(7);
		XSSFCell headerCellv34 = rowHeader06.createCell(8);
		XSSFCell headerCellv39 = rowHeader06.createCell(9);
		XSSFCell headerCellv44 = rowHeader06.createCell(10);
		XSSFCell headerCellv49 = rowHeader06.createCell(11);
		XSSFCell headerCellv54 = rowHeader06.createCell(12);
		XSSFCell headerCellv59 = rowHeader06.createCell(13);
		XSSFCell headerCell104 = rowHeader06.createCell(14);


		
		
		XSSFRow rowHeader07 = sheet1.createRow(9);
		XSSFCell headerCell039 = rowHeader07.createCell(1);
		XSSFCell headerCellv5 = rowHeader07.createCell(2);
		XSSFCell headerCellv10 = rowHeader07.createCell(3);
		XSSFCell headerCellv15 = rowHeader07.createCell(4);
		XSSFCell headerCellv20 = rowHeader07.createCell(5);
		XSSFCell headerCellv25 = rowHeader07.createCell(6);
		XSSFCell headerCellv30 = rowHeader07.createCell(7);
		XSSFCell headerCellv35 = rowHeader07.createCell(8);
		XSSFCell headerCellv40 = rowHeader07.createCell(9);
		XSSFCell headerCellv45 = rowHeader07.createCell(10);
		XSSFCell headerCellv50 = rowHeader07.createCell(11);
		XSSFCell headerCellv55 = rowHeader07.createCell(12);
		XSSFCell headerCellv60 = rowHeader07.createCell(13);
		XSSFCell headerCell105 = rowHeader07.createCell(14);

		

		
		

		XSSFRow rowHeader08 = sheet1.createRow(10);
		XSSFCell headerCell040 = rowHeader08.createCell(1);
		XSSFCell headerCelltot1 = rowHeader08.createCell(2);
		XSSFCell headerCelltot2 = rowHeader08.createCell(3);
		XSSFCell headerCelltot3 = rowHeader08.createCell(4);
		XSSFCell headerCelltot4 = rowHeader08.createCell(5);
		XSSFCell headerCelltot5 = rowHeader08.createCell(6);
		XSSFCell headerCelltot6 = rowHeader08.createCell(7);
		XSSFCell headerCelltot7 = rowHeader08.createCell(8);
		XSSFCell headerCelltot8 = rowHeader08.createCell(9);
		XSSFCell headerCelltot9 = rowHeader08.createCell(10);
		XSSFCell headerCelltot10 = rowHeader08.createCell(11);
		XSSFCell headerCelltot11 = rowHeader08.createCell(12);
		XSSFCell headerCelltot12 = rowHeader08.createCell(13);
		XSSFCell headerCelltot13 = rowHeader08.createCell(14);

		
		
		XSSFRow rowHeader09 = sheet1.createRow(12);
		XSSFCell headerCell041 = rowHeader09.createCell(0);
		XSSFCell headerCell042 = rowHeader09.createCell(1);
		XSSFCell headerCell043 = rowHeader09.createCell(2);
        XSSFCell headerCell044 = rowHeader09.createCell(4);
       	XSSFCell headerCell045 = rowHeader09.createCell(6);
        XSSFCell headerCell046 = rowHeader09.createCell(8);
		
		

		XSSFRow rowHeader010 = sheet1.createRow(13);
		XSSFCell headerCell047 = rowHeader010.createCell(2);
        XSSFCell headerCell048= rowHeader010.createCell(3);
		XSSFCell headerCell049= rowHeader010.createCell(4);
		XSSFCell headerCell050= rowHeader010.createCell(5);
		XSSFCell headerCell051= rowHeader010.createCell(6);
		XSSFCell headerCell052= rowHeader010.createCell(7);
		XSSFCell headerCell053= rowHeader010.createCell(8);
		XSSFCell headerCell054= rowHeader010.createCell(9);
		
		XSSFRow rowHeader011 = sheet1.createRow(14);
		XSSFCell headerCell201 = rowHeader011.createCell(0);
        XSSFCell headerCell055 = rowHeader011.createCell(1);
		XSSFCell headerCellv61 = rowHeader011.createCell(2);
		XSSFCell headerCellv66 = rowHeader011.createCell(3);
		XSSFCell headerCellv71 = rowHeader011.createCell(4);
		XSSFCell headerCellv76 = rowHeader011.createCell(5);
		XSSFCell headerCellv81 = rowHeader011.createCell(6);
		XSSFCell headerCellv86 = rowHeader011.createCell(7);
		XSSFCell headerCellv91 = rowHeader011.createCell(8);
		XSSFCell headerCellv96 = rowHeader011.createCell(9);

		
		XSSFRow rowHeader012 = sheet1.createRow(15);
		XSSFCell headerCell056 = rowHeader012.createCell(1);
		XSSFCell headerCellv62 = rowHeader012.createCell(2);
		XSSFCell headerCellv67 = rowHeader012.createCell(3);
		XSSFCell headerCellv72 = rowHeader012.createCell(4);
		XSSFCell headerCellv77 = rowHeader012.createCell(5);
		XSSFCell headerCellv82 = rowHeader012.createCell(6);
		XSSFCell headerCellv87 = rowHeader012.createCell(7);
		XSSFCell headerCellv92 = rowHeader012.createCell(8);
		XSSFCell headerCellv97 = rowHeader012.createCell(9);

		
		XSSFRow rowHeader013 = sheet1.createRow(16);
        XSSFCell headerCell057 = rowHeader013.createCell(1);
		XSSFCell headerCellv63 = rowHeader013.createCell(2);
		XSSFCell headerCellv68 = rowHeader013.createCell(3);
		XSSFCell headerCellv73 = rowHeader013.createCell(4);
		XSSFCell headerCellv78 = rowHeader013.createCell(5);
		XSSFCell headerCellv83 = rowHeader013.createCell(6);
		XSSFCell headerCellv88 = rowHeader013.createCell(7);
		XSSFCell headerCellv93 = rowHeader013.createCell(8);
		XSSFCell headerCellv98 = rowHeader013.createCell(9);

		
        XSSFRow rowHeader014 = sheet1.createRow(17);
		XSSFCell headerCell058 = rowHeader014.createCell(1);
		XSSFCell headerCellv64 = rowHeader014.createCell(2);
		XSSFCell headerCellv69 = rowHeader014.createCell(3);
		XSSFCell headerCellv74 = rowHeader014.createCell(4);
		XSSFCell headerCellv79 = rowHeader014.createCell(5);
		XSSFCell headerCellv84 = rowHeader014.createCell(6);
		XSSFCell headerCellv89 = rowHeader014.createCell(7);
		XSSFCell headerCellv94 = rowHeader014.createCell(8);
		XSSFCell headerCellv99 = rowHeader014.createCell(9);

		
		XSSFRow rowHeader015 = sheet1.createRow(18);
		XSSFCell headerCell059 = rowHeader015.createCell(1);
		XSSFCell headerCellv65 = rowHeader015.createCell(2);
		XSSFCell headerCellv70 = rowHeader015.createCell(3);
		XSSFCell headerCellv75 = rowHeader015.createCell(4);
		XSSFCell headerCellv80 = rowHeader015.createCell(5);
		XSSFCell headerCellv85 = rowHeader015.createCell(6);
		XSSFCell headerCellv90 = rowHeader015.createCell(7);
		XSSFCell headerCellv95 = rowHeader015.createCell(8);
		XSSFCell headerCellv100 = rowHeader015.createCell(9);

		
		
		XSSFRow rowHeader016 = sheet1.createRow(19);
		XSSFCell headerCell060 = rowHeader016.createCell(1);
		XSSFCell headerCelltot20 = rowHeader016.createCell(2);
		XSSFCell headerCelltot21 = rowHeader016.createCell(3);
		XSSFCell headerCelltot22 = rowHeader016.createCell(4);
		XSSFCell headerCelltot23 = rowHeader016.createCell(5);
		XSSFCell headerCelltot24 = rowHeader016.createCell(6);
		XSSFCell headerCelltot25 = rowHeader016.createCell(7);	
		XSSFCell headerCelltot26 = rowHeader016.createCell(8);
		XSSFCell headerCelltot27 = rowHeader016.createCell(9);


		
		XSSFFont font30 = workbook.createFont();
		font30.setFontName("Calibri");
		font30.setFontHeightInPoints((short) 11);
		font30.setBold(true);

		XSSFFont font31 = workbook.createFont();
		font31.setFontName("Calibri");
		font31.setColor(IndexedColors.WHITE.getIndex());
		font31.setFontHeightInPoints((short) 11);
		font31.setBold(true);
		
		
		
		XSSFFont font32 = workbook.createFont();
		font32.setFontName("Calibri");
		font32.setColor(IndexedColors.BLACK.getIndex());
		font32.setBold(true);
		font32.setFontHeightInPoints((short) 11);

		DataFormat fmt6 = workbook.createDataFormat();
		CellStyle cellStyle31 = workbook.createCellStyle();
		cellStyle31.setDataFormat(fmt6.getFormat("@"));

		XSSFCellStyle style30 = workbook.createCellStyle();
		style30.setFont(font31);
		style30.setDataFormat(fmt6.getFormat("@"));
		style30.setFillForegroundColor(IndexedColors.DARK_BLUE.getIndex());
		style30.setFillPattern(CellStyle.SOLID_FOREGROUND);
		style30.setBorderTop(BorderStyle.THIN);
		style30.setBorderBottom(BorderStyle.THIN);
		style30.setBorderRight(BorderStyle.THIN);
		style30.setBorderLeft(BorderStyle.THIN);
		sheet1.addMergedRegion(CellRangeAddress.valueOf("A4:A5"));
		sheet1.addMergedRegion(CellRangeAddress.valueOf("B4:B5"));
//		sheet1.addMergedRegion(CellRangeAddress.valueOf("O4:O5"));
        sheet1.addMergedRegion(CellRangeAddress.valueOf("C4:D4"));
        sheet1.addMergedRegion(CellRangeAddress.valueOf("E4:F4"));
		sheet1.addMergedRegion(CellRangeAddress.valueOf("G4:H4"));
		sheet1.addMergedRegion(CellRangeAddress.valueOf("I4:J4"));
		sheet1.addMergedRegion(CellRangeAddress.valueOf("K4:L4"));
		sheet1.addMergedRegion(CellRangeAddress.valueOf("M4:N4"));
		sheet1.addMergedRegion(CellRangeAddress.valueOf("A13:A14"));
		sheet1.addMergedRegion(CellRangeAddress.valueOf("B13:B14"));
		sheet1.addMergedRegion(CellRangeAddress.valueOf("C13:D13"));
		sheet1.addMergedRegion(CellRangeAddress.valueOf("E13:F13"));
		sheet1.addMergedRegion(CellRangeAddress.valueOf("G13:H13"));
		sheet1.addMergedRegion(CellRangeAddress.valueOf("I13:j13"));

		XSSFCellStyle style32 = workbook.createCellStyle();
		style32.setFont(font32);
		style32.setDataFormat(fmt6.getFormat("@"));
		style32.setBorderTop(BorderStyle.THIN);
		style32.setBorderBottom(BorderStyle.THIN);
		style32.setBorderRight(BorderStyle.THIN);
		style32.setBorderLeft(BorderStyle.THIN);		
		
		
	
		headerCell01.setCellValue("Due Date");
		headerCell01.setCellStyle(style30);
		

		headerCell200.setCellValue(duedate);
		headerCell200.setCellStyle(style32);

		headerCell02.setCellValue("Payout Type");
		headerCell02.setCellStyle(style30);

		headerCell03.setCellValue("Total");
		headerCell03.setCellStyle(style30);

		headerCell05.setCellValue("Processed");
		headerCell05.setCellStyle(style30);

		headerCell07.setCellValue("Reversed");
		headerCell07.setCellStyle(style30);

		headerCell09.setCellValue("Mode (Count)");
		headerCell09.setCellStyle(style30);

		headerCell011.setCellValue("Mode %");
		headerCell011.setCellStyle(style30);

		headerCell013.setCellValue("TAT %");
		headerCell013.setCellStyle(style30);

		headerCell015.setCellValue("Remarks");
		headerCell015.setCellStyle(style30);


		headerCell023.setCellValue("NOP");
		headerCell023.setCellStyle(style30);

		headerCell024.setCellValue("Value (Rs.Mn)");
		headerCell024.setCellStyle(style30);

		headerCell025.setCellValue("NOP");
		headerCell025.setCellStyle(style30);

		headerCell026.setCellValue("Value (Rs.Mn)");
		headerCell026.setCellStyle(style30);

		
		headerCell027.setCellValue("NOP");
		headerCell027.setCellStyle(style30);

		headerCell028.setCellValue("Value (Rs.Mn)");
		headerCell028.setCellStyle(style30);

		
		headerCell029.setCellValue("Electronic");
		headerCell029.setCellStyle(style30);

		headerCell030.setCellValue("Cheque");
		headerCell030.setCellStyle(style30);

		
		headerCell031.setCellValue("Electronic");
		headerCell031.setCellStyle(style30);

		headerCell032.setCellValue("Cheque");
		headerCell032.setCellStyle(style30);

		headerCell033.setCellValue("Count wise");
		headerCell033.setCellStyle(style30);

		headerCell034.setCellValue("Value wise");
		headerCell034.setCellStyle(style30);
		
		headerCell100.setCellValue(" ");
		headerCell100.setCellStyle(style30);
		
		headerCell035.setCellValue("Maturity");
		headerCell035.setCellStyle(style32);
		
		headerCellv1.setCellValue(MU);
		headerCellv1.setCellStyle(style32);

		headerCellv6.setCellValue(decSmu);   
		headerCellv6.setCellStyle(style32);
		
		headerCellv11.setCellValue(MUpro); 
		headerCellv11.setCellStyle(style32);

		
		headerCellv16.setCellValue(sMUpro);
		headerCellv16.setCellStyle(style32);
		
		
		headerCellv21.setCellValue(MUrev);	
		headerCellv21.setCellStyle(style32);

		
		headerCellv26.setCellValue(sMUrev);
		headerCellv26.setCellStyle(style32);

		headerCellv31.setCellValue(MUelec);	
		headerCellv31.setCellStyle(style32);
		
		
		headerCellv36.setCellValue(MUchq);
		headerCellv36.setCellStyle(style32);
		
		headerCellv41.setCellValue(PerModMu);
		headerCellv41.setCellStyle(style32);
		
		
		headerCellv46.setCellValue(PerChqMu);
		headerCellv46.setCellStyle(style32);
		

		
		headerCellv51.setCellValue(PerTATMu);
		headerCellv51.setCellStyle(style32);

	
		headerCellv56.setCellValue(PerTATvalMu);
		headerCellv56.setCellStyle(style32);
		
		
	
		headerCell101.setCellValue(" ");
		headerCell101.setCellStyle(style32);
		
		
		headerCell036.setCellValue("Survival Benefit");
		headerCell036.setCellStyle(style32);
		
		headerCellv2.setCellValue(EO);
		headerCellv2.setCellStyle(style32);
		
		
		headerCellv7.setCellValue(decSeo);
		headerCellv7.setCellStyle(style32);
		
		headerCellv12.setCellValue(EOpro);
		headerCellv12.setCellStyle(style32);
		
		
		headerCellv17.setCellValue(sEOpro);
		headerCellv17.setCellStyle(style32);

		headerCellv22.setCellValue(EOrev);
		headerCellv22.setCellStyle(style32);

		
		headerCellv27.setCellValue(sEOrev);
		headerCellv27.setCellStyle(style32);

		headerCellv32.setCellValue(EOelec);
		headerCellv32.setCellStyle(style32);
		
		headerCellv37.setCellValue(EOchq);
		headerCellv37.setCellStyle(style32);
		
		headerCellv42.setCellValue(PerModEO);
		headerCellv42.setCellStyle(style32);
		
		headerCellv47.setCellValue(PerChqEO);
		headerCellv47.setCellStyle(style32);
		
		headerCellv52.setCellValue(PerTATEO);
		headerCellv52.setCellStyle(style32);
		
		headerCellv57.setCellValue(PerTATvalEO);
		headerCellv57.setCellStyle(style32);
	
		headerCell102.setCellValue(" ");
		headerCell102.setCellStyle(style32);
	
	
		

		headerCell037.setCellValue("Guaranteed Cash Benefit");
		headerCell037.setCellStyle(style32);
		
		headerCellv3.setCellValue(GCB);
		headerCellv3.setCellStyle(style32);
		
		headerCellv8.setCellValue(decSgcb);
		headerCellv8.setCellStyle(style32);
		
		headerCellv13.setCellValue(GCBpro);
		headerCellv13.setCellStyle(style32);

		
		
		headerCellv18.setCellValue(sGCBpro);
		headerCellv18.setCellStyle(style32);

		headerCellv23.setCellValue(GCBrev);
		headerCellv23.setCellStyle(style32);
		
		
		headerCellv28.setCellValue(sGCBrev);
		headerCellv28.setCellStyle(style32);

		headerCellv33.setCellValue(GCBelec);
		headerCellv33.setCellStyle(style32);
		
		headerCellv38.setCellValue(GCBchq);
		headerCellv38.setCellStyle(style32);
		
		headerCellv43.setCellValue(PerModGCB);
		headerCellv43.setCellStyle(style32);

		headerCellv48.setCellValue(PerChqGCB);
		headerCellv48.setCellStyle(style32);
		
		headerCellv53.setCellValue(PerTATGCB);
		headerCellv53.setCellStyle(style32);

		headerCellv58.setCellValue(PerTATvalGCB);
		headerCellv58.setCellStyle(style32);
		

		headerCell103.setCellValue(" ");
		headerCell103.setCellStyle(style32);
		
		
		headerCell038.setCellValue("Foreclosure");
		headerCell038.setCellStyle(style32);

		headerCellv4.setCellValue(FRULIP);
		headerCellv4.setCellStyle(style32);
		
		
		headerCellv9.setCellValue(decSfrulip);
		headerCellv9.setCellStyle(style32);
		
		headerCellv14.setCellValue(FRULIPpro);
		headerCellv14.setCellStyle(style32);
		
		
		headerCellv19.setCellValue(sFRULIPpro);
		headerCellv19.setCellStyle(style32);

		headerCellv24.setCellValue(FRULIPrev);
		headerCellv24.setCellStyle(style32);
		
		
		headerCellv29.setCellValue(sFRULIPrev);
		headerCellv29.setCellStyle(style32);


		headerCellv34.setCellValue(FRULIPelec);
		headerCellv34.setCellStyle(style32);
		
		headerCellv39.setCellValue(FRULIPchq);
		headerCellv39.setCellStyle(style32);
		
		
		headerCellv44.setCellValue(PerModFRULIP);
		headerCellv44.setCellStyle(style32);
		
		headerCellv49.setCellValue(PerChqFRULIP);
		headerCellv49.setCellStyle(style32);
		
		headerCellv54.setCellValue(PerTATFRULIP);
		headerCellv54.setCellStyle(style32);
		
		headerCellv59.setCellValue(PerTATvalFRULIP);
		headerCellv59.setCellStyle(style32);
		
		headerCell104.setCellValue(" ");
		headerCell104.setCellStyle(style32);
		
		headerCell039.setCellValue("Immediate Annuity");
		headerCell039.setCellStyle(style32);
		
		headerCellv5.setCellValue(IA);
		headerCellv5.setCellStyle(style32);
		
		
		headerCellv10.setCellValue(decSia);
		headerCellv10.setCellStyle(style32);             
		
	
		
		headerCellv15.setCellValue(IApro);
		headerCellv15.setCellStyle(style32);
		
		
		headerCellv20.setCellValue(sIApro);
		headerCellv20.setCellStyle(style32);

		headerCellv25.setCellValue(IArev);
		headerCellv25.setCellStyle(style32);

		
		headerCellv30.setCellValue(sIArev);
		headerCellv30.setCellStyle(style32);

		headerCellv35.setCellValue(IAelec);
		headerCellv35.setCellStyle(style32);
		
		headerCellv40.setCellValue(IAchq);
		headerCellv40.setCellStyle(style32);
		
		headerCellv45.setCellValue(PerModIA);
		headerCellv45.setCellStyle(style32);
		
		headerCellv50.setCellValue(PerChqIA);
		headerCellv50.setCellStyle(style32);
		
		headerCellv55.setCellValue(PerTATIA);
		headerCellv55.setCellStyle(style32);
		
		headerCellv60.setCellValue(PerTATvalIA);
		headerCellv60.setCellStyle(style32);
	
		headerCell105.setCellValue(" ");
		headerCell105.setCellStyle(style32);
		
		
		headerCell040.setCellValue("Total");
		headerCell040.setCellStyle(style30);
		
		
		headerCelltot1.setCellValue(totaltype);
		headerCelltot1.setCellStyle(style30);
		
		headerCelltot2.setCellValue(totValType);
		headerCelltot2.setCellStyle(style30);
		
		
		headerCelltot3.setCellValue(totalpro);
		headerCelltot3.setCellStyle(style30);
		
		headerCelltot4.setCellValue(totdecpro);
		headerCelltot4.setCellStyle(style30);
		
		headerCelltot5.setCellValue(totalrev);
		headerCelltot5.setCellStyle(style30);
		
		headerCelltot6.setCellValue(totvalrev);
		headerCelltot6.setCellStyle(style30);
		

		headerCelltot7.setCellValue(totalelec);
		headerCelltot7.setCellStyle(style30);
		

		headerCelltot8.setCellValue(totalchq);
		headerCelltot8.setCellStyle(style30);
		

		headerCelltot9.setCellValue(totValmodelec);
		headerCelltot9.setCellStyle(style30);

		headerCelltot10.setCellValue(totValmodechq);
		headerCelltot10.setCellStyle(style30);

		headerCelltot11.setCellValue(totValTAT);
		headerCelltot11.setCellStyle(style30);
		

		headerCelltot12.setCellValue(totValueTAT);
		headerCelltot12.setCellStyle(style30);
		
		headerCelltot13.setCellValue("0");
		headerCelltot13.setCellStyle(style30);
		
		headerCell041.setCellValue("Due Date");
		headerCell041.setCellStyle(style30);
		
		headerCell201.setCellValue(duedate);
		headerCell201.setCellStyle(style32);
		
		
		headerCell042.setCellValue("Payout Type");
		headerCell042.setCellStyle(style30);
		
		headerCell043.setCellValue("Reversed");
		headerCell043.setCellStyle(style30);
		
		headerCell044.setCellValue("T_ Day_Reprocessed");
		headerCell044.setCellStyle(style30);
		
		headerCell045.setCellValue("Not Reprocessed");
		headerCell045.setCellStyle(style30);
		
		headerCell046.setCellValue("Hold");
		headerCell046.setCellStyle(style30);
		
		
		headerCell047.setCellValue("NOP");
		headerCell047.setCellStyle(style30);
		
		headerCell048.setCellValue("Value (Rs.Mn)");
		headerCell048.setCellStyle(style30);
		
		headerCell049.setCellValue("NOP");
		headerCell049.setCellStyle(style30);
		
		headerCell050.setCellValue("Value (Rs.Mn)");
		headerCell050.setCellStyle(style30);
		
		
		headerCell051.setCellValue("NOP");
		headerCell051.setCellStyle(style30);
		
		headerCell052.setCellValue("Value (Rs.Mn)");
		headerCell052.setCellStyle(style30);
		
		headerCell053.setCellValue("NOP");
		headerCell053.setCellStyle(style30);
		
		headerCell054.setCellValue("Value (Rs.Mn)");
		headerCell054.setCellStyle(style30);
		
		
		headerCell055.setCellValue("Maturity");
		headerCell055.setCellStyle(style32);

		
		
		headerCellv61.setCellValue(MUrev);	
		headerCellv61.setCellStyle(style32);

		
		headerCellv66.setCellValue(sMUrev);	
		headerCellv66.setCellStyle(style32);
		
		headerCellv71.setCellValue(muTday);	
		headerCellv71.setCellStyle(style32);
		
		headerCellv76.setCellValue(sumTdayMUrev);	
		headerCellv76.setCellStyle(style32);

		headerCellv81.setCellValue(MUhld);	
		headerCellv81.setCellStyle(style32);
		
		headerCellv86.setCellValue(MUhldS);	
		headerCellv86.setCellStyle(style32);


		headerCellv91.setCellValue(MUhld);	
		headerCellv91.setCellStyle(style32);

		
		headerCellv96.setCellValue(MUhldS);	
		headerCellv96.setCellStyle(style32);

		
		headerCell056.setCellValue("Survival Benefit");
		headerCell056.setCellStyle(style32);
		
		headerCellv62.setCellValue(EOrev);	
		headerCellv62.setCellStyle(style32);

		
		headerCellv67.setCellValue(sEOrev);	
		headerCellv67.setCellStyle(style32);
		
		headerCellv72.setCellValue(EOTday);	
		headerCellv72.setCellStyle(style32);
		
		headerCellv77.setCellValue(sumTdayEOrev);	
		headerCellv77.setCellStyle(style32);

		headerCellv82.setCellValue(EOhld);	
		headerCellv82.setCellStyle(style32);
		
		headerCellv87.setCellValue(EOhldS);	
		headerCellv87.setCellStyle(style32);
		
		headerCellv92.setCellValue(EOhld);	
		headerCellv92.setCellStyle(style32);

		
		headerCellv97.setCellValue(EOhldS);	
		headerCellv97.setCellStyle(style32);



		headerCell057.setCellValue("Guaranteed Cash Benefit");
		headerCell057.setCellStyle(style32);
		
		headerCellv63.setCellValue(GCBrev);	
		headerCellv63.setCellStyle(style32);

		
		headerCellv68.setCellValue(sGCBrev);	
		headerCellv68.setCellStyle(style32);
		
		headerCellv73.setCellValue(GCBTday);	
		headerCellv73.setCellStyle(style32);
		
		headerCellv78.setCellValue(sumTdayGCBrev);	
		headerCellv78.setCellStyle(style32);

		headerCellv83.setCellValue(GCBhld);	
		headerCellv83.setCellStyle(style32);
		
		headerCellv88.setCellValue(GCBhldS);	
		headerCellv88.setCellStyle(style32);
		
		headerCellv93.setCellValue(GCBhld);	
		headerCellv93.setCellStyle(style32);

		
		headerCellv98.setCellValue(GCBhldS);	
		headerCellv98.setCellStyle(style32);


		headerCell058.setCellValue("Foreclosure");
		headerCell058.setCellStyle(style32);
		
		
		headerCellv64.setCellValue(FRULIPrev);	
		headerCellv64.setCellStyle(style32);

		
		headerCellv69.setCellValue(sFRULIPrev);	
		headerCellv69.setCellStyle(style32);
		
		headerCellv74.setCellValue(FRULIPTday);	
		headerCellv74.setCellStyle(style32);
		
		headerCellv79.setCellValue(sumTdayFRULIPrev);	
		headerCellv79.setCellStyle(style32);

		headerCellv84.setCellValue(FRULIPhld);	
		headerCellv84.setCellStyle(style32);
		
		headerCellv89.setCellValue(FRULIPhldS);	
		headerCellv89.setCellStyle(style32);
		
		
        headerCellv94.setCellValue(FRULIPhld);	
		headerCellv94.setCellStyle(style32);

		
		headerCellv99.setCellValue(FRULIPhldS);	
		headerCellv99.setCellStyle(style32);


		headerCell059.setCellValue("Immediate Annuity");
		headerCell059.setCellStyle(style32);
		
		headerCellv65.setCellValue(IArev);	
		headerCellv65.setCellStyle(style32);

		
		headerCellv70.setCellValue(sIArev);	
		headerCellv70.setCellStyle(style32);
		
		
		headerCellv75.setCellValue(IATday);	
		headerCellv75.setCellStyle(style32);
		
		headerCellv80.setCellValue(sumTdayIArev);	
		headerCellv80.setCellStyle(style32);

		headerCellv85.setCellValue(IAhld);	
		headerCellv85.setCellStyle(style32);
		
		headerCellv90.setCellValue(IAhldS);	
		headerCellv90.setCellStyle(style32);

		headerCellv95.setCellValue(IAhld);	
		headerCellv95.setCellStyle(style32);
		
		headerCellv100.setCellValue(IAhldS);	
		headerCellv100.setCellStyle(style32);

		
		headerCell060.setCellValue("Total");
		headerCell060.setCellStyle(style30);
		
		headerCelltot20.setCellValue(totalrev);
		headerCelltot20.setCellStyle(style30);
		
		headerCelltot21.setCellValue(totvalrev);
		headerCelltot21.setCellStyle(style30);
		
		headerCelltot22.setCellValue(totalTday);
		headerCelltot22.setCellStyle(style30);
		
		headerCelltot23.setCellValue(totsumTdayrev);
		headerCelltot23.setCellStyle(style30);
		
		headerCelltot24.setCellValue(totalhld);
		headerCelltot24.setCellStyle(style30);
		
		headerCelltot25.setCellValue(totValhold);
		headerCelltot25.setCellStyle(style30);
		
		headerCelltot26.setCellValue(totalhld);
		headerCelltot26.setCellStyle(style30);
		

		headerCelltot27.setCellValue(totValhold);
		headerCelltot27.setCellStyle(style30);
		
	
		
		
		XSSFSheet sheet = workbook.createSheet("Sheet1");
		XSSFRow rowHeader = sheet.createRow(0);
		XSSFCell headerCell1 = rowHeader.createCell(0);
		XSSFCell headerCell2 = rowHeader.createCell(1);
		XSSFCell headerCell3 = rowHeader.createCell(2);
		XSSFCell headerCell4 = rowHeader.createCell(3);
		XSSFCell headerCell5 = rowHeader.createCell(4);
		XSSFCell headerCell6 = rowHeader.createCell(5);
		XSSFCell headerCell7 = rowHeader.createCell(6);
		XSSFCell headerCell8 = rowHeader.createCell(7);
		XSSFCell headerCell9 = rowHeader.createCell(8);
		XSSFCell headerCell10 = rowHeader.createCell(9);
		XSSFCell headerCell11 = rowHeader.createCell(10);
		XSSFCell headerCell12 = rowHeader.createCell(11);
		XSSFCell headerCell13 = rowHeader.createCell(12);
		XSSFCell headerCell14 = rowHeader.createCell(13);
		XSSFCell headerCell15 = rowHeader.createCell(14);
		XSSFCell headerCell16 = rowHeader.createCell(15);
		XSSFCell headerCell17 = rowHeader.createCell(16);
		XSSFCell headerCell18 = rowHeader.createCell(17);
		XSSFCell headerCell19 = rowHeader.createCell(18);
		XSSFCell headerCell20 = rowHeader.createCell(19);
		XSSFCell headerCell21 = rowHeader.createCell(20);
		XSSFCell headerCell22 = rowHeader.createCell(21);
		XSSFCell headerCell23 = rowHeader.createCell(22);
		XSSFCell headerCell24 = rowHeader.createCell(23);
		XSSFCell headerCell25 = rowHeader.createCell(24);
		XSSFCell headerCell26 = rowHeader.createCell(25);
		XSSFCell headerCell27 = rowHeader.createCell(26);

		XSSFFont font = workbook.createFont();
		font.setFontName("Calibri");
		font.setFontHeightInPoints((short) 11);
		font.setBold(true);

		XSSFFont font1 = workbook.createFont();
		font1.setFontName("Calibri");
		font1.setColor(IndexedColors.WHITE.getIndex());
		font1.setFontHeightInPoints((short) 11);
		font1.setBold(true);

		DataFormat fmt2 = workbook.createDataFormat();
		CellStyle cellStyle = workbook.createCellStyle();
		cellStyle.setDataFormat(fmt2.getFormat("@"));

		XSSFCellStyle style = workbook.createCellStyle();
		style.setFont(font1);
		style.setDataFormat(fmt2.getFormat("@"));
		style.setFillForegroundColor(IndexedColors.DARK_BLUE.getIndex());
		style.setFillPattern(CellStyle.SOLID_FOREGROUND);
		style.setBorderTop(BorderStyle.THIN);
		style.setBorderBottom(BorderStyle.THIN);
		style.setBorderRight(BorderStyle.THIN);
		style.setBorderLeft(BorderStyle.THIN);

		XSSFCellStyle style1 = workbook.createCellStyle();
		style1.setFont(font);
		style1.setDataFormat(fmt2.getFormat("@"));
		style1.setBorderTop(BorderStyle.THIN);
		style1.setBorderBottom(BorderStyle.THIN);
		style1.setBorderRight(BorderStyle.THIN);
		style1.setBorderLeft(BorderStyle.THIN);

		headerCell1.setCellValue("Auth Date");
		headerCell1.setCellStyle(style);

		headerCell2.setCellValue("Due date");
		headerCell2.setCellStyle(style);

		headerCell3.setCellValue("Policy No.");
		headerCell3.setCellStyle(style);

		headerCell4.setCellValue("App No.");
		headerCell4.setCellStyle(style);

		headerCell5.setCellValue("Clinet No.");
		headerCell5.setCellStyle(style);

		headerCell6.setCellValue("Owner/Beneficiary Name");
		headerCell6.setCellStyle(style);

		headerCell7.setCellValue("Assignee Name");
		headerCell7.setCellStyle(style);

		headerCell8.setCellValue("Amount");
		headerCell8.setCellStyle(style);

		headerCell9.setCellValue("Mode");
		headerCell9.setCellStyle(style);

		headerCell10.setCellValue("Type");
		headerCell10.setCellStyle(style);

		headerCell11.setCellValue("Bifurcation");
		headerCell11.setCellStyle(style);

		headerCell12.setCellValue("Product Code");
		headerCell12.setCellStyle(style);

		headerCell13.setCellValue("Product Name");
		headerCell13.setCellStyle(style);

		headerCell14.setCellValue("PRN");
		headerCell14.setCellStyle(style);

		headerCell15.setCellValue("Payee Name");
		headerCell15.setCellStyle(style);

		headerCell16.setCellValue("Reprocess Prn");
		headerCell16.setCellStyle(style);

		headerCell17.setCellValue("Reason");
		headerCell17.setCellStyle(style);

		headerCell18.setCellValue("Payee Name");
		headerCell18.setCellStyle(style);

		headerCell19.setCellValue("Account No.");
		headerCell19.setCellStyle(style);

		headerCell20.setCellValue("IFSC");
		headerCell20.setCellStyle(style);

		headerCell21.setCellValue("Beneficiary name as per bank");
		headerCell21.setCellStyle(style);

		headerCell22.setCellValue("1rs Status");
		headerCell22.setCellStyle(style);
		
		headerCell23.setCellValue("Remark");
		headerCell23.setCellStyle(style);

		headerCell24.setCellValue("Status");
		headerCell24.setCellStyle(style);

		headerCell25.setCellValue("Final remark");
		headerCell25.setCellStyle(style);
		

		headerCell26.setCellValue("Hold Reason");
		headerCell26.setCellStyle(style);

		headerCell27.setCellValue("Actioned by");
		headerCell27.setCellStyle(style);




		List<CoIniModel> transactionList = coInitedRepo.coIniMISExportfile(startdate, enddate);
		for (int row = 1; row <= transactionList.size(); row++) {
			XSSFRow empDataRow = sheet.createRow(row);

			XSSFCell authDate = empDataRow.createCell(0);
			XSSFCell dueDate = empDataRow.createCell(1);
			XSSFCell policyNo = empDataRow.createCell(2);
			XSSFCell appNo = empDataRow.createCell(3);
			XSSFCell clientNo = empDataRow.createCell(4);
			XSSFCell ownerBeneficiaryName = empDataRow.createCell(5);
			XSSFCell assigneeName = empDataRow.createCell(6);
			XSSFCell amount = empDataRow.createCell(7);
			XSSFCell mode = empDataRow.createCell(8);
			XSSFCell type = empDataRow.createCell(9);
			XSSFCell bifurcation = empDataRow.createCell(10);
			XSSFCell productCode = empDataRow.createCell(11);
			XSSFCell productName = empDataRow.createCell(12);
			XSSFCell prn = empDataRow.createCell(13);
			XSSFCell payeeName = empDataRow.createCell(14);
			XSSFCell reprocessPrn = empDataRow.createCell(15);
			XSSFCell reason = empDataRow.createCell(16);
			XSSFCell payeeName2 = empDataRow.createCell(17);
			XSSFCell accountNo = empDataRow.createCell(18);
			XSSFCell ifsc = empDataRow.createCell(19);
			XSSFCell beneficiaryNameAsPerBank = empDataRow.createCell(20);
			XSSFCell rsStatus = empDataRow.createCell(21);
			XSSFCell remark = empDataRow.createCell(22);
			XSSFCell status = empDataRow.createCell(23);
			XSSFCell finalRemark = empDataRow.createCell(24);
			XSSFCell holdReason = empDataRow.createCell(25);
			XSSFCell actionedBy = empDataRow.createCell(26);


			authDate.setCellValue(transactionList.get(row - 1).getAuthDate());
			dueDate.setCellValue(transactionList.get(row - 1).getDueDate()==null || transactionList.get(row - 1).getDueDate().equals("") ? "NA":transactionList.get(row - 1).getDueDate());
			policyNo.setCellValue(transactionList.get(row - 1).getPolicyNo());
			appNo.setCellValue(transactionList.get(row - 1).getAppNo());
			clientNo.setCellValue(transactionList.get(row - 1).getClientNo());
			ownerBeneficiaryName.setCellValue(transactionList.get(row - 1).getOwnerBeneficiaryName());
			assigneeName.setCellValue(transactionList.get(row - 1).getAssigneeName()==null || transactionList.get(row - 1).getAssigneeName().equals("") ? "NA":transactionList.get(row - 1).getAssigneeName());
			amount.setCellValue(transactionList.get(row - 1).getAmount());
			mode.setCellValue(transactionList.get(row - 1).getMode());
			type.setCellValue(transactionList.get(row - 1).getType());
			bifurcation.setCellValue(transactionList.get(row - 1).getBifurcation());
			productCode.setCellValue(transactionList.get(row - 1).getProductCode());
			productName.setCellValue(transactionList.get(row - 1).getProductName());
			prn.setCellValue(transactionList.get(row - 1).getPrn());
			payeeName.setCellValue(transactionList.get(row - 1).getPayeeName());
			reprocessPrn.setCellValue(transactionList.get(row - 1).getReprocessPrn()== null || transactionList.get(row - 1).getReprocessPrn().equals("") ? "NA":transactionList.get(row - 1).getReprocessPrn());
			reason.setCellValue(transactionList.get(row - 1).getReason()== null || transactionList.get(row - 1).getReason().equals("") ? "NA":transactionList.get(row - 1).getReason());
			payeeName2.setCellValue(transactionList.get(row - 1).getPayeeName()== null || transactionList.get(row - 1).getPayeeName().equals("") ? "NA":transactionList.get(row - 1).getPayeeName());
            accountNo.setCellValue(transactionList.get(row - 1).getAccountNo()== null || transactionList.get(row - 1).getAccountNo().equals("") ? "NA":transactionList.get(row - 1).getAccountNo());
			ifsc.setCellValue(transactionList.get(row - 1).getIfsc()== null || transactionList.get(row - 1).getIfsc().equals("") ? "NA":transactionList.get(row - 1).getIfsc());
			beneficiaryNameAsPerBank.setCellValue(transactionList.get(row - 1).getBeneficiaryNameAsPerBank() == null || transactionList.get(row - 1).getBeneficiaryNameAsPerBank().equals("") ? "NA":transactionList.get(row - 1).getBeneficiaryNameAsPerBank());
			rsStatus.setCellValue(transactionList.get(row - 1).getRsStatus()== null || transactionList.get(row - 1).getRsStatus().equals("") ? "NA":transactionList.get(row - 1).getRsStatus());
			remark.setCellValue(transactionList.get(row - 1).getRemark()== null || transactionList.get(row - 1).getRemark().equals("") ? "NA":transactionList.get(row - 1).getRemark());
			status.setCellValue(transactionList.get(row - 1).getStatus()== null || transactionList.get(row - 1).getStatus().equals("") ? "NA":transactionList.get(row - 1).getStatus());
			finalRemark.setCellValue(transactionList.get(row - 1).getFinalRemark());
			holdReason.setCellValue(transactionList.get(row - 1).getHoldReason()== null || transactionList.get(row - 1).getHoldReason().equals("") ? "NA":transactionList.get(row - 1).getHoldReason());
			actionedBy.setCellValue(transactionList.get(row - 1).getActionedBy()== null || transactionList.get(row - 1).getActionedBy().equals("") ? "NA":transactionList.get(row - 1).getActionedBy());

			
			authDate.setCellStyle(style1);
			dueDate.setCellStyle(style1);
			policyNo.setCellStyle(style1);
			appNo.setCellStyle(style1);
			clientNo.setCellStyle(style1);
			ownerBeneficiaryName.setCellStyle(style1);
			assigneeName.setCellStyle(style1);
			amount.setCellStyle(style1);
			mode.setCellStyle(style1);
			type.setCellStyle(style1);
			bifurcation.setCellStyle(style1);
			productCode.setCellStyle(style1);
			productName.setCellStyle(style1);
			prn.setCellStyle(style1);
			payeeName.setCellStyle(style1);
			reprocessPrn.setCellStyle(style1);
			reason.setCellStyle(style1);
			accountNo.setCellStyle(style1);
			ifsc.setCellStyle(style1);
			beneficiaryNameAsPerBank.setCellStyle(style1);
			rsStatus.setCellStyle(style1);
			remark.setCellStyle(style1);
			status.setCellStyle(style1);
			finalRemark.setCellStyle(style1);
			holdReason.setCellStyle(style1);
			actionedBy.setCellStyle(style1);
			
		}

		Date date = Calendar.getInstance().getTime();
		DateFormat Formatter = new SimpleDateFormat("dd-MM-yyyy");
		String today = Formatter.format(date);

		try (FileOutputStream outputStream = new FileOutputStream(
				"//192.168.6.211//upload/ReversalReprocessAutomation/CoInitiedMISExport" + today + ".xlsx")) {
			workbook.write(outputStream);

			String fileName = "//192.168.6.211//upload/ReversalReprocessAutomation/CoInitiedMISExport" + today
					+ ".xlsx";
			File file = new File(fileName);
			//System.out.println("file name is............. " + file);
			String filename = file.toString();
			//System.out.println("filename is............. " + filename);
			outputStream.flush();
			outputStream.close();
			InputStreamResource resource = new InputStreamResource(new FileInputStream(file));
			return ResponseEntity.ok().header(HttpHeaders.CONTENT_DISPOSITION, "attachment;filename=" + file.getName())
					.contentLength(file.length()).body(resource);
		}


	}

}
