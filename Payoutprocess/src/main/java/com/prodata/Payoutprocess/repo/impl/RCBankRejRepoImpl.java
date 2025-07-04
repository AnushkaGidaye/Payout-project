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
		
		jdbcTemplate.update("\r\n"
				+ "\r\n"
				+ "INSERT INTO [payout].[dbo].[tbl_RCBankRejBasefileBakup] (\r\n"
				+ "    srNo, dateOfPrinting, prnNo, contractNo, appNo, paymentAmount, bankAccountNumber,\r\n"
				+ "    nameOfBank, paymentType, reasonQuotedByYourBank, status, rejectionReason, releaseDate,\r\n"
				+ "    productCode, productName, payeeSalutation, payeeFirstName, payeeLastName,\r\n"
				+ "    nameOfAccountHolder, addr1, addr2, addr3, landmark, addr4, addr5,\r\n"
				+ "    pincode, mobileNo, uinNumber, upl_date, upl_name\r\n"
				+ ")\r\n"
				+ "SELECT \r\n"
				+ "    srNo, dateOfPrinting, prnNo, contractNo, appNo, paymentAmount, bankAccountNumber,\r\n"
				+ "    nameOfBank, paymentType, reasonQuotedByYourBank, status, rejectionReason, releaseDate,\r\n"
				+ "    productCode, productName, payeeSalutation, payeeFirstName, payeeLastName,\r\n"
				+ "    nameOfAccountHolder, addr1, addr2, addr3, landmark, addr4, addr5,\r\n"
				+ "    pincode, mobileNo, uinNumber, upl_date, upl_name\r\n"
				+ "FROM [payout].[dbo].[tbl_RCBankRejBasefile] AS source\r\n"
				+ "WHERE NOT EXISTS (\r\n"
				+ "    SELECT 1 \r\n"
				+ "    FROM [payout].[dbo].[tbl_RCBankRejBasefileBakup] AS target\r\n"
				+ "    WHERE target.prnNo = source.prnNo\r\n"
				+ ");\r\n"
				+ "\r\n"
				+ "");
        
		jdbcTemplate.update("truncate table [payout].[dbo].[tbl_RCBankRejBasefile]");
		
		jdbcTemplate.update("INSERT INTO [payout].[dbo].[tbl_RCBankRejBasefile] (\r\n"
				+ "    srNo, dateOfPrinting, prnNo, contractNo, appNo, paymentAmount, bankAccountNumber,\r\n"
				+ "    nameOfBank, paymentType, reasonQuotedByYourBank, status, rejectionReason, releaseDate,\r\n"
				+ "    productCode, productName, payeeSalutation, payeeFirstName, payeeLastName,\r\n"
				+ "    nameOfAccountHolder, addr1, addr2, addr3, landmark, addr4, addr5, pincode,\r\n"
				+ "    mobileNo, uinNumber, upl_date, upl_name\r\n"
				+ ")\r\n"
				+ "SELECT \r\n"
				+ "    SRNO, DateofPrinting, PRNNO, Contract_No, App_No, PaymentAmount, BankAccountNumber,\r\n"
				+ "    NameofBank, PaymentType, ReasonQuotedByYourbank, Status, RejectionReason, ReleaseDate,\r\n"
				+ "    ProductCode, ProductName, Payee_Salutation, PayeeFirstName, PayeeLastName,\r\n"
				+ "    NameofAccountHolder, Addr1, Addr2, Addr3, Landmark, Addr4, Addr5, Pincode,\r\n"
				+ "    MobileNo, UINNumber, upl_date, upl_name\r\n"
				+ "FROM [payout].[dbo].[tbl_RCElecRejLett] AS source\r\n"
				+ "WHERE NOT EXISTS (\r\n"
				+ "    SELECT 1 FROM [payout].[dbo].[tbl_RCBankRejBasefile] AS target\r\n"
				+ "    WHERE target.prnNo = source.PRNNO\r\n"
				+ ")");

		jdbcTemplate.update("update [payout].[dbo].[tbl_RCBankRejBasefile] set eligibleCriteria='Eligible For SMS' where mobileNo is not null or mobileNo!=''");

		jdbcTemplate.update("update [payout].[dbo].[tbl_RCBankRejBasefile] set eligibleCriteria='Mobile No Not Available' ,smsRemark='SMS Not Sent',smsSentDate='NA',finalRemark='Communication not sent' where mobileNo is  null  or  mobileNo=''");

		jdbcTemplate.update("update [payout].[dbo].[tbl_RCBankRejBasefile] set contractNo=RIGHT('00000000' + contractNo, 8) where len(contractNo)!=8");

		jdbcTemplate.update("update a set a.smsSentDate=b.SENTDATE    from [payout].[dbo].[tbl_RCBankRejBasefile] a,[payout].[dbo].[tbl_RCPayoutNEFT] b where a.contractNo=b.Polno");

		jdbcTemplate.update("update [payout].[dbo].[tbl_RCBankRejBasefile] set smsRemark='SMS Sent',finalRemark='SMS Sent' where smsSentDate not in ('','NA') or smsSentDate is not null");

		jdbcTemplate.update("update [payout].[dbo].[tbl_RCBankRejBasefile] set smsRemark='SMS Not Sent',finalRemark='Communication Not Sent' where smsSentDate in ('','NA') or smsSentDate is  null");

		jdbcTemplate.update("UPDATE [payout].[dbo].[tbl_RCBankRejBasefile] SET smsSentDate = SUBSTRING(smsSentDate, 1, 10) WHERE smsSentDate IS NOT NULL AND LEN(smsSentDate) >= 10;");

		jdbcTemplate.update("\r\n"
				+ "UPDATE [payout].[dbo].[tbl_RCBankRejBasefile]\r\n"
				+ "SET smsSentDate =\r\n"
				+ "    SUBSTRING(smsSentDate, 9, 2) + '-' + \r\n"
				+ "    CASE SUBSTRING(smsSentDate, 6, 2)     \r\n"
				+ "        WHEN '01' THEN 'Jan'\r\n"
				+ "        WHEN '02' THEN 'Feb'\r\n"
				+ "        WHEN '03' THEN 'Mar'\r\n"
				+ "        WHEN '04' THEN 'Apr'\r\n"
				+ "        WHEN '05' THEN 'May'\r\n"
				+ "        WHEN '06' THEN 'Jun'\r\n"
				+ "        WHEN '07' THEN 'Jul'\r\n"
				+ "        WHEN '08' THEN 'Aug'\r\n"
				+ "        WHEN '09' THEN 'Sep'\r\n"
				+ "        WHEN '10' THEN 'Oct'\r\n"
				+ "        WHEN '11' THEN 'Nov'\r\n"
				+ "        WHEN '12' THEN 'Dec'\r\n"
				+ "    END + '-' +\r\n"
				+ "    RIGHT(SUBSTRING(smsSentDate, 1, 4), 2)  \r\n"
				+ "WHERE LEN(smsSentDate) = 10 AND smsSentDate LIKE '____-__-__';\r\n"
				+ "\r\n"
				+ "");

		jdbcTemplate.update("UPDATE [payout].[dbo].[tbl_RCBankRejBasefile] SET dateOfPrinting = SUBSTRING(dateOfPrinting, 1, 10) WHERE dateOfPrinting IS NOT NULL AND LEN(dateOfPrinting) >= 10;");

		jdbcTemplate.update("\r\n"
				+ "UPDATE [payout].[dbo].[tbl_RCBankRejBasefile]\r\n"
				+ "SET dateOfPrinting =\r\n"
				+ "    SUBSTRING(dateOfPrinting, 9, 2) + '-' +  \r\n"
				+ "    CASE SUBSTRING(dateOfPrinting, 6, 2)     \r\n"
				+ "        WHEN '01' THEN 'Jan'\r\n"
				+ "        WHEN '02' THEN 'Feb'\r\n"
				+ "        WHEN '03' THEN 'Mar'\r\n"
				+ "        WHEN '04' THEN 'Apr'\r\n"
				+ "        WHEN '05' THEN 'May'\r\n"
				+ "        WHEN '06' THEN 'Jun'\r\n"
				+ "        WHEN '07' THEN 'Jul'\r\n"
				+ "        WHEN '08' THEN 'Aug'\r\n"
				+ "        WHEN '09' THEN 'Sep'\r\n"
				+ "        WHEN '10' THEN 'Oct'\r\n"
				+ "        WHEN '11' THEN 'Nov'\r\n"
				+ "        WHEN '12' THEN 'Dec'\r\n"
				+ "    END + '-' +\r\n"
				+ "    RIGHT(SUBSTRING(dateOfPrinting, 1, 4), 2)  \r\n"
				+ "WHERE LEN(dateOfPrinting) = 10 AND dateOfPrinting LIKE '____-__-__';");

		jdbcTemplate.update("UPDATE [payout].[dbo].[tbl_RCBankRejBasefile] SET releaseDate = SUBSTRING(releaseDate, 1, 10) WHERE releaseDate IS NOT NULL AND LEN(releaseDate) >= 10");
		jdbcTemplate.update("\r\n"
				+ "UPDATE [payout].[dbo].[tbl_RCBankRejBasefile]\r\n"
				+ "SET releaseDate =\r\n"
				+ "    SUBSTRING(releaseDate, 9, 2) + '-' +  \r\n"
				+ "    CASE SUBSTRING(releaseDate, 6, 2)     \r\n"
				+ "        WHEN '01' THEN 'Jan'\r\n"
				+ "        WHEN '02' THEN 'Feb'\r\n"
				+ "        WHEN '03' THEN 'Mar'\r\n"
				+ "        WHEN '04' THEN 'Apr'\r\n"
				+ "        WHEN '05' THEN 'May'\r\n"
				+ "        WHEN '06' THEN 'Jun'\r\n"
				+ "        WHEN '07' THEN 'Jul'\r\n"
				+ "        WHEN '08' THEN 'Aug'\r\n"
				+ "        WHEN '09' THEN 'Sep'\r\n"
				+ "        WHEN '10' THEN 'Oct'\r\n"
				+ "        WHEN '11' THEN 'Nov'\r\n"
				+ "        WHEN '12' THEN 'Dec'\r\n"
				+ "    END + '-' +\r\n"
				+ "    RIGHT(SUBSTRING(releaseDate, 1, 4), 2)  \r\n"
				+ "WHERE LEN(dateOfPrinting) = 10 AND releaseDate LIKE '____-__-__';");

		return false;
	}

	@Override
	public List<RcBankRejModel> BankRejMis(String startdate, String enddate) {

//		jdbctemplate.update("update [payout].[dbo].[tbl_FinopsMISBaseFile] set RecvdDate = FORMAT(cast(RecvdDate as date),'dd-MMM-yyyy')");

		final String query = "select [srNo],[dateOfPrinting],[prnNo],[contractNo],[appNo],[paymentAmount],[bankAccountNumber],[nameOfBank],[paymentType],[reasonQuotedByYourBank],[status],[rejectionReason],[releaseDate],[productCode],[productName],[payeeSalutation],[payeeFirstName],[payeeLastName],[nameOfAccountHolder],[addr1],[addr2],[addr3],[landmark],[addr4],[addr5],[pincode],[mobileNo],[uinNumber],[eligibleCriteria],[smsRemark],[smsSentDate],[finalRemark]  from [payout].[dbo].[tbl_RCBankRejBasefile] WHERE upl_date between '"+ startdate + "' and '" + enddate + "'";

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
