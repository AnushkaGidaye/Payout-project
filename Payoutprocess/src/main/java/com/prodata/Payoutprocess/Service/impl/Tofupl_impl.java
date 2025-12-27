package com.prodata.Payoutprocess.Service.impl;

import java.util.List;

import javax.servlet.http.HttpSession;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.namedparam.MapSqlParameterSource;
import org.springframework.stereotype.Service;

import com.prodata.Payoutprocess.Service.Tofupl_service;
import com.prodata.Payoutprocess.model.UserModel;
import com.prodata.Payoutprocess.repo.Tofupl_repo;

@Service
public class Tofupl_impl implements Tofupl_service {

	@Autowired
	Tofupl_repo tofrepo;

	@Autowired
	JdbcTemplate jdbctemplate;

	@Override
	public String insertToiReport(List<MapSqlParameterSource> paramList, HttpSession s) {

		UserModel user = (UserModel) s.getAttribute("user");
		String username = user.getEmpid();
		
		jdbctemplate.update("truncate table [payout].[dbo].[Ti Report Upload]");

	

		String sql = "insert into [payout].[dbo].[Ti Report Upload]([Callid],[Dateassign],[Assignedby],[Assignee],[Calltype],[Subtype],[Tracker],[Callsource],[Callsourceref],[Committat],[Callcategory],[Recvddate],[Owner],[Subset.Hni],[Policyno],[Applicationno],[Closereason],[Advisorname],[Smname],[Calldesc],[Location1],[Blackliststatus],[Tatdate],[Accmgr],[Desc1],[Groupname],[Subgroup],[Strfield2],[Areacode],[Nri],[Agenttype],[Srcappno],[Srccntno],[Target application no1],[Target contract no1],[Amount for transfer1],[Target application no2],[Target contract no2],[Amount for transfer2],[Target application no3],[Target contract no3],[Amount for transfer3],[Amount for excess refund],[Chqno],[Amount],[Cheque defaced],[Agentid],[Prod Desc],[Dbo Custmaster.Hni],[Vipindicator],[Firstname],[Lastname],[Status],[Source of Business],[Date of Death],[Assignee Tag],[Product 1],[Rainvest Tag],[Product 2],[S2S Propensity],[DNP Indi],[BranchCode],[Channel1],[Channel10],[Channel9],[Channel13],[Channel],[Target Channel 10],[Target Channel 10 Final],[Target Channel13],[Target Channel 13 Final],[Target Structure],[Target Product Category Final],[Sales Zone],[Sales State],[Approver],[Approver 2],[Approver DNP Renewal],[FV],[SV],[upl_date],[upl_name]) values (:callid,:dateassign,:assigndby,:assignee,:calltype,:subtype,:tracker,:callsource,:callsourceref,:commitat,:callcategory,:recvddate,:owner,:subsethni,:policyno,:applicationno,:closereason,:advisorname,:smname,:calldesc,:location1,:blackliststatus,:tatdate,:accmgr,:desc1,:groupname,:subgroup,:strfield,:areacode,:nri,:agenttype,:srcappno,:srcnntno,:targetapplicatonno1,:targetcontractno1,:amounttrasfer1,:targetapplicatonno2,:targetcontractno2,:amounttrasfer2,:targetapplicatonno3,:targetcontractno3,:amounttrasfer3,:amountexcessrefund,:cheqno,:amount,:chequedefaced,:agentid,:proddesc,:dbocustmaster,:vipinindicator,:firstname,:lastname,:status,:sourceofbusiness,:dateofdeath,:assigneetag,:product1,:rainvesttag,:product2,:s2spropensity,:dnpindicator,:branchcode,:channel1,:channel10,:channel9,:channel13,:channel,:targetchannel10,:targetchannel10final,:targetchannel13,:targetchannel13final,:targetstructure,:targetproductcategoryfinal,:salezone,:salestate,:approver,:approver2,:approvaldnprenewal,:fv,:sv,(SELECT CAST( GETDATE() AS Date )),('"
				+ username + "'))";
		
		

		
		
		return tofrepo.insertToiReport(sql, paramList);
		
		
		
		
		
		
	}

