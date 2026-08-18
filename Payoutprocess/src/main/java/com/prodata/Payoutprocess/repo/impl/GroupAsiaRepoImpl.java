package com.prodata.Payoutprocess.repo.impl;

import java.sql.CallableStatement;
import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import javax.sql.DataSource;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.DataAccessException;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.ResultSetExtractor;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.jdbc.core.namedparam.MapSqlParameterSource;
import org.springframework.jdbc.core.namedparam.NamedParameterJdbcTemplate;
import org.springframework.jdbc.core.namedparam.SqlParameterSource;
import org.springframework.stereotype.Service;

import com.prodata.Payoutprocess.Disbursal.GAModel;
import com.prodata.Payoutprocess.model.GroupAsiaModel;
import com.prodata.Payoutprocess.repo.GroupAsiaRepo;

@Service
public class GroupAsiaRepoImpl implements GroupAsiaRepo {
	@Autowired
	JdbcTemplate jdbcTemplate;

	@Autowired
	NamedParameterJdbcTemplate jdbctemplate;

	@Autowired
	private DataSource datasource;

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

	@Override
	public String insertFinalRem(String query, List<MapSqlParameterSource> params) {
		int[] rowAff = jdbctemplate.batchUpdate(query, params.toArray(new SqlParameterSource[params.size()]));
		return rowAff.toString();
	}

	@Override
	public String insertMasterChecklistCliams(String query, List<MapSqlParameterSource> params) {
		int[] rowAff = jdbctemplate.batchUpdate(query, params.toArray(new SqlParameterSource[params.size()]));
		return rowAff.toString();
	}

	@Override
	public String insertMasterChecklistICICI(String query, List<MapSqlParameterSource> params) {
		int[] rowAff = jdbctemplate.batchUpdate(query, params.toArray(new SqlParameterSource[params.size()]));
		return rowAff.toString();
	}

	@Override
	public String insertMasterRequiredFile(String query, List<MapSqlParameterSource> params) {
		int[] rowAff = jdbctemplate.batchUpdate(query, params.toArray(new SqlParameterSource[params.size()]));
		return rowAff.toString();
	}

	@Override
	public String insertDisStatusFile(String query, List<MapSqlParameterSource> params) {
		int[] rowAff = jdbctemplate.batchUpdate(query, params.toArray(new SqlParameterSource[params.size()]));
		return rowAff.toString();
	}

	@Override
	public String insertMasterFileConsoFile(String query, List<MapSqlParameterSource> params) {
		int[] rowAff = jdbctemplate.batchUpdate(query, params.toArray(new SqlParameterSource[params.size()]));
		return rowAff.toString();
	}
	
	
	@Override
	public String insertChequeMasterFileConsoFile(String query, List<MapSqlParameterSource> params) {
		int[] rowAff = jdbctemplate.batchUpdate(query, params.toArray(new SqlParameterSource[params.size()]));
		return rowAff.toString();
	}
//================================================================================================================================

	@Override
	public boolean executequery() {

//		jdbcTemplate.update(
//				"insert into [payout].[dbo].[tbl_GrpAsiaMasterFile] (PAYDATE, AUTHDATE, CLNTNUM, REQNNO, CHEQNO, PAYAMT, REQNTYPE, CHDRNUM, TTMPRCNO, SALUTL, \r\n"
//						+ "LGIVNAME, LSURNAME, CLTADDR01, CLTADDR02, CLTADDR03, CLTADDR04, CLTADDR05, LANDMARK, CLTPCODE, RMBLPHONE, STDHOME01, STDHOME02, HOMEPH01,\r\n"
//						+ "HOMEPH02, DESCRIPTION, CNTTYPE, CTYPEDES, AGNTNUM, AGGIVNAME, AGSURNAME, AGNTAD01, AGNTAD02, AGNTAD03, AGNTAD04, AGNTAD05, LNDMARK, PCODE, \r\n"
//						+ "GROSSPREM, PMISCCHG, SDUTY, ASGNIND, CPDATE, SINSTAMT, APLNNO, PTDATE, SPLINDIC, MBNKREF, RSTAFLAG, RINTERNET, EMAILOFF, AGSTDHOM01, \r\n"
//						+ "AGSTDHOM02, AGHOMEPH01, AGHOMEPH02, AGEMAILOFF, PYMTSURC, ADSC01, ADSC02, ADSC03, ADSC04, ADSC05, ADSC06, ADSC07, ADSC08, ADSC09, ADSC10, \r\n"
//						+ "FOR_ATT_OF, NETAMT, BANKACCKEY, IFSC, BANKKEY, BANKDESC, FUND_AMOUNT, BRANCHDESC, BANKACCDSC, REMITTYPE, RECDATE, AUTHCODE, COLLAMT, \r\n"
//						+ "MONIES_DATE, PTRNEFF, DESCR, REGISTER, BRHDESC, BANKCODE, STATCODE, AREACDEMV, COWNNUM, ASGNNUM, BNYCLT, PRMDETAILS, MLRESIND, CHDRSTCD_E, \r\n"
//						+ "NOTELINE01, NOTELINE02, NOTELINE03, NOTELINE04, NOTELINE05, ZISOLNAME, TDSTOT, GROSS, AGCLNTNUM, ZMASTRCD, LANNO, FNDAMT, BONUS_AMT, SURRVAL,\r\n"
//						+ "STAXAMT, GSVALUE, TAXAMT, HSURVAL, CHGFLAG, ZTRANVAL, VALIDFLAG, VIP, LOANVALUE, TDTOT, ZFLAG, FLAG, PFLAG, RECPTDT, PAYTYPE, ZORGAMT01, \r\n"
//						+ "ZORGAMT02, ZORGAMT03, ZORGAMT04, ZORGAMT05, ZORGAMT06, ZORGAMT07, ZORGAMT08, ZORGAMT09, SRCEBUS, RTAXIDNUM, GRUPNUM, CLTTYPE, ANNAMNT, \r\n"
//						+ "SUMINS, ZRTOPUSUM, OCCDATE, BNFAMT, RISK_CESS_DATE, LINSNAME, PYMT, INSTPREM, FLAGA, ZSUBAMT01, ZSUBAMT02, ZSUBAMT03, ZSUBAMT04, ZSUBAMT05, \r\n"
//						+ "ZSUBAMT06, ZSUBAMT07, ZSUBAMT08, ZSUBAMT09, ZSUBAMT10, REQNBCDE, DISHNRCHG, DISHRSUSP, TRANDESC, RDOCNUM, ZUPIID, CHQTYPE, MBRNO, DPNTNO, \r\n"
//						+ "JOBNO, USER_PROFILE, JOB_NAME, DATIME) select  PAYDATE, AUTHDATE, CLNTNUM, REQNNO, CHEQNO, PAYAMT, REQNTYPE, CHDRNUM, TTMPRCNO, SALUTL, \r\n"
//						+ "LGIVNAME, LSURNAME, CLTADDR01, CLTADDR02, CLTADDR03, CLTADDR04, CLTADDR05, LANDMARK, CLTPCODE, RMBLPHONE, STDHOME01, STDHOME02, HOMEPH01, HOMEPH02, DESCRIPTION, CNTTYPE, CTYPEDES, \r\n"
//						+ "AGNTNUM, AGGIVNAME, AGSURNAME, AGNTAD01, AGNTAD02, AGNTAD03, AGNTAD04, AGNTAD05, LNDMARK, PCODE, GROSSPREM, PMISCCHG, SDUTY, ASGNIND, CPDATE, SINSTAMT, APLNNO, PTDATE, \r\n"
//						+ "SPLINDIC, MBNKREF, RSTAFLAG, RINTERNET, EMAILOFF, AGSTDHOM01, AGSTDHOM02, AGHOMEPH01, AGHOMEPH02, AGEMAILOFF, PYMTSURC, ADSC01, ADSC02, ADSC03, ADSC04, ADSC05, ADSC06,\r\n"
//						+ "ADSC07, ADSC08, ADSC09, ADSC10, FOR_ATT_OF, NETAMT, BANKACCKEY, IFSC, BANKKEY, BANKDESC, FUND_AMOUNT, BRANCHDESC, BANKACCDSC, REMITTYPE, RECDATE, AUTHCODE, COLLAMT, \r\n"
//						+ "MONIES_DATE, PTRNEFF, DESCR, REGISTER, BRHDESC, BANKCODE, STATCODE, AREACDEMV, COWNNUM, ASGNNUM, BNYCLT, PRMDETAILS, MLRESIND, CHDRSTCD_E, NOTELINE01, NOTELINE02, NOTELINE03, \r\n"
//						+ "NOTELINE04, NOTELINE05, ZISOLNAME, TDSTOT, GROSS, AGCLNTNUM, ZMASTRCD, LANNO, FNDAMT, BONUS_AMT, SURRVAL, STAXAMT, GSVALUE, TAXAMT, HSURVAL, CHGFLAG, ZTRANVAL, VALIDFLAG, VIP, \r\n"
//						+ "LOANVALUE, TDTOT, ZFLAG, FLAG, PFLAG, RECPTDT, PAYTYPE, ZORGAMT01, ZORGAMT02, ZORGAMT03, ZORGAMT04, ZORGAMT05, ZORGAMT06, ZORGAMT07, ZORGAMT08, ZORGAMT09, SRCEBUS, RTAXIDNUM, GRUPNUM, \r\n"
//						+ "CLTTYPE, ANNAMNT, SUMINS, ZRTOPUSUM, OCCDATE, BNFAMT, RISK_CESS_DATE, LINSNAME, PYMT, INSTPREM, FLAGA, ZSUBAMT01, ZSUBAMT02, ZSUBAMT03, ZSUBAMT04, ZSUBAMT05, ZSUBAMT06, ZSUBAMT07, ZSUBAMT08, ZSUBAMT09, ZSUBAMT10, REQNBCDE, \r\n"
//						+ "DISHNRCHG, DISHRSUSP, TRANDESC, RDOCNUM, ZUPIID, CHQTYPE, MBRNO, DPNTNO, JOBNO, USER_PROFILE, JOB_NAME, DATIME from [payout].[dbo].[tbl_GrpAsiaSpoolGPAYPF]");
//		jdbcTemplate.update(
//				"UPDATE  [payout].[dbo].[tbl_GrpAsiaMasterFile]  SET PolicyNumber =  CONCAT(CHDRNUM, '-', MBRNO, '-', DPNTNO) where PolicyNumber is null");
//		jdbcTemplate.update("UPDATE [payout].[dbo].[tbl_GrpAsiaMasterFile] SET CustomerName =  CONCAT(SALUTL,' ', LGIVNAME, ' ', LSURNAME) where CustomerName is null");
//		jdbcTemplate.update("UPDATE [payout].[dbo].[tbl_GrpAsiaMasterFile] SET MBRNO_DPNTNO =  CONCAT(MBRNO,'-', DPNTNO) where MBRNO_DPNTNO is null");
//		jdbcTemplate.update("update a set a.MasterCode=b.MasterCode,a.SUBSNUM=b.SubsidaryCode from  [payout].[dbo].[tbl_GrpAsiaMasterFile] a,[payout].[dbo].[tbl_gruopAsiaMasterCode] b where a.MBRNO_DPNTNO=b.MBRNO_DPNTNO");
//		jdbcTemplate.update("update a set a.MasterAC=b.BankAccountNo,a.MasterIfsc=b.IFSCcode,a.MasterName=b.MasterNAME from  tbl_GrpAsiaMasterFile a,Tbl_GroupMasterChecklist b where a.MasterCode=b.MasterCode");
//		jdbcTemplate.update("update a set a.MasterAC=b.ACCOUNT_NO,a.MasterIfsc=b.IFSC_CODE,a.MasterName=b.BANK_BEN_NAME,a.BANK_STATUS=b.BANK_STATUS,a.BANK_REMARK=b.BANK_REMARK ,a.IBANK_UPLOAD_TIME=b.IBANK_UPLOAD_TIME from  tbl_GrpAsiaMasterFile a,tbl_GroupAsiaReOneRepoMis b where a.SALUTL is not null");

//		
//		jdbcTemplate.update("insert into [payout].[dbo].[tbl_GrpAsiaMasterFile](PAYDATE,AUTHDATE,CLNTNUM,REQNNO,PAYAMT,REQNTYPE,CHDRNUM,TTMPRCNO,Customer_Name,SALUTL,LGIVNAME,LSURNAME,CLTADDR01,CLTADDR02,\r\n"
//				+ "CLTADDR03,CLTADDR04,CLTADDR05,LANDMARK,CLTPCODE,CNTTYPE,CTYPEDES,AGNTNUM,AGGIVNAME,LANNO,PYMTSURC,BANKACCKEY,BANKDESC,BANKKEY,IFSC,BRANCHDESC,\r\n"
//				+ "BANKACCDSC,REMITTYPE,DESCR,AREACDEMV,STATCODE,CREATED_ON,TDSTOT,GROSS,REQNBCDE,DEPENDENT_NO,MEMBER_NO,POLICY_ADMIN_SYSTEM,spool,Spooldate)  select \r\n"
//				+ "PAYDATE,AUTHDATE,CLNTNUM,REQNNO,PAYAMT,REQNTYPE,CHDRNUM,TTMPRCNO,Customer_Name,SALUTL,LGIVNAME,LSURNAME,CLTADDR01,CLTADDR02,\r\n"
//				+ "CLTADDR03,CLTADDR04,CLTADDR05,LANDMARK,CLTPCODE,CNTTYPE,CTYPEDES,AGNTNUM,AGGIVNAME,LANNO,PYMTSURC,BANKACCKEY,BANKDESC,BANKKEY,\r\n"
//				+ "IFSC,BRANCHDESC,BANKACCKEY,REMITTYPE,DESCR,AREACDEMV,STATCODE,CREATED_ON,TDSTOT,GROSS,REQNBCDE,DEPENDENT_NO,MEMBER_NO,POLICY_ADMIN_SYSTEM,Spool,Spooldate\r\n"
//				+ "from [payout].[dbo].[tbl_disbursalspool]  where REQNNO like 'G%'");

		jdbcTemplate.update("Truncate table [payout].[dbo].[tbl_GrpAsiaMasterFile]");

		
		jdbcTemplate.update("INSERT INTO [payout].[dbo].[tbl_GrpAsiaMasterFile] (\r\n"
				+ "    PAYDATE, AUTHDATE, CLNTNUM, REQNNO,CHEQNO, PAYAMT, REQNTYPE, CHDRNUM, TTMPRCNO, SALUTL, \r\n"
				+ "    LGIVNAME, LSURNAME, \r\n"
				+ "    CNTTYPE, CTYPEDES, AGNTNUM, LANNO, PYMTSURC,NETAMT, BANKACCKEY, BANKDESC, BANKKEY, IFSC, \r\n"
				+ "    DESCR, COWNNUM,TDSTOT, GROSS, \r\n"
				+ "    REQNBCDE, DEPENDENT_NO, MEMBER_NO, POLICY_ADMIN_SYSTEM\r\n" + ")\r\n" + "SELECT \r\n"
				+ "    PAYDATE, AUTHDATE, CLNTNUM, REQNNO, CHEQNO,PAYAMT, REQNTYPE, CHDRNUM, TTMPRCNO, SALUTL, \r\n"
				+ "    LGIVNAME, LSURNAME, \r\n"
				+ "    CNTTYPE, CTYPEDES, AGNTNUM, MBNKREF, PYMTSURC, NETAMT,BANKACCKEY, BANKDESC, BANKKEY, IFSC, \r\n"
				+ "     DESCR, COWNNUM, TDSTOT, GROSS, \r\n"
				+ "    REQNBCDE, DEPENDENT_NO, MEMBER_NO, POLICY_ADMIN_SYSTEM\r\n" + "FROM \r\n"
				+ "    [payout].[dbo].[tbl_GrpAsiaSpoolGPAYPF] AS source\r\n" + "WHERE \r\n"
				+ "    REQNNO LIKE 'G%' \r\n" + "    AND NOT EXISTS (\r\n" + "        SELECT 1 \r\n"
				+ "        FROM [payout].[dbo].[tbl_GrpAsiaMasterFile] AS target\r\n"
				+ "        WHERE target.REQNNO = source.REQNNO\r\n" + "    )");

		jdbcTemplate.update(
				"UPDATE [payout].[dbo].[tbl_GrpAsiaMasterFile]  SET PolicyNumber =  CONCAT(CHDRNUM, MEMBER_NO,DEPENDENT_NO) where PolicyNumber is null");

		jdbcTemplate.update(
				"UPDATE  [payout].[dbo].[tbl_GrpAsiaMasterFile]  SET Customer_Name = LTRIM( CONCAT(SALUTL, ' ', LGIVNAME, ' ', LSURNAME)) where Customer_Name is null");

//		jdbcTemplate.update("update a set a.OneRsAccountNo=b.ACCOUNT_NO,a.OneRsMasterIFSCNo=b.IFSC_CODE,a.OneRsMasterName=b.BANK_BENE_NAME,\r\n"
//				+ "a.UserFileName='As Per One Ruppes' ,a.UPLOADED_ON=b.UPLOADED_ON ,a.BANK_STATUS=b.BANK_STATUS , a.STATUS_REMARK=b.STATUS_REMARK ,a.STATUS=b.STATUS ,a.NAME_MATCH_PERCENTAGE=b.NAME_MATCH_PERCENTAGE,\r\n"
//				+ "a.NAME_MATCHED=b.NAME_MATCHED from  [payout].[dbo].[tbl_GrpAsiaMasterFile] a,[payout].[dbo].[tbl_GAMisOneRs]  b where  a.BANKACCKEY = b.ACCOUNT_NO and a.SALUTL  in ('MR','MRS') and b.STATUS not in ('FILE_GENERATED','DATA_UPLOADED')");
//		

		jdbcTemplate.update(
				"update a set a.OneRsAccountNo=b.ACCOUNT_NO,a.UserFileName='As Per One Ruppes',a.OneRsMasterIFSCNo=b.IFSC_CODE,a.OneRsMasterName=b.BANK_BENE_NAME from  [payout].[dbo].[tbl_GrpAsiaMasterFile] a,[payout].[dbo].[tbl_GAMisOneRs] \r\n"
						+ "b where  a.BANKACCKEY = b.ACCOUNT_NO and  a.SALUTL is not null");

		jdbcTemplate.update(
				"UPDATE [payout].[dbo].[tbl_GrpAsiaMasterFile] SET ConcateAcNo =  CONCAT(CLNTNUM, BANKACCKEY, IFSC) where ConcateAcNo is null");

		jdbcTemplate.update("update a set a.OneRsAccountNo=b.BankAccountNo,a.UserFileName='As Per One Ruppes',a.OneRsMasterIFSCNo=b.IFSCcode \r\n"
				+ "from  [payout].[dbo].[tbl_GrpAsiaMasterFile] a,[payout].[dbo].[Tbl_GroupMasterChecklist] b where  a.ConcateAcNo = b.MasterConcateAcNo");

//		jdbcTemplate.update("update a set a.OneRsAccountNo=b.ACCOUNT_NO,a.OneRsMasterIFSCNo=b.IFSC_CODE,a.OneRsMasterName=b.BANK_BENE_NAME,\r\n"
//				+ "a.UserFileName='As Per One Ruppes' ,a.UPLOADED_ON=b.UPLOADED_ON ,a.BANK_STATUS=b.BANK_STATUS , a.STATUS_REMARK=b.STATUS_REMARK ,a.STATUS=b.STATUS \r\n"
//				+ ",a.NAME_MATCH_PERCENTAGE=b.NAME_MATCH_PERCENTAGE,\r\n"
//				+ "a.NAME_MATCHED=b.NAME_MATCHED from  [payout].[dbo].[tbl_GrpAsiaMasterFile] a,[payout].[dbo].[tbl_GAMisOneRs] \r\n"
//				+ "b where  a.BANKACCKEY = b.ACCOUNT_NO and a.SALUTL  in ('MR','MRS') and a.REQNTYPE in ('4','F') and b.STATUS not in ('FILE_GENERATED','DATA_UPLOADED')");
//		

//		jdbcTemplate.update("update a set a.OneRsAccountNo=b.ACCOUNT_NO,a.OneRsMasterIFSCNo=b.IFSC_CODE,a.OneRsMasterName=b.BANK_BENE_NAME,\r\n"
//				+ "a.UserFileName='As Per One Ruppes' ,a.UPLOADED_ON=b.UPLOADED_ON ,a.BANK_STATUS=b.BANK_STATUS , a.STATUS_REMARK=b.STATUS_REMARK ,a.STATUS=b.STATUS \r\n"
//				+ ",a.NAME_MATCH_PERCENTAGE=b.NAME_MATCH_PERCENTAGE,\r\n"
//				+ "a.NAME_MATCHED=b.NAME_MATCHED from  [payout].[dbo].[tbl_GrpAsiaMasterFile] a,[payout].[dbo].[tbl_GAMisOneRs] \r\n"
//				+ "b where  a.BANKACCKEY = b.ACCOUNT_NO and a.IFSC=b.IFSC_CODE and a.SALUTL  in ('MR','MRS') and a.REQNTYPE in ('B','G') and b.STATUS not in ('FILE_GENERATED','DATA_UPLOADED')");
//		
		// query band
//		jdbcTemplate.update("update a set a.MasterCode=b.Master_code,a.SUBSNUM=b.SUBSNUM   from [payout].[dbo].[tbl_GrpAsiaMasterFile] a,[payout].[dbo].[tbl_GAMasterRequiredFile] b where a.REQNNO=b.PRN");

//		jdbcTemplate.update("update a set a.OneRsAccountNo=b.Bank_Account_No,a.OneRsMasterIFSCNo=b.IFSC_CODE,a.OneRsMasterName=b.Master_NAME,a.UserFileName='As Per Master Checklist Claims',a.MasterClientId=b.Assignee_Code\r\n"
//				+ "from  [payout].[dbo].[tbl_GrpAsiaMasterFile] a,[payout].[dbo].[tbl_GAMasterClaims]  b where  a.MasterCode = b.Master_Code and a.SALUTL is null and a.PYMTSURC like '%CL%'");
//		
//		jdbcTemplate.update("update a set a.OneRsAccountNo=b.BankAccountNo,a.OneRsMasterIFSCNo=b.IFSCcode,a.OneRsMasterName=b.MasterNAME,a.UserFileName='As Per Master Checklist',a.MasterClientId=b.AssigneeCode\r\n"
//				+ "from  [payout].[dbo].[tbl_GrpAsiaMasterFile] a,[payout].[dbo].[Tbl_GroupMasterChecklist]  b where  a.MasterCode = b.MasterCode and a.SALUTL is null and a.PYMTSURC not  like '%CL%'");
//		
//		jdbcTemplate.update("update [payout].[dbo].[tbl_GrpAsiaMasterFile] set UserFileName='One rs not done' , FinalStatus='One rs not done' where OneRsAccountNo is null and  SALUTL is not null");
//		jdbcTemplate.update("update [payout].[dbo].[tbl_GrpAsiaMasterFile] set UserFileName='Master details  not found' ,FinalStatus='Master details  not found' where OneRsAccountNo is null and  SALUTL is  null");
//		
		jdbcTemplate.update("UPDATE [payout].[dbo].[tbl_GrpAsiaMasterFile]\r\n" + "SET TFAcNo = \r\n" + "CASE \r\n"
				+ "        WHEN REPLACE(REPLACE(REPLACE(REPLACE(BANKACCKEY, ' ', ''), '-', ''), '/', ''), ',', '') = \r\n"
				+ "             REPLACE(REPLACE(REPLACE(REPLACE(OneRsAccountNo, ' ', ''), '-', ''), '/', ''), ',', '') THEN 'True'\r\n"
				+ "        ELSE 'False'\r\n" + "END");
		jdbcTemplate.update("UPDATE  [payout].[dbo].[tbl_GrpAsiaMasterFile]\r\n" + "SET TFIFSC = \r\n" + "    CASE \r\n"
				+ "        WHEN REPLACE(REPLACE(REPLACE(REPLACE(IFSC, ' ', ''), '-', ''), '/', ''), ',', '') = \r\n"
				+ "             REPLACE(REPLACE(REPLACE(REPLACE(OneRsMasterIFSCNo, ' ', ''), '-', ''), '/', ''), ',', '') THEN 'True'\r\n"
				+ "        ELSE 'False'\r\n" + "END");
		jdbcTemplate.update("UPDATE  [payout].[dbo].[tbl_GrpAsiaMasterFile]\r\n" + "SET TFAssignee = \r\n"
				+ "    CASE \r\n"
				+ "        WHEN REPLACE(REPLACE(REPLACE(REPLACE(MasterClientId, ' ', ''), '-', ''), '/', ''), ',', '') = \r\n"
				+ "             REPLACE(REPLACE(REPLACE(REPLACE(CLNTNUM, ' ', ''), '-', ''), '/', ''), ',', '') THEN 'True'\r\n"
				+ "        ELSE 'False'\r\n" + "END");

//		jdbcTemplate.update("UPDATE  [payout].[dbo].[tbl_GrpAsiaMasterFile]\r\n" + "SET TFMastName = \r\n"
//				+ "    CASE \r\n"
//				+ "        WHEN REPLACE(REPLACE(REPLACE(REPLACE(Customer_Name, ' ', ''), '-', ''), '/', ''), ',', '') = \r\n"
//				+ "             REPLACE(REPLACE(REPLACE(REPLACE(OneRsMasterName, ' ', ''), '-', ''), '/', ''), ',', '') THEN 'True'\r\n"
//				+ "        ELSE 'False'\r\n" + "END");
		
		jdbcTemplate.update(
			    "UPDATE [payout].[dbo].[tbl_GrpAsiaMasterFile] " +
			    "SET TFMastName = " +
			    "CASE " +
			    "WHEN REPLACE(REPLACE(REPLACE(REPLACE(REPLACE(REPLACE(Customer_Name,' ',''),'-',''),'/',''),',',''),'.',''),'..','') = " +
			    "     REPLACE(REPLACE(REPLACE(REPLACE(REPLACE(REPLACE(OneRsMasterName,' ',''),'-',''),'/',''),',',''),'.',''),'..','') " +
			    "THEN 'True' " +
			    "ELSE 'False' " +
			    "END"
			);
		
		jdbcTemplate.update("WITH NameData AS\r\n"
				+ "(\r\n"
				+ "    SELECT\r\n"
				+ "        *,\r\n"
				+ "\r\n"
				+ "        UPPER(\r\n"
				+ "            REPLACE(REPLACE(REPLACE(REPLACE(REPLACE(REPLACE(REPLACE(REPLACE(REPLACE(REPLACE(REPLACE(REPLACE(REPLACE(REPLACE(\r\n"
				+ "                REPLACE(REPLACE(\r\n"
				+ "                    LEFT(Customer_Name,\r\n"
				+ "                        CASE\r\n"
				+ "                            WHEN PATINDEX('% S/O %', UPPER(Customer_Name)) > 0 THEN PATINDEX('% S/O %', UPPER(Customer_Name))\r\n"
				+ "                            WHEN PATINDEX('% W/O %', UPPER(Customer_Name)) > 0 THEN PATINDEX('% W/O %', UPPER(Customer_Name))\r\n"
				+ "                            WHEN PATINDEX('% D/O %', UPPER(Customer_Name)) > 0 THEN PATINDEX('% D/O %', UPPER(Customer_Name))\r\n"
				+ "                            WHEN PATINDEX('% WO %', UPPER(Customer_Name)) > 0 THEN PATINDEX('% WO %', UPPER(Customer_Name))\r\n"
				+ "                            WHEN PATINDEX('% DO %', UPPER(Customer_Name)) > 0 THEN PATINDEX('% DO %', UPPER(Customer_Name))\r\n"
				+ "                            WHEN PATINDEX('% W/F %', UPPER(Customer_Name)) > 0 THEN PATINDEX('% W/F %', UPPER(Customer_Name))\r\n"
				+ "                            WHEN PATINDEX('% W OF %', UPPER(Customer_Name)) > 0 THEN PATINDEX('% W OF %', UPPER(Customer_Name))\r\n"
				+ "                            WHEN PATINDEX('%  S OF  %', UPPER(Customer_Name)) > 0 THEN PATINDEX('% S OF  %', UPPER(Customer_Name))\r\n"
				+ "                            WHEN PATINDEX('%  D OF %', UPPER(Customer_Name)) > 0 THEN PATINDEX('%  D OF  %', UPPER(Customer_Name))\r\n"
                + "                            WHEN PATINDEX('%WOF%', UPPER(Customer_Name)) > 0 THEN PATINDEX('%WOF%', UPPER(Customer_Name))\r\n"
		        + "                            WHEN PATINDEX('%SOF%', UPPER(Customer_Name)) > 0 THEN PATINDEX('%SOF%', UPPER(Customer_Name))\r\n"
		        + "                            WHEN PATINDEX('%DOF%', UPPER(Customer_Name)) > 0 THEN PATINDEX('%DOF%', UPPER(Customer_Name))\r\n"
                + "                            WHEN PATINDEX('% WIFE OF %', UPPER(Customer_Name)) > 0 THEN PATINDEX('% WIFE OF %', UPPER(Customer_Name))\r\n"
				+ "							WHEN PATINDEX('%W/O-%', UPPER(Customer_Name)) > 0 THEN PATINDEX('%W/O-%', UPPER(Customer_Name))\r\n"
				+ "                            WHEN PATINDEX('%S/O-%', UPPER(Customer_Name)) > 0 THEN PATINDEX('%S/O-%', UPPER(Customer_Name))\r\n"
				+ "                            WHEN PATINDEX('%D/O-%', UPPER(Customer_Name)) > 0 THEN PATINDEX('%D/O-%', UPPER(Customer_Name))\r\n"
				+ "							WHEN PATINDEX('% D O %', UPPER(Customer_Name)) > 0 THEN PATINDEX('% D O %', UPPER(Customer_Name))\r\n"
				+ "                            WHEN PATINDEX('% W O %', UPPER(Customer_Name)) > 0 THEN PATINDEX('% W O %', UPPER(Customer_Name))\r\n"
				+ "                            WHEN PATINDEX('% S O %', UPPER(Customer_Name)) > 0 THEN PATINDEX('% S O %', UPPER(Customer_Name))\r\n"
				+ "							WHEN PATINDEX('%DO-%', UPPER(Customer_Name)) > 0 THEN PATINDEX('%DO-%', UPPER(Customer_Name))\r\n"
				+ "                            WHEN PATINDEX('%WO-%', UPPER(Customer_Name)) > 0  THEN PATINDEX('%WO-%', UPPER(Customer_Name))\r\n"
				+ "                            WHEN PATINDEX('%SO-%', UPPER(Customer_Name)) > 0  THEN PATINDEX('%SO-%', UPPER(Customer_Name))\r\n"
				+ "							WHEN PATINDEX('% WIEF OF %', UPPER(Customer_Name)) > 0 THEN PATINDEX('% WIEF OF %', UPPER(Customer_Name))\r\n"
				+ "							WHEN PATINDEX('%DEVIWO%', UPPER(Customer_Name)) > 0 THEN PATINDEX('%DEVIWO%', UPPER(Customer_Name))\r\n"
				+ "\r\n"
				+ "                           ELSE LEN(Customer_Name) + 1\r\n"
				+ "                        END - 1\r\n"
				+ "                    ),\r\n"
                + "                'MRS.',''),\r\n"
				+ "				'MRS',''),\r\n"
				+ "				'MST.',''),\r\n"
				+ "				'MST',''),\r\n"
				+ "                'MR.',''),\r\n"
				+ "                'MISS.',''),\r\n"
				+ "                'MISS',''),\r\n"
                + "                'MS.',''),\r\n"
				+ "                'DR.',''),\r\n"
				+ "                'MR',''),\r\n"
				+ "                'MS',''),\r\n"
				+ "                'DR',''),\r\n"
				+ "                    '.',''),\r\n"
				+ "                    ' ',''),\r\n"
				+ "                 '-',''),\r\n"
				+ "                '/','')\r\n"
				+ "        ) AS CustomerNameClean,\r\n"
				+ "\r\n"
				+ "        UPPER(\r\n"
				+ "            REPLACE(REPLACE(REPLACE(REPLACE(REPLACE(REPLACE(REPLACE(REPLACE(REPLACE(REPLACE(REPLACE(REPLACE(REPLACE(REPLACE(\r\n"
				+ "                REPLACE(REPLACE(\r\n"
				+ "                    LEFT(OneRsMasterName,\r\n"
				+ "                        CASE\r\n"
				+ "                            WHEN PATINDEX('% S/O %', UPPER(OneRsMasterName)) > 0 THEN PATINDEX('% S/O %', UPPER(OneRsMasterName))\r\n"
				+ "                            WHEN PATINDEX('% W/O %', UPPER(OneRsMasterName)) > 0 THEN PATINDEX('% W/O %', UPPER(OneRsMasterName))\r\n"
				+ "                            WHEN PATINDEX('% D/O %', UPPER(OneRsMasterName)) > 0 THEN PATINDEX('% D/O %', UPPER(OneRsMasterName))\r\n"
				+ "                            WHEN PATINDEX('% WO %', UPPER(OneRsMasterName)) > 0 THEN PATINDEX('% WO %', UPPER(OneRsMasterName))\r\n"
				+ "                            WHEN PATINDEX('% DO %', UPPER(OneRsMasterName)) > 0 THEN PATINDEX('% DO %', UPPER(OneRsMasterName))\r\n"
				+ "                            WHEN PATINDEX('% W/F %', UPPER(OneRsMasterName)) > 0 THEN PATINDEX('% W/F %', UPPER(OneRsMasterName))\r\n"
				+ "                            WHEN PATINDEX('% WIFE OF %', UPPER(OneRsMasterName)) > 0 THEN PATINDEX('% WIFE OF %', UPPER(OneRsMasterName))\r\n"
				+ "							WHEN PATINDEX('%W/O-%', UPPER(OneRsMasterName)) > 0 THEN PATINDEX('%W/O-%', UPPER(OneRsMasterName))\r\n"
				+ "                            WHEN PATINDEX('%S/O-%', UPPER(OneRsMasterName)) > 0 THEN PATINDEX('%S/O-%', UPPER(OneRsMasterName))\r\n"
				+ "                            WHEN PATINDEX('%D/O-%', UPPER(OneRsMasterName)) > 0 THEN PATINDEX('%D/O-%', UPPER(OneRsMasterName))\r\n"
				+ "							WHEN PATINDEX('% D O %', UPPER(OneRsMasterName)) > 0 THEN PATINDEX('% D O %', UPPER(OneRsMasterName))\r\n"
				+ "                            WHEN PATINDEX('% W O %', UPPER(OneRsMasterName)) > 0 THEN PATINDEX('% W O %', UPPER(OneRsMasterName))\r\n"
				+ "                            WHEN PATINDEX('% S O %', UPPER(OneRsMasterName)) > 0 THEN PATINDEX('% S O %', UPPER(OneRsMasterName))\r\n"
				+ "							WHEN PATINDEX('%DO-%', UPPER(OneRsMasterName)) > 0 THEN PATINDEX('%DO-%', UPPER(OneRsMasterName))\r\n"
				+ "                            WHEN PATINDEX('%WO-%', UPPER(OneRsMasterName)) > 0  THEN PATINDEX('%WO-%', UPPER(OneRsMasterName))\r\n"
				+ "                            WHEN PATINDEX('%SO-%', UPPER(OneRsMasterName)) > 0  THEN PATINDEX('%SO-%', UPPER(OneRsMasterName))\r\n"
				+ "			               WHEN PATINDEX('% WIEF OF %', UPPER(OneRsMasterName)) > 0 THEN PATINDEX('% WIEF OF %', UPPER(OneRsMasterName))\r\n"
				+ "                            WHEN PATINDEX('% W OF %', UPPER(OneRsMasterName)) > 0 THEN PATINDEX('% W OF %', UPPER(OneRsMasterName))\r\n"
				+ "                            WHEN PATINDEX('%  S OF  %', UPPER(OneRsMasterName)) > 0 THEN PATINDEX('% S OF  %', UPPER(OneRsMasterName))\r\n"
				+ "                            WHEN PATINDEX('%  D OF %', UPPER(OneRsMasterName)) > 0 THEN PATINDEX('%  D OF  %', UPPER(OneRsMasterName))\r\n"
                + "                            WHEN PATINDEX('%WOF%', UPPER(OneRsMasterName)) > 0 THEN PATINDEX('%WOF%', UPPER(OneRsMasterName))\r\n"
		        + "                            WHEN PATINDEX('%SOF%', UPPER(OneRsMasterName)) > 0 THEN PATINDEX('%SOF%', UPPER(OneRsMasterName))\r\n"
		        + "                            WHEN PATINDEX('%DOF%', UPPER(OneRsMasterName)) > 0 THEN PATINDEX('%DOF%', UPPER(OneRsMasterName))\r\n"
                + "                          WHEN PATINDEX('%DEVIWO%', UPPER(OneRsMasterName)) > 0 THEN PATINDEX('%DEVIWO%', UPPER(OneRsMasterName))\r\n"
				+ "\r\n"
				+ "\r\n"
				+ "                            ELSE LEN(OneRsMasterName) + 1\r\n"
				+ "                        END - 1\r\n"
				+ "                    ),\r\n"

				+ "                'MRS.',''),\r\n"
				+ "                'MRS',''),\r\n"
				+ "				'MST.',''),\r\n"
				+ "                'MST',''),\r\n"
				+ "                'MR.',''),\r\n"
				+ "                'MS.',''),\r\n"
				+ "                'DR.',''),\r\n"
				+ "                'MR',''),\r\n"
				+ "                'MS',''),\r\n"
				+ "                'DR',''),\r\n"
				+ "                'MISS.',''),\r\n"
				+ "                'MISS',''),\r\n"
				+ "                    '.',''),\r\n"
				+ "                    ' ',''),\r\n"
				+ "              \r\n"
				+ "                '-',''),\r\n"
				+ "                '/','')\r\n"
				+ "        ) AS MasterNameClean\r\n"
				+ "\r\n"
				+ "    FROM tbl_GrpAsiaMasterFile\r\n"
				+ ")\r\n"
				+ "\r\n"
				+ "UPDATE NameData\r\n"
				+ "SET TFMastName = 'TRUE'\r\n"
				+ "WHERE Customer_Name IS NOT NULL\r\n"
				+ "  AND OneRsMasterName IS NOT NULL\r\n"
				+ "  AND ISNULL(TFMastName,'False') = 'False'\r\n"
				+ "  AND CustomerNameClean = MasterNameClean;");
		
		
		
//		jdbcTemplate.update("update  [payout].[dbo].[tbl_GrpAsiaMasterFile] set FinalStatus='Ok to process masterchecklist'  where TFMastName='True' and TFIFSC='True' and TFAcNo='True' and TFAssignee='True'  and UserFileName in ('As Per Master Checklist Claims','As Per Master Checklist')");

//		jdbcTemplate.update("update  [payout].[dbo].[tbl_GrpAsiaMasterFile] set FinalStatus='Ok to process masterchecklist'  where  TFIFSC='True' and TFAcNo='True'   and UserFileName in ('As Per Master Checklist Claims','As Per Master Checklist')");

//		jdbcTemplate.update("update  [payout].[dbo].[tbl_GrpAsiaMasterFile] set FinalStatus='Ok to process masterchecklist'  where UserFileName like '%Master Checklist%' and TFAcNo='True' and TFIFSC='True' and FinalStatus is null");
//		jdbcTemplate.update("update  [payout].[dbo].[tbl_GrpAsiaMasterFile] set FinalStatus='Ok to process masterchecklist'  where UserFileName like '%Master Checklist%' and TFAcNo='True' and REQNTYPE in ('4','F')  and FinalStatus is null");
		jdbcTemplate.update(
				"update  [payout].[dbo].[tbl_GrpAsiaMasterFile] set Reason='Name Mismatch',FinalStatus='Name Mismatch' where UserFileName='As Per One Ruppes' and TFAcNo='True' and TFIFSC='True' and TFMastName='False' and FinalStatus is null");
		jdbcTemplate.update(
				"update  [payout].[dbo].[tbl_GrpAsiaMasterFile] set Reason='Name Mismatch',FinalStatus='Name Mismatch' where UserFileName='As Per One Ruppes' and TFAcNo='True' and TFIFSC='False' and REQNTYPE in ('4','F')and TFMastName='False'  and FinalStatus is null");
		jdbcTemplate.update(
				"update  [payout].[dbo].[tbl_GrpAsiaMasterFile] set Reason='IFSC Mismatch',FinalStatus='One Rs Not Done' where UserFileName='As Per One Ruppes' and TFAcNo='True' and TFIFSC='False' and REQNTYPE in ('B','G')and TFMastName='False'  and FinalStatus is null");

		jdbcTemplate.update(
				"UPDATE  [payout].[dbo].[tbl_GrpAsiaMasterFile]  SET NameMismatch =  CONCAT(LGIVNAME,'',LSURNAME) where NameMismatch is null");
		jdbcTemplate.update("UPDATE [payout].[dbo].[tbl_GrpAsiaMasterFile]\r\n"
				+ "SET NameMismatch = REPLACE(REPLACE(NameMismatch, ' ', ''), '.', '')");
//		jdbcTemplate.update("UPDATE [payout].[dbo].[tbl_GrpAsiaMasterFile]\r\n" + "SET OneRsNameMismatch = REPLACE(\r\n"
//				+ "        REPLACE(\r\n" + "            REPLACE(\r\n" + "                REPLACE(\r\n"
//				+ "                    REPLACE(OneRsMasterName, 'mr.', ''), 'mrs.', ''\r\n"
//				+ "                ), 'mr', ''\r\n" + "            ), 'mrs', ''\r\n" + "        ), ' ', ''  \r\n"
//				+ "    \r\n" + ");\r\n" + "");
		
		
		jdbcTemplate.update("UPDATE [payout].[dbo].[tbl_GrpAsiaMasterFile]\r\n"
				+ "SET OneRsNameMismatch = REPLACE(\r\n"
				+ "        REPLACE(\r\n"
				+ "            REPLACE(\r\n"
				+ "                REPLACE(\r\n"
				+ "                    REPLACE(\r\n"
				+ "                        REPLACE(\r\n"
				+ "                            REPLACE(LOWER(OneRsMasterName), 'mr.', ''),\r\n"
				+ "                        'mrs.', ''),\r\n"
				+ "                    'mr', ''),\r\n"
				+ "                'mrs', ''),\r\n"
				+ "            'ms.', ''),\r\n"
				+ "        'ms', ''),\r\n"
				+ "    ' ', '');");
		
		
//		jdbcTemplate.update("UPDATE  [payout].[dbo].[tbl_GrpAsiaMasterFile]\r\n" + "SET TFNameMismatch = \r\n"
//				+ "    CASE \r\n"
//				+ "        WHEN REPLACE(REPLACE(REPLACE(REPLACE(NameMismatch, ' ', ''), '-', ''), '/', ''), ',', ''),'.',''),'..','') = \r\n"
//				+ "             REPLACE(REPLACE(REPLACE(REPLACE(OneRsNameMismatch, ' ', ''), '-', ''), '/', ''), ',', ''),'.',''),'..','') THEN 'True'\r\n"
//				+ "        ELSE 'False'\r\n" + "END");
//		
		
		jdbcTemplate.update(
			    "UPDATE [payout].[dbo].[tbl_GrpAsiaMasterFile] " +
			    "SET TFNameMismatch = " +
			    "CASE " +
			    "WHEN REPLACE(REPLACE(REPLACE(REPLACE(REPLACE(REPLACE(NameMismatch,' ',''),'-',''),'/',''),',',''),'.',''),'..','') = " +
			    "     REPLACE(REPLACE(REPLACE(REPLACE(REPLACE(REPLACE(OneRsNameMismatch,' ',''),'-',''),'/',''),',',''),'.',''),'..','') " +
			    "THEN 'True' " +
			    "ELSE 'False' " +
			    "END"
			);
		
		jdbcTemplate.update(
			    "UPDATE [payout].[dbo].[tbl_GrpAsiaMasterFile] " +
			    "SET TFNameMismatch = 'True' " +
			    "WHERE LEN(NameMismatch) = LEN(OneRsNameMismatch) " +
			    "AND CHARINDEX(UPPER(NameMismatch), UPPER(OneRsNameMismatch + OneRsNameMismatch)) > 0"
			);
	
		
		jdbcTemplate.update(
				"update [payout].[dbo].[tbl_GrpAsiaMasterFile] set FinalStatus='Ok to process as per one rupee' ,Reason=null  where TFNameMismatch='True'  and UserFileName='As Per One Ruppes' and FinalStatus='Name Mismatch' and Reason='Name Mismatch'");
		jdbcTemplate.update(
				"UPDATE  [payout].[dbo].[tbl_GrpAsiaMasterFile]  SET ReverseMatchingName =  CONCAT(LSURNAME,'',LGIVNAME) where ReverseMatchingName is null");
		jdbcTemplate.update(
				"UPDATE [payout].[dbo].[tbl_GrpAsiaMasterFile] SET ReverseMatchingName = REPLACE(REPLACE(ReverseMatchingName, ' ', ''), ',', '')");
		
		jdbcTemplate.update(
			    "UPDATE [payout].[dbo].[tbl_GrpAsiaMasterFile] " +
			    "SET TFReverseNameMismatch = " +
			    "CASE " +
			    "WHEN REPLACE(REPLACE(REPLACE(REPLACE(REPLACE(REPLACE(ReverseMatchingName,' ',''),'-',''),'/',''),',',''),'.',''),'..','') = " +
			    "     REPLACE(REPLACE(REPLACE(REPLACE(REPLACE(REPLACE(OneRsNameMismatch,' ',''),'-',''),'/',''),',',''),'.',''),'..','') " +
			    "THEN 'True' " +
			    "ELSE 'False' " +
			    "END"
			);
		
		jdbcTemplate.update(
				"update  [payout].[dbo].[tbl_GrpAsiaMasterFile] set Reason='IFSC Mismatch',FinalStatus='Discrpancy' where UserFileName  like '%Master Checklist%'\r\n"
						+ "and TFAcNo='True' and TFIFSC='False' and REQNTYPE in ('B','G')");
		
		
		jdbcTemplate.update(
				"update [payout].[dbo].[tbl_GrpAsiaMasterFile] set Reason='Account Number Mismatch' ,FinalStatus='Reversed_Account Number Mismatch' where (IFSC like '%icic%' or IFSC like '%000229000%') and REQNTYPE in ('4','F') and len(BANKACCKEY)!=12");
		jdbcTemplate.update(
				"update [payout].[dbo].[tbl_GrpAsiaMasterFile] set Reason='Wrong Mode' ,FinalStatus='Discrpancy' where  (IFSC like '%icic%' or IFSC like '%000229000%') and REQNTYPE not in ('4','F')");

		jdbcTemplate.update(
				"update a set a.CordysDisbursaldate_20=DISBURSAL_DATE ,a.CordysReversal_26=b.REVERSAL_STATUS,a.CordysStatus_31=b.DISBURSAL_FINAL_STATUS,a.REJECTIONREASON_33=b.REJECTION_REASON ,a.SamplingStatus=b.SAMPLING_STATUS,a.SamplingRremark=b.SAMPLING_REMARK ,a.ExceptionStatus=b.EXCEPTION_STATUS\r\n"
						+ ",a.ExceptionRemark=b.EXCEPTION_REMARKS from [payout].[dbo].[tbl_GrpAsiaMasterFile] a ,[payout].[dbo].[tbl_DisbursalTOTFile] b where a.REQNNO=b.REQNNO");

		jdbcTemplate.update(
				"update [payout].[dbo].[tbl_GrpAsiaMasterFile] set FormatCordysDisbursaldate_20=SUBSTRING(CordysDisbursaldate_20, 1, 10) where FormatCordysDisbursaldate_20 is null");

		jdbcTemplate.update(
				"update [payout].[dbo].[tbl_GrpAsiaMasterFile] set DisbursalDate=FormatCordysDisbursaldate_20 ,StatusDecision='NEFT Cordy Process' , remarks='NEFT Process On '+FormatCordysDisbursaldate_20,DisStatus='Sucess',FinalRemark='Processed' where FormatCordysDisbursaldate_20 is not null and CordysStatus_31='DISBURSED' and REQNTYPE  in ('B','G')");
		jdbcTemplate.update(
				"update [payout].[dbo].[tbl_GrpAsiaMasterFile] set DisbursalDate=FormatCordysDisbursaldate_20 ,StatusDecision='DC Cordy Process' , remarks='DC Process On '+FormatCordysDisbursaldate_20,DisStatus='Sucess' ,\r\n"
						+ "FinalRemark='Proceassed' where FormatCordysDisbursaldate_20 is not null and CordysStatus_31='DISBURSED' and REQNTYPE  in ('4','F')");

		jdbcTemplate.update(
				"update [payout].[dbo].[tbl_GrpAsiaMasterFile] set StatusDecision='Cordys Reversal' , remarks='PRN Reversed',DisStatus='Failure' , FinalRemark='Cordys REVERSAL',DisbursalDate='PRN Reversed' where  CordysReversal_26 like '%REVERS%' and CordysStatus_31!='DISBURSED'");
		jdbcTemplate.update(
				"update [payout].[dbo].[tbl_GrpAsiaMasterFile] set DisbursalDate='Pending',StatusDecision='DISBURSAL_ELIGIBLE',Remarks='DISBURSAL_ELIGIBLE',DisStatus='Pending', FinalRemark='DISBURSAL_ELIGIBLE' where CordysStatus_31='DISBURSAL_ELIGIBLE' ");

		jdbcTemplate.update(
				"update [payout].[dbo].[tbl_GrpAsiaMasterFile] set DisbursalDate='Hold',StatusDecision='Hold For Sampling',Remarks='Hold For Sampling',DisStatus='Hold',FinalRemark='Hold For Sampling' where CordysStatus_31='AUTO_SAMPLING_FAILED' and FormatCordysDisbursaldate_20 is null ");
		jdbcTemplate.update(
				"update [payout].[dbo].[tbl_GrpAsiaMasterFile] set DisbursalDate='Hold',StatusDecision='Hold For Exception',Remarks='Hold For Exception',DisStatus='Hold',FinalRemark='Hold For Exception' where CordysStatus_31='CONFIRMATION' and FormatCordysDisbursaldate_20 is null ");

		jdbcTemplate.update(
				"update [payout].[dbo].[tbl_GrpAsiaMasterFile] set DisbursalDate='Hold',StatusDecision='Hold For Cordys',Remarks='Hold For Cordys',DisStatus='Hold',FinalRemark='Hold For Cordys' where CordysStatus_31='Hold' and FormatCordysDisbursaldate_20 is null");
		jdbcTemplate.update(
				"update [payout].[dbo].[tbl_GrpAsiaMasterFile] set StatusDecision=SamplingRremark where SamplingStatus like '%REVERS%'");

		jdbcTemplate.update(
				"update [payout].[dbo].[tbl_GrpAsiaMasterFile] set StatusDecision=ExceptionRemark where ExceptionStatus like '%REVERS%' ");

		jdbcTemplate.update(
				"update a set a.LANNO=b.MBNKREF from [payout].[dbo].[tbl_GrpAsiaMasterFile] a, [payout].[dbo].[tbl_GrpAsiaSpoolGPAYPF] b where a.REQNNO=b.REQNNO");

		// new query
		jdbcTemplate.update(
				"update  a set a.SUBSNUM=b.SUBSNUM,a.MasterCode=b.ZSBSNUM  from [payout].[dbo].[tbl_GrpAsiaMasterFile] a ,[payout].[dbo].[tbl_GAMasterCode] b where a.PolicyNumber=b.ChdMbDpMaster");

		jdbcTemplate.update(
				"UPDATE [payout].[dbo].[tbl_GrpAsiaMasterFile] SET UTRNo = LEFT(UTRNo, CHARINDEX('-', UTRNo) - 1) WHERE CHARINDEX('-', UTRNo) > 0;");

		jdbcTemplate.update(
				"update a set a.UTRNo=b.PaymentRefNo from [payout].[dbo].[tbl_GrpAsiaMasterFile] a,[payout].[dbo].[tbl_GroupAsiaIPLReport] b where a.REQNNO=b.UserCreditReference and b.UTRNo not  like '%ICIC%'");

		jdbcTemplate.update(
				"update a set a.UTRNo=b.UTRNo from [payout].[dbo].[tbl_GrpAsiaMasterFile] a,[payout].[dbo].[tbl_GroupAsiaIPLReport] b where a.REQNNO=b.UserCreditReference  and b.UTRNo like '%ICIC%'");

		jdbcTemplate.update(
				"update [tbl_GrpAsiaMasterFile] set FinalStatus='Ok to process as per one rupee' where TFAcNo='True' and TFIFSC='True' and SALUTL is not null and FinalStatus is null");

		jdbcTemplate.update(
				"update  [payout].[dbo].[tbl_GrpAsiaMasterFile] set FinalStatus='Ok to process masterchecklist'  where  TFIFSC='True' and TFAcNo='True'  and (SALUTL is null or SALUTL='')");

		jdbcTemplate.update(
				"update [tbl_GrpAsiaMasterFile] set FinalStatus='IFSC CODE MISMATCH' where TFAcNo='True' and TFIFSC='False'");

		jdbcTemplate.update(
				"update [tbl_GrpAsiaMasterFile] set FinalStatus='AC NO/IFSC MISMATCH' where TFAcNo='False' and TFIFSC='False'");

		jdbcTemplate.update(
				"update [tbl_GrpAsiaMasterFile] set FinalStatus='AC NO/IFSC MISMATCH' where TFAcNo='False' and TFIFSC='False'");

		jdbcTemplate.update(
				"update [tbl_GrpAsiaMasterFile] set FinalStatus='Details NOT found' where OneRsAccountNo is null or OneRsMasterIFSCNo is null");

		jdbcTemplate.update(
				"update [tbl_GrpAsiaMasterFile] set FinalStatus='Wrong Mode' where REQNTYPE='A'");
		
		jdbcTemplate.update(
				"update [tbl_GrpAsiaMasterFile] set FinalStatus='Cheque Mode' where REQNTYPE='1'");

		jdbcTemplate.update("");
		jdbcTemplate.update("");
		jdbcTemplate.update("");
		jdbcTemplate.update("");
		jdbcTemplate.update("");
		jdbcTemplate.update("");

		return false;

	}

//==============================================Export============================================================================================================================================================================================================

	@Override
	public List<GroupAsiaModel> needToCheckmasterCodefile(String startdate, String enddate) {

		final String query = "select  from [payout].[dbo].[cheque_reprocessing_revalidation] WHERE and convert(date,currentdate,105)  between '"
				+ startdate + "' and '" + enddate + "'";

		// System.out.println(" " + query);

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

		final String query = "select FORMAT(cast(Spooldate as date),'dd-MMM-yyyy'),Customer_Name,REQNNO,CHDRNUM,GROSS, '',TDSTOT,CLNTNUM,REQNTYPE,'',REQNBCDE,FORMAT(cast(PAYDATE as date),'dd-MMM-yyyy'),FORMAT(cast(AUTHDATE as date),'dd-MMM-yyyy'),DisbursalDate,\r\n"
				+ "STATUS,Remarks,'','','','',DESCR,'','','',LANNO,MEMBER_NO,'',PolicyNumber,FinalRemark,spool from [payout].[dbo].[tbl_GrpAsiaMasterFile] WHERE  convert(date,Spooldate,105)  between '"
				+ startdate + "' and '" + enddate + "'";

//		System.out.println(" " + query);

		return jdbctemplate.query(query, new ResultSetExtractor<List<GroupAsiaModel>>() {
			@Override
			public List<GroupAsiaModel> extractData(ResultSet rs) throws SQLException, DataAccessException {
				List<GroupAsiaModel> studentList = new ArrayList<GroupAsiaModel>();
				while (rs.next()) {
					GroupAsiaModel student = new GroupAsiaModel(rs.getString(1), rs.getString(2), rs.getString(3),
							rs.getString(4), rs.getString(5), rs.getString(6), rs.getString(7), rs.getString(8),
							rs.getString(9), rs.getString(10), rs.getString(11), rs.getString(12), rs.getString(13),
							rs.getString(14), rs.getString(15), rs.getString(16), rs.getString(17), rs.getString(18),
							rs.getString(19), rs.getString(20), rs.getString(21), rs.getString(22), rs.getString(23),
							rs.getString(24), rs.getString(25), rs.getString(26), rs.getString(27), rs.getString(28),
							rs.getString(29), rs.getString(30));
					studentList.add(student);
				}
				return studentList;
			}
		});

	}

