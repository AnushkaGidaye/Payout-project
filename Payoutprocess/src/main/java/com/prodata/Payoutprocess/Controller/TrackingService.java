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
public class TrackingService  {
	 private final JdbcTemplate jdbcTemplate;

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
			
			List<Map<String, Object>> results = jdbcTemplate.queryForList(
				    "SELECT * FROM [payout].[dbo].[TrackingFileList]"
				);

			System.out.println(results);

			return results;
			
		}

		public List<Map<String, Object>> getFileStatus() {
		 
			
			Date date = Calendar.getInstance().getTime();
			DateFormat Formatter = new SimpleDateFormat("yyyy-MM-dd");
			String today = Formatter.format(date);
			
			
			Map<String, String> queries = Map.ofEntries(
				    Map.entry("CNC", "select top(1) upl_date from [payout].[dbo].[cncfile]"),
				    Map.entry("CNC I Bank", "select top(1) upl_date from [payout].[dbo].[IBankCNC]"),
				    Map.entry("Hold", "select top(1) upl_date from [payout].[dbo].[holdfile]"),
				    Map.entry("TOT ELE", "select top(1) upl_date from [payout].[dbo].[tbl_TotElectronic]"),
				    Map.entry("TOT CHQ", "select top(1) upl_date from [payout].[dbo].[tbl_totcheque]"),
				    Map.entry("Disbursal Spool", "select top(1) upl_date from [payout].[dbo].[tbl_disbursalspool]"),
				    Map.entry("Cheque Reprocessing MIS", "select top(1) uplDate from [payout].[dbo].[RegisterChequeReprocessingMis]"),
				    Map.entry("Register MIS", "select top(1) upl_date from [payout].[dbo].[YesturdayRegisterMasterConsoBKP]"),
				    Map.entry("Basic D", "select top(1) upl_date from [payout].[dbo].[Registerbasic_d]"),
				    Map.entry("GL register Query", "select top(1) upl_date from [payout].[dbo].[RegisterglregqueryR1]"),
				    Map.entry("COI Base File", "select top(1) upl_date from [payout].[dbo].[RegisterCoiBaseFile]"),
				    Map.entry("EPM CALL LOG File", "select top(1) upl_date from [payout].[dbo].[RegisterEPMCallLog]"),
				    Map.entry("Sampling Status Conso", "select top(1) upl_date from [payout].[dbo].[RegisterSamplingConso]"),
				    Map.entry("IPL", "select top(1) upl_date from [payout].[dbo].[RegisterIPL]"),
				    Map.entry("Register Mail", "select top(1) upl_date from [payout].[dbo].[RegisterMailFile]"),
				    Map.entry("Register Master Conso", "select top(1) upl_date from [payout].[dbo].[RegisterMasterConso]"),
				    Map.entry("Register Status", "select top(1) upl_date from [payout].[dbo].[RegisterStatus]"),
				    Map.entry("Legal MIS", "select top(1) upl_date from [payout].[dbo].[RegisterLegalMis]"),
				    Map.entry("TOF", "select top(1) upl_date from [payout].[dbo].[RegisterTOF]"),
				    Map.entry("CPD File", "select top(1) upl_date from [payout].[dbo].[CoiMisCpdEle]"),
				    Map.entry("Cordys Spool", "select top(1) upl_date from [payout].[dbo].[CoiMISCordysSpool]"),
				    Map.entry("Annuity Base file", "select top(1) upl_date from [payout].[dbo].[CoiMisAnnuityBaseFile]"),
				    Map.entry("Reversal Reprocess", "select top(1) upl_date from [payout].[dbo].[CoiMisReversalReprocess]"),
				    Map.entry("COI GL register Query", "select top(1) upl_date from [payout].[dbo].[COIMISglregqueryR1]")
				);

			
			System.out.println(queries);
			
				for (Map.Entry<String, String> entry : queries.entrySet()) {
				    String fileName = entry.getKey();
				    String query = entry.getValue();
				    
				    String uploadDate = jdbcTemplate.queryForObject(query, String.class);
				    
				    if (uploadDate != null && uploadDate.equals(today)) {
				        jdbcTemplate.update("update [payout].[dbo].[TrackingFileList] set status = 'Done' where fIleNames = ?", fileName);
				    }
				    else {
				        jdbcTemplate.update("update [payout].[dbo].[TrackingFileList] set status = 'Pending' where fIleNames = ?", fileName);
				    }

				}

			
			List<Map<String, Object>> results = jdbcTemplate.queryForList("SELECT * FROM [payout].[dbo].[TrackingFileList]");

			
			System.out.println(results);

			
			
			return null;
		}
	}