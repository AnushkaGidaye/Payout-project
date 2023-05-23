package com.prodata.Payoutprocess.repo.impl;

import java.sql.CallableStatement;
import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.List;

import javax.sql.DataSource;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.DataAccessException;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.ResultSetExtractor;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Service;

import com.prodata.Payoutprocess.model.AssigneeAttachedCPDELEIPRUModel;
import com.prodata.Payoutprocess.model.AssigneeAttachedCPDELELoanModel;
import com.prodata.Payoutprocess.model.BoModel;
import com.prodata.Payoutprocess.model.CPDDataModel;
import com.prodata.Payoutprocess.model.ConfiReqEmployerEmployeeModel;
import com.prodata.Payoutprocess.model.ConfirmReqEleTdsCasesModel;
import com.prodata.Payoutprocess.model.ConfirmationRequiredELECPDLNLOModel;
import com.prodata.Payoutprocess.model.EFTControlImplementedExcepLevelModel;
import com.prodata.Payoutprocess.model.ELEDataModel;
import com.prodata.Payoutprocess.model.Excep1LakhCheckClaimModel;
import com.prodata.Payoutprocess.model.Excep1LakhCheckProdataModel;
import com.prodata.Payoutprocess.model.ExceptionClaimsProdataModel;
import com.prodata.Payoutprocess.model.ExceptionDiscrepancyReporPDModel;
import com.prodata.Payoutprocess.model.ExceptionELECPDCordys;
import com.prodata.Payoutprocess.model.ExceptionELECPDModel;
import com.prodata.Payoutprocess.model.MedicalChargesNotDeductedModel;
import com.prodata.Payoutprocess.model.ProcessConNpsExcepModel;
import com.prodata.Payoutprocess.model.ServicingPoliciesMWPAModel;
import com.prodata.Payoutprocess.model.SpoolModel;
import com.prodata.Payoutprocess.model.StampDutyNotDeductedModel;
import com.prodata.Payoutprocess.model.UploadSingleExceptionBulkModel;
import com.prodata.Payoutprocess.model.VendorModel;
import com.prodata.Payoutprocess.repo.ExceptionRepo;

@Service
public class ExceptionRepoImpl implements ExceptionRepo {

	@Autowired
	JdbcTemplate jdbctemplate;

	@Autowired
	private DataSource dataSource;
	
	
	@Override
	public Boolean excuteQuery() {
		
		Date date = Calendar.getInstance().getTime();
		DateFormat Formatter = new SimpleDateFormat("dd-MM-yyyy");
		String today = Formatter.format(date);
		
		jdbctemplate.update("");
		jdbctemplate.update("");
        jdbctemplate.update("");
        jdbctemplate.update("");
        jdbctemplate.update("");
        jdbctemplate.update("");
		jdbctemplate.update("");
        jdbctemplate.update("");
    	jdbctemplate.update("");
		jdbctemplate.update("");
        jdbctemplate.update("");
        jdbctemplate.update("");
        jdbctemplate.update("");
        jdbctemplate.update("");
		jdbctemplate.update("");
        jdbctemplate.update("");
    	jdbctemplate.update("");
		jdbctemplate.update("");
        jdbctemplate.update("");
        jdbctemplate.update("");
        jdbctemplate.update("");
        jdbctemplate.update("");
		jdbctemplate.update("");
        jdbctemplate.update("");
        jdbctemplate.update("");
		jdbctemplate.update("");
        jdbctemplate.update("");
        jdbctemplate.update("");
        jdbctemplate.update("");
        jdbctemplate.update("");
		jdbctemplate.update("");
        jdbctemplate.update("");
    	jdbctemplate.update("");
		jdbctemplate.update("");
        jdbctemplate.update("");
        jdbctemplate.update("");
        jdbctemplate.update("");
        jdbctemplate.update("");
		jdbctemplate.update("");
        jdbctemplate.update("");
    	jdbctemplate.update("");
		jdbctemplate.update("");
        jdbctemplate.update("");
        jdbctemplate.update("");
        jdbctemplate.update("");
        jdbctemplate.update("");
		jdbctemplate.update("");
        jdbctemplate.update("");






		return false;
	}

	

	@Override
	public List<String> exceptionFileName() {

		return jdbctemplate.queryForList("select filename from [payout].[dbo].[Exception_Filename] where flag= 'Y'",
				String.class);
	}

	@Override
	public boolean uploadDisbursalSpool(String string) {
		try {
			Connection con = dataSource.getConnection();
			CallableStatement cs = con.prepareCall("{ call [payout].[dbo].[SP_DisbursalSpoolCasesUpload](?) }"); // store
																													// procedure
																													// name
			cs.setString(1, string);
			cs.execute();
			cs.close();
			con.close();
		} catch (Exception e) {

			e.printStackTrace();
			return false;

		}
		return true;

	}

	@Override
	public boolean upldisbursaltotfile(String string) {
		try {
			Connection con = dataSource.getConnection();
			CallableStatement cs = con.prepareCall("{ call [payout].[dbo].[SP_DisbursalCordysTot](?) }"); // store
																											// procedure
																											// name
			cs.setString(1, string);
			cs.execute();
			cs.close();
			con.close();
		} catch (Exception e) {

			e.printStackTrace();
			return false;

		}
		return true;

	}

	@Override
	public boolean uplBulkExptProcessPoolCase(String string) {
		try {
			
			
			Connection con = dataSource.getConnection();
			CallableStatement cs = con.prepareCall("{ call [payout].[dbo].[SP_BulkSingleEXCPCases](?,?) }"); // store
																											// procedure
																											// name
			cs.setString(1, string);
			cs.execute();
			cs.close();
			con.close();
		} catch (Exception e) {

			e.printStackTrace();
			return false;

		}
		return true;

	}

	@Override
	public boolean uplExceptionQuery(String string) {
		try {
			Connection con = dataSource.getConnection();
			CallableStatement cs = con.prepareCall("{ call [payout].[dbo].[SP_ExceptionQuery](?) }"); // store
																										// procedure
																										// name
			cs.setString(1, string);
			cs.execute();
			cs.close();
			con.close();
		} catch (Exception e) {

			e.printStackTrace();
			return false;

		}
		return true;

	}

	@Override
	public boolean uplPayoutCollectionPrompt(String string) {
		try {
			Connection con = dataSource.getConnection();
			CallableStatement cs = con.prepareCall("{ call [payout].[dbo].[SP_PayoutCollectionPrompt](?) }"); // store
																												// procedure
																												// name
			cs.setString(1, string);
			cs.execute();
			cs.close();
			con.close();
		} catch (Exception e) {

			e.printStackTrace();
			return false;

		}
		return true;

	}

	@Override
	public boolean uplMedicalTriggerCases(String string) {
		try {
			Connection con = dataSource.getConnection();
			CallableStatement cs = con.prepareCall("{ call [payout].[dbo].[SP_MedicalTriggerCases](?) }"); // store
																											// procedure
																											// name
			cs.setString(1, string);
			cs.execute();
			cs.close();
			con.close();
		} catch (Exception e) {

			e.printStackTrace();
			return false;

		}
		return true;

	}

	@Override
	public boolean uploadNatureofRefund(String string) {
		try {
			Connection con = dataSource.getConnection();
			CallableStatement cs = con.prepareCall("{ call [payout].[dbo].[SP_NatureOFRefund](?) }"); // store
																										// procedure
																										// name
			cs.setString(1, string);
			cs.execute();
			cs.close();
			con.close();
		} catch (Exception e) {

			e.printStackTrace();
			return false;

		}
		return true;

	}
	
	@Override
	public boolean uplBoPayType(String string) {
		try {
			Connection con = dataSource.getConnection();
			CallableStatement cs = con.prepareCall("{ call [payout].[dbo].[SP_BOPAYTYPE](?) }"); // store
																										// procedure
																										// name
			cs.setString(1, string);
			cs.execute();
			cs.close();
			con.close();
		} catch (Exception e) {

			e.printStackTrace();
			return false;

		}
		return true;

	}

	@Override
	public boolean uploadConfirmationOk(String string) {
		try {
			Connection con = dataSource.getConnection();
			CallableStatement cs = con.prepareCall("{ call [payout].[dbo].[SP_CONFIRMATIONOK](?) }"); // store
																										// procedure
																										// name
			cs.setString(1, string);
			cs.execute();
			cs.close();
			con.close();
		} catch (Exception e) {

			e.printStackTrace();
			return false;

		}
		return true;

	}
	
	@Override
	public boolean uploadPolicyStatus(String string) {
		try {
			Connection con = dataSource.getConnection();
			CallableStatement cs = con.prepareCall("{ call [payout].[dbo].[SP_PolicyStatus](?) }"); // store
																										// procedure
																										// name
			cs.setString(1, string);
			cs.execute();
			cs.close();
			con.close();
		} catch (Exception e) {

			e.printStackTrace();
			return false;

		}
		return true;

	}
	
	@Override
	public boolean uploadExceptionMasterCheckList(String string) {
		try {
			Connection con = dataSource.getConnection();
			CallableStatement cs = con.prepareCall("{ call [payout].[dbo].[SP_ExcepMasterCheckList](?) }"); // store
																										// procedure
																										// name
			cs.setString(1, string);
			cs.execute();
			cs.close();
			con.close();
		} catch (Exception e) {

			e.printStackTrace();
			return false;

		}
		return true;

	}
	
	@Override
	public boolean uploadExceptionDiscrepancyReport(String string,String username) {
		try {
			Connection con = dataSource.getConnection();
			CallableStatement cs = con.prepareCall("{ call [payout].[dbo].[SP_ExceptionDiscrepancyReportPRODATA](?,?) }"); // store
																										// procedure
																										// name
			cs.setString(1, string);
			cs.setString(2, username);

			cs.execute();
			cs.close();
			con.close();
		} catch (Exception e) {

			e.printStackTrace();
			return false;

		}
		return true;

	}



	@Override
	public boolean uploadExceptionMailActionFile(String string,String username) {
		try {
			Connection con = dataSource.getConnection();
			CallableStatement cs = con.prepareCall("{ call [payout].[dbo].[SP_ExceptionMailAction](?,?) }"); // store
																										// procedure
																										// name
			cs.setString(1, string);
			cs.setString(2, username);

			cs.execute();
			cs.close();
			con.close();
		} catch (Exception e) {

			e.printStackTrace();
			return false;

		}
		return true;

	}



	@Override
	public boolean uploadMailRequestReversalPRNFile(String string ,String username) {
		try {
			Connection con = dataSource.getConnection();
			CallableStatement cs = con.prepareCall("{ call [payout].[dbo].[SP_MailRequestReversalPRN](?,?) }"); // store
																										// procedure
																										// name
			cs.setString(1, string);
			cs.setString(2, username);

			cs.execute();
			cs.close();
			con.close();
		} catch (Exception e) {

			e.printStackTrace();
			return false;

		}
		return true;

	}
    

	
	

//		    
//		    @Override
//		    public List<CPDDataModel> CPDDDatafile(String startdate, String enddate, String vendname, String splname) {
//		        String query;
//
//		        if (!vendname.isEmpty() && !splname.isEmpty()) {
//		            String[] vendorNames = vendname.split(",");
//
//		            StringBuilder vendorNameBuilder = new StringBuilder();
//		            for (String name : vendorNames) {
//		                vendorNameBuilder.append("'");
//		                vendorNameBuilder.append(name.trim());
//		                vendorNameBuilder.append("',");
//		            }
//		            String vendnameString = vendorNameBuilder.toString();
//		            vendnameString = vendnameString.substring(0, vendnameString.length() - 1);
//
//		            query = "SELECT PAYDATE, AUTHDATE, CLNTNUM, REQNNO, CHEQNO, PAYAMT, REQNTYPE, CHDRNUM, TTMPRCNO, SALUTL, LGIVNAME, LSURNAME, CLTADDR01, CLTADDR02, CLTADDR03, CLTADDR04, CLTADDR05, LANDMARK, CLTPCODE, RMBLPHONE, STDHOME01, STDHOME02, HOMEPH01, HOMEPH02, DESCRIPTION, CNTTYPE, CTYPEDES, AGNTNUM, AGGIVNAME, AGSURNAME, AGNTAD01, AGNTAD02, AGNTAD03, AGNTAD04, AGNTAD05, LANDMARK, PCODE, GROSSPREM, PMISCCHG, SDUTY, ASGNIND, CPDATE, SINSTAMT, PTDATE, SPLINDIC, MBNKREF, RSTAFLAG, RINTERNET, EMAILOFF, AGSTDHOM01, AGSTDHOM02, AGHOMEPH01, AGHOMEPH02, AGEMAILOFF, PYMTSURC, ADSC01, ADSC02, ADSC03, ADSC04, ADSC05, ADSC06, ADSC07, ADSC08, ADSC09, ADSC10, FOR_ATT_OF, NETAMT, BANKACCKEY, BANKDESC, BANKKEY, FUND_AMOUNT, MONIES_DATE, PTRNEFF, DESCR, REGISTER, BRHDESC, BANKCODE, AREACDEMV, STATCODE, COWNNUM, ASGNNUM, BNYCLT, PRMDETAILS, MLRESIND, CHDRSTCD_E, NOTELINE01, NOTELINE02, NOTELINE03, NOTELINE04, NOTELINE05, ZISOLNAME, TDSTOT, GROSS, LANNO, AGCLNTNUM, ZMASTRCD FROM [payout].[dbo].[disbursalspoolcases] WHERE REQNTYPE='1' AND CONVERT(DATE, date, 105) BETWEEN '" + startdate + "' AND '" + enddate + "' AND Vendor IN (" + vendnameString + ") AND spool = '" + splname + "'";
//		        } else {
//		        	query = "select PAYDATE,AUTHDATE,CLNTNUM,REQNNO,CHEQNO,PAYAMT,REQNTYPE,CHDRNUM,TTMPRCNO,SALUTL,LGIVNAME,LSURNAME,CLTADDR01,CLTADDR02,CLTADDR03,CLTADDR04,CLTADDR05,LANDMARK,CLTPCODE,RMBLPHONE,STDHOME01,STDHOME02,HOMEPH01,HOMEPH02,DESCRIPTION,CNTTYPE,CTYPEDES,AGNTNUM,AGGIVNAME,AGSURNAME,AGNTAD01,AGNTAD02,AGNTAD03,AGNTAD04,AGNTAD05,LANDMARK,PCODE,GROSSPREM,PMISCCHG,SDUTY,ASGNIND,CPDATE,SINSTAMT,PTDATE,SPLINDIC,MBNKREF,RSTAFLAG,RINTERNET,EMAILOFF,AGSTDHOM01,AGSTDHOM02,AGHOMEPH01,AGHOMEPH02,AGEMAILOFF,PYMTSURC,ADSC01,ADSC02,ADSC03,ADSC04,ADSC05,ADSC06,ADSC07,ADSC08,ADSC09,ADSC10,FOR_ATT_OF,NETAMT,BANKACCKEY,BANKDESC,BANKKEY,FUND_AMOUNT,MONIES_DATE,PTRNEFF,DESCR,REGISTER,BRHDESC,BANKCODE,AREACDEMV,STATCODE,COWNNUM,ASGNNUM,BNYCLT,PRMDETAILS,MLRESIND,CHDRSTCD_E,NOTELINE01,NOTELINE02,NOTELINE03,NOTELINE04,NOTELINE05,ZISOLNAME,TDSTOT,GROSS,LANNO,AGCLNTNUM,ZMASTRCD from [payout].[dbo].[disbursalspoolcases]  where  REQNTYPE='1' and convert(date,date,105) between  '"
//	   			     + startdate + "' and '"+ enddate +"'"; 
//		        }
//     		    System.out.println("query " + query);