	@Override
	public List<GroupAsiaModel> groupAsiaMasterfileConso(String startdate, String enddate) {

//		jdbcTemplate.update("update [payout].[dbo].[tbl_GrpAsiaMasterFile] set Spooldate = FORMAT(cast(Spooldate as date),'dd-MMM-yy')");

//		final String query = "select SpoolDate,OneRsAccountNo,TFAcNo,OneRsMasterIFSCNo,TFIFSC,OneRsMasterName,TFMastName,UserFileName,UPLOADED_ON,BANK_STATUS,STATUS_REMARK,\r\n"
//				+ " STATUS,NAME_MATCH_PERCENTAGE,NAME_MATCHED,Reason,FinalStatus,ConfirmationReceived,CordysDisbursaldate_20,CordysReversal_26,CordysStatus_31,\r\n"
//				+ " REJECTIONREASON_33,DisbursalDate,StatusDecision,Remarks,DisStatus,PAYDATE,AUTHDATE,CLNTNUM,REQNNO,PAYAMT,REQNTYPE,CHDRNUM,TTMPRCNO,Customer_Name,\r\n"
//				+ " SALUTL,LGIVNAME,LSURNAME,CLTADDR01,CLTADDR02,CLTADDR03,CLTADDR04,CLTADDR05,LANDMARK,CLTPCODE,CNTTYPE,CTYPEDES,AGNTNUM,AGGIVNAME,LANNO,\r\n"
//				+ " PYMTSURC,BANKACCKEY,BANKDESC,BANKKEY,IFSC,BRANCHDESC,BANKACCDSC,REMITTYPE,DESCR,AREACDEMV,STATCODE,CREATED_ON,TDSTOT,GROSS,REQNBCDE,\r\n"
//				+ " DEPENDENT_NO,MEMBER_NO,POLICY_ADMIN_SYSTEM,PolicyNumber,MasterCode,SUBSNUM,spool,UTRNo from [payout].[dbo].[tbl_GrpAsiaMasterFile] WHERE  convert(date,Spooldate,105)  between '"
//				+ startdate + "' and '" + enddate + "'";

		final String query = "select SpoolDate,OneRsAccountNo,TFAcNo,OneRsMasterIFSCNo,TFIFSC,OneRsMasterName,TFMastName,BANK_STATUS,UPLOADED_ON,FinalStatus,\r\n"
				+ "	ConfirmationReceived,'',CordysDisbursaldate_20,CordysReversal_26,CordysStatus_31,REJECTIONREASON_33,DisbursalDate,\r\n"
				+ "	StatusDecision,Remarks,STATUS,UTRNo,'',Customer_Name,PAYDATE,AUTHDATE,CLNTNUM,REQNNO,CHEQNO,PAYAMT,REQNTYPE,CHDRNUM,\r\n"
				+ "	TTMPRCNO,SALUTL,LGIVNAME,LSURNAME,CNTTYPE,CTYPEDES,AGNTNUM,LANNO,PYMTSURC,NETAMT,BANKACCKEY,BANKDESC,BANKKEY,\r\n"
				+ "	IFSC,DESCR,COWNNUM,TDSTOT,GROSS,REQNBCDE,DEPENDENT_NO,MEMBER_NO,PolicyNumber,'','',spool  from [payout].[dbo].[tbl_GrpAsiaMasterFile]";

//		System.out.println(" " + query);

		return jdbctemplate.query(query, new ResultSetExtractor<List<GroupAsiaModel>>() {
			@Override
			public List<GroupAsiaModel> extractData(ResultSet rs) throws SQLException, DataAccessException {
				List<GroupAsiaModel> studentList = new ArrayList<GroupAsiaModel>();
				while (rs.next()) {
					GroupAsiaModel student = new GroupAsiaModel(rs.getString(1), rs.getString(2), rs.getString(3),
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
							rs.getString(54), rs.getString(55), rs.getString(56));
					studentList.add(student);
				}
				return studentList;
			}
		});

	}
	// ================================================================================================================================

