package com.prodata.Payoutprocess.repo.impl;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.DataAccessException;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.ResultSetExtractor;
import org.springframework.stereotype.Service;

import com.prodata.Payoutprocess.model.ExportAnnuityFile;
import com.prodata.Payoutprocess.repo.AnnuityRepo;

@Service
public class AnnuityRepoImpl implements AnnuityRepo {

	@Autowired
	JdbcTemplate jdbctemplate;

	@Override
	public List<String> fetchFileName() {
		return jdbctemplate.queryForList("select [fileName] from [payout].[dbo].[COI_FileName] where flag='Y'",
				String.class);
	}

	@Override
	public boolean exeQuery() {
		return false;
	}

	@Override
	public List<ExportAnnuityFile> annuityFile(String startdate, String enddate) {

		final String query = "select chdrNum,repNum,applicationNo,regPay,nextPayDate,deuDate,callDesc,recvDate,mandateRefNo,reqType,effectiveDate,nmCode,bankAccNo,mandateStatus,ifsc_code,mergeIfsc,deathDate,clientNumber,custFullName,oneRsName,oneRsStatus,remark from [payout].[dbo].[Annity_File]";

		return jdbctemplate.query(query, new ResultSetExtractor<List<ExportAnnuityFile>>() {
			@Override
			public List<ExportAnnuityFile> extractData(ResultSet rs) throws SQLException, DataAccessException {
				List<ExportAnnuityFile> studentList = new ArrayList<ExportAnnuityFile>();
				while (rs.next()) {
					ExportAnnuityFile student = new ExportAnnuityFile(rs.getString(1), rs.getString(2), rs.getString(3),
							rs.getString(4), rs.getString(5), rs.getString(6), rs.getString(7), rs.getString(8),
							rs.getString(9), rs.getString(10), rs.getString(11), rs.getString(12), rs.getString(13),
							rs.getString(14), rs.getString(15), rs.getString(16), rs.getString(17), rs.getString(18),
							rs.getString(19), rs.getString(20), rs.getString(21), rs.getString(22));
					studentList.add(student);
				}
				return studentList;
			}
		});
	}

}