	@Override
	public List<CPDDataModel> CPDDDatafile(String startdate, String enddate, String vendname, String splname) {
	    String query;

	    if (!vendname.isEmpty() && !splname.isEmpty()) {
	        String[] vendorNames = vendname.split(",");
	        String[] spoolNames = splname.split(",");

	        StringBuilder vendorNameBuilder = new StringBuilder();
	        for (String name : vendorNames) {
	            vendorNameBuilder.append("'");
	            vendorNameBuilder.append(name.trim());
	            vendorNameBuilder.append("',");
	        }
	        String vendnameString = vendorNameBuilder.toString();
	        vendnameString = vendnameString.substring(0, vendnameString.length() - 1);

	        StringBuilder spoolNameBuilder = new StringBuilder();
	        for (String name : spoolNames) {
	            spoolNameBuilder.append("'");
	            spoolNameBuilder.append(name.trim());
	            spoolNameBuilder.append("',");
	        }
	        String splnameString = spoolNameBuilder.toString();
	        splnameString = splnameString.substring(0, splnameString.length() - 1);

	        query = "SELECT PAYDATE, AUTHDATE, CLNTNUM, REQNNO, CHEQNO, PAYAMT, REQNTYPE, CHDRNUM, TTMPRCNO, SALUTL, LGIVNAME, LSURNAME, CLTADDR01, CLTADDR02, CLTADDR03, CLTADDR04, CLTADDR05, LANDMARK, CLTPCODE, RMBLPHONE, STDHOME01, STDHOME02, HOMEPH01, HOMEPH02, DESCRIPTION, CNTTYPE, CTYPEDES, AGNTNUM, AGGIVNAME, AGSURNAME, AGNTAD01, AGNTAD02, AGNTAD03, AGNTAD04, AGNTAD05, LANDMARK, PCODE, GROSSPREM, PMISCCHG, SDUTY, ASGNIND, CPDATE, SINSTAMT, PTDATE, SPLINDIC, MBNKREF, RSTAFLAG, RINTERNET, EMAILOFF, AGSTDHOM01, AGSTDHOM02, AGHOMEPH01, AGHOMEPH02, AGEMAILOFF, PYMTSURC, ADSC01, ADSC02, ADSC03, ADSC04, ADSC05, ADSC06, ADSC07, ADSC08, ADSC09, ADSC10, FOR_ATT_OF, NETAMT, BANKACCKEY, BANKDESC, BANKKEY, FUND_AMOUNT, MONIES_DATE, PTRNEFF, DESCR, REGISTER, BRHDESC, BANKCODE, AREACDEMV, STATCODE, COWNNUM, ASGNNUM, BNYCLT, PRMDETAILS, MLRESIND, CHDRSTCD_E, NOTELINE01, NOTELINE02, NOTELINE03, NOTELINE04, NOTELINE05, ZISOLNAME, TDSTOT, GROSS, LANNO, AGCLNTNUM, ZMASTRCD FROM [payout].[dbo].[disbursalspoolcases] WHERE REQNTYPE='1' AND CONVERT(DATE, date, 105) BETWEEN '" + startdate + "' AND '" + enddate + "' AND Vendor IN (" + vendnameString + ") AND spool IN (" + splnameString + ")";
	    }else {
        	query = "select PAYDATE,AUTHDATE,CLNTNUM,REQNNO,CHEQNO,PAYAMT,REQNTYPE,CHDRNUM,TTMPRCNO,SALUTL,LGIVNAME,LSURNAME,CLTADDR01,CLTADDR02,CLTADDR03,CLTADDR04,CLTADDR05,LANDMARK,CLTPCODE,RMBLPHONE,STDHOME01,STDHOME02,HOMEPH01,HOMEPH02,DESCRIPTION,CNTTYPE,CTYPEDES,AGNTNUM,AGGIVNAME,AGSURNAME,AGNTAD01,AGNTAD02,AGNTAD03,AGNTAD04,AGNTAD05,LANDMARK,PCODE,GROSSPREM,PMISCCHG,SDUTY,ASGNIND,CPDATE,SINSTAMT,PTDATE,SPLINDIC,MBNKREF,RSTAFLAG,RINTERNET,EMAILOFF,AGSTDHOM01,AGSTDHOM02,AGHOMEPH01,AGHOMEPH02,AGEMAILOFF,PYMTSURC,ADSC01,ADSC02,ADSC03,ADSC04,ADSC05,ADSC06,ADSC07,ADSC08,ADSC09,ADSC10,FOR_ATT_OF,NETAMT,BANKACCKEY,BANKDESC,BANKKEY,FUND_AMOUNT,MONIES_DATE,PTRNEFF,DESCR,REGISTER,BRHDESC,BANKCODE,AREACDEMV,STATCODE,COWNNUM,ASGNNUM,BNYCLT,PRMDETAILS,MLRESIND,CHDRSTCD_E,NOTELINE01,NOTELINE02,NOTELINE03,NOTELINE04,NOTELINE05,ZISOLNAME,TDSTOT,GROSS,LANNO,AGCLNTNUM,ZMASTRCD from [payout].[dbo].[disbursalspoolcases]  where  REQNTYPE='1' and convert(date,date,105) between  '"
			     + startdate + "' and '"+ enddate +"'"; 
       }
    System.out.println("query " + query);



		return jdbctemplate.query(query, new ResultSetExtractor<List<CPDDataModel>>() {
			@Override
			public List<CPDDataModel> extractData(ResultSet rs) throws SQLException, DataAccessException {
				List<CPDDataModel> studentList = new ArrayList<CPDDataModel>();
				while (rs.next()) {
					CPDDataModel student = new CPDDataModel(rs.getString(1), rs.getString(2), rs.getString(3),
							rs.getString(4), rs.getString(5), rs.getString(6), rs.getString(7), rs.getString(8),
							rs.getString(9), rs.getString(10), rs.getString(11), rs.getString(12), rs.getString(13),
							rs.getString(14), rs.getString(15), rs.getString(16), rs.getString(17), rs.getString(18),
							rs.getString(19), rs.getString(20), rs.getString(21), rs.getString(22), rs.getString(23),
							rs.getString(24), rs.getString(25), rs.getString(26), rs.getString(27), rs.getString(28),
							rs.getString(29), rs.getString(30), rs.getString(31), rs.getString(32), rs.getString(33),
							rs.getString(34), rs.getString(35), rs.getString(36), rs.getString(37), rs.getString(38),
							rs.getString(39), rs.getString(40), rs.getString(41), rs.getString(42), rs.getString(43),
							rs.getString(44), rs.getString(45), rs.getString(46), rs.getString(47), rs.getString(48),
							rs.getString(49), rs.getString(50), rs.getString(51), rs.getString(52), rs.getString(53),
							rs.getString(54), rs.getString(55), rs.getString(56), rs.getString(57), rs.getString(58),
							rs.getString(59), rs.getString(60), rs.getString(61), rs.getString(62), rs.getString(63),
							rs.getString(64), rs.getString(65), rs.getString(66), rs.getString(67), rs.getString(68),
							rs.getString(69), rs.getString(70), rs.getString(71), rs.getString(72), rs.getString(73),
							rs.getString(74), rs.getString(75), rs.getString(76), rs.getString(77), rs.getString(78),
							rs.getString(79), rs.getString(80), rs.getString(81), rs.getString(82), rs.getString(83),
							rs.getString(84), rs.getString(85), rs.getString(86), rs.getString(87), rs.getString(88),
							rs.getString(89), rs.getString(90), rs.getString(91), rs.getString(92), rs.getString(93),
							rs.getString(94), rs.getString(95), rs.getString(96));
					studentList.add(student);
				}
				return studentList;
			}
		});

	}