	@Override
	public void insertToiReport(String callid, String dateassign, String assigndby, String assignee, String calltype,
			String subtype, String tracker, String callsource, String callsourceref, Double commitat,
			String callcategory, String recvddate, String owner, String subsethni, String policyno,
			String applicationno, String closereason, String advisorname, String smname, String calldesc,
			String location1, String blackliststatus, String tatdate, String accmgr, String desc1, String groupname,
			String subgroup, String strfield, String areacode, String nri, String agenttype, String srcappno,
			String srcnntno, String targetapplicatonno1, String targetcontractno1, String amounttrasfer1,
			String targetapplicatonno2, String targetcontractno2, String amounttrasfer2, String targetapplicatonno3,
			String targetcontractno3, String amounttrasfer3, Double amountexcessrefund, String cheqno, Double amount,
			String chequedefaced, String agentid, String proddesc, String dbocustmaster, String vipinindicator,
			String firstname, String lastname, String status, String sourceofbusiness, Double dateofdeath,
			String assigneetag, String product1, String rainvesttag, String product2, String s2spropensity,
			String dnpindicator, String branchcode, String channel1, String channel10, String channel9,
			String channel13, String channel, String targetchannel10, String targetchannel10final,
			String targetchannel13, String targetchannel13final, String targetstructure,
			String targetproductcategoryfinal, String salezone, String salestate, String approver, String approver2,
			String approvaldnprenewal, String fv, String sv, List<MapSqlParameterSource> paramList) {

		MapSqlParameterSource param = new MapSqlParameterSource();
		param.addValue("callid", callid);
		param.addValue("dateassign", dateassign);
		param.addValue("assigndby", assigndby);
		param.addValue("assignee", assignee);
		param.addValue("calltype", calltype);
		param.addValue("subtype", subtype);
		param.addValue("tracker", tracker);
		param.addValue("callsource", callsource);
		param.addValue("callsourceref", callsourceref);
		param.addValue("commitat", commitat);
		param.addValue("callcategory", callcategory);
		param.addValue("recvddate", recvddate);
		param.addValue("owner", owner);
		param.addValue("subsethni", subsethni);
		param.addValue("policyno", policyno);
		param.addValue("applicationno", applicationno);
		param.addValue("closereason", closereason);
		param.addValue("advisorname", advisorname);
		param.addValue("smname", smname);
		param.addValue("calldesc", calldesc);
		param.addValue("location1", location1);
		param.addValue("blackliststatus", blackliststatus);
		param.addValue("tatdate", tatdate);
		param.addValue("accmgr", accmgr);
		param.addValue("desc1", desc1);
		param.addValue("groupname", groupname);
		param.addValue("subgroup", subgroup);
		param.addValue("strfield", strfield);
		param.addValue("areacode", areacode);
		param.addValue("nri", nri);
		param.addValue("agenttype", agenttype);
		param.addValue("srcappno", srcappno);
		param.addValue("srcnntno", srcnntno);
		param.addValue("targetapplicatonno1", targetapplicatonno1);
		param.addValue("targetcontractno1", targetcontractno1);
		param.addValue("amounttrasfer1", amounttrasfer1);
		param.addValue("targetapplicatonno2", targetapplicatonno2);
		param.addValue("targetcontractno2", targetcontractno2);
		param.addValue("amounttrasfer2", amounttrasfer2);
		param.addValue("targetapplicatonno3", targetapplicatonno3);
		param.addValue("targetcontractno3", targetcontractno3);
		param.addValue("amounttrasfer3", amounttrasfer3);
		param.addValue("amountexcessrefund", amountexcessrefund);
		param.addValue("cheqno", cheqno);
		param.addValue("amount", amount);
		param.addValue("chequedefaced", chequedefaced);
		param.addValue("agentid", agentid);
		param.addValue("proddesc", proddesc);
		param.addValue("dbocustmaster", dbocustmaster);
		param.addValue("vipinindicator", vipinindicator);
		param.addValue("firstname", firstname);
		param.addValue("lastname", lastname);
		param.addValue("status", status);
		param.addValue("sourceofbusiness", sourceofbusiness);
		param.addValue("dateofdeath", dateofdeath);
		param.addValue("assigneetag", assigneetag);
		param.addValue("product1", product1);
		param.addValue("rainvesttag", rainvesttag);
		param.addValue("product2", product2);
		param.addValue("s2spropensity", s2spropensity);
		param.addValue("dnpindicator", dnpindicator);
		param.addValue("branchcode", branchcode);
		param.addValue("channel1", channel1);
		param.addValue("channel10", channel10);
		param.addValue("channel9", channel9);
		param.addValue("channel13", channel13);
		param.addValue("channel", channel);
		param.addValue("targetchannel10", targetchannel10);
		param.addValue("targetchannel10final", targetchannel10final);
		param.addValue("targetchannel13", targetchannel13);
		param.addValue("targetchannel13final", targetchannel13final);
		param.addValue("targetstructure", targetstructure);
		param.addValue("targetproductcategoryfinal", targetproductcategoryfinal);
		param.addValue("salezone", salezone);
		param.addValue("salestate", salestate);
		param.addValue("approver", approver);
		param.addValue("approver2", approver2);
		param.addValue("approvaldnprenewal", approvaldnprenewal);
		param.addValue("fv", fv);
		param.addValue("sv", sv);
		paramList.add(param);

	}

	@Override
	public String tioreportquery() {

		// --------------------------------To remove duplicate
		// callid-----------------------------------------------------------------------

		jdbctemplate.update(
				"WITH t AS ( SELECT ROW_NUMBER() OVER (PARTITION BY Callid ORDER BY Callid) AS seq,countif FROM [payout].[dbo].[Ti Report Upload]) UPDATE t SET  countif = CASE WHEN seq = 1 THEN '1' WHEN seq = 2 THEN '2'  else '3' END ");
		jdbctemplate.update("delete from [payout].[dbo].[Ti Report Upload] where countif <> '1'"); 

		jdbctemplate.update("update [payout].[dbo].[Ti Report Upload] set currentdate = (SELECT CAST( GETDATE() AS Date ))");

		jdbctemplate.update(
				"update a set a.Mapp_Flag='Mapped' from [payout].[dbo].[Ti Report Upload] a,[payout].[dbo].[cncfile] b where a.Callid=b.callid");

		jdbctemplate.update(
				"insert into [TI Report]([Callid],[Dateassign],[Assignedby],[Assignee],[Calltype],[Subtype],[Tracker],[Callsource],[Callsourceref],[Committat],[Callcategory],[Recvddate],[Owner],[Subset.Hni],[Policyno],[Applicationno],[Closereason],[Advisorname],[Smname],[Calldesc],[Location1],[Blackliststatus],[Tatdate],[Accmgr],[Desc1],[Groupname],[Subgroup],[Strfield2],[Areacode],[Nri],[Agenttype],[Srcappno],[Srccntno],[Target application no1],[Target contract no1],[Amount for transfer1],[Target application no2],[Target contract no2],[Amount for transfer2],[Target application no3],[Target contract no3],[Amount for transfer3],[Amount for excess refund],[Chqno],[Amount],[Cheque defaced],[Agentid],[Prod Desc],[Dbo Custmaster.Hni],[Vipindicator],[Firstname],[Lastname],[Status],[Source of Business],[Date of Death],[Assignee Tag],[Product 1],[Rainvest Tag],[Product 2],[S2S Propensity],[DNP Indi],[BranchCode],[Channel1],[Channel10],[Channel9],[Channel13],[Channel],[Target Channel 10],[Target Channel 10 Final],[Target Channel13],[Target Channel 13 Final],[Target Structure],[Target Product Category Final],[Sales Zone],[Sales State],[Approver],[Approver 2],[Approver DNP Renewal],[FV],[SV],[upl_date],[upl_name],[CNCCallid],[CNCCalltype],[mainageing],[currentdate],[ClientId],[Source_PolicyHolderName],[Target_PolicyHolderName],[Hold Flag],[HoldReason],[HoldCallid],[HoldOwnership],[HoldDepartmentName],[countif],[days],[Call_Log_Date],[Received_Date],[Approval_Check_Status],[Name_Mismatch_Reason],[Approval_Required_Reason],[Created_By],[Created_Date],[Approver1],[Approver2],[State_Head_Approver],[DNP_Approver],[TOFDoneDate],[TOFDoneUser],[Name_Match_Status],[current_Status],[sname],[tname],[True/False],[Approver_Checked_User],[Approver_Checked_Date],[PRN_Number],[Bank_BranchCode],[IFSC_Code],[Account_No],[Account_Type],[Name],[Branch_Name],[Instructions],[sascode],[sastype],[Old_PRN],[Mapp_Flag],[Policy_Status],[Target_Clientid],[Hold_Discription],[approval_Flag],[Name_Mismatch_Flag],[Source_Amount],[Dateflag],[discrepancyflag],[oktoprocessflag],[LPPS_Amount],[User_Selected_GLCode],[GL_Code],[managerqueue_status],[managerqueueflag],[Approver_Code],[lpps_amt_negative],[Source_GLCode],[Transaction_No],[PRN_No],[Discrepancy],[Close_Desc],[Reciept_No],[Targe_GL_Code],[Date_StopPayment],[ChqAmt],[ChqDate],[NameOfCustomer],[Typed],[assigneflag],[mwpaflag],[scwfflag],[unclaimamtflag],[AssignmentGroupName],[AssignmentSubGroup],[AssignmentAssignee],[Namecheckuser],[Approvercheckuser],[Discuser],[Assigneeuser],[mwpauser],[managerqueueuser] ) select   [Callid],[Dateassign],[Assignedby],[Assignee],[Calltype],[Subtype],[Tracker],[Callsource],[Callsourceref],[Committat],[Callcategory],[Recvddate],[Owner],[Subset.Hni],[Policyno],[Applicationno],[Closereason],[Advisorname],[Smname],[Calldesc],[Location1],[Blackliststatus],[Tatdate],[Accmgr],[Desc1],[Groupname],[Subgroup],[Strfield2],[Areacode],[Nri],[Agenttype],[Srcappno],[Srccntno],[Target application no1],[Target contract no1],[Amount for transfer1],[Target application no2],[Target contract no2],[Amount for transfer2],[Target application no3],[Target contract no3],[Amount for transfer3],[Amount for excess refund],[Chqno],[Amount],[Cheque defaced],[Agentid],[Prod Desc],[Dbo Custmaster.Hni],[Vipindicator],[Firstname],[Lastname],[Status],[Source of Business],[Date of Death],[Assignee Tag],[Product 1],[Rainvest Tag],[Product 2],[S2S Propensity],[DNP Indi],[BranchCode],[Channel1],[Channel10],[Channel9],[Channel13],[Channel],[Target Channel 10],[Target Channel 10 Final],[Target Channel13],[Target Channel 13 Final],[Target Structure],[Target Product Category Final],[Sales Zone],[Sales State],[Approver],[Approver 2],[Approver DNP Renewal],[FV],[SV],[upl_date],[upl_name],[CNCCallid],[CNCCalltype],[mainageing],[currentdate],[ClientId],[Source_PolicyHolderName],[Target_PolicyHolderName],[Hold Flag],[HoldReason],[HoldCallid],[HoldOwnership],[HoldDepartmentName],[countif],[days],[Call_Log_Date],[Received_Date],[Approval_Check_Status],[Name_Mismatch_Reason],[Approval_Required_Reason],[Created_By],[Created_Date],[Approver1],[Approver2],[State_Head_Approver],[DNP_Approver],[TOFDoneDate],[TOFDoneUser],[Name_Match_Status],[current_Status],[sname],[tname],[True/False],[Approver_Checked_User],[Approver_Checked_Date],[PRN_Number],[Bank_BranchCode],[IFSC_Code],[Account_No],[Account_Type],[Name],[Branch_Name],[Instructions],[sascode],[sastype],[Old_PRN],[Mapp_Flag],[Policy_Status],[Target_Clientid],[Hold_Discription],[approval_Flag],[Name_Mismatch_Flag],[Source_Amount],[Dateflag],[discrepancyflag],[oktoprocessflag],[LPPS_Amount],[User_Selected_GLCode],[GL_Code],[managerqueue_status],[managerqueueflag],[Approver_Code],[lpps_amt_negative],[Source_GLCode],[Transaction_No],[PRN_No],[Discrepancy],[Close_Desc],[Reciept_No],[Targe_GL_Code],[Date_StopPayment],[ChqAmt],[ChqDate],[NameOfCustomer],[Typed],[assigneflag],[mwpaflag],[scwfflag],[unclaimamtflag],[AssignmentGroupName],[AssignmentSubGroup],[AssignmentAssignee],[Namecheckuser],[Approvercheckuser],[Discuser],[Assigneeuser],[mwpauser],[managerqueueuser] from [payout].[dbo].[Ti Report Upload] where Mapp_Flag='Mapped'");

		// --------------------------------To fetch data from
		// Holdfile------------------------------------------------------------------------------

		jdbctemplate.update("update holdfile set flag='Y'  where calltype !='Transfer of Funds'");
		jdbctemplate.update(
				"update a set a.[Hold Flag] = 'Y' from  [payout].[dbo].[TI Report] a,  [payout].[dbo].[holdfile] b  where  b.flag='Y' and a.Policyno=b.[contract no] ");
		jdbctemplate.update(
				"update a set a.[Hold Flag] = 'N' from  [payout].[dbo].[TI Report] a,  [payout].[dbo].[holdfile] b  where  b.flag='Y' and a.[Hold Flag] is NULL");

		jdbctemplate.update(
				"update a set a.[HoldReason] = b.[source] ,a.[HoldCallid]=b.[call id] , a.[HoldOwnership]=b.ownership,a.[HoldDepartmentName]=b.department,a.Hold_Discription=b.calldesc from  [payout].[dbo].[TI Report] a,  [payout].[dbo].[holdfile] b  where  a.Policyno=b.[contract no] and a.[Hold Flag]='Y' and b.flag='Y'");

		//System.out.println("..in Hold");
		// ---------------------------------To concat first name & last
		// name-t--------------------------------------------------------------

		jdbctemplate.update("update [payout].[dbo].[TI Report] set Firstname = LTRIM(RTRIM(Firstname))");
		jdbctemplate.update("update [payout].[dbo].[TI Report] set Lastname = LTRIM(RTRIM(Lastname))");
		jdbctemplate
				.update("update [payout].[dbo].[TI Report] set [Source_PolicyHolderName] = Firstname +' '+ Lastname");

		// ----------------------------------To calculate
		// Aging------------------------------------------------------------

		jdbctemplate.update(
				"update a set a.Received_Date=b.recvddatedateformat from  [payout].[dbo].[TI Report] a,  [payout].[dbo].[cncfile] b  where a.Callid=b.callid and a.Policyno=b.policyno");
		jdbctemplate.update(
				"UPDATE a SET a.days = DATEDIFF (DAY, a.Received_Date, a.currentdate) from [payout].[dbo].[TI Report] a");
		jdbctemplate.update(
				"update a set a.mainageing=b.ageing from [payout].[dbo].[TI Report] a,  [payout].[dbo].[ageingformat] b  where a.days=b.days");
		
//		jdbctemplate.update(
//				"update [payout].[dbo].[TI Report] set Recvddate = FORMAT(cast(Recvddate as date),'dd-MM-yyyy') where Dateflag is NULL");

	// change by priti
		jdbctemplate.update(
				"update [payout].[dbo].[TI Report] set Recvddate = FORMAT(cast(Recvddate as date),'dd-MM-yyyy') where Dateflag is NULL AND ISDATE(Recvddate) = 1");
		
		// ------------------------------------------------------------------------------------------- Tof file upload summary cnc-------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------

			//	jdbctemplate.update("truncate table Tof_FileUpload_Summary");
				
				jdbctemplate.update("update a set a.Mapp_Flag='Mapped' from [payout].[dbo].[cncfile] a, [payout].[dbo].[TI Report] b where a.callid=b.Callid");


				Integer totalcount = jdbctemplate.queryForObject(
						"select count(*) from cncfile where upl_date = convert(varchar, getdate(), 23)", Integer.class);

				Integer matchcount = jdbctemplate.queryForObject(
						"select count(*) from cncfile where upl_date = convert(varchar, getdate(), 23) and Mapp_Flag='Mapped'",
						Integer.class);
				
				Integer umatchcount = jdbctemplate.queryForObject(
						"select count(*) from cncfile where upl_date = convert(varchar, getdate(), 23) and Mapp_Flag is NULL",
						Integer.class);

				jdbctemplate.update(
						"update Tof_FileUpload_Summary set Total_Count=?, Matched_Count=? , Unmatched_Count=? where File_Name='CNC'",
						totalcount, matchcount, umatchcount);
				
				

		
		
		
		// -----------------------------file upload
		// summary tio report-----------------------------------------

		Integer totalticount = jdbctemplate.queryForObject(
				"select count(*) from [payout].[dbo].[Ti Report Upload] where upl_date = convert(varchar, getdate(), 23)", Integer.class);

		Integer matchticount = jdbctemplate.queryForObject(
				"select count(*) from [payout].[dbo].[Ti Report Upload] where upl_date = convert(varchar, getdate(), 23) and Mapp_Flag='Mapped'",
				Integer.class);
		
		Integer umatchticount = jdbctemplate.queryForObject(
				"select count(*) from [payout].[dbo].[Ti Report Upload] where upl_date = convert(varchar, getdate(), 23) and Mapp_Flag is NULL",
				Integer.class);

		jdbctemplate.update(
				"update Tof_FileUpload_Summary set Total_Count=?, Matched_Count=? , Unmatched_Count=? where File_Name='Tio Report'",
				totalticount, matchticount, umatchticount);
		
		jdbctemplate.update("update TOF_FileName set flag='N' where FileName = 'Tio Report'");

		jdbctemplate.update("update Tof_FileUpload_Summary set Total_Count='' ,Matched_Count='',Unmatched_Count='' where File_Name in ('Source Bo Output','Target Bo Output','Nastie Output','LPPS File')");

		
		//------------------------------to fetch GL Code--------------------------------------
		
		
		jdbctemplate.update("update a  set a.GL_Code=b.GLCode from [payout].[dbo].[TI Report] a, GL_Code b where a.Status=b.PolicyStatus");

		jdbctemplate.update("update [TI Report] set Source_GLCode = SUBSTRING(GL_Code, 3, 4) FROM [TI Report]");

		jdbctemplate.update("update  [payout].[dbo].[TI Report] set [Targe_GL_Code] ='SC I'  where [Target contract no1] = ''  and [Target application no1] !=''");

		jdbctemplate.update("update  [payout].[dbo].[TI Report] set [Targe_GL_Code] ='LP S'  where [Target application no1] = ''  and [Target contract no1] !=''");

		return null;
	}

	// -------------------------------------------------------------------------------------------------------------------------------------------

	@Override
	public String insertnastifile(List<MapSqlParameterSource> paramList, HttpSession s) {

		UserModel user = (UserModel) s.getAttribute("user");
		String username = user.getEmpid();

		jdbctemplate.update("truncate table [payout].[dbo].[Nastie_Output]");
		String sql = "insert into [payout].[dbo].[Nastie_Output]([status],[rundate],[startTime],[endTime],[messages],[messagedata],[contNo],[policystatus],[ownerid],[status1],[LpsAmt],[payout],[payoutAc],[names],[payMethod],[paydate],[payinMICR],[payinAc],[names1],[product],[assignee],[ownerid1],[MandateAttachedDate],[FactoringHouse],[Mode],upl_name,upl_date) values (:status,:rundate,:starttime,:endtime,:messages,:messagedata,:contno,:policystatus,:ownerid,:status1,:lpsamount,:payout,:payoutac,:names,:paymethod,:paydate,:payinmicr,:payinacc,:name,:productcode,:assignee,:ownerid1,:mandateattacheddate,:factoryhouse,:mode,'"
				+ username + "',(SELECT CAST( GETDATE() AS Date )))";
		return tofrepo.insertnastifile(sql, paramList);
	}

	@Override
	public void insertnastifile(String status, String rundate, String starttime, String endtime, String messages,
			String messagedata, String contno, String policystatus, String ownerid, String status1, String lpsamount,
			String payout, String payoutac, String names, String paymethod, String paydate, String payinmicr,
			String payinacc, String name, String productcode, String assignee, String ownerid1,
			String mandateattacheddate, String factoryhouse, String mode, List<MapSqlParameterSource> paramList) {

		MapSqlParameterSource param = new MapSqlParameterSource();
		param.addValue("status", status);
		param.addValue("rundate", rundate);
		param.addValue("starttime", starttime);
		param.addValue("endtime", endtime);
		param.addValue("messages", messages);
		param.addValue("messagedata", messagedata);
		param.addValue("contno", contno);
		param.addValue("policystatus", policystatus);
		param.addValue("ownerid", ownerid);
		param.addValue("status1", status1);
		param.addValue("lpsamount", lpsamount);
		param.addValue("payout", payout);
		param.addValue("payoutac", payoutac);
		param.addValue("names", names);
		param.addValue("paymethod", paymethod);
		param.addValue("paydate", paydate);
		param.addValue("payinmicr", payinmicr);
		param.addValue("payinacc", payinacc);
		param.addValue("name", name);
		param.addValue("productcode", productcode);
		param.addValue("assignee", assignee);
		param.addValue("ownerid1", ownerid1);
		param.addValue("mandateattacheddate", mandateattacheddate);
		param.addValue("factoryhouse", factoryhouse);
		param.addValue("mode", mode);
		paramList.add(param);

	}

	// -------------------------------------------------------------------------------------------------------------------------------------------

	@Override
	public String insertbofile(List<MapSqlParameterSource> paramList, HttpSession s) {

		UserModel user = (UserModel) s.getAttribute("user");
		String username = user.getEmpid();
		jdbctemplate.update("truncate table [payout].[dbo].[BoTof]");
		String sql = "insert into [payout].[dbo].[BoTof]([contractno],[assigneeid],[assigneename],[clientno],[policystatus],[suspenseamt],[custfullname],[custindicator],[dateofdeathe],[productCode],[statCode],upl_name,upl_date) values (:contractno,:assignedid,:assignedname,:clientnumber,:policystatus,:suspenseamt,:custfullname,:custindicator,:dateofdeath,:productCode,:statCode,'"
				+ username + "',(SELECT CAST( GETDATE() AS Date )))";
		return tofrepo.insertbofile(sql, paramList);
	}

	@Override
	public void insertbofile(String contractno, String assignedid, String assignedname, String clientnumber,
			String policystatus, Double suspenseamt, String custfullname, String custindicator, Double dateofdeath,String productCode ,String statCode ,
			List<MapSqlParameterSource> paramList) {

		MapSqlParameterSource param = new MapSqlParameterSource();
		param.addValue("contractno", contractno);
		param.addValue("assignedid", assignedid);
		param.addValue("assignedname", assignedname);
		param.addValue("clientnumber", clientnumber);
		param.addValue("policystatus", policystatus);
		param.addValue("suspenseamt", suspenseamt);
		param.addValue("custfullname", custfullname);
		param.addValue("policystatus", policystatus);
		param.addValue("custindicator", custindicator);
		param.addValue("dateofdeath", dateofdeath);
		param.addValue("productCode", productCode);
		param.addValue("statCode", statCode);
		paramList.add(param);

	}

	// -------------------------------------------------------------------------------------------------------------------------------------------

	@Override
	public String targetBoOutput(List<MapSqlParameterSource> paramList, HttpSession s) {

		UserModel user = (UserModel) s.getAttribute("user");
		String username = user.getEmpid();
		jdbctemplate.update("truncate table [payout].[dbo].[TargetBoTof]");
		String sql = "insert into [payout].[dbo].[TargetBoTof]([contractno],[assigneeid],[assigneename],[clientno],[policystatus],[suspenseamt],[custfullname],[custindicator],[dateofdeathe],[productCode],[statCode],upl_name,upl_date) values (:contractno,:assignedid,:assignedname,:clientnumber,:policystatus,:suspenseamt,:custfullname,:custindicator,:dateofdeath,:productCode,:statCode,'"
				+ username + "',(SELECT CAST( GETDATE() AS Date )))";
		return tofrepo.insertbofile(sql, paramList);
	}

	@Override
	public void targetBoOutput(String contractno, String assignedid, String assignedname, String clientnumber,
			String policystatus, Double suspenseamt, String custfullname, String custindicator, Double dateofdeath,String productCode,String statCode,
			List<MapSqlParameterSource> paramList) {

		MapSqlParameterSource param = new MapSqlParameterSource();
		param.addValue("contractno", contractno);
		param.addValue("assignedid", assignedid);
		param.addValue("assignedname", assignedname);
		param.addValue("clientnumber", clientnumber);
		param.addValue("policystatus", policystatus);
		param.addValue("suspenseamt", suspenseamt);
		param.addValue("custfullname", custfullname);
		param.addValue("policystatus", policystatus);
		param.addValue("custindicator", custindicator);
		param.addValue("dateofdeath", dateofdeath);
		param.addValue("productCode", productCode);
        param.addValue("statCode", statCode);
        paramList.add(param);

	}
	