	public List<GAModel> groupAsiaTot(String startdate, String enddate) {

//		jdbcTemplate.update("update [payout].[dbo].[tbl_GrpAsiaMasterFile] set Spooldate = FORMAT(cast(Spooldate as date),'dd-MMM-yy')");

//		final String query = "select SpoolDate,OneRsAccountNo,TFAcNo,OneRsMasterIFSCNo,TFIFSC,OneRsMasterName,TFMastName,UserFileName,UPLOADED_ON,BANK_STATUS,STATUS_REMARK,\r\n"
//				+ " STATUS,NAME_MATCH_PERCENTAGE,NAME_MATCHED,Reason,FinalStatus,ConfirmationReceived,CordysDisbursaldate_20,CordysReversal_26,CordysStatus_31,\r\n"
//				+ " REJECTIONREASON_33,DisbursalDate,StatusDecision,Remarks,DisStatus,PAYDATE,AUTHDATE,CLNTNUM,REQNNO,PAYAMT,REQNTYPE,CHDRNUM,TTMPRCNO,Customer_Name,\r\n"
//				+ " SALUTL,LGIVNAME,LSURNAME,CLTADDR01,CLTADDR02payamt,CLTADDR03,CLTADDR04,CLTADDR05,LANDMARK,CLTPCODE,CNTTYPE,CTYPEDES,AGNTNUM,AGGIVNAME,LANNO,\r\n"
//				+ " PYMTSURC,BANKACCKEY,BANKDESC,BANKKEY,IFSC,BRANCHDESC,BANKACCDSC,REMITTYPE,DESCR,AREACDEMV,STATCODE,CREATED_ON,TDSTOT,GROSS,REQNBCDE,\r\n"
//				+ " DEPENDENT_NO,MEMBER_NO,POLICY_ADMIN_SYSTEM,PolicyNumber,MasterCode,SUBSNUM,spool,UTRNo from [payout].[dbo].[tbl_GrpAsiaMasterFile] WHERE  convert(date,Spooldate,105)  between '"
//				+ startdate + "' and '" + enddate + "'";

		jdbcTemplate.update(
				"update [payout].[dbo].[MasterFileConso] set PAYDATE = FORMAT(cast(PAYDATE as date),'dd-MMM-yy')");
		jdbcTemplate.update(
				"update [payout].[dbo].[MasterFileConso] set AUTHDATE = FORMAT(cast(AUTHDATE as date),'dd-MMM-yy')");
		jdbcTemplate.update(
				"update [payout].[dbo].[MasterFileConso] set final_status=remarks");
		
		jdbcTemplate.update(
				"update [payout].[dbo].[MasterFileConso] set final_status='PROCESSED' where remarks like '%process%'");

		final String query = "select date,customer_name,reqnno,chdrnum,gross,payamt,tdstot,clntnum,reqntype,pymtsurc,reqnbcde,paydate,authdate,disbursal_date,\r\n"
				+ "status_decision,remarks,'',CNTTYPE,CTYPEDES,utrn,descr,'',agntnum,'',lanno,member_no,'',policy_number,final_status,spool from [payout].[dbo].[MasterFileConso] where convert(date,date,105)  between '"+ startdate + "' and '" + enddate + "' order by date";

//		System.out.println(" " + query);

		return jdbctemplate.query(query, new ResultSetExtractor<List<GAModel>>() {
			@Override
			public List<GAModel> extractData(ResultSet rs) throws SQLException, DataAccessException {
				List<GAModel> studentList = new ArrayList<GAModel>();
				while (rs.next()) {
					GAModel student = new GAModel(rs.getString(1), rs.getString(2), rs.getString(3), rs.getString(4),
							rs.getString(5), rs.getString(6), rs.getString(7), rs.getString(8), rs.getString(9),
							rs.getString(10), rs.getString(11), rs.getString(12), rs.getString(13), rs.getString(14),
							rs.getString(15), rs.getString(16), rs.getString(17), rs.getString(18), rs.getString(19),
							rs.getString(20), rs.getString(21), rs.getString(22), rs.getString(23), rs.getString(24),
							rs.getString(25), rs.getString(26), rs.getString(27), rs.getString(28), rs.getString(29),
							rs.getString(30));
					studentList.add(student);
				}
				return studentList;
			}
		});

	}
	
