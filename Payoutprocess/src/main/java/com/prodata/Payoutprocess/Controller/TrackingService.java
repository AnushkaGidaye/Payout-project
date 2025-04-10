package com.prodata.Payoutprocess.Controller;

import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Service;

@Service

public class TrackingService {
	  public final JdbcTemplate jdbcTemplate;

	    public TrackingService(JdbcTemplate jdbcTemplate) {
	        this.jdbcTemplate = jdbcTemplate;
	    }

	    public Map<String, Map<String, Integer>> getTrackingCounts() {
	        Map<String, Map<String, Integer>> allDashboardCount = new LinkedHashMap<>();

	        allDashboardCount.put("T180", getCounts("payoutfile", "processdate", 180));
	        allDashboardCount.put("T30", getCounts("tbl_payoutfileT30", "T30_ProcessDate", 30));
	        allDashboardCount.put("T04", getCounts("tbl_payoutfileT04", "T04_ProcessDate", 4));
	        allDashboardCount.put("T01", getCounts("tbl_payoutfileT01", "T01_ProcessDate", 1));

	        return allDashboardCount;
	    }

	    private Map<String, Integer> getCounts(String table, String processColumn, int days) {
	        Map<String, Integer> counts = new LinkedHashMap<>();

	        String totalQuery = String.format(
	            "SELECT COUNT(*) FROM %s WHERE TRY_CONVERT(DATE, maturitydate, 103) = DATEADD(DAY, %d, CAST(GETDATE() AS DATE))", 
	            table, days
	        );

	        String processQuery = String.format(
	            "SELECT COUNT(*) FROM %s WHERE CONVERT(DATE, %s, 103) = CAST(GETDATE() AS DATE) AND %s IS NOT NULL", 
	            table, processColumn, processColumn
	        );

	        int totalCount = jdbcTemplate.queryForObject(totalQuery, Integer.class);
	        int processCount = jdbcTemplate.queryForObject(processQuery, Integer.class);

	        counts.put("totalCount", totalCount);
	        counts.put("processCount", processCount);

	        return counts;
	    }

	    public List<Map<String, Object>> getFileList() {
	        List<Map<String, Object>> results = jdbcTemplate.queryForList("SELECT * FROM [payout].[dbo].[TrackingFileList]");
	        System.out.println(results);
	        return results;
	    }

	    public List<Map<String, Object>> getFileStatus() {
	        Date date = Calendar.getInstance().getTime();
	        DateFormat formatter = new SimpleDateFormat("yyyy-MM-dd");
	        String today = formatter.format(date);

	        Map<String, String> queries = new LinkedHashMap<>();
	        queries.put("CNC", "select top(1) upl_date from [payout].[dbo].[cncfile]");
	        queries.put("CNC I Bank", "select top(1) upl_date from [payout].[dbo].[IBankCNC]");
	        queries.put("Hold", "select top(1) upl_date from [payout].[dbo].[holdfile]");
	        queries.put("TOT ELE", "select top(1) upl_date from [payout].[dbo].[tbl_TotElectronic]");
	        queries.put("TOT CHQ", "select top(1) upl_date from [payout].[dbo].[tbl_totcheque]");
	        queries.put("Disbursal Spool", "select top(1) upl_date from [payout].[dbo].[tbl_disbursalspool]");
	        queries.put("Cheque Reprocessing MIS", "select top(1) uplDate from [payout].[dbo].[RegisterChequeReprocessingMis]");
	        queries.put("Register MIS", "select top(1) upl_date from [payout].[dbo].[YesturdayRegisterMasterConsoBKP]");
	        queries.put("Basic D", "select top(1) upl_date from [payout].[dbo].[Registerbasic_d]");
	        queries.put("GL register Query", "select top(1) upl_date from [payout].[dbo].[RegisterglregqueryR1]");
	        queries.put("COI Base File", "select top(1) upl_date from [payout].[dbo].[RegisterCoiBaseFile]");
	        queries.put("EPM CALL LOG File", "select top(1) upl_date from [payout].[dbo].[RegisterEPMCallLog]");
	        queries.put("Sampling Status Conso", "select top(1) upl_date from [payout].[dbo].[RegisterSamplingConso]");
	        queries.put("IPL", "select top(1) upl_date from [payout].[dbo].[RegisterIPL]");
	        queries.put("Register Mail", "select top(1) upl_date from [payout].[dbo].[RegisterMailFile]");
	        queries.put("Register Master Conso", "select top(1) upl_date from [payout].[dbo].[RegisterMasterConso]");
	        queries.put("Register Status", "select top(1) upl_date from [payout].[dbo].[RegisterStatus]");
	        queries.put("Legal MIS", "select top(1) upl_date from [payout].[dbo].[RegisterLegalMis]");
	        queries.put("TOF", "select top(1) upl_date from [payout].[dbo].[RegisterTOF]");
	        queries.put("CPD File", "select top(1) upl_date from [payout].[dbo].[CoiMisCpdEle]");
	        queries.put("Cordys Spool", "select top(1) upl_date from [payout].[dbo].[CoiMISCordysSpool]");
	        queries.put("Annuity Base file", "select top(1) upl_date from [payout].[dbo].[CoiMisAnnuityBaseFile]");
	        queries.put("Reversal Reprocess", "select top(1) upl_date from [payout].[dbo].[CoiMisReversalReprocess]");
	        queries.put("COI GL register Query", "select top(1) upl_date from [payout].[dbo].[COIMISglregqueryR1]");
	        queries.put("DisbursalTotFile", "select top(1) upl_date from [payout].[dbo].[tbl_DisbursalTOTFile]");
	        queries.put("DisbursalSpoolFile9AM", "select top(1) upl_date from [payout].[dbo].[tbl_disbursalspool9AM] where Spool='9AM'");
	        queries.put("DisbursalSpoolFile4PM", "select top(1) upl_date from [payout].[dbo].[tbl_disbursalspool4PM] where Spool='4PM'");
	        queries.put("DisbursalSpoolFile6PM", "select top(1) upl_date from [payout].[dbo].[tbl_disbursalspool6PM] where Spool='6PM'");
	        queries.put("DisbursalSpoolFile8PM", "select top(1) upl_date from [payout].[dbo].[tbl_disbursalspool8PM] where Spool='8PM'");
	        queries.put("Base file", "select top(1) upl_date from [payout].[dbo].[tbl_ReconBaseFile]");



	        System.out.println(queries);

	        for (Map.Entry<String, String> entry : queries.entrySet()) {
	            String fileName = entry.getKey();
	            String query = entry.getValue();

	            String uploadDate = jdbcTemplate.queryForObject(query, String.class);

	            if (uploadDate != null && uploadDate.equals(today)) {
	                jdbcTemplate.update("update [payout].[dbo].[TrackingFileList] set status = 'Done' where fIleNames = ?", fileName);
	            } else {
	                jdbcTemplate.update("update [payout].[dbo].[TrackingFileList] set status = 'Pending' where fIleNames = ?", fileName);
	            }
	        }

	        List<Map<String, Object>> results = jdbcTemplate.queryForList("SELECT * FROM [payout].[dbo].[TrackingFileList]");
	        System.out.println(results);
	        return results;
	    }
	}