	// -------------------------------------------------------------------------------------------------------------------------------------------

	@Override
	public String sameDayCnc(List<MapSqlParameterSource> paramList, HttpSession s) {
		
		UserModel user = (UserModel) s.getAttribute("user");
		String username = user.getEmpid();
//		jdbctemplate.update("truncate table [payout].[dbo].[tbl_tofSameDayCnc]");
		String sql = "insert into [payout].[dbo].[tbl_tofSameDayCnc]([CallID], [RecvdDateTime], [CurrentDate], [Days], [CallType], [ContactedBy], [SubType], [CallCategory], [PolicyNo], [Owner], [Source], [callDesc], [CustID], [ApplicationNo], [CallStatus], [TAT], [ExpectedClosureDateTime], [RecvdBy], [RecvdTime], [Reference], [ProdCode], [NRI], [AgentID], [AdvisorName], [PolicyStatus], [GreenChannelPartner], [upl_name], [upl_date]) values (:callId,:recvdDateTime,:currentDate,:days,:callType,:contactedBy,:subType,:callCategory,:policyNo,:owner,:source,:callDesc,:custId,:applicationNo,:callStatus,:tat,:expectedClosureDateTime,:recvdBy,:recvdTime,:reference,:prodCode,:nri,:agentId,:advisorName,:policyStatus,:greenChannelPartner,'"
				+ username + "',(SELECT CAST( GETDATE() AS Date )))";
		return tofrepo.insertCncfile(sql, paramList);
	}