	//================================================================================================================================
	
	
	
	@Override
	public List<GAModel> groupAsiaChqTot(String startdate, String enddate) {


		jdbcTemplate.update("Truncate table tbl_GroupAsiaChqMasterFileConsoMonth");
	
		jdbcTemplate.update("INSERT INTO [payout].[dbo].[tbl_GroupAsiaChqMasterFileConsoMonth] SELECT * FROM tbl_GroupAsiaChqMasterFileConso AS A\r\n"
				+ "WHERE NOT EXISTS (SELECT 1 FROM [payout].[dbo].[tbl_GroupAsiaChqMasterFileConsoMonth] AS B WHERE B.reqnno = A.reqnno);");
	
//		jdbcTemplate.update("INSERT INTO [payout].[dbo].[tbl_GroupAsiaChqMasterFileConsoMonth] SELECT * from [payout].[dbo].[tbl_GroupAsiaChqMasterFileConso]");
		
//		final String query = "select  date,customer_name,reqnno,chdrnum,gross,netamt,tdstot,clntnum,reqntype,pymtsurc,reqnbcde,paydate,authdate,\r\n"
//				+ "[Dispatch date],cnttype,ctypedes,[AWB No],descr,'',agntnum,'',lanno,member_no,dependent_no,policy_number,remarks from [payout].[dbo].[tbl_GroupAsiaChqMasterFileConsoMonth] where convert(date,upl_date,105)  between '"+ startdate + "' and '" + enddate + "' order by upl_date";

		
		final String query = "select  date,customer_name,reqnno,chdrnum,gross,netamt,tdstot,clntnum,reqntype,pymtsurc,reqnbcde,paydate,authdate,\r\n"
				+ "[Dispatch date],cnttype,ctypedes,[AWB No],descr,'',agntnum,'',lanno,member_no,dependent_no,policy_number,remarks from [payout].[dbo].[tbl_GroupAsiaChqMasterFileConsoMonth]";

//		System.out.println(" " + query);

		return jdbctemplate.query(query, new ResultSetExtractor<List<GAModel>>() {
			@Override
			public List<GAModel> extractData(ResultSet rs) throws SQLException, DataAccessException {
				List<GAModel> studentList = new ArrayList<GAModel>();
				while (rs.next()) {
					GAModel student = new GAModel(rs.getString(1), rs.getString(2), rs.getString(3), rs.getString(4),
							rs.getString(5), rs.getString(6), rs.getString(7), rs.getString(8), rs.getString(9),
							rs.getString(10), rs.getString(11), rs.getString(12), rs.getString(13), rs.getString(14),
							rs.getString(15), rs.getString(16), rs.getString(17), rs.getString(18), rs.getString(19),
							rs.getString(20), rs.getString(21), rs.getString(22), rs.getString(23), rs.getString(24),
							rs.getString(25), rs.getString(26));
					studentList.add(student);
				}
				return studentList;
			}
		});

	}



//================================================================================================================================