	@Override
	public List<ELEDataModel> ELEDDatafile(String startdate, String enddate,String vendname,String splname) {

//		final String query = "select PAYDATE,AUTHDATE,CLNTNUM,REQNNO,CHEQNO,PAYAMT,REQNTYPE,CHDRNUM,TTMPRCNO,SALUTL,LGIVNAME,LSURNAME,CLTADDR01,CLTADDR02,CLTADDR03,CLTADDR04,CLTADDR05,LANDMARK,CLTPCODE,RMBLPHONE,STDHOME01,STDHOME02,HOMEPH01,HOMEPH02,[DESCRIPTION],CNTTYPE,CTYPEDES,AGNTNUM,AGGIVNAME,AGSURNAME,AGNTAD01,AGNTAD02,AGNTAD03,AGNTAD04,AGNTAD05,LANDMARK,PCODE,GROSSPREM,PMISCCHG,SDUTY,ASGNIND,CPDATE,SINSTAMT,PTDATE,SPLINDIC,MBNKREF,RSTAFLAG,RINTERNET,EMAILOFF,AGSTDHOM01,AGSTDHOM02,AGHOMEPH01,AGHOMEPH02,AGEMAILOFF,PYMTSURC,ADSC01,ADSC02,ADSC03,ADSC04,ADSC05,ADSC06,ADSC07,ADSC08,ADSC09,ADSC10,FOR_ATT_OF,NETAMT,BANKACCKEY,IFSC,BANKKEY,BANKDESC,BRANCHDESC,BANKACCDSC,REMITTYPE,RECDATE,AUTHCODE,COLLAMT,STATCODE,COWNNUM,ASGNNUM,BNYCLT,PRMDETAILS,MLRESIND,CHDRSTCD_E,NOTELINE01,NOTELINE02,NOTELINE03,NOTELINE04,NOTELINE05,ZISOLNAME,DESCR,TDSTOT,GROSS,AGCLNTNUM,ZMASTRCD  from [payout].[dbo].[disbursalspoolcases]  where REQNTYPE !='1' and  convert(date,date,105) between  '"
	//			  + startdate + "' and '"+ enddate +"'"; 
		
		String query; 
		if (!vendname.isEmpty() && !splname.isEmpty()) {
	        String[] vendorNames = vendname.split(",");
	        String[] spoolNames = splname.split(",");

	        StringBuilder vendorNameBuilder = new StringBuilder();
	        for (String name : vendorNames) {
	            vendorNameBuilder.append("'");
	            vendorNameBuilder.append(name.trim());
	            vendorNameBuilder.append("',");
	        }
	        String vendnameString = vendorNameBuilder.toString();
	        vendnameString = vendnameString.substring(0, vendnameString.length() - 1);

	        StringBuilder spoolNameBuilder = new StringBuilder();
	        for (String name : spoolNames) {
	            spoolNameBuilder.append("'");
	            spoolNameBuilder.append(name.trim());
	            spoolNameBuilder.append("',");
	        }
	        String splnameString = spoolNameBuilder.toString();
	        splnameString = splnameString.substring(0, splnameString.length() - 1);

		    query = "select PAYDATE,AUTHDATE,CLNTNUM,REQNNO,CHEQNO,PAYAMT,REQNTYPE,CHDRNUM,TTMPRCNO,SALUTL,LGIVNAME,LSURNAME,CLTADDR01,CLTADDR02,CLTADDR03,CLTADDR04,CLTADDR05,LANDMARK,CLTPCODE,RMBLPHONE,STDHOME01,STDHOME02,HOMEPH01,HOMEPH02,[DESCRIPTION],CNTTYPE,CTYPEDES,AGNTNUM,AGGIVNAME,AGSURNAME,AGNTAD01,AGNTAD02,AGNTAD03,AGNTAD04,AGNTAD05,LANDMARK,PCODE,GROSSPREM,PMISCCHG,SDUTY,ASGNIND,CPDATE,SINSTAMT,PTDATE,SPLINDIC,MBNKREF,RSTAFLAG,RINTERNET,EMAILOFF,AGSTDHOM01,AGSTDHOM02,AGHOMEPH01,AGHOMEPH02,AGEMAILOFF,PYMTSURC,ADSC01,ADSC02,ADSC03,ADSC04,ADSC05,ADSC06,ADSC07,ADSC08,ADSC09,ADSC10,FOR_ATT_OF,NETAMT,BANKACCKEY,IFSC,BANKKEY,BANKDESC,BRANCHDESC,BANKACCDSC,REMITTYPE,RECDATE,AUTHCODE,COLLAMT,STATCODE,COWNNUM,ASGNNUM,BNYCLT,PRMDETAILS,MLRESIND,CHDRSTCD_E,NOTELINE01,NOTELINE02,NOTELINE03,NOTELINE04,NOTELINE05,ZISOLNAME,DESCR,TDSTOT,GROSS,AGCLNTNUM,ZMASTRCD  from [payout].[dbo].[disbursalspoolcases]  where REQNTYPE !='1'  AND CONVERT(DATE, date, 105) BETWEEN '" + startdate + "' AND '" + enddate + "' AND  Vendor IN (" + vendnameString + ") AND spool IN (" + splnameString + ")" ;
		} else {
		    query = "select PAYDATE,AUTHDATE,CLNTNUM,REQNNO,CHEQNO,PAYAMT,REQNTYPE,CHDRNUM,TTMPRCNO,SALUTL,LGIVNAME,LSURNAME,CLTADDR01,CLTADDR02,CLTADDR03,CLTADDR04,CLTADDR05,LANDMARK,CLTPCODE,RMBLPHONE,STDHOME01,STDHOME02,HOMEPH01,HOMEPH02,[DESCRIPTION],CNTTYPE,CTYPEDES,AGNTNUM,AGGIVNAME,AGSURNAME,AGNTAD01,AGNTAD02,AGNTAD03,AGNTAD04,AGNTAD05,LANDMARK,PCODE,GROSSPREM,PMISCCHG,SDUTY,ASGNIND,CPDATE,SINSTAMT,PTDATE,SPLINDIC,MBNKREF,RSTAFLAG,RINTERNET,EMAILOFF,AGSTDHOM01,AGSTDHOM02,AGHOMEPH01,AGHOMEPH02,AGEMAILOFF,PYMTSURC,ADSC01,ADSC02,ADSC03,ADSC04,ADSC05,ADSC06,ADSC07,ADSC08,ADSC09,ADSC10,FOR_ATT_OF,NETAMT,BANKACCKEY,IFSC,BANKKEY,BANKDESC,BRANCHDESC,BANKACCDSC,REMITTYPE,RECDATE,AUTHCODE,COLLAMT,STATCODE,COWNNUM,ASGNNUM,BNYCLT,PRMDETAILS,MLRESIND,CHDRSTCD_E,NOTELINE01,NOTELINE02,NOTELINE03,NOTELINE04,NOTELINE05,ZISOLNAME,DESCR,TDSTOT,GROSS,AGCLNTNUM,ZMASTRCD  from [payout].[dbo].[disbursalspoolcases]  where REQNTYPE !='1' and  convert(date,date,105) between  '"
					  + startdate + "' and '"+ enddate +"'"; 
		}
		    System.out.println("query " + query);
				
		

		return jdbctemplate.query(query, new ResultSetExtractor<List<ELEDataModel>>() {
			@Override
			public List<ELEDataModel> extractData(ResultSet rs) throws SQLException, DataAccessException {
				List<ELEDataModel> studentList = new ArrayList<ELEDataModel>();
				while (rs.next()) {
					ELEDataModel student = new ELEDataModel(rs.getString(1), rs.getString(2), rs.getString(3),
							rs.getString(4), rs.getString(5), rs.getString(6), rs.getString(7), rs.getString(8),
							rs.getString(9), rs.getString(10), rs.getString(11), rs.getString(12), rs.getString(13),
							rs.getString(14), rs.getString(15), rs.getString(16), rs.getString(17), rs.getString(18),
							rs.getString(19), rs.getString(20), rs.getString(21), rs.getString(22), rs.getString(23),
							rs.getString(24), rs.getString(25), rs.getString(26), rs.getString(27), rs.getString(28),
							rs.getString(29), rs.getString(30), rs.getString(31), rs.getString(32), rs.getString(33),
							rs.getString(34), rs.getString(35), rs.getString(36), rs.getString(37), rs.getString(38),
							rs.getString(39), rs.getString(40), rs.getString(41), rs.getString(42), rs.getString(43),
							rs.getString(44), rs.getString(45), rs.getString(46), rs.getString(47), rs.getString(48),
							rs.getString(49), rs.getString(50), rs.getString(51), rs.getString(52), rs.getString(53),
							rs.getString(54), rs.getString(55), rs.getString(56), rs.getString(57), rs.getString(58),
							rs.getString(59), rs.getString(60), rs.getString(61), rs.getString(62), rs.getString(63),
							rs.getString(64), rs.getString(65), rs.getString(66), rs.getString(67), rs.getString(68),
							rs.getString(69), rs.getString(70), rs.getString(71), rs.getString(72), rs.getString(73),
							rs.getString(74), rs.getString(75), rs.getString(76), rs.getString(77), rs.getString(78),
							rs.getString(79), rs.getString(80), rs.getString(81), rs.getString(82), rs.getString(83),
							rs.getString(84), rs.getString(85), rs.getString(86), rs.getString(87), rs.getString(88),
							rs.getString(89), rs.getString(90), rs.getString(91), rs.getString(92), rs.getString(93),
							rs.getString(94), rs.getString(95));
					studentList.add(student);
				}
				return studentList;
			}
		});

	}

	@Override
	public List<ExceptionELECPDCordys> ExceptionELECPDCordysfile(String startdate, String enddate,String vendname,String splname) {
		
		String query;
		if (!vendname.isEmpty() && !splname.isEmpty()) {
	        String[] vendorNames = vendname.split(",");
	        String[] spoolNames = splname.split(",");

	        StringBuilder vendorNameBuilder = new StringBuilder();
	        for (String name : vendorNames) {
	            vendorNameBuilder.append("'");
	            vendorNameBuilder.append(name.trim());
	            vendorNameBuilder.append("',");
	        }
	        String vendnameString = vendorNameBuilder.toString();
	        vendnameString = vendnameString.substring(0, vendnameString.length() - 1);

	        StringBuilder spoolNameBuilder = new StringBuilder();
	        for (String name : spoolNames) {
	            spoolNameBuilder.append("'");
	            spoolNameBuilder.append(name.trim());
	            spoolNameBuilder.append("',");
	        }
	        String splnameString = spoolNameBuilder.toString();
	        splnameString = splnameString.substring(0, splnameString.length() - 1);
	        
		    query = "select PRN_NO,EXCEPTION_NAME,EXCEPTION_POINT,EXCEPTION_ERROR,EXCEPTION_STATUS,CREATED_ON,Amt,Client_no,Pymt_Type,Contract,Cont_Status,Pay_Type,LA_Owner,Assignee_No,A_CNo,IFSC,Bank_Name,Beneficy_No,Product_Code,Product_Name,Fund_Source,Cust_Indicator,Cust_Ind_Remark,STATUS,Customer_Name,Remark,Action,Reason,Reversal_Remark,DESCR,VENDOR,OWNERSHIP,INSTRCUTION,cordys_vendor,mail_sub,LPEO,LPPS,LPS,LPMU,LN_LO,LCAP,LCON,LEBR,LCCW,Pay_Type,ReceiptDate,Rec_Date,Aging,UploadStatus from [payout].[dbo].[Exception_Base_File]  where  REQNNO is not null and convert(date,spooldate,105) between '"+ startdate + "' and '"+ enddate + "'  AND Vendor IN (" + vendnameString + ") AND spool IN (" + splnameString + ")" ;
		} else {
		    query = "select PRN_NO,EXCEPTION_NAME,EXCEPTION_POINT,EXCEPTION_ERROR,EXCEPTION_STATUS,CREATED_ON,Amt,Client_no,Pymt_Type,Contract,Cont_Status,Pay_Type,LA_Owner,Assignee_No,A_CNo,IFSC,Bank_Name,Beneficy_No,Product_Code,Product_Name,Fund_Source,Cust_Indicator,Cust_Ind_Remark,STATUS,Customer_Name,Remark,Action,Reason,Reversal_Remark,DESCR,VENDOR,OWNERSHIP,INSTRCUTION,cordys_vendor,mail_sub,LPEO,LPPS,LPS,LPMU,LN_LO,LCAP,LCON,LEBR,LCCW,Pay_Type,ReceiptDate,Rec_Date,Aging,UploadStatus from [payout].[dbo].[Exception_Base_File]  where  REQNNO is not null and convert(date,spooldate,105) between '"+ startdate + "' and '"+ enddate + "'"; 
		}


	//	final String query = "select PRN_NO,EXCEPTION_NAME,EXCEPTION_POINT,EXCEPTION_ERROR,EXCEPTION_STATUS,CREATED_ON,Amt,Client_no,Pymt_Type,Contract,Cont_Status,Pay_Type,LA_Owner,Assignee_No,A_CNo,IFSC,Bank_Name,Beneficy_No,Product_Code,Product_Name,Fund_Source,Cust_Indicator,Cust_Ind_Remark,STATUS,Customer_Name,Remark,Action,Reason,Reversal_Remark,DESCR,VENDOR,OWNERSHIP,INSTRCUTION,cordys_vendor,mail_sub,LPEO,LPPS,LPS,LPMU,LN_LO,LCAP,LCON,LEBR,LCCW,Pay_Type,ReceiptDate,Rec_Date,Aging,UploadStatus from [payout].[dbo].[Exception_Base_File]  where  REQNNO is not null and convert(date,spooldate,105) between '"+ startdate + "' and '"+ enddate + "'";
		System.out.println("query " + query);

		return jdbctemplate.query(query, new ResultSetExtractor<List<ExceptionELECPDCordys>>() {
			@Override
			public List<ExceptionELECPDCordys> extractData(ResultSet rs) throws SQLException, DataAccessException {
				List<ExceptionELECPDCordys> studentList = new ArrayList<ExceptionELECPDCordys>();
				while (rs.next()) {
					ExceptionELECPDCordys student = new ExceptionELECPDCordys(rs.getString(1), rs.getString(2),
							rs.getString(3), rs.getString(4), rs.getString(5), rs.getString(6), rs.getString(7),
							rs.getString(8), rs.getString(9), rs.getString(10), rs.getString(11), rs.getString(12),
							rs.getString(13), rs.getString(14), rs.getString(15), rs.getString(16), rs.getString(17),
							rs.getString(18), rs.getString(19), rs.getString(20), rs.getString(21), rs.getString(22),
							rs.getString(23), rs.getString(24), rs.getString(25), rs.getString(26), rs.getString(27),
							rs.getString(28), rs.getString(29), rs.getString(30), rs.getString(31), rs.getString(32),
							rs.getString(33), rs.getString(34), rs.getString(35), rs.getString(36), rs.getString(37),
							rs.getString(38), rs.getString(39), rs.getString(40), rs.getString(41), rs.getString(42),
							rs.getString(43), rs.getString(44), rs.getString(45), rs.getString(46), rs.getString(47),
							rs.getString(48), rs.getString(49));
					studentList.add(student);
				}
				return studentList;
			}
		});

	}

	@Override
	public List<ExceptionELECPDModel> ExceptionELECPDfile(String startdate, String enddate,String vendname,String splname) {

		final String query = " ";  //file nko 
		
		System.out.println("query " + query);


		return jdbctemplate.query(query, new ResultSetExtractor<List<ExceptionELECPDModel>>() {
			@Override
			public List<ExceptionELECPDModel> extractData(ResultSet rs) throws SQLException, DataAccessException {
				List<ExceptionELECPDModel> studentList = new ArrayList<ExceptionELECPDModel>();
				while (rs.next()) {
					ExceptionELECPDModel student = new ExceptionELECPDModel(rs.getString(1), rs.getString(2), rs.getString(3),
							rs.getString(4), rs.getString(5), rs.getString(6), rs.getString(7), rs.getString(8),
							rs.getString(9), rs.getString(10), rs.getString(11), rs.getString(12), rs.getString(13),
							rs.getString(14), rs.getString(15), rs.getString(16), rs.getString(17), rs.getString(18),
							rs.getString(19), rs.getString(20), rs.getString(21), rs.getString(22), rs.getString(23),
							rs.getString(24), rs.getString(25), rs.getString(26), rs.getString(27), rs.getString(28),
							rs.getString(29), rs.getString(30), rs.getString(31), rs.getString(32), rs.getString(33),
							rs.getString(34), rs.getString(35), rs.getString(36), rs.getString(37), rs.getString(38),
							rs.getString(39), rs.getString(40), rs.getString(41), rs.getString(42), rs.getString(43),
							rs.getString(44), rs.getString(45), rs.getString(46), rs.getString(47), rs.getString(48),
							rs.getString(49), rs.getString(50), rs.getString(51), rs.getString(52), rs.getString(53),
							rs.getString(54));
					studentList.add(student);
				}
				return studentList;
			}
		});

	}

	@Override
	public List<StampDutyNotDeductedModel> StampDutyNotDeductedfile(String startdate, String enddate,String vendname,String splname) {

		
		
		String query;
		
		 if (!vendname.isEmpty() && !splname.isEmpty()) {
		        String[] vendorNames = vendname.split(",");
		        String[] spoolNames = splname.split(",");

		        StringBuilder vendorNameBuilder = new StringBuilder();
		        for (String name : vendorNames) {
		            vendorNameBuilder.append("'");
		            vendorNameBuilder.append(name.trim());
		            vendorNameBuilder.append("',");
		        }
		        String vendnameString = vendorNameBuilder.toString();
		        vendnameString = vendnameString.substring(0, vendnameString.length() - 1);

		        StringBuilder spoolNameBuilder = new StringBuilder();
		        for (String name : spoolNames) {
		            spoolNameBuilder.append("'");
		            spoolNameBuilder.append(name.trim());
		            spoolNameBuilder.append("',");
		        }
		        String splnameString = spoolNameBuilder.toString();
		        splnameString = splnameString.substring(0, splnameString.length() - 1);
		        
		    query = "select CLNTNUM,REQNNO,CHEQNO,REQNTYPE,CHDRNUM,TTMPRCNO,CNTTYPE,SDUTY,PYMTSURC,DESCR,AREACDEMV from disbursalspoolcases where Stampduty='MAIl' and convert(date,date,105) between '" + startdate + "' and '"+ enddate + "'  AND Vendor IN (" + vendnameString + ") AND spool IN (" + splnameString + ")" ;
		} else {
		query = "select CLNTNUM,REQNNO,CHEQNO,REQNTYPE,CHDRNUM,TTMPRCNO,CNTTYPE,SDUTY,PYMTSURC,DESCR,AREACDEMV from disbursalspoolcases where Stampduty='MAIl' and convert(date,date,105) between '"
				 + startdate + "' and '"+ enddate + "'";
		}
		System.out.println("query " + query);


		return jdbctemplate.query(query, new ResultSetExtractor<List<StampDutyNotDeductedModel>>() {
			@Override
			public List<StampDutyNotDeductedModel> extractData(ResultSet rs) throws SQLException, DataAccessException {
				List<StampDutyNotDeductedModel> studentList = new ArrayList<StampDutyNotDeductedModel>();
				while (rs.next()) {
					StampDutyNotDeductedModel student = new StampDutyNotDeductedModel(rs.getString(1), rs.getString(2), rs.getString(3),
							rs.getString(4), rs.getString(5), rs.getString(6), rs.getString(7), rs.getString(8),
							rs.getString(9), rs.getString(10),rs.getString(11));
					studentList.add(student);
				}
				return studentList;
			}
		});

	}

	@Override
	public List<AssigneeAttachedCPDELELoanModel> AssigneeAttachedCPDELELoanfile(String startdate, String enddate,String vendname,String splname) {

	//	final String query = "select PRN_NO,EXCEPTION_NAME,EXCEPTION_POINT,EXCEPTION_ERROR,amt,Client_no,Pymt_Type,Contract,Cont_Status,Pay_Type,Product_Code,Customer_Name,DESCR,VENDOR ,* from Exception_Base_File where convert(date,Rec_Date,105)  between '"
						//		+ startdate + "' and '" + enddate + "'";
		 String query;
		 if (!vendname.isEmpty() && !splname.isEmpty()) {
		        String[] vendorNames = vendname.split(",");
		        String[] spoolNames = splname.split(",");

		        StringBuilder vendorNameBuilder = new StringBuilder();
		        for (String name : vendorNames) {
		            vendorNameBuilder.append("'");
		            vendorNameBuilder.append(name.trim());
		            vendorNameBuilder.append("',");
		        }
		        String vendnameString = vendorNameBuilder.toString();
		        vendnameString = vendnameString.substring(0, vendnameString.length() - 1);

		        StringBuilder spoolNameBuilder = new StringBuilder();
		        for (String name : spoolNames) {
		            spoolNameBuilder.append("'");
		            spoolNameBuilder.append(name.trim());
		            spoolNameBuilder.append("',");
		        }
		        String splnameString = spoolNameBuilder.toString();
		        splnameString = splnameString.substring(0, splnameString.length() - 1);
		
		 query="select PRN_NO,EXCEPTION_NAME,EXCEPTION_POINT,EXCEPTION_ERROR,amt,Client_no,Pymt_Type,Contract,Cont_Status,Pay_Type,Product_Code,Customer_Name,DESCR,VENDOR  from [payout].[dbo].[Exception_Base_File]  where REQNNO is not null and EXCEPTION_STATUS='CONFIRMATION'  and VENDOR='LOAN' and EXCEPTION_NAME='EXCEPTION_38' and Pymt_Type in ('LN','RP_LN')  and convert(date,spooldate,105) between '" + startdate + "' and '"+ enddate + "'  AND Vendor IN (" + vendnameString + ") AND spool IN (" + splnameString + ")";
		 }
		 else { 
			 query="select PRN_NO,EXCEPTION_NAME,EXCEPTION_POINT,EXCEPTION_ERROR,amt,Client_no,Pymt_Type,Contract,Cont_Status,Pay_Type,Product_Code,Customer_Name,DESCR,VENDOR  from [payout].[dbo].[Exception_Base_File]  where REQNNO is not null and EXCEPTION_STATUS='CONFIRMATION'  and VENDOR='LOAN' and EXCEPTION_NAME='EXCEPTION_38' and Pymt_Type in ('LN','RP_LN')  and convert(date,spooldate,105) between '" + startdate + "' and '"+ enddate + "'";
		 }
		 
		System.out.println("query " + query);

		return jdbctemplate.query(query, new ResultSetExtractor<List<AssigneeAttachedCPDELELoanModel>>() {
			@Override
			public List<AssigneeAttachedCPDELELoanModel> extractData(ResultSet rs) throws SQLException, DataAccessException {
				List<AssigneeAttachedCPDELELoanModel> studentList = new ArrayList<AssigneeAttachedCPDELELoanModel>();
				while (rs.next()) {
					AssigneeAttachedCPDELELoanModel student = new AssigneeAttachedCPDELELoanModel(rs.getString(1), rs.getString(2), rs.getString(3),
							rs.getString(4), rs.getString(5), rs.getString(6), rs.getString(7), rs.getString(8),
							rs.getString(9), rs.getString(10),rs.getString(11),rs.getString(12), rs.getString(13),rs.getString(14));
					studentList.add(student);
				}
				return studentList;
			}
		});

	}
	
	@Override
	public List<AssigneeAttachedCPDELEIPRUModel> AssigneeAttachedCPDELEIPRUfile(String startdate, String enddate,String vendname,String splname) {

	
//			final String query="select PRN_NO,EXCEPTION_NAME,EXCEPTION_POINT,EXCEPTION_ERROR,EXCEPTION_STATUS,Amt,Client_no,Pymt_Type,Contract,Cont_Status,Pay_Type,A_CNo,IFSC,Product_Code,Customer_Name,Remark,Reason,DESCR,VENDOR,  * from [payout].[dbo].[Exception_Base_File]  where Pymt_Type not in ('LN','RP_LN') and EXCEPTION_NAME='EXCEPTION_38' and REQNNO is not null and EXCEPTION_STATUS='CONFIRMATION' and CONVERT (date ,Rec_Date,105) between '"
//					+ startdate +"' and '" + enddate +"'";
//			

		String query;
		
		  if (!vendname.isEmpty() && !splname.isEmpty()) {
		        String[] vendorNames = vendname.split(",");
		        String[] spoolNames = splname.split(",");

		        StringBuilder vendorNameBuilder = new StringBuilder();
		        for (String name : vendorNames) {
		            vendorNameBuilder.append("'");
		            vendorNameBuilder.append(name.trim());
		            vendorNameBuilder.append("',");
		        }
		        String vendnameString = vendorNameBuilder.toString();
		        vendnameString = vendnameString.substring(0, vendnameString.length() - 1);

		        StringBuilder spoolNameBuilder = new StringBuilder();
		        for (String name : spoolNames) {
		            spoolNameBuilder.append("'");
		            spoolNameBuilder.append(name.trim());
		            spoolNameBuilder.append("',");
		        }
		        String splnameString = spoolNameBuilder.toString();
		        splnameString = splnameString.substring(0, splnameString.length() - 1);
		        
		        query="select PRN_NO,EXCEPTION_NAME,EXCEPTION_POINT,EXCEPTION_ERROR,EXCEPTION_STATUS,Amt,Client_no,Pymt_Type,Contract,Cont_Status,Pay_Type,A_CNo,IFSC,Product_Code,Customer_Name,Remark,Reason,DESCR,VENDOR,  * from [payout].[dbo].[Exception_Base_File]  where Pymt_Type not in ('LN','RP_LN') and EXCEPTION_NAME='EXCEPTION_38' and REQNNO is not null and EXCEPTION_STATUS='CONFIRMATION' and CONVERT (date ,spooldate,105) between '"+ startdate +"' and '" + enddate +"'  AND Vendor IN (" + vendnameString + ") AND spool IN (" + splnameString + ")";
		  }
		else { query="select PRN_NO,EXCEPTION_NAME,EXCEPTION_POINT,EXCEPTION_ERROR,EXCEPTION_STATUS,Amt,Client_no,Pymt_Type,Contract,Cont_Status,Pay_Type,A_CNo,IFSC,Product_Code,Customer_Name,Remark,Reason,DESCR,VENDOR,  * from [payout].[dbo].[Exception_Base_File]  where Pymt_Type not in ('LN','RP_LN') and EXCEPTION_NAME='EXCEPTION_38' and REQNNO is not null and EXCEPTION_STATUS='CONFIRMATION' and CONVERT (date ,spooldate,105) between '"
					+ startdate +"' and '" + enddate +"'";
		}
			System.out.println("query " + query);

			return jdbctemplate.query(query, new ResultSetExtractor<List<AssigneeAttachedCPDELEIPRUModel>>() {
				@Override
				public List<AssigneeAttachedCPDELEIPRUModel> extractData(ResultSet rs) throws SQLException, DataAccessException {
					List<AssigneeAttachedCPDELEIPRUModel> studentList = new ArrayList<AssigneeAttachedCPDELEIPRUModel>();
					while (rs.next()) {
						AssigneeAttachedCPDELEIPRUModel student = new AssigneeAttachedCPDELEIPRUModel(rs.getString(1), rs.getString(2), rs.getString(3),
								rs.getString(4), rs.getString(5), rs.getString(6), rs.getString(7), rs.getString(8),
								rs.getString(9), rs.getString(10),rs.getString(11),rs.getString(12), rs.getString(13),rs.getString(14),
								rs.getString(15),rs.getString(16),rs.getString(17), rs.getString(18),rs.getString(19));
						studentList.add(student);
					}
					return studentList;
				}
			});

		}




	
	public List<ConfirmationRequiredELECPDLNLOModel> ConfirmationRequiredELECPDLNLOfile(String startdate,
			String enddate,String vendname,String splname) {
//
//		final String query = "select PRN_NO,EXCEPTION_NAME,EXCEPTION_POINT,EXCEPTION_ERROR,Amt,Client_no,Pymt_Type,Contract,Cont_Status,Pay_Type,Product_Code,Customer_Name,DESCR,VENDOR from [payout].[dbo].[Exception_Base_File]   where EXCEPTION_NAME='EXCEPTION_7'  and REQNNO is not null and EXCEPTION_STATUS='CONFIRMATION' and CONVERT (date ,Rec_Date,105) between '"
//				+ startdate +"' and '" + enddate +"'";
		String query;
		if (!vendname.isEmpty() && !splname.isEmpty()) {
	        String[] vendorNames = vendname.split(",");
	        String[] spoolNames = splname.split(",");

	        StringBuilder vendorNameBuilder = new StringBuilder();
	        for (String name : vendorNames) {
	            vendorNameBuilder.append("'");
	            vendorNameBuilder.append(name.trim());
	            vendorNameBuilder.append("',");
	        }
	        String vendnameString = vendorNameBuilder.toString();
	        vendnameString = vendnameString.substring(0, vendnameString.length() - 1);

	        StringBuilder spoolNameBuilder = new StringBuilder();
	        for (String name : spoolNames) {
	            spoolNameBuilder.append("'");
	            spoolNameBuilder.append(name.trim());
	            spoolNameBuilder.append("',");
	        }
	        String splnameString = spoolNameBuilder.toString();
	        splnameString = splnameString.substring(0, splnameString.length() - 1);
		
		 query = "select PRN_NO,EXCEPTION_NAME,EXCEPTION_POINT,EXCEPTION_ERROR,Amt,Client_no,Pymt_Type,Contract,Cont_Status,Pay_Type,Product_Code,Customer_Name,DESCR,VENDOR from [payout].[dbo].[Exception_Base_File]   where EXCEPTION_NAME='EXCEPTION_7'  and REQNNO is not null and EXCEPTION_STATUS='CONFIRMATION' and CONVERT (date ,spooldate,105) between '"+ startdate +"' and '" + enddate +"'  AND Vendor IN (" + vendnameString + ") AND spool IN (" + splnameString + ")";
		}else {
			query = "select PRN_NO,EXCEPTION_NAME,EXCEPTION_POINT,EXCEPTION_ERROR,Amt,Client_no,Pymt_Type,Contract,Cont_Status,Pay_Type,Product_Code,Customer_Name,DESCR,VENDOR from [payout].[dbo].[Exception_Base_File]   where EXCEPTION_NAME='EXCEPTION_7'  and REQNNO is not null and EXCEPTION_STATUS='CONFIRMATION' and CONVERT (date ,spooldate,105) between '"
					+ startdate +"' and '" + enddate +"'";
		}
		System.out.println("query " + query);

		return jdbctemplate.query(query, new ResultSetExtractor<List<ConfirmationRequiredELECPDLNLOModel>>() {
			@Override
			public List<ConfirmationRequiredELECPDLNLOModel> extractData(ResultSet rs) throws SQLException, DataAccessException {
				List<ConfirmationRequiredELECPDLNLOModel> studentList = new ArrayList<ConfirmationRequiredELECPDLNLOModel>();
				while (rs.next()) {
					ConfirmationRequiredELECPDLNLOModel student = new ConfirmationRequiredELECPDLNLOModel(rs.getString(1), rs.getString(2), rs.getString(3),
							rs.getString(4), rs.getString(5), rs.getString(6), rs.getString(7), rs.getString(8),
							rs.getString(9), rs.getString(10),rs.getString(11),rs.getString(12), rs.getString(13),rs.getString(14));
					studentList.add(student);
				}
				return studentList;
			}
		});

	}

