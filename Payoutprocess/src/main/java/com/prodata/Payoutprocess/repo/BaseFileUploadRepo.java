package com.prodata.Payoutprocess.repo;

import java.util.List;

import javax.servlet.http.HttpSession;

import org.springframework.jdbc.core.namedparam.MapSqlParameterSource;
import org.springframework.stereotype.Service;

import com.prodata.Payoutprocess.model.BaseFileStatus;
import com.prodata.Payoutprocess.model.UserModel;

@Service
public interface BaseFileUploadRepo {

	public String insertbasicd_file(String query, List<MapSqlParameterSource> params);
	
	public String insertbasicd04_file(String query, List<MapSqlParameterSource> params);

	public String insertbasicdepmfile(String query, List<MapSqlParameterSource> params);

	public String insertemp_file(String query, List<MapSqlParameterSource> params);

    public String insertonersdata(String query, List<MapSqlParameterSource> params);
    
    public String insertsruonersdata(String query, List<MapSqlParameterSource> params);

	public String insertpayout_file(String query, List<MapSqlParameterSource> params);

	public String insertpayout30_file(String query, List<MapSqlParameterSource> params);

	public String insertpayinpayout_fileR1(String query, List<MapSqlParameterSource> params);

	public String insertpayinpayout_fileR2(String query, List<MapSqlParameterSource> params);

	public String insertglquery_fileR1(String query, List<MapSqlParameterSource> params);

	public String insertglquery_fileR2(String query, List<MapSqlParameterSource> params);

	public String insertglquery_fileR3(String query, List<MapSqlParameterSource> params);

	public String insertglquery_fileR4(String query, List<MapSqlParameterSource> params);

	public String insertglquery_fileR5(String query, List<MapSqlParameterSource> params);

	public String insertAnnuityFile(String query, List<MapSqlParameterSource> params);
	
	public String insertNmCodeList(String query, List<MapSqlParameterSource> params);

	public String insertRepatconList(String query, List<MapSqlParameterSource> params);
	
	public String insertRepatT180conList(String query, List<MapSqlParameterSource> params);

	public String insertMandateDetachmentRemarList(String query, List<MapSqlParameterSource> params);

	public String insertMandateDeatchmentApporvalList(String query, List<MapSqlParameterSource> params);

	
	public String insertNameMimsatchApporvalList(String query, List<MapSqlParameterSource> params);

	public String insertDetachmentList(String query, List<MapSqlParameterSource> params);

	List<String> fetchFileName();

	List<UserModel> fetchEmpId();

	public List<BaseFileStatus> getReport(String startDate, String endDate, String empList);

	List<BaseFileStatus> marqueCount();
	
	List<BaseFileStatus> marqueCount04();

	List<BaseFileStatus> marqueCount01();

	List<BaseFileStatus> marqueCountT30();

	public String insertAnnuityemp_file(String sql, List<MapSqlParameterSource> paramList);

	public String insertglquery_fileR1_Annuity(String sql, List<MapSqlParameterSource> paramList);

	public String insertglquery_fileR2_Annuity(String sql, List<MapSqlParameterSource> paramList1);

	public String insertglquery_fileR3_Annuity(String sql, List<MapSqlParameterSource> paramList2);

	public String insertglquery_fileR4_Annuity(String sql, List<MapSqlParameterSource> paramList3);

	public String insertglquery_fileR5_Annuity(String sql, List<MapSqlParameterSource> paramList4);

	public String insertbasicd_file_Annuity(String sql, List<MapSqlParameterSource> paramList);

	public String insertAnnutiyIApayoutUpl(String sql, List<MapSqlParameterSource> paramList);

	public String insert_Annuity_Basefile(String sql, List<MapSqlParameterSource> paramList);

	public String insertbasicd_fileT30(String sql, List<MapSqlParameterSource> paramList);

	public String insertglquery_fileR1T30(String sql, List<MapSqlParameterSource> paramList);

	
	public String insertglquery_fileR2T30(String sql, List<MapSqlParameterSource> paramList1);

	public String insertglquery_fileR3T30(String sql, List<MapSqlParameterSource> paramList2);

	public String insertglquery_fileR4T30(String sql, List<MapSqlParameterSource> paramList3);