	@Override
	public void sameDayCnc(String callId, String recvdDateTime, String currentDate, String days, String callType,
			String contactedBy, String subType, String callCategory, String policyNo, String owner, String source,
			String callDesc, String custId, String applicationNo, String callStatus, String tat,
			String expectedClosureDateTime, String recvdBy, String recvdTime, String reference, String prodCode,
			String nri, String agentId, String advisorName, String policyStatus, String greenChannelPartner,
			List<MapSqlParameterSource> paramList) {
		MapSqlParameterSource param = new MapSqlParameterSource();
		param.addValue("callId", callId);
		param.addValue("recvdDateTime", recvdDateTime);
		param.addValue("currentDate", currentDate);
		param.addValue("days", days);
		param.addValue("callType", callType);
		param.addValue("contactedBy", contactedBy);
		param.addValue("subType", subType);
		param.addValue("callCategory", callCategory);
		param.addValue("policyNo", policyNo);
		param.addValue("owner", owner);
		param.addValue("source", source);
		param.addValue("callDesc", callDesc);
		param.addValue("custId", custId);
		param.addValue("applicationNo", applicationNo);
		param.addValue("callStatus", callStatus);
		param.addValue("tat", tat);
		param.addValue("expectedClosureDateTime", expectedClosureDateTime);
		param.addValue("recvdBy", recvdBy);
		param.addValue("recvdTime", recvdTime);
		param.addValue("reference", reference);
		param.addValue("prodCode", prodCode);
		param.addValue("nri", nri);
		param.addValue("agentId", agentId);
		param.addValue("advisorName", advisorName);
		param.addValue("policyStatus", policyStatus);
		param.addValue("greenChannelPartner", greenChannelPartner);
        paramList.add(param);
		
	}
	// -------------------------------------------------------------------------------------------------------------------------------------------

	@Override
	public String insertFirstApprover(String approver) {
		String query = "insert into [payout].[dbo].[Approver1] (Name) values ('" + approver + "') ";
		return tofrepo.insertFirstApprover(query);
	}

	@Override
	public List<String> approver1List() {

		return jdbctemplate.queryForList("select [Name] from [payout].[dbo].[Approver1]", String.class);


	}

	@Override
	public List<String> approver2List() {
		return jdbctemplate.queryForList("select [Name] from  [payout].[dbo].[Approver2]", String.class);

	}

	@Override
	public List<String> dnpApproverList() {
		return jdbctemplate.queryForList("select [Name] from [payout].[dbo].[DNP_Approver]", String.class);

	}

	@Override
	public String insertSecondApprover(String approver2) {
		String query = "insert into [payout].[dbo].[Approver2] (Name) values ('" + approver2 + "') ";
		return tofrepo.insertSecondApprover(query);
	}

	@Override
	public String insertDnpApprover(String approvaldnprenewal) {
		String query = "insert into [payout].[dbo].[DNP_Approver] (Name) values ('" + approvaldnprenewal + "') ";
		return tofrepo.insertDnpApprover(query);
	}

	@Override
	public List<String> targetcontractno() {
		return jdbctemplate.queryForList("select contractno from [payout].[dbo].[TargetBoTof]", String.class);

	}

	@Override
	public List<String> sourcecontractno() {
		return jdbctemplate.queryForList("select contractno from [payout].[dbo].[BoTof]", String.class);

	}

	
	
	
	
	@Override
	public void recieptnoupl(String callid, String recieptno, List<MapSqlParameterSource> paramList) {

		MapSqlParameterSource param = new MapSqlParameterSource();
		param.addValue("callid", callid);
		param.addValue("recieptno", recieptno);
			paramList.add(param);

	}

	@Override
	public String recieptnoupl(List<MapSqlParameterSource> paramList, HttpSession s) {

		UserModel user = (UserModel) s.getAttribute("user");
		String username = user.getEmpid();
		jdbctemplate.update("truncate table [payout].[dbo].[TOF_RecieptNo]");
		String sql = "insert into [payout].[dbo].[TOF_RecieptNo](Callid,Reciept_No,upl_name,upl_date) values (:callid,:recieptno,'"
				+ username + "',(SELECT CAST( GETDATE() AS Date )))";
		return tofrepo.insertrecieptno(sql, paramList);
	}

	@Override
	public void prnupl(String callid, String contractno, String prn, List<MapSqlParameterSource> paramList) {

		MapSqlParameterSource param = new MapSqlParameterSource();
		param.addValue("callid", callid);
		param.addValue("contractno", contractno);
		param.addValue("prn", prn);

			paramList.add(param);

	}

	@Override
	public String prnupl(List<MapSqlParameterSource> paramList, HttpSession s) {

		UserModel user = (UserModel) s.getAttribute("user");
		String username = user.getEmpid();
		jdbctemplate.update("truncate table [payout].[dbo].[TOF_PRN_Upl]");
		String sql = "insert into [payout].[dbo].[TOF_PRN_Upl](Callid,PolicyNo,PRN,upl_name,upl_date) values (:callid,:contractno,:prn,'"
				+ username + "',(SELECT CAST( GETDATE() AS Date )))";
		return tofrepo.insertprn(sql, paramList);
	}


	
}
