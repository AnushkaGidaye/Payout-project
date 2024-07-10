package com.prodata.Payoutprocess.repo.impl;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.DataAccessException;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.ResultSetExtractor;
import org.springframework.jdbc.core.namedparam.MapSqlParameterSource;
import org.springframework.jdbc.core.namedparam.NamedParameterJdbcTemplate;
import org.springframework.jdbc.core.namedparam.SqlParameterSource;
import org.springframework.stereotype.Service;

import com.prodata.Payoutprocess.model.ChequeReprocessingModel;
import com.prodata.Payoutprocess.model.GroupAsiaModel;
import com.prodata.Payoutprocess.repo.GroupAsiaRepo;

@Service
public class GroupAsiaRepoImpl implements GroupAsiaRepo {
	@Autowired
	JdbcTemplate jdbcTemplate;

	@Autowired
	NamedParameterJdbcTemplate jdbctemplate;

	@Override
	public List<String> fetchFileName() {

		return jdbcTemplate.queryForList(
				"select [fileName] from [payout].[dbo].[tbl_GropAsiaUploadFileName] where flag='Y'", String.class);
	}

	@Override
	public List<String> exportFileName() {
		return jdbcTemplate.queryForList(
				"select [fileName] from [payout].[dbo].[tbl_GropAsiaExportFileName] where flag='Y'", String.class);
	}

//================================================================================================================================
	@Override
	public String insertBoMaster(String query, List<MapSqlParameterSource> params) {
		int[] rowAff = jdbctemplate.batchUpdate(query, params.toArray(new SqlParameterSource[params.size()]));
		return rowAff.toString();
	}

	@Override
	public String insertSpool(String query, List<MapSqlParameterSource> params) {
		int[] rowAff = jdbctemplate.batchUpdate(query, params.toArray(new SqlParameterSource[params.size()]));
		return rowAff.toString();
	}

	@Override
	public String insertDiscrpancy(String query, List<MapSqlParameterSource> params) {
		int[] rowAff = jdbctemplate.batchUpdate(query, params.toArray(new SqlParameterSource[params.size()]));
		return rowAff.toString();
	}

	@Override
	public String insertReOne(String query, List<MapSqlParameterSource> params) {
		int[] rowAff = jdbctemplate.batchUpdate(query, params.toArray(new SqlParameterSource[params.size()]));
		return rowAff.toString();
	}

	@Override
	public String insertMasterCode(String query, List<MapSqlParameterSource> params) {
		int[] rowAff = jdbctemplate.batchUpdate(query, params.toArray(new SqlParameterSource[params.size()]));
		return rowAff.toString();
	}

	@Override
	public String insertMasterChecklist(String query, List<MapSqlParameterSource> params) {
		int[] rowAff = jdbctemplate.batchUpdate(query, params.toArray(new SqlParameterSource[params.size()]));
		return rowAff.toString();
	}

	@Override
	public String insertIpl(String query, List<MapSqlParameterSource> params) {
		int[] rowAff = jdbctemplate.batchUpdate(query, params.toArray(new SqlParameterSource[params.size()]));
		return rowAff.toString();
	}

	@Override
	public String insertSpoolG(String query, List<MapSqlParameterSource> params) {
		int[] rowAff = jdbctemplate.batchUpdate(query, params.toArray(new SqlParameterSource[params.size()]));
		return rowAff.toString();
	}

//================================================================================================================================