	public String insertglquery_fileR5T30(String sql, List<MapSqlParameterSource> paramList4);
	
	public String insertglquery_fileR1T01(String sql, List<MapSqlParameterSource> paramList);

	
	public String insertglquery_fileR2T01(String sql, List<MapSqlParameterSource> paramList1);

	public String insertglquery_fileR3T01(String sql, List<MapSqlParameterSource> paramList2);

	public String insertglquery_fileR4T01(String sql, List<MapSqlParameterSource> paramList3);

	public String insertglquery_fileR5T01(String sql, List<MapSqlParameterSource> paramList4);


	public String insertpayinpayout_fileR1T30(String sql, List<MapSqlParameterSource> paramList);

	public String insertpayinpayout_fileR2T30(String sql, List<MapSqlParameterSource> paramList1);

	public String insertpayinpayout_fileR1T01(String sql, List<MapSqlParameterSource> paramList);

	public String insertpayinpayout_fileR2T01(String sql, List<MapSqlParameterSource> paramList1);

 
	public List<String> fetchFileNameT180();

	public List<String> fetchFileNameT30();

	public List<String> fetchFileNameT04();

	public List<String> fetchFileNameT01();

	public String insertnameMisMarchIpru(String sql, List<MapSqlParameterSource> paramList);

	//===============================Jun=================
	int baseProjunProCount(HttpSession s);

	int baseProjunOkToProCount(HttpSession s);
	
	int baseProjunNoMandateCount(HttpSession s);

	int baseProjunDeatDoneCount(HttpSession s);
	
	int baseProjunNoDetEpmCount(HttpSession s);

	int baseProjunDeatPenCount(HttpSession s);
	
     int baseProjunRepPenCount(HttpSession s);
	
	int baseProjunRectPenount(HttpSession s);

	int baseProjunNotOneRsCount(HttpSession s);
	
	int baseProjunIpruCount(HttpSession s);
	
	int baseProjunCount(HttpSession s);
	
	
	//=====================================july============================
	
	
	int baseProjulProCount(HttpSession s);

	int baseProjulOkToProCount(HttpSession s);
	
	int baseProjulNoMandateCount(HttpSession s);

	int baseProjulDeatDoneCount(HttpSession s);
	
	int baseProjulNoDetEpmCount(HttpSession s);

	int baseProjulDeatPenCount(HttpSession s);
	
     int baseProjulRepPenCount(HttpSession s);
	
	int baseProjulRectPenount(HttpSession s);

	int baseProjulNotOneRsCount(HttpSession s);
	
	int baseProjulIpruCount(HttpSession s);
	
	int baseProjulCount(HttpSession s);
	
	//=====================================Aug============================
	
	int baseProAugProCount(HttpSession s);

	int baseProAugOkToProCount(HttpSession s);
	
	int baseProAugNoMandateCount(HttpSession s);

	int baseProAugDeatDoneCount(HttpSession s);
	
	int baseProAugNoDetEpmCount(HttpSession s);

	int baseProAugDeatPenCount(HttpSession s);
	
     int baseProAugRepPenCount(HttpSession s);
	
	int baseProAugRectPenount(HttpSession s);

	int baseProAugNotOneRsCount(HttpSession s);
	
	int baseProAugIpruCount(HttpSession s);
	
	int baseProAugCount(HttpSession s);
	
	//=====================================Sep============================
	int baseProSepProCount(HttpSession s);

	int baseProSepOkToProCount(HttpSession s);
	
	int baseProSepNoMandateCount(HttpSession s);

	int baseProSepDeatDoneCount(HttpSession s);
	
	int baseProSepNoDetEpmCount(HttpSession s);

	int baseProSepDeatPenCount(HttpSession s);
	
     int baseProSepRepPenCount(HttpSession s);
	
	int baseProSepRectPenount(HttpSession s);

	int baseProSepNotOneRsCount(HttpSession s);
	
	int baseProSepIpruCount(HttpSession s);
	
	int baseProSepCount(HttpSession s);
	
	//=====================================Oct============================

	int baseProOctProCount(HttpSession s);

	int baseProOctOkToProCount(HttpSession s);
	
	int baseProOctNoMandateCount(HttpSession s);

	int baseProOctDeatDoneCount(HttpSession s);
	
	int baseProOctNoDetEpmCount(HttpSession s);

	int baseProOctDeatPenCount(HttpSession s);
	
     int baseProOctRepPenCount(HttpSession s);
	
	int baseProOctRectPenount(HttpSession s);

	int baseProOctNotOneRsCount(HttpSession s);
	
	int baseProOctIpruCount(HttpSession s);
	
	int baseProOctCount(HttpSession s);
	
	//=====================================Nov============================

	int baseProNovProCount(HttpSession s);

	int baseProNovOkToProCount(HttpSession s);
	
	int baseProNovNoMandateCount(HttpSession s);

	int baseProNovDeatDoneCount(HttpSession s);
	
	int baseProNovNoDetEpmCount(HttpSession s);

	int baseProNovDeatPenCount(HttpSession s);
	
     int baseNovRepPenCount(HttpSession s);
	
	int baseNovRectPenount(HttpSession s);

	int baseNovNotOneRsCount(HttpSession s);
	
	int baseNovIpruCount(HttpSession s);
	
	int baseNovCount(HttpSession s);
	
	//=====================================Dec============================

		int baseProDecProCount(HttpSession s);

		int baseProDecOkToProCount(HttpSession s);
		
		int baseProDecNoMandateCount(HttpSession s);

		int baseProDecDeatDoneCount(HttpSession s);
		
		int baseProDecNoDetEpmCount(HttpSession s);

		int baseProDecDeatPenCount(HttpSession s);
		
	     int baseDecRepPenCount(HttpSession s);
		
		int baseDecRectPenount(HttpSession s);

		int baseDecNotOneRsCount(HttpSession s);
		
		int baseDecIpruCount(HttpSession s);
		
		int baseDecCount(HttpSession s);

		public List<BaseFileStatus> allCountAsPerMaturityDate();

		public int baseProDecDisCount(HttpSession s);

		public int baseProJunDisCount(HttpSession s);

		public int baseProJulDisCount(HttpSession s);

		public int baseProAugDisCount(HttpSession s);

		public int baseProSepDisCount(HttpSession s);

		public int baseProOctDisCount(HttpSession s);

		public int baseProNovDisCount(HttpSession s);

		public String insertemp_fileT3(String query, List<MapSqlParameterSource> params);
		
		public String insertemp_fileT04(String query, List<MapSqlParameterSource> params);


		public List<String> fetchFileNameT90();

		public String insertemp_fileT90(String sql, List<MapSqlParameterSource> paramList);

		public String insertbasicd_fileT90(String sql, List<MapSqlParameterSource> paramList);

		public String insertglquery_fileR1T90(String sql, List<MapSqlParameterSource> paramList);

		public String insertglquery_fileR5T90(String sql, List<MapSqlParameterSource> paramList4);

		public String insertglquery_fileR4T90(String sql, List<MapSqlParameterSource> paramList3);

		public String insertglquery_fileR3T90(String sql, List<MapSqlParameterSource> paramList2);

		public String insertglquery_fileR2T90(String sql, List<MapSqlParameterSource> paramList1);

		public String insertpayinpayout_fileR1T90(String sql, List<MapSqlParameterSource> paramList);

		public String insertpayinpayout_fileR2T90(String sql, List<MapSqlParameterSource> paramList1);

		public String insertMandateDetach_file(String sql, List<MapSqlParameterSource> paramList1);

		public List<BaseFileStatus> marqueCount90();

		public String insertMandateDetachExtra_file(String sql, List<MapSqlParameterSource> paramList);

		public String insertMandateDetachExtra_fileT90(String sql, List<MapSqlParameterSource> paramList);

		public String insertNmCodeListT90(String sql, List<MapSqlParameterSource> paramList);

		public String insertMandateAttachT90_file(String sql, List<MapSqlParameterSource> paramList1);

		String insertDeatchmentT90(String sql, List<MapSqlParameterSource> params);

		public String insertElePaymentData(String sql, List<MapSqlParameterSource> paramList);

		public String insertemail_file(String sql, List<MapSqlParameterSource> paramList);

	
	

	

}