	@Override
	public List<GroupAsiaModel> groupAsiaMasterRequiredFile(String startdate, String enddate) {

		final String query = "select REQNNO,CHDRNUM,DEPENDENT_NO,MEMBER_NO,PolicyNumber,MasterCode,SUBSNUM  from [payout].[dbo].[tbl_GrpAsiaMasterFile]  where SALUTL is null and convert(date,Spooldate,105)  between '"
				+ startdate + "' and '" + enddate + "'";

		System.out.println(" " + query);

		return jdbctemplate.query(query, new ResultSetExtractor<List<GroupAsiaModel>>() {
			@Override
			public List<GroupAsiaModel> extractData(ResultSet rs) throws SQLException, DataAccessException {
				List<GroupAsiaModel> studentList = new ArrayList<GroupAsiaModel>();
				while (rs.next()) {
					GroupAsiaModel student = new GroupAsiaModel(rs.getString(1), rs.getString(2), rs.getString(3),
							rs.getString(4), rs.getString(5), rs.getString(6), rs.getString(7));
					studentList.add(student);
				}
				return studentList;
			}
		});

	}

	// ================================================================================================================================

//	@Override
//	public List<GroupAsiaModel> PivotStatus() {
//
//		List<GroupAsiaModel> l = jdbcTemplate.query(
//				"SELECT FinalRemark, DisbursalDate, COUNT(*) AS count, SUM(CAST(GROSS AS FLOAT)) AS total_gross FROM [payout].[dbo].[tbl_GrpAsiaMasterFile] GROUP BY FinalRemark, DisbursalDate ORDER BY FinalRemark, DisbursalDate;",
//				new GARowMapper());
//		return l;
//
//	}
//
//	private static class GARowMapper implements RowMapper<GroupAsiaModel> {
//
//		@Override
//		public GroupAsiaModel mapRow(ResultSet rs, int rowNum) throws SQLException {
//
//			GroupAsiaModel asiaModel = new GroupAsiaModel();
//			asiaModel.setFinalRemark(rs.getString("FinalRemark"));
//			asiaModel.setDisbursalDate(rs.getString("DisbursalDate"));
//			asiaModel.setCount(rs.getInt("count"));
//			asiaModel.setGrossAmountSummary(rs.getDouble("total_gross"));
//
//			return asiaModel;
//		}
//
//	}
	
	
//	@Override
//	public List<GroupAsiaModel> PivotStatus() {
//
//		List<GroupAsiaModel> l = jdbcTemplate.query(
//				"SELECT final_status, disbursal_date, COUNT(*) AS count, SUM(CAST(GROSS AS FLOAT)) AS total_gross FROM [payout].[dbo].[MasterFileConso] GROUP BY final_status, disbursal_date ORDER BY final_status, disbursal_date;",
//				new GARowMapper());
//		return l;
//
//	}
	

	
	@Override
	public List<GroupAsiaModel> PivotStatus(String startdate, String enddate) {

	    List<GroupAsiaModel> l = jdbcTemplate.query(
	        "SELECT final_status, " +
	        "FORMAT(disbursal_dt, 'dd-MMM-yy') AS disbursal_date, " +
	        "COUNT(reqnno) AS count_of_prn, " +
	        "SUM(TRY_CONVERT(decimal(18,2), REPLACE(LTRIM(RTRIM(payamt)), ',', ''))) AS net_amount " +
	        "FROM ( " +
	        "   SELECT final_status, " +
	        "          TRY_CONVERT(date, disbursal_date, 105) AS disbursal_dt, " +
	        "          reqnno, payamt " +
	        "   FROM [payout].[dbo].[MasterFileConso]  WHERE CONVERT(date, date, 105) BETWEEN '" + startdate + "' and '" + enddate + "'  " +
	        ") t " +
	        "GROUP BY final_status, disbursal_dt " +
	        "ORDER BY CASE \r\n"
	        + "    WHEN final_status = 'PROCESSED' THEN 1\r\n"
	        + "    WHEN final_status = 'DISBURSAL_ELIGIBLE' THEN 2\r\n"
	        + "    WHEN final_status LIKE '%HOLD%' THEN 3\r\n"
	        + "    WHEN final_status LIKE '%REVERSED%' THEN 4\r\n"
	        + "    ELSE 5\r\n"
	        + "END,\r\n"
	        + "disbursal_dt",
	        
	        new GARowMapper());

	    return l;
	}

