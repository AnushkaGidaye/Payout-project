package com.prodata.Payoutprocess.repo.impl;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.DataAccessException;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.ResultSetExtractor;
import org.springframework.stereotype.Service;

import com.prodata.Payoutprocess.model.BranchModel;
import com.prodata.Payoutprocess.model.FreelookModel;
import com.prodata.Payoutprocess.repo.branchRepo;


@Service
public class BranchExportRepoImpl implements branchRepo {
	
	@Autowired
	JdbcTemplate jdbctemplate;

	@Override
	public List<String> fetchFileName() {            //upload file
		return jdbctemplate.queryForList("select file_name from [payout].[dbo].[branch_FileName] where flag = 'Y'",
				String.class);
	}

	@Override
	public List<String> exportFetchFileName() {
		return jdbctemplate.queryForList(        //export file
				"select [filename] from [payout].[dbo].[tbl_BranchExportFile] where flag = 'Y' order by filename", String.class);
	}

	@Override
	public List<BranchModel> BranchExportReport(String startdate, String enddate) {

		final String query = "select subType,CallID,PolicyNo,Location1,state,Days,Ageing,Remark,'','',''  from [payout].[dbo].[BranchMasterTable] where AssignResolveFlag is NULL";

		//System.out.println(" " + query);
		return jdbctemplate.query(query, new ResultSetExtractor<List<BranchModel>>() {
			@Override
			public List<BranchModel> extractData(ResultSet rs) throws SQLException, DataAccessException {
				List<BranchModel> ExportList = new ArrayList<BranchModel>();
				while (rs.next()) {
					BranchModel student = new BranchModel(rs.getString(1), rs.getString(2), rs.getString(3),
							rs.getString(4), rs.getString(5), rs.getString(6),rs.getString(7),rs.getString(8)
							,rs.getString(9),rs.getString(10),rs.getString(11));

					ExportList.add(student);
				}
				return ExportList;
			}
		});

	}

	@Override
	public boolean exeQuery() {
		Date date = Calendar.getInstance().getTime();
		DateFormat Formatter = new SimpleDateFormat("dd-MM-yyyy");
		String today = Formatter.format(date);
		
		
		jdbctemplate.update("truncate table [payout].[dbo].[BranchMasterTable]");
		 
		jdbctemplate.update("INSERT INTO [payout].[dbo].[BranchMasterTable] (CallID, PolicyNo, CallSource, Location1, \r\n"
				+ "RecvDate, Remark, subType, Days, state)\r\n"
				+ "SELECT CallID, PolicyNo, CallSource, Location1, RecvDate, Reason, subType, Days, state\r\n"
				+ "FROM [payout].[dbo].[ChequeReprocessingMisTable]\r\n"
				+ "WHERE [Status] = 'Assigned to Branch';");
		
		jdbctemplate.update("INSERT INTO [payout].[dbo].[BranchMasterTable] (CallID, PolicyNo, CallSource, Location1, \r\n"
				+ "RecvDate, Remark, subType, Days)\r\n"
				+ "SELECT CallID, PolicyNo, CallSource, Location1, RecvDate, AssignmentRemark, subType, Days\r\n"
				+ "FROM [payout].[dbo].[Surrender_MIS_Upload]\r\n"
				+ "WHERE [Remark] = 'Assigned to Branch';");

  		jdbctemplate.update("update a set a.AssignResolveFlag = 'Y' from  BranchMasterTable a , Spaarc_Assignment_Report_Daily_Branch b where a.CallID = b.CallID");
		
  		jdbctemplate.update("update a set a.state = b.state from [payout].[dbo].[BranchMasterTable] a, [payout].[dbo].[cncfile] b\r\n"
  				+ "where a.callID=b.callid");

  		jdbctemplate.update("UPDATE BranchMasterTable SET Days = DATEDIFF(day, TRY_CONVERT(DATE, Recvdate, 105), GETDATE() ) WHERE Recvdate IS NOT NULL;");
  		
  		jdbctemplate.update( "UPDATE BranchMasterTable SET Ageing CASE WHEN Days BETWEEN 2 AND 3 THEN '2 - 3 Days' "
  				+ "WHEN Days BETWEEN 4 AND 5 THEN '4 - 5 Days' "
  				+ "WHEN Days BETWEEN 6 AND 7 THEN '6 - 7 Days' "
  				+ "WHEN Days BETWEEN 8 AND 10 THEN '8 - 10 Days' "
  				+ "WHEN Days > 10 THEN 'Greater than 10 days' "
  				+ "ELSE NULL END ");
  		return false;

	}
	
	
	
}