	@Override
	public List<ConfiReqEmployerEmployeeModel> ConfiReqEmployerEmployeefile(String startdate, String enddate,String vendname,String splname) {

//		final String query = "select PRN_NO,EXCEPTION_NAME,EXCEPTION_POINT,EXCEPTION_ERROR,Amt,Client_no,Pymt_Type,Contract,Cont_Status,Pay_Type,Product_Code,Customer_Name,DESCR,VENDOR from [payout].[dbo].[Exception_Base_File]  where EXCEPTION_NAME='EXCEPTION_41' and REQNNO is not null and EXCEPTION_STATUS='CONFIRMATION' and CONVERT (date ,Rec_Date,105) between '"
//					+ startdate +"' and '" + enddate +"'";
		
		String query;
		if (!vendname.isEmpty() && !splname.isEmpty()) {
	        String[] vendorNames = vendname.split(",");
	        String[] spoolNames = splname.split(",");

	        StringBuilder vendorNameBuilder = new StringBuilder();
	        for (String name : vendorNames) {
	            vendorNameBuilder.append("'");
	            vendorNameBuilder.append(name.trim());
	            vendorNameBuilder.append("',");
	        }
	        String vendnameString = vendorNameBuilder.toString();
	        vendnameString = vendnameString.substring(0, vendnameString.length() - 1);

	        StringBuilder spoolNameBuilder = new StringBuilder();
	        for (String name : spoolNames) {
	            spoolNameBuilder.append("'");
	            spoolNameBuilder.append(name.trim());
	            spoolNameBuilder.append("',");
	        }
	        String splnameString = spoolNameBuilder.toString();
	        splnameString = splnameString.substring(0, splnameString.length() - 1);
	        
		 query = "select PRN_NO,EXCEPTION_NAME,EXCEPTION_POINT,EXCEPTION_ERROR,Amt,Client_no,Pymt_Type,Contract,Cont_Status,Pay_Type,Product_Code,Customer_Name,DESCR,VENDOR from [payout].[dbo].[Exception_Base_File]  where EXCEPTION_NAME='EXCEPTION_41' and REQNNO is not null and EXCEPTION_STATUS='CONFIRMATION' and CONVERT (date ,spooldate,105) between '"+ startdate +"' and '" + enddate +"'  AND Vendor IN (" + vendnameString + ") AND spool IN (" + splnameString + ")";
		}
		else {
			 query = "select PRN_NO,EXCEPTION_NAME,EXCEPTION_POINT,EXCEPTION_ERROR,Amt,Client_no,Pymt_Type,Contract,Cont_Status,Pay_Type,Product_Code,Customer_Name,DESCR,VENDOR from [payout].[dbo].[Exception_Base_File]  where EXCEPTION_NAME='EXCEPTION_41' and REQNNO is not null and EXCEPTION_STATUS='CONFIRMATION' and CONVERT (date ,spooldate,105) between '"
						+ startdate +"' and '" + enddate +"'";
		}
		System.out.println("query " + query);

		return jdbctemplate.query(query, new ResultSetExtractor<List<ConfiReqEmployerEmployeeModel>>() {
			@Override
			public List<ConfiReqEmployerEmployeeModel> extractData(ResultSet rs) throws SQLException, DataAccessException {
				List<ConfiReqEmployerEmployeeModel> studentList = new ArrayList<ConfiReqEmployerEmployeeModel>();
				while (rs.next()) {
					ConfiReqEmployerEmployeeModel student = new ConfiReqEmployerEmployeeModel(rs.getString(1), rs.getString(2), rs.getString(3),
							rs.getString(4), rs.getString(5), rs.getString(6), rs.getString(7), rs.getString(8),
							rs.getString(9), rs.getString(10),rs.getString(11),rs.getString(12), rs.getString(13),rs.getString(14));
					studentList.add(student);
				}
				return studentList;
			}
		});

	}

	@Override
	public List<Excep1LakhCheckClaimModel> Excep1LakhCheckClaimfile(String startdate, String enddate,String vendname,String splname) {

//		final String query = "select PRN_NO,EXCEPTION_NAME,EXCEPTION_POINT,EXCEPTION_ERROR,EXCEPTION_STATUS,amt,Client_no,Pymt_Type,Contract,Cont_Status,Pay_Type,A_CNo,IFSC,Product_Code,Customer_Name,Remark,Reason,DESCR,VENDOR,UploadStatus, AUDIT_REMARK from [payout].[dbo].[Exception_Base_File]  where DESCR='CLAIM CASE' and EXCEPTION_NAME not in ('EXCEPTION_38','EXCEPTION_41','EXCEPTION_40','EXCEPTION_27','EXCEPTION_3') and Action='PROCESS' and convert(date,Rec_Date,105) between '"
//				+ startdate +"' and '" + enddate +"'";
	
		 String query;
		if (!vendname.isEmpty() && !splname.isEmpty()) {
	        String[] vendorNames = vendname.split(",");
	        String[] spoolNames = splname.split(",");

	        StringBuilder vendorNameBuilder = new StringBuilder();
	        for (String name : vendorNames) {
	            vendorNameBuilder.append("'");
	            vendorNameBuilder.append(name.trim());
	            vendorNameBuilder.append("',");
	        }
	        String vendnameString = vendorNameBuilder.toString();
	        vendnameString = vendnameString.substring(0, vendnameString.length() - 1);

	        StringBuilder spoolNameBuilder = new StringBuilder();
	        for (String name : spoolNames) {
	            spoolNameBuilder.append("'");
	            spoolNameBuilder.append(name.trim());
	            spoolNameBuilder.append("',");
	        }
	        String splnameString = spoolNameBuilder.toString();
	        splnameString = splnameString.substring(0, splnameString.length() - 1);
        
		query = "select PRN_NO,EXCEPTION_NAME,EXCEPTION_POINT,EXCEPTION_ERROR,EXCEPTION_STATUS,amt,Client_no,Pymt_Type,Contract,Cont_Status,Pay_Type,A_CNo,IFSC,Product_Code,Customer_Name,Remark,Reason,DESCR,VENDOR,UploadStatus, AUDIT_REMARK from [payout].[dbo].[Exception_Base_File]  where DESCR='CLAIM CASE' and EXCEPTION_NAME not in ('EXCEPTION_38','EXCEPTION_41','EXCEPTION_40','EXCEPTION_27','EXCEPTION_3') and Action='PROCESS' and convert(date,spooldate,105) between '"+ startdate +"' and '" + enddate +"'  AND Vendor IN (" + vendnameString + ") AND spool IN (" + splnameString + ")";
		}else {
			query = "select PRN_NO,EXCEPTION_NAME,EXCEPTION_POINT,EXCEPTION_ERROR,EXCEPTION_STATUS,amt,Client_no,Pymt_Type,Contract,Cont_Status,Pay_Type,A_CNo,IFSC,Product_Code,Customer_Name,Remark,Reason,DESCR,VENDOR,UploadStatus, AUDIT_REMARK from [payout].[dbo].[Exception_Base_File]  where DESCR='CLAIM CASE' and EXCEPTION_NAME not in ('EXCEPTION_38','EXCEPTION_41','EXCEPTION_40','EXCEPTION_27','EXCEPTION_3') and Action='PROCESS' and convert(date,spooldate,105) between '"
					+ startdate +"' and '" + enddate +"'";
		}
		System.out.println("query " + query);

		return jdbctemplate.query(query, new ResultSetExtractor<List<Excep1LakhCheckClaimModel>>() {
			@Override
			public List<Excep1LakhCheckClaimModel> extractData(ResultSet rs) throws SQLException, DataAccessException {
				List<Excep1LakhCheckClaimModel> studentList = new ArrayList<Excep1LakhCheckClaimModel>();
				while (rs.next()) {
					Excep1LakhCheckClaimModel student = new Excep1LakhCheckClaimModel(rs.getString(1), rs.getString(2), rs.getString(3),
							rs.getString(4), rs.getString(5), rs.getString(6), rs.getString(7), rs.getString(8),
							rs.getString(9), rs.getString(10),rs.getString(11),rs.getString(12), rs.getString(13),rs.getString(14),rs.getString(15),
							rs.getString(16), rs.getString(17), rs.getString(18),rs.getString(19), rs.getString(20), rs.getString(21));
					studentList.add(student);
				}
				return studentList;
			}
		});

	}

