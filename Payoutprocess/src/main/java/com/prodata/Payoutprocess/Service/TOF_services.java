package com.prodata.Payoutprocess.Service;

import java.util.List;

import javax.servlet.http.HttpSession;

import com.prodata.Payoutprocess.model.SourceTargetDetails;
import com.prodata.Payoutprocess.model.Tof_model;

public interface TOF_services {

	int tofcasecount();

	List<Tof_model> tofcaselist();

	List<Tof_model> serach(String policyno, String callid, String subtype, String nameRemark);

	List<Tof_model> display(String policyno, String callid, String nameRemark, String username);

	List<String> stateheadname();

	List<String> tofsubtypelist();

	int getCncCount();

	int getTioReportCount();

	int getBoCount();

	int getNastieCount();

	List<String> approver1List();

	List<Tof_model> getDip(String callid);

	List<String> approver2List();

	List<String> dnpapproverList();

	boolean insertTofData(Tof_model tofmodel, SourceTargetDetails sourcedetails,String policyno, String callid, String status, HttpSession s);

	List<Tof_model> getNamecheck(String callid);

	int insertApproverChecking(String approval1, String stateheadapproval, String approval2, String dnpapproval1,String approvaldiscreason,
			String username, String date, String policyno, String callid);

	List<Tof_model> tofapprovalcaselist();

	int tofapprovalcasecount();

	List<Tof_model> serachapprover(String policyno, String callid, String subtype, String nameRemark);

	List<Tof_model> getapp(String callid);

	int insertremarkdata(String discremark);

	List<String> discremark();

	List<Tof_model> toffilescount();

	int deleteremarkdata(String dltdiscrepancymark);

	List<String> toffilename();

	boolean reupload();

	int getTargetBoCount();

	int getLppsCount();

	List<Tof_model> tofdisccaselist();

	int tofdisccasecount();

	List<Tof_model> serachdisc(String policyno, String callid, String subtype, String nameRemark);

	List<String> getGlcode();

	int tofmanagerqueuecasecount();

	List<Tof_model> tofmanagerqueuelist();

	List<Tof_model> serachmanagerqueue(String policyno, String callid, String subtype, String nameRemark);

	int tofassigneecasecount();

	List<Tof_model> tofassignee();

	List<Tof_model> serachassignee(String policyno, String callid, String subtype, String nameRemark);

	int tofmwpacasecount();

	List<Tof_model> tofmwpa();

	int tofscwfcasecount();

	List<Tof_model> tofscwf();

	List<Tof_model> serachmwpa(String policyno, String callid, String subtype, String nameRemark);

	String updateuser(String policyno, String callid, String nameRemark, String username);

	String gettofuser(String policyno, String callid, String nameRemark, String username);

	Object updatequery();


//	void updateuser(String username);




}