	@Override
	public boolean executequery() {

		jdbcTemplate.update(
				"insert into [payout].[dbo].[tbl_GrpAsiaMasterFile] (PAYDATE, AUTHDATE, CLNTNUM, REQNNO, CHEQNO, PAYAMT, REQNTYPE, CHDRNUM, TTMPRCNO, SALUTL, \r\n"
						+ "LGIVNAME, LSURNAME, CLTADDR01, CLTADDR02, CLTADDR03, CLTADDR04, CLTADDR05, LANDMARK, CLTPCODE, RMBLPHONE, STDHOME01, STDHOME02, HOMEPH01,\r\n"
						+ "HOMEPH02, DESCRIPTION, CNTTYPE, CTYPEDES, AGNTNUM, AGGIVNAME, AGSURNAME, AGNTAD01, AGNTAD02, AGNTAD03, AGNTAD04, AGNTAD05, LNDMARK, PCODE, \r\n"
						+ "GROSSPREM, PMISCCHG, SDUTY, ASGNIND, CPDATE, SINSTAMT, APLNNO, PTDATE, SPLINDIC, MBNKREF, RSTAFLAG, RINTERNET, EMAILOFF, AGSTDHOM01, \r\n"
						+ "AGSTDHOM02, AGHOMEPH01, AGHOMEPH02, AGEMAILOFF, PYMTSURC, ADSC01, ADSC02, ADSC03, ADSC04, ADSC05, ADSC06, ADSC07, ADSC08, ADSC09, ADSC10, \r\n"
						+ "FOR_ATT_OF, NETAMT, BANKACCKEY, IFSC, BANKKEY, BANKDESC, FUND_AMOUNT, BRANCHDESC, BANKACCDSC, REMITTYPE, RECDATE, AUTHCODE, COLLAMT, \r\n"
						+ "MONIES_DATE, PTRNEFF, DESCR, REGISTER, BRHDESC, BANKCODE, STATCODE, AREACDEMV, COWNNUM, ASGNNUM, BNYCLT, PRMDETAILS, MLRESIND, CHDRSTCD_E, \r\n"
						+ "NOTELINE01, NOTELINE02, NOTELINE03, NOTELINE04, NOTELINE05, ZISOLNAME, TDSTOT, GROSS, AGCLNTNUM, ZMASTRCD, LANNO, FNDAMT, BONUS_AMT, SURRVAL,\r\n"
						+ "STAXAMT, GSVALUE, TAXAMT, HSURVAL, CHGFLAG, ZTRANVAL, VALIDFLAG, VIP, LOANVALUE, TDTOT, ZFLAG, FLAG, PFLAG, RECPTDT, PAYTYPE, ZORGAMT01, \r\n"
						+ "ZORGAMT02, ZORGAMT03, ZORGAMT04, ZORGAMT05, ZORGAMT06, ZORGAMT07, ZORGAMT08, ZORGAMT09, SRCEBUS, RTAXIDNUM, GRUPNUM, CLTTYPE, ANNAMNT, \r\n"
						+ "SUMINS, ZRTOPUSUM, OCCDATE, BNFAMT, RISK_CESS_DATE, LINSNAME, PYMT, INSTPREM, FLAGA, ZSUBAMT01, ZSUBAMT02, ZSUBAMT03, ZSUBAMT04, ZSUBAMT05, \r\n"
						+ "ZSUBAMT06, ZSUBAMT07, ZSUBAMT08, ZSUBAMT09, ZSUBAMT10, REQNBCDE, DISHNRCHG, DISHRSUSP, TRANDESC, RDOCNUM, ZUPIID, CHQTYPE, MBRNO, DPNTNO, \r\n"
						+ "JOBNO, USER_PROFILE, JOB_NAME, DATIME) select  PAYDATE, AUTHDATE, CLNTNUM, REQNNO, CHEQNO, PAYAMT, REQNTYPE, CHDRNUM, TTMPRCNO, SALUTL, \r\n"
						+ "LGIVNAME, LSURNAME, CLTADDR01, CLTADDR02, CLTADDR03, CLTADDR04, CLTADDR05, LANDMARK, CLTPCODE, RMBLPHONE, STDHOME01, STDHOME02, HOMEPH01, HOMEPH02, DESCRIPTION, CNTTYPE, CTYPEDES, \r\n"
						+ "AGNTNUM, AGGIVNAME, AGSURNAME, AGNTAD01, AGNTAD02, AGNTAD03, AGNTAD04, AGNTAD05, LNDMARK, PCODE, GROSSPREM, PMISCCHG, SDUTY, ASGNIND, CPDATE, SINSTAMT, APLNNO, PTDATE, \r\n"
						+ "SPLINDIC, MBNKREF, RSTAFLAG, RINTERNET, EMAILOFF, AGSTDHOM01, AGSTDHOM02, AGHOMEPH01, AGHOMEPH02, AGEMAILOFF, PYMTSURC, ADSC01, ADSC02, ADSC03, ADSC04, ADSC05, ADSC06,\r\n"
						+ "ADSC07, ADSC08, ADSC09, ADSC10, FOR_ATT_OF, NETAMT, BANKACCKEY, IFSC, BANKKEY, BANKDESC, FUND_AMOUNT, BRANCHDESC, BANKACCDSC, REMITTYPE, RECDATE, AUTHCODE, COLLAMT, \r\n"
						+ "MONIES_DATE, PTRNEFF, DESCR, REGISTER, BRHDESC, BANKCODE, STATCODE, AREACDEMV, COWNNUM, ASGNNUM, BNYCLT, PRMDETAILS, MLRESIND, CHDRSTCD_E, NOTELINE01, NOTELINE02, NOTELINE03, \r\n"
						+ "NOTELINE04, NOTELINE05, ZISOLNAME, TDSTOT, GROSS, AGCLNTNUM, ZMASTRCD, LANNO, FNDAMT, BONUS_AMT, SURRVAL, STAXAMT, GSVALUE, TAXAMT, HSURVAL, CHGFLAG, ZTRANVAL, VALIDFLAG, VIP, \r\n"
						+ "LOANVALUE, TDTOT, ZFLAG, FLAG, PFLAG, RECPTDT, PAYTYPE, ZORGAMT01, ZORGAMT02, ZORGAMT03, ZORGAMT04, ZORGAMT05, ZORGAMT06, ZORGAMT07, ZORGAMT08, ZORGAMT09, SRCEBUS, RTAXIDNUM, GRUPNUM, \r\n"
						+ "CLTTYPE, ANNAMNT, SUMINS, ZRTOPUSUM, OCCDATE, BNFAMT, RISK_CESS_DATE, LINSNAME, PYMT, INSTPREM, FLAGA, ZSUBAMT01, ZSUBAMT02, ZSUBAMT03, ZSUBAMT04, ZSUBAMT05, ZSUBAMT06, ZSUBAMT07, ZSUBAMT08, ZSUBAMT09, ZSUBAMT10, REQNBCDE, \r\n"
						+ "DISHNRCHG, DISHRSUSP, TRANDESC, RDOCNUM, ZUPIID, CHQTYPE, MBRNO, DPNTNO, JOBNO, USER_PROFILE, JOB_NAME, DATIME from [payout].[dbo].[tbl_GrpAsiaSpoolGPAYPF]");
		jdbcTemplate.update(
				"UPDATE  [payout].[dbo].[tbl_GrpAsiaMasterFile]  SET PolicyNumber =  CONCAT(CHDRNUM, '-', MBRNO, '-', DPNTNO) where PolicyNumber is null");
		jdbcTemplate.update("UPDATE [payout].[dbo].[tbl_GrpAsiaMasterFile] SET CustomerName =  CONCAT(SALUTL,' ', LGIVNAME, ' ', LSURNAME) where CustomerName is null");
		jdbcTemplate.update("UPDATE [payout].[dbo].[tbl_GrpAsiaMasterFile] SET MBRNO_DPNTNO =  CONCAT(MBRNO,'-', DPNTNO) where MBRNO_DPNTNO is null");
		jdbcTemplate.update("update a set a.MasterCode=b.MasterCode,a.SUBSNUM=b.SubsidaryCode from  [payout].[dbo].[tbl_GrpAsiaMasterFile] a,[payout].[dbo].[tbl_gruopAsiaMasterCode] b where a.MBRNO_DPNTNO=b.MBRNO_DPNTNO");
		jdbcTemplate.update("update a set a.MasterAC=b.BankAccountNo,a.MasterIfsc=b.IFSCcode,a.MasterName=b.MasterNAME from  tbl_GrpAsiaMasterFile a,Tbl_GroupMasterChecklist b where a.MasterCode=b.MasterCode");
		jdbcTemplate.update("update a set a.MasterAC=b.ACCOUNT_NO,a.MasterIfsc=b.IFSC_CODE,a.MasterName=b.BANK_BEN_NAME,a.BANK_STATUS=b.BANK_STATUS,a.BANK_REMARK=b.BANK_REMARK ,a.IBANK_UPLOAD_TIME=b.IBANK_UPLOAD_TIME from  tbl_GrpAsiaMasterFile a,tbl_GroupAsiaReOneRepoMis b where a.SALUTL is not null");
		jdbcTemplate.update("");
		jdbcTemplate.update("");
		jdbcTemplate.update("");
		jdbcTemplate.update("");
		jdbcTemplate.update("");
		jdbcTemplate.update("");
		jdbcTemplate.update("");
		jdbcTemplate.update("");
		jdbcTemplate.update("");
		jdbcTemplate.update("");
		jdbcTemplate.update("");
		jdbcTemplate.update("");
		jdbcTemplate.update("");
		jdbcTemplate.update("");
		jdbcTemplate.update("");
		jdbcTemplate.update("");
		jdbcTemplate.update("");
		jdbcTemplate.update("");
		jdbcTemplate.update("");
		jdbcTemplate.update("");
		jdbcTemplate.update("");
		jdbcTemplate.update("");

		return false;
	}

	
//==============================================Export=============================================================