	@Override
	public List<Excep1LakhCheckProdataModel> Excep1LakhCheckProdatafile(String startdate, String enddate,String vendname,String splname) {

//		final String query ="select PRN_NO,EXCEPTION_NAME,EXCEPTION_POINT,EXCEPTION_ERROR,EXCEPTION_STATUS,Amt,Client_no,Pymt_Type,Contract,Cont_Status,Pay_Type,A_CNo,IFSC,Product_Code,Customer_Name,Remark,Reason,DESCR,VENDOR,UploadStatus, AUDIT_REMARK from [payout].[dbo].[Exception_Base_File]  where amt > 100000 and DESCR !='CLAIM CASE' and VENDOR not in ('CAMS','DATAMATICS','3I - INFOTECH') and EXCEPTION_NAME not in ('EXCEPTION_38','EXCEPTION_41','EXCEPTION_40','EXCEPTION_27','EXCEPTION_3') and Action='PROCESS' and convert(date,Rec_Date,105) between '"
//				+ startdate +"' and '" + enddate +"'";
//		

		String query;
		
		if (!vendname.isEmpty() && !splname.isEmpty()) {
	        String[] vendorNames = vendname.split(",");
	        String[] spoolNames = splname.split(",");

	        StringBuilder vendorNameBuilder = new StringBuilder();
	        for (String name : vendorNames) {
	            vendorNameBuilder.append("'");
	            vendorNameBuilder.append(name.trim());
	            vendorNameBuilder.append("',");
	        }
	        String vendnameString = vendorNameBuilder.toString();
	        vendnameString = vendnameString.substring(0, vendnameString.length() - 1);

	        StringBuilder spoolNameBuilder = new StringBuilder();
	        for (String name : spoolNames) {
	            spoolNameBuilder.append("'");
	            spoolNameBuilder.append(name.trim());
	            spoolNameBuilder.append("',");
	        }
	        String splnameString = spoolNameBuilder.toString();
	        splnameString = splnameString.substring(0, splnameString.length() - 1);
        
		 query ="select PRN_NO,EXCEPTION_NAME,EXCEPTION_POINT,EXCEPTION_ERROR,EXCEPTION_STATUS,Amt,Client_no,Pymt_Type,Contract,Cont_Status,Pay_Type,A_CNo,IFSC,Product_Code,Customer_Name,Remark,Reason,DESCR,VENDOR,UploadStatus, AUDIT_REMARK from [payout].[dbo].[Exception_Base_File]  where amt > 100000 and DESCR !='CLAIM CASE' and VENDOR not in ('CAMS','DATAMATICS','3I - INFOTECH') and EXCEPTION_NAME not in ('EXCEPTION_38','EXCEPTION_41','EXCEPTION_40','EXCEPTION_27','EXCEPTION_3') and Action='PROCESS' and convert(date,spooldate,105) between '"+ startdate +"' and '" + enddate +"'  AND Vendor IN (" + vendnameString + ") AND spool IN (" + splnameString + ")";
		}
		else {
			 query ="select PRN_NO,EXCEPTION_NAME,EXCEPTION_POINT,EXCEPTION_ERROR,EXCEPTION_STATUS,Amt,Client_no,Pymt_Type,Contract,Cont_Status,Pay_Type,A_CNo,IFSC,Product_Code,Customer_Name,Remark,Reason,DESCR,VENDOR,UploadStatus, AUDIT_REMARK from [payout].[dbo].[Exception_Base_File]  where amt > 100000 and DESCR !='CLAIM CASE' and VENDOR not in ('CAMS','DATAMATICS','3I - INFOTECH') and EXCEPTION_NAME not in ('EXCEPTION_38','EXCEPTION_41','EXCEPTION_40','EXCEPTION_27','EXCEPTION_3') and Action='PROCESS' and convert(date,spooldate,105) between '"
						+ startdate +"' and '" + enddate +"'";
		}
		System.out.println("query " + query);

		return jdbctemplate.query(query, new ResultSetExtractor<List<Excep1LakhCheckProdataModel>>() {
			@Override
			public List<Excep1LakhCheckProdataModel> extractData(ResultSet rs) throws SQLException, DataAccessException {
				List<Excep1LakhCheckProdataModel> studentList = new ArrayList<Excep1LakhCheckProdataModel>();
				while (rs.next()) {
					Excep1LakhCheckProdataModel student = new Excep1LakhCheckProdataModel(rs.getString(1), rs.getString(2), rs.getString(3),
							rs.getString(4), rs.getString(5), rs.getString(6), rs.getString(7), rs.getString(8),
							rs.getString(9), rs.getString(10),rs.getString(11),rs.getString(12), rs.getString(13),rs.getString(14),rs.getString(15),
							rs.getString(16), rs.getString(17), rs.getString(18),rs.getString(19), rs.getString(20), rs.getString(21));
					studentList.add(student);
				}
				return studentList;
			}
		});

	}

	@Override
	public List<ExceptionClaimsProdataModel> ExceptionClaimsProdatafile(String startdate, String enddate,String vendname,String splname) {
//
//		final String query = "select PRN_NO,POLICY_NO,CLIENT_NO,EXCEPTION_NAME,EXCEPTION_STATUS,EXCEPTION_ERROR,VENDOR_ID,PAYAMT,CLNTNUM,REQNTYPE,PYMTSURC,PAY_TYPE,MAX_REC_DATE,COWNNUM,AGNTNUM,BANKACCKEY,BANKDESC,IFSC,SALUTL,LGIVNAME,LSURNAME,BNYCLT,CNTTYPE,CUST_INDICATOR,DESCR,ACCNT_BAL_LP_EO,ACCNT_BAL_LP_PS,ACCNT_BAL_LP_S,ACCNT_BAL_LP_MU,cACCNT_BAL_LN_LO,ACCNT_BAL_LC_AP,ACCNT_BAL_LC_ON,ACCNT_BAL_LE_BR,ACCNT_BAL_LC_CW from [payout].[dbo].[Bulk_Single_EXCP_Cases] where DESCR='CLAIM CASE' and convert(date,Rec_Date,105) between '"
//				+ startdate +"' and '" + enddate +"'";  up takycha ka upl_date
        
		String query;
		if (!vendname.isEmpty() && !splname.isEmpty()) {
	        String[] vendorNames = vendname.split(",");
	        String[] spoolNames = splname.split(",");

	        StringBuilder vendorNameBuilder = new StringBuilder();
	        for (String name : vendorNames) {
	            vendorNameBuilder.append("'");
	            vendorNameBuilder.append(name.trim());
	            vendorNameBuilder.append("',");
	        }
	        String vendnameString = vendorNameBuilder.toString();
	        vendnameString = vendnameString.substring(0, vendnameString.length() - 1);

	        StringBuilder spoolNameBuilder = new StringBuilder();
	        for (String name : spoolNames) {
	            spoolNameBuilder.append("'");
	            spoolNameBuilder.append(name.trim());
	            spoolNameBuilder.append("',");
	        }
	        String splnameString = spoolNameBuilder.toString();
	        splnameString = splnameString.substring(0, splnameString.length() - 1);
        
		
		 query = "select PRN_NO,POLICY_NO,CLIENT_NO,EXCEPTION_NAME,EXCEPTION_STATUS,EXCEPTION_ERROR,VENDOR_ID,PAYAMT,CLNTNUM,REQNTYPE,PYMTSURC,PAY_TYPE,MAX_REC_DATE,COWNNUM,AGNTNUM,BANKACCKEY,BANKDESC,IFSC,SALUTL,LGIVNAME,LSURNAME,BNYCLT,CNTTYPE,CUST_INDICATOR,DESCR,ACCNT_BAL_LP_EO,ACCNT_BAL_LP_PS,ACCNT_BAL_LP_S,ACCNT_BAL_LP_MU,cACCNT_BAL_LN_LO,ACCNT_BAL_LC_AP,ACCNT_BAL_LC_ON,ACCNT_BAL_LE_BR,ACCNT_BAL_LC_CW from [payout].[dbo].[Bulk_Single_EXCP_Cases] where DESCR='CLAIM CASE' and convert(date,upl_date,105) between '"+ startdate +"' and '" + enddate +"'  AND Vendor IN (" + vendnameString + ") AND spool IN (" + splnameString + ")";
		}
		else {

			 query = "select PRN_NO,POLICY_NO,CLIENT_NO,EXCEPTION_NAME,EXCEPTION_STATUS,EXCEPTION_ERROR,VENDOR_ID,PAYAMT,CLNTNUM,REQNTYPE,PYMTSURC,PAY_TYPE,MAX_REC_DATE,COWNNUM,AGNTNUM,BANKACCKEY,BANKDESC,IFSC,SALUTL,LGIVNAME,LSURNAME,BNYCLT,CNTTYPE,CUST_INDICATOR,DESCR,ACCNT_BAL_LP_EO,ACCNT_BAL_LP_PS,ACCNT_BAL_LP_S,ACCNT_BAL_LP_MU,cACCNT_BAL_LN_LO,ACCNT_BAL_LC_AP,ACCNT_BAL_LC_ON,ACCNT_BAL_LE_BR,ACCNT_BAL_LC_CW from [payout].[dbo].[Bulk_Single_EXCP_Cases] where DESCR='CLAIM CASE' and convert(date,upl_date,105) between '"
					+ startdate +"' and '" + enddate +"'";
		}
		System.out.println("query " + query);

		return jdbctemplate.query(query, new ResultSetExtractor<List<ExceptionClaimsProdataModel>>() {
			@Override
			public List<ExceptionClaimsProdataModel> extractData(ResultSet rs) throws SQLException, DataAccessException {
				List<ExceptionClaimsProdataModel> studentList = new ArrayList<ExceptionClaimsProdataModel>();
				while (rs.next()) {
					ExceptionClaimsProdataModel student = new ExceptionClaimsProdataModel(rs.getString(1), rs.getString(2), rs.getString(3),
							rs.getString(4), rs.getString(5), rs.getString(6), rs.getString(7), rs.getString(8),
							rs.getString(9), rs.getString(10),rs.getString(11),rs.getString(12), rs.getString(13),rs.getString(14),rs.getString(15),
							rs.getString(16), rs.getString(17), rs.getString(18),rs.getString(19), rs.getString(20), rs.getString(21),rs.getString(22),rs.getString(23),
							rs.getString(24), rs.getString(25), rs.getString(26),rs.getString(27), rs.getString(28), rs.getString(29),rs.getString(30),rs.getString(31), 
							rs.getString(32), rs.getString(33),rs.getString(34), rs.getString(35));
					studentList.add(student);
				}
				return studentList;
			}
		});

	}

	@Override
	public List<MedicalChargesNotDeductedModel> MedicalChargesNotDeductedfile(String startdate, String enddate,String vendname,String splname) {
//
//		final String query = "select CLNTNUM,REQNNO,CHEQNO,REQNTYPE,CHDRNUM,TTMPRCNO,CNTTYPE,PMISCCHG,PYMTSURC,DESCR,AREACDEMV from disbursalspoolcases where Medical='MAIl' and convert(date,date,105) between ' "
//		        + startdate +"' and '" + enddate +"'";
		
		String query;
		if (!vendname.isEmpty() && !splname.isEmpty()) {
	        String[] vendorNames = vendname.split(",");
	        String[] spoolNames = splname.split(",");

	        StringBuilder vendorNameBuilder = new StringBuilder();
	        for (String name : vendorNames) {
	            vendorNameBuilder.append("'");
	            vendorNameBuilder.append(name.trim());
	            vendorNameBuilder.append("',");
	        }
	        String vendnameString = vendorNameBuilder.toString();
	        vendnameString = vendnameString.substring(0, vendnameString.length() - 1);

	        StringBuilder spoolNameBuilder = new StringBuilder();
	        for (String name : spoolNames) {
	            spoolNameBuilder.append("'");
	            spoolNameBuilder.append(name.trim());
	            spoolNameBuilder.append("',");
	        }
	        String splnameString = spoolNameBuilder.toString();
	        splnameString = splnameString.substring(0, splnameString.length() - 1);
        
		
		 query = "select CLNTNUM,REQNNO,CHEQNO,REQNTYPE,CHDRNUM,TTMPRCNO,CNTTYPE,PMISCCHG,PYMTSURC,DESCR,AREACDEMV from disbursalspoolcases where Medical='MAIl' and convert(date,date,105) between ' "+ startdate +"' and '" + enddate +"'  AND Vendor IN (" + vendnameString + ") AND spool IN (" + splnameString + ")";
		}
		else {
			 query = "select CLNTNUM,REQNNO,CHEQNO,REQNTYPE,CHDRNUM,TTMPRCNO,CNTTYPE,PMISCCHG,PYMTSURC,DESCR,AREACDEMV from disbursalspoolcases where Medical='MAIl' and convert(date,date,105) between ' "
				        + startdate +"' and '" + enddate +"'";
		}
		System.out.println("query " + query);


		return jdbctemplate.query(query, new ResultSetExtractor<List<MedicalChargesNotDeductedModel>>() {
			@Override
			public List<MedicalChargesNotDeductedModel> extractData(ResultSet rs) throws SQLException, DataAccessException {
				List<MedicalChargesNotDeductedModel> studentList = new ArrayList<MedicalChargesNotDeductedModel>();
				while (rs.next()) {
					MedicalChargesNotDeductedModel student = new MedicalChargesNotDeductedModel(rs.getString(1), rs.getString(2), rs.getString(3),
							rs.getString(4), rs.getString(5), rs.getString(6), rs.getString(7), rs.getString(8),
							rs.getString(9), rs.getString(10),rs.getString(11));
					studentList.add(student);
				}
				return studentList;
			}
		});

	}