	private static class GARowMapper implements RowMapper<GroupAsiaModel> {

		@Override
		public GroupAsiaModel mapRow(ResultSet rs, int rowNum) throws SQLException {

			GroupAsiaModel asiaModel = new GroupAsiaModel();
			asiaModel.setFinalRemark(rs.getString("final_status"));
			asiaModel.setDisbursalDate(rs.getString("disbursal_date"));
			asiaModel.setCount(rs.getInt("count_of_prn"));
			asiaModel.setGrossAmountSummary(rs.getDouble("net_amount"));

			return asiaModel;
		}

	}

//================================================================================================================================

	
	@Override
	public List<GroupAsiaModel> MaseterPivotStatus() {

	    List<GroupAsiaModel> l = jdbcTemplate.query(
	        "SELECT FinalStatus, COUNT(reqnno) AS total_count,SUM(TRY_CAST (NULLIF(payamt,'') as decimal(18,2))) AS total_payamt FROM [payout].[dbo].[tbl_GrpAsiaMasterFile]  GROUP BY FinalStatus",
	        
	        new GroupAsiaRowMapper());

	    return l;
	}
	
	private static class GroupAsiaRowMapper implements RowMapper<GroupAsiaModel> {

		@Override
		public GroupAsiaModel mapRow(ResultSet rs, int rowNum) throws SQLException {

			GroupAsiaModel asiaModel = new GroupAsiaModel();
			asiaModel.setFinalRemark(rs.getString("FinalStatus"));
			asiaModel.setCount(rs.getInt("total_count"));
			asiaModel.setGrossAmountSummary(rs.getDouble("total_payamt"));

	        return asiaModel;
		}

	}
	
	
	//================================================================================================================================

	@Override
	public boolean uplMasterFile(String string) {

		try (Connection con = datasource.getConnection()) {
			CallableStatement cs = con.prepareCall("{ call [dbo].[uplGAMasterCodeFile](?) }");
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





//================================================================================================================================

}