	@Override
	public List<GroupAsiaModel> needToCheckmasterCodefile(String startdate, String enddate) {


		final String query = "select  from [payout].[dbo].[cheque_reprocessing_revalidation] WHERE and convert(date,currentdate,105)  between '"
				+ startdate + "' and '" + enddate + "'";

		//System.out.println(" " + query);

		return jdbctemplate.query(query, new ResultSetExtractor<List<GroupAsiaModel>>() {
			@Override
			public List<GroupAsiaModel> extractData(ResultSet rs) throws SQLException, DataAccessException {
				List<GroupAsiaModel> studentList = new ArrayList<GroupAsiaModel>();
				while (rs.next()) {
//					GroupAsiaModel student = new GroupAsiaModel(rs.getString(1), rs.getString(2),
//							rs.getString(3), rs.getString(4));
//					studentList.add(student);
				}
				return studentList;
			}
		});

	}

	@Override
	public List<GroupAsiaModel> tOTGroupAsiaMonthFile(String startdate, String enddate) {


		final String query = "select  from [payout].[dbo].[cheque_reprocessing_revalidation] WHERE and convert(date,currentdate,105)  between '"
				+ startdate + "' and '" + enddate + "'";

		//System.out.println(" " + query);

		return jdbctemplate.query(query, new ResultSetExtractor<List<GroupAsiaModel>>() {
			@Override
			public List<GroupAsiaModel> extractData(ResultSet rs) throws SQLException, DataAccessException {
				List<GroupAsiaModel> studentList = new ArrayList<GroupAsiaModel>();
				while (rs.next()) {
//					GroupAsiaModel student = new GroupAsiaModel(rs.getString(1), rs.getString(2),
//							rs.getString(3), rs.getString(4));
//					studentList.add(student);
				}
				return studentList;
			}
		});

	}

	@Override
	public List<GroupAsiaModel> groupAsiaMasterfileConso(String startdate, String enddate) {


		final String query = "select  from [payout].[dbo].[cheque_reprocessing_revalidation] WHERE and convert(date,currentdate,105)  between '"
				+ startdate + "' and '" + enddate + "'";

		//System.out.println(" " + query);

		return jdbctemplate.query(query, new ResultSetExtractor<List<GroupAsiaModel>>() {
			@Override
			public List<GroupAsiaModel> extractData(ResultSet rs) throws SQLException, DataAccessException {
				List<GroupAsiaModel> studentList = new ArrayList<GroupAsiaModel>();
				while (rs.next()) {
//					GroupAsiaModel student = new GroupAsiaModel(rs.getString(1), rs.getString(2),
//							rs.getString(3), rs.getString(4));
//					studentList.add(student);
				}
				return studentList;
			}
		});

	}

	
	
	
//================================================================================================================================

}