	@Override
	public List<ServicingPoliciesMWPAModel> ServicingPoliciesMWPAfile(String startdate, String enddate,String vendname,String splname) {

//		final String query = "select PRN_NO,EXCEPTION_NAME,EXCEPTION_POINT,EXCEPTION_ERROR,Amt,Client_no,Pymt_Type,Contract,Cont_Status,Pay_Type,Product_Code,Customer_Name,DESCR,VENDOR from [payout].[dbo].[Exception_Base_File]   where EXCEPTION_NAME='EXCEPTION_40' and EXCEPTION_STATUS='Confirmation' and REQNNO is not null and convert(date,Rec_Date,105) between '"
//				+ startdate +"' and '" + enddate +"'";
		 String query;
		
		if (!vendname.isEmpty() && !splname.isEmpty()) {
	        String[] vendorNames = vendname.split(",");
	        String[] spoolNames = splname.split(",");

	        StringBuilder vendorNameBuilder = new StringBuilder();
	        for (String name : vendorNames) {
	            vendorNameBuilder.append("'");
	            vendorNameBuilder.append(name.trim());
	            vendorNameBuilder.append("',");
	        }
	        String vendnameString = vendorNameBuilder.toString();
	        vendnameString = vendnameString.substring(0, vendnameString.length() - 1);

	        StringBuilder spoolNameBuilder = new StringBuilder();
	        for (String name : spoolNames) {
	            spoolNameBuilder.append("'");
	            spoolNameBuilder.append(name.trim());
	            spoolNameBuilder.append("',");
	        }
	        String splnameString = spoolNameBuilder.toString();
	        splnameString = splnameString.substring(0, splnameString.length() - 1);
        
        
		 query = "select PRN_NO,EXCEPTION_NAME,EXCEPTION_POINT,EXCEPTION_ERROR,Amt,Client_no,Pymt_Type,Contract,Cont_Status,Pay_Type,Product_Code,Customer_Name,DESCR,VENDOR from [payout].[dbo].[Exception_Base_File]   where EXCEPTION_NAME='EXCEPTION_40' and EXCEPTION_STATUS='Confirmation' and REQNNO is not null and convert(date,spooldate,105) between '"+ startdate +"' and '" + enddate +"'  AND Vendor IN (" + vendnameString + ") AND spool IN (" + splnameString + ")";
		}
		else {
			query = "select PRN_NO,EXCEPTION_NAME,EXCEPTION_POINT,EXCEPTION_ERROR,Amt,Client_no,Pymt_Type,Contract,Cont_Status,Pay_Type,Product_Code,Customer_Name,DESCR,VENDOR from [payout].[dbo].[Exception_Base_File]   where EXCEPTION_NAME='EXCEPTION_40' and EXCEPTION_STATUS='Confirmation' and REQNNO is not null and convert(date,spooldate,105) between '"
					+ startdate +"' and '" + enddate +"'";
		}
		System.out.println("query " + query);

		return jdbctemplate.query(query, new ResultSetExtractor<List<ServicingPoliciesMWPAModel>>() {
			@Override
			public List<ServicingPoliciesMWPAModel> extractData(ResultSet rs) throws SQLException, DataAccessException {
				List<ServicingPoliciesMWPAModel> studentList = new ArrayList<ServicingPoliciesMWPAModel>();
				while (rs.next()) {
					ServicingPoliciesMWPAModel student = new ServicingPoliciesMWPAModel(rs.getString(1), rs.getString(2), rs.getString(3),
							rs.getString(4), rs.getString(5), rs.getString(6), rs.getString(7), rs.getString(8),
							rs.getString(9), rs.getString(10),rs.getString(11),rs.getString(12), rs.getString(13),rs.getString(14));
					studentList.add(student);
				}
				return studentList;
			}
		});

	}

	@Override
	public List<EFTControlImplementedExcepLevelModel> EFTcontrolimplementedExcepLevelfile(String startdate,String enddate,String vendname,String splname
			) {

//		final String query = "select REQNNO,PAYAMT, CLNTNUM,PYMTSURC,CHDRNUM,Cont_Status,REQNTYPE,CNTTYPE,CTYPEDES,Customer_Name,DESCR,Vendor,PymtTYpe,date from disbursalspoolcases where PymtTYpe is not null and REQNTYPE!='A' and convert(date,date,105) between '"
//				+ startdate +"' and '" + enddate +"'";
		 String query;
		if (!vendname.isEmpty() && !splname.isEmpty()) {
	        String[] vendorNames = vendname.split(",");
	        String[] spoolNames = splname.split(",");

	        StringBuilder vendorNameBuilder = new StringBuilder();
	        for (String name : vendorNames) {
	            vendorNameBuilder.append("'");
	            vendorNameBuilder.append(name.trim());
	            vendorNameBuilder.append("',");
	        }
	        String vendnameString = vendorNameBuilder.toString();
	        vendnameString = vendnameString.substring(0, vendnameString.length() - 1);

	        StringBuilder spoolNameBuilder = new StringBuilder();
	        for (String name : spoolNames) {
	            spoolNameBuilder.append("'");
	            spoolNameBuilder.append(name.trim());
	            spoolNameBuilder.append("',");
	        }
	        String splnameString = spoolNameBuilder.toString();
	        splnameString = splnameString.substring(0, splnameString.length() - 1);
        
        
		 query = "select REQNNO,PAYAMT, CLNTNUM,PYMTSURC,CHDRNUM,Cont_Status,REQNTYPE,CNTTYPE,CTYPEDES,Customer_Name,DESCR,Vendor,PymtTYpe,date from disbursalspoolcases where PymtTYpe is not null and REQNTYPE!='A' and convert(date,date,105) between '"+ startdate +"' and '" + enddate +"'  AND Vendor IN (" + vendnameString + ") AND spool IN (" + splnameString + ")";
		}else {
			 query = "select REQNNO,PAYAMT, CLNTNUM,PYMTSURC,CHDRNUM,Cont_Status,REQNTYPE,CNTTYPE,CTYPEDES,Customer_Name,DESCR,Vendor,PymtTYpe,date from disbursalspoolcases where PymtTYpe is not null and REQNTYPE!='A' and convert(date,date,105) between '"
						+ startdate +"' and '" + enddate +"'";
		}
		
		System.out.println("query " + query);

		return jdbctemplate.query(query, new ResultSetExtractor<List<EFTControlImplementedExcepLevelModel>>() {
			@Override
			public List<EFTControlImplementedExcepLevelModel> extractData(ResultSet rs) throws SQLException, DataAccessException {
				List<EFTControlImplementedExcepLevelModel> studentList = new ArrayList<EFTControlImplementedExcepLevelModel>();
				while (rs.next()) {
					EFTControlImplementedExcepLevelModel student = new EFTControlImplementedExcepLevelModel(rs.getString(1), rs.getString(2), rs.getString(3),
							rs.getString(4), rs.getString(5), rs.getString(6), rs.getString(7), rs.getString(8),
							rs.getString(9), rs.getString(10),rs.getString(11),rs.getString(12), rs.getString(13));
					studentList.add(student);
				}
				return studentList;
			}
		});

	}

	@Override
	public List<ExceptionDiscrepancyReporPDModel> ExceptionDiscrepancyReporPDfile(String startdate, String enddate,String vendname,String splname) {

//		final String query = "select PRN_NO,EXCEPTION_NAME,EXCEPTION_POINT,EXCEPTION_ERROR,EXCEPTION_STATUS,CREATED_ON,Amt,Client_no,Pymt_Type,Contract,Cont_Status,Pay_Type,LA_Owner,Assignee_No,A_CNo,IFSC,Bank_Name,Beneficy_No,Product_Code,Product_Name,Fund_Source,Cust_Indicator,Cust_Ind_Remark,STATUS,Customer_Name,Remark,Action,Reason,Reversal_Remark,DESCR,VENDOR,OWNERSHIP,INSTRCUTION,cordys_vendor,mail_sub,LPEO,LPPS,LPS,LPMU,LN_LO,LCAP,LCON,LEBR,LCCW,Pay_Type,ReceiptDate,Rec_Date,Aging,UploadStatus from [payout].[dbo].[Exception_Base_File]  where EXCEPTION_STATUS='CONFIRMATION' and vendor not in ('CAMS','DATAMATICS','3I - INFOTECH','IPRU') and EXCEPTION_NAME not in ('EXCEPTION_41','EXCEPTION_40','EXCEPTION_44','EXCEPTION_27','EXCEPTION_3','EXCEPTION_45') and REQNNO is not null and convert(date,Rec_Date,105) between '"
//				+ startdate +"' and '" + enddate +"'";
		
		String query;
		if (!vendname.isEmpty() && !splname.isEmpty()) {
	        String[] vendorNames = vendname.split(",");
	        String[] spoolNames = splname.split(",");

	        StringBuilder vendorNameBuilder = new StringBuilder();
	        for (String name : vendorNames) {
	            vendorNameBuilder.append("'");
	            vendorNameBuilder.append(name.trim());
	            vendorNameBuilder.append("',");
	        }
	        String vendnameString = vendorNameBuilder.toString();
	        vendnameString = vendnameString.substring(0, vendnameString.length() - 1);

	        StringBuilder spoolNameBuilder = new StringBuilder();
	        for (String name : spoolNames) {
	            spoolNameBuilder.append("'");
	            spoolNameBuilder.append(name.trim());
	            spoolNameBuilder.append("',");
	        }
	        String splnameString = spoolNameBuilder.toString();
	        splnameString = splnameString.substring(0, splnameString.length() - 1);
        
           query = "select PRN_NO,EXCEPTION_NAME,EXCEPTION_POINT,EXCEPTION_ERROR,EXCEPTION_STATUS,CREATED_ON,Amt,Client_no,Pymt_Type,Contract,Cont_Status,Pay_Type,LA_Owner,Assignee_No,A_CNo,IFSC,Bank_Name,Beneficy_No,Product_Code,Product_Name,Fund_Source,Cust_Indicator,Cust_Ind_Remark,STATUS,Customer_Name,Remark,Action,Reason,Reversal_Remark,DESCR,VENDOR,OWNERSHIP,INSTRCUTION,cordys_vendor,mail_sub,LPEO,LPPS,LPS,LPMU,LN_LO,LCAP,LCON,LEBR,LCCW,Pay_Type,ReceiptDate,Rec_Date,Aging,UploadStatus from [payout].[dbo].[Exception_Base_File]  where EXCEPTION_STATUS='CONFIRMATION' and vendor not in ('CAMS','DATAMATICS','3I - INFOTECH','IPRU') and EXCEPTION_NAME not in ('EXCEPTION_41','EXCEPTION_40','EXCEPTION_44','EXCEPTION_27','EXCEPTION_3','EXCEPTION_45') and REQNNO is not null and convert(date,spooldate,105) between '"+ startdate +"' and '" + enddate +"'  AND Vendor IN (" + vendnameString + ") AND spool IN (" + splnameString + ")";
		}
		else {
			 query = "select PRN_NO,EXCEPTION_NAME,EXCEPTION_POINT,EXCEPTION_ERROR,EXCEPTION_STATUS,CREATED_ON,Amt,Client_no,Pymt_Type,Contract,Cont_Status,Pay_Type,LA_Owner,Assignee_No,A_CNo,IFSC,Bank_Name,Beneficy_No,Product_Code,Product_Name,Fund_Source,Cust_Indicator,Cust_Ind_Remark,STATUS,Customer_Name,Remark,Action,Reason,Reversal_Remark,DESCR,VENDOR,OWNERSHIP,INSTRCUTION,cordys_vendor,mail_sub,LPEO,LPPS,LPS,LPMU,LN_LO,LCAP,LCON,LEBR,LCCW,Pay_Type,ReceiptDate,Rec_Date,Aging,UploadStatus from [payout].[dbo].[Exception_Base_File]  where EXCEPTION_STATUS='CONFIRMATION' and vendor not in ('CAMS','DATAMATICS','3I - INFOTECH','IPRU') and EXCEPTION_NAME not in ('EXCEPTION_41','EXCEPTION_40','EXCEPTION_44','EXCEPTION_27','EXCEPTION_3','EXCEPTION_45') and REQNNO is not null and convert(date,spooldate,105) between '"
						+ startdate +"' and '" + enddate +"'";
		}
		System.out.println("query " + query);


				
				return jdbctemplate.query(query, new ResultSetExtractor<List<ExceptionDiscrepancyReporPDModel>>() {
			@Override
			public List<ExceptionDiscrepancyReporPDModel> extractData(ResultSet rs) throws SQLException, DataAccessException {
				List<ExceptionDiscrepancyReporPDModel> studentList = new ArrayList<ExceptionDiscrepancyReporPDModel>();
				while (rs.next()) {
					ExceptionDiscrepancyReporPDModel student = new ExceptionDiscrepancyReporPDModel(rs.getString(1), rs.getString(2),
							rs.getString(3), rs.getString(4), rs.getString(5), rs.getString(6), rs.getString(7),
							rs.getString(8), rs.getString(9), rs.getString(10), rs.getString(11), rs.getString(12),
							rs.getString(13), rs.getString(14), rs.getString(15), rs.getString(16), rs.getString(17),
							rs.getString(18), rs.getString(19), rs.getString(20), rs.getString(21), rs.getString(22),
							rs.getString(23), rs.getString(24), rs.getString(25), rs.getString(26), rs.getString(27),
							rs.getString(28), rs.getString(29), rs.getString(30), rs.getString(31), rs.getString(32),
							rs.getString(33), rs.getString(34), rs.getString(35), rs.getString(36), rs.getString(37),
							rs.getString(38), rs.getString(39), rs.getString(40), rs.getString(41), rs.getString(42),
							rs.getString(43), rs.getString(44), rs.getString(45), rs.getString(46), rs.getString(47),
							rs.getString(48), rs.getString(49));
					studentList.add(student);
				}
				return studentList;
			}
		});

	}
    
	
	@Override
	public List<BoModel> Bofile(String startdate, String enddate,String vendname,String splname) {
		
		String query;

		if (!vendname.isEmpty() && !splname.isEmpty()) {
	        String[] vendorNames = vendname.split(",");
	        String[] spoolNames = splname.split(",");

	        StringBuilder vendorNameBuilder = new StringBuilder();
	        for (String name : vendorNames) {
	            vendorNameBuilder.append("'");
	            vendorNameBuilder.append(name.trim());
	            vendorNameBuilder.append("',");
	        }
	        String vendnameString = vendorNameBuilder.toString();
	        vendnameString = vendnameString.substring(0, vendnameString.length() - 1);

	        StringBuilder spoolNameBuilder = new StringBuilder();
	        for (String name : spoolNames) {
	            spoolNameBuilder.append("'");
	            spoolNameBuilder.append(name.trim());
	            spoolNameBuilder.append("',");
	        }
	        String splnameString = spoolNameBuilder.toString();
	        splnameString = splnameString.substring(0, splnameString.length() - 1);
        
          query = "select CHDRNUM from disbursalspoolcases   where  pymtTypeBoRun='BO Run' and convert(date,date,105) between '"	+ startdate +"' and '" + enddate +"'  AND Vendor IN (" + vendnameString + ") AND spool IN (" + splnameString + ")";
		}
		else {
	          query = "select CHDRNUM from disbursalspoolcases   where  pymtTypeBoRun='BO Run' and convert(date,date,105) between '"	+ startdate +"' and '" + enddate +"'";

		}
		System.out.println("query " + query);

		return jdbctemplate.query(query, new ResultSetExtractor<List<BoModel>>() {
			@Override
			public List<BoModel> extractData(ResultSet rs) throws SQLException, DataAccessException {
				List<BoModel> studentList = new ArrayList<BoModel>();
				while (rs.next()) {
					BoModel student = new BoModel(rs.getString(1));
					studentList.add(student);
				}
				return studentList;
			}
		});

	}

