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

import com.prodata.Payoutprocess.model.RcBankRejModel;
import com.prodata.Payoutprocess.repo.RCBankRejRepo;

@Service
public class RCBankRejRepoImpl implements RCBankRejRepo{

	@Autowired
	JdbcTemplate jdbcTemplate;

	
	@Override
	public List<String> fetchfileName() {

		return jdbcTemplate.queryForList("select [Filename] from [payout].[dbo].[tbl_RCBankRejInputFile] where Flag='Y'",
				String.class);
	}

	@Override
	public List<String> exportFetchFile() {
		return jdbcTemplate.queryForList("select [Filename] from [payout].[dbo].[tbl_RCBankRejExportFile] where Flag='Y'",
				String.class);
	}

	@Override
	public boolean executeQuery() {
		// TODO Auto-generated method stub
		return false;
	}

	@Override
	public List<RcBankRejModel> BankRejMis(String startdate, String enddate) {

//		jdbctemplate.update("update [payout].[dbo].[tbl_FinopsMISBaseFile] set RecvdDate = FORMAT(cast(RecvdDate as date),'dd-MMM-yyyy')");

		final String query = "select [srNo],[dateOfPrinting],[prnNo],[contractNo],[appNo],[paymentAmount],[bankAccountNumber],[nameOfBank],[paymentType],[reasonQuotedByYourBank],[status],[rejectionReason],[releaseDate],[productCode],[productName],[payeeSalutation],[payeeFirstName],[payeeLastName],[nameOfAccountHolder],[addr1],[addr2],[addr3],[landmark],[addr4],[addr5],[pincode],[mobileNo],[uinNumber],[eligibleCriteria],[smsRemark],[smsSentDate],[finalRemark]  from [payout].[dbo].[tbl_RCBankRejBasefile] WHERE convert(date,received_date,105)  between '"+ startdate + "' and '" + enddate + "'";

		return jdbcTemplate.query(query, new ResultSetExtractor<List<RcBankRejModel>>() {
			@Override
			public List<RcBankRejModel> extractData(ResultSet rs) throws SQLException, DataAccessException {
				List<RcBankRejModel> studentList = new ArrayList<RcBankRejModel>();
				while (rs.next()) {
					RcBankRejModel student = new RcBankRejModel(rs.getString(1), rs.getString(2), rs.getString(3), rs.getString(4),
							rs.getString(5), rs.getString(6), rs.getString(7), rs.getString(8), rs.getString(9),
							rs.getString(10), rs.getString(11), rs.getString(12), rs.getString(13), rs.getString(14),
							rs.getString(15), rs.getString(16), rs.getString(17), rs.getString(18), rs.getString(19),
							rs.getString(20), rs.getString(21), rs.getString(22), rs.getString(23), rs.getString(24),
							rs.getString(25), rs.getString(26), rs.getString(27), rs.getString(28),rs.getString(29), rs.getString(30), rs.getString(31), rs.getString(32));
					studentList.add(student);
				}
				return studentList;
			}
		});

	}
	


	
}