	@Override
	public List<UploadSingleExceptionBulkModel> UploadSingleExceptionBulkfile(String startdate, String enddate,String vendname,String splname) {
		
		 
//
//		final String query = "select PRN_NO,EXCEPTION_NAME,[Action],Remark  from [payout].[dbo].[Exception_Base_File]  where EXCEPTION_STATUS='CONFIRMATION' and REQNNO is not null  and convert(date,Rec_Date,105) between '"
//				+ startdate +"' and '" + enddate +"'";
		
		String query;
		
		if (!vendname.isEmpty() && !splname.isEmpty()) {
	        String[] vendorNames = vendname.split(",");
	        String[] spoolNames = splname.split(",");

	        StringBuilder vendorNameBuilder = new StringBuilder();
	        for (String name : vendorNames) {
	            vendorNameBuilder.append("'");
	            vendorNameBuilder.append(name.trim());
	            vendorNameBuilder.append("',");
	        }
	        String vendnameString = vendorNameBuilder.toString();
	        vendnameString = vendnameString.substring(0, vendnameString.length() - 1);

	        StringBuilder spoolNameBuilder = new StringBuilder();
	        for (String name : spoolNames) {
	            spoolNameBuilder.append("'");
	            spoolNameBuilder.append(name.trim());
	            spoolNameBuilder.append("',");
	        }
	        String splnameString = spoolNameBuilder.toString();
	        splnameString = splnameString.substring(0, splnameString.length() - 1);
        
            query = "select PRN_NO,EXCEPTION_NAME,[Action],Remark  from [payout].[dbo].[Exception_Base_File]  where EXCEPTION_STATUS='CONFIRMATION' and REQNNO is not null  and convert(date,spooldate,105) between '"+ startdate +"' and '" + enddate +"'  AND Vendor IN (" + vendnameString + ") AND spool IN (" + splnameString + ")";
		}
		else {
			query = "select PRN_NO,EXCEPTION_NAME,[Action],Remark  from [payout].[dbo].[Exception_Base_File]  where EXCEPTION_STATUS='CONFIRMATION' and REQNNO is not null  and convert(date,spooldate,105) between '"
					+ startdate +"' and '" + enddate +"'";
		}
		System.out.println("query " + query);

				
				return jdbctemplate.query(query, new ResultSetExtractor<List<UploadSingleExceptionBulkModel>>() {
			@Override
			public List<UploadSingleExceptionBulkModel> extractData(ResultSet rs) throws SQLException, DataAccessException {
				List<UploadSingleExceptionBulkModel> studentList = new ArrayList<UploadSingleExceptionBulkModel>();
				while (rs.next()) {
					UploadSingleExceptionBulkModel student = new UploadSingleExceptionBulkModel(rs.getString(1), rs.getString(2),
							rs.getString(3), rs.getString(4));
					studentList.add(student);
				}
				return studentList;
			}
		});
		}
	
			
		

	



	@Override
	public List<ProcessConNpsExcepModel> ProcessConNpsExcepModelfile(String startdate, String enddate,String vendname,String splname) {
//
//		final String query = "select PRN_NO,EXCEPTION_NAME,EXCEPTION_POINT,EXCEPTION_ERROR,Amt,Client_no,Pymt_Type,Contract,Cont_Status,Pay_Type,Product_Code,Customer_Name,DESCR,VENDOR from [payout].[dbo].[Exception_Base_File]  where EXCEPTION_STATUS='CONFIRMATION' and EXCEPTION_NAME = 'EXCEPTION_45' and REQNNO is not null and convert(date,Rec_Date,105) between '"
//				+ startdate +"' and '" + enddate +"'";
		String query;
		if (!vendname.isEmpty() && !splname.isEmpty()) {
	        String[] vendorNames = vendname.split(",");
	        String[] spoolNames = splname.split(",");

	        StringBuilder vendorNameBuilder = new StringBuilder();
	        for (String name : vendorNames) {
	            vendorNameBuilder.append("'");
	            vendorNameBuilder.append(name.trim());
	            vendorNameBuilder.append("',");
	        }
	        String vendnameString = vendorNameBuilder.toString();
	        vendnameString = vendnameString.substring(0, vendnameString.length() - 1);

	        StringBuilder spoolNameBuilder = new StringBuilder();
	        for (String name : spoolNames) {
	            spoolNameBuilder.append("'");
	            spoolNameBuilder.append(name.trim());
	            spoolNameBuilder.append("',");
	        }
	        String splnameString = spoolNameBuilder.toString();
	        splnameString = splnameString.substring(0, splnameString.length() - 1);


		  query = "select PRN_NO,EXCEPTION_NAME,EXCEPTION_POINT,EXCEPTION_ERROR,Amt,Client_no,Pymt_Type,Contract,Cont_Status,Pay_Type,Product_Code,Customer_Name,DESCR,VENDOR from [payout].[dbo].[Exception_Base_File]  where EXCEPTION_STATUS='CONFIRMATION' and EXCEPTION_NAME = 'EXCEPTION_45' and REQNNO is not null and convert(date,spooldate,105) between '"+ startdate +"' and '" + enddate +"'  AND Vendor IN (" + vendnameString + ") AND spool IN (" + splnameString + ")";
		}
		else {

			  query = "select PRN_NO,EXCEPTION_NAME,EXCEPTION_POINT,EXCEPTION_ERROR,Amt,Client_no,Pymt_Type,Contract,Cont_Status,Pay_Type,Product_Code,Customer_Name,DESCR,VENDOR from [payout].[dbo].[Exception_Base_File]  where EXCEPTION_STATUS='CONFIRMATION' and EXCEPTION_NAME = 'EXCEPTION_45' and REQNNO is not null and convert(date,spooldate,105) between '"
					+ startdate +"' and '" + enddate +"'";
		}
		System.out.println("query " + query);

				
				return jdbctemplate.query(query, new ResultSetExtractor<List<ProcessConNpsExcepModel>>() {
			@Override
			public List<ProcessConNpsExcepModel> extractData(ResultSet rs) throws SQLException, DataAccessException {
				List<ProcessConNpsExcepModel> studentList = new ArrayList<ProcessConNpsExcepModel>();
				while (rs.next()) {
					ProcessConNpsExcepModel student = new ProcessConNpsExcepModel(rs.getString(1), rs.getString(2),
							rs.getString(3), rs.getString(4), rs.getString(5), rs.getString(6), rs.getString(7),
							rs.getString(8), rs.getString(9), rs.getString(10), rs.getString(11), rs.getString(12),
							rs.getString(13), rs.getString(14));
					studentList.add(student);
				}
				return studentList;
			}
		});

	}

	@Override
	public List<ConfirmReqEleTdsCasesModel> ConfirmReqEleTdsCasesfile(String startdate, String enddate,String vendname,String splname) {

//		final String query = "select PRN_NO,Client_no,Pymt_Type,Contract,Cont_Status,Pay_Type,Product_Code,Customer_Name,DESCR,VENDOR from [payout].[dbo].[Exception_Base_File]  where EXCEPTION_STATUS='CONFIRMATION' and EXCEPTION_NAME = 'EXCEPTION_45' and REQNNO is not null and convert(date,Rec_Date,105) between '"
//				+ startdate +"' and '" + enddate +"'";
//		
		String query;
		
		 if (!vendname.isEmpty() && !splname.isEmpty()) {
		        String[] vendorNames = vendname.split(",");
		        String[] spoolNames = splname.split(",");

		        StringBuilder vendorNameBuilder = new StringBuilder();
		        for (String name : vendorNames) {
		            vendorNameBuilder.append("'");
		            vendorNameBuilder.append(name.trim());
		            vendorNameBuilder.append("',");
		        }
		        String vendnameString = vendorNameBuilder.toString();
		        vendnameString = vendnameString.substring(0, vendnameString.length() - 1);

		        StringBuilder spoolNameBuilder = new StringBuilder();
		        for (String name : spoolNames) {
		            spoolNameBuilder.append("'");
		            spoolNameBuilder.append(name.trim());
		            spoolNameBuilder.append("',");
		        }
		        String splnameString = spoolNameBuilder.toString();
		        splnameString = splnameString.substring(0, splnameString.length() - 1);
		        
		        query = "select PRN_NO,Client_no,Pymt_Type,Contract,Cont_Status,Pay_Type,Product_Code,Customer_Name,DESCR,VENDOR from [payout].[dbo].[Exception_Base_File]  where EXCEPTION_STATUS='CONFIRMATION' and EXCEPTION_NAME = 'EXCEPTION_45' and REQNNO is not null and convert(date,spooldate,105) between '"+ startdate +"' and '" + enddate +"'  AND Vendor IN (" + vendnameString + ") AND spool IN (" + splnameString + ")";
		 }
		 else {
		        query = "select PRN_NO,Client_no,Pymt_Type,Contract,Cont_Status,Pay_Type,Product_Code,Customer_Name,DESCR,VENDOR from [payout].[dbo].[Exception_Base_File]  where EXCEPTION_STATUS='CONFIRMATION' and EXCEPTION_NAME = 'EXCEPTION_45' and REQNNO is not null and convert(date,spooldate,105) between '"
				+ startdate +"' and '" + enddate +"'";
		 }

		System.out.println("query " + query);

				
				return jdbctemplate.query(query, new ResultSetExtractor<List<ConfirmReqEleTdsCasesModel>>() {
			@Override
			public List<ConfirmReqEleTdsCasesModel> extractData(ResultSet rs) throws SQLException, DataAccessException {
				List<ConfirmReqEleTdsCasesModel> studentList = new ArrayList<ConfirmReqEleTdsCasesModel>();
				while (rs.next()) {
					ConfirmReqEleTdsCasesModel student = new ConfirmReqEleTdsCasesModel(rs.getString(1), rs.getString(2),
							rs.getString(3), rs.getString(4), rs.getString(5), rs.getString(6), rs.getString(7),
							rs.getString(8), rs.getString(9), rs.getString(10), rs.getString(11), rs.getString(12),
							rs.getString(13), rs.getString(14));
					studentList.add(student);
				}
				return studentList;
			}
		});

	}



	

	




	@Override
	public boolean setlUsername(String uname) {
		
		System.out.println("username is....."+uname);
		
		jdbctemplate.update("update [payout].[dbo].[Bulk_Single_EXCP_Cases] set uploadId = ? where uploadId is null",uname);
		
		return true;
	}



	@Override
	public List<SpoolModel> spoolonedata() {
		
		List<SpoolModel> l=new ArrayList<>();
		l= jdbctemplate.query("SELECT DISTINCT spool FROM disbursalspoolcases", new showspool());
		return l;
		
		
	}
	
	private static class showspool implements RowMapper<SpoolModel> {

		@Override
		public SpoolModel mapRow(ResultSet rs, int rowNum) throws SQLException {
			SpoolModel  SpoolMo= new  SpoolModel();
			SpoolMo.setSpool(rs.getString(1));
			
			
			return SpoolMo;
		}
		
	
		
	}

	@Override
	public List<VendorModel> vendoronedata() {
		 
		List<VendorModel> p=new ArrayList<>();
		p= jdbctemplate.query("SELECT DISTINCT vendor FROM disbursalspoolcases", new showVendor());
		return p;
	}
      
	private static class showVendor implements  RowMapper<VendorModel> {

		@Override
		public VendorModel mapRow(ResultSet rs, int rowNum) throws SQLException {
			VendorModel VendorMo=new VendorModel();
			VendorMo.setVendor(rs.getString(1));
			
			return VendorMo;
			
		}
		
		
}




	
	

	

}
