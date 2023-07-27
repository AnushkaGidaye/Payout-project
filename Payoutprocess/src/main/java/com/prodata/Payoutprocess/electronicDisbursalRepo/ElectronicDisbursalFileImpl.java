package com.prodata.Payoutprocess.electronicDisbursalRepo;

import java.util.List;

import javax.servlet.http.HttpSession;

import org.springframework.jdbc.core.namedparam.MapSqlParameterSource;
import org.springframework.stereotype.Service;

@Service
public interface ElectronicDisbursalFileImpl {

	public String upl_DisbursalSpoolCasesFile(List<MapSqlParameterSource> paramList, HttpSession s);

	public String upl_CordysTotFile(List<MapSqlParameterSource> paramList, HttpSession s);

	public String upl_BankRejectionFile(List<MapSqlParameterSource> paramList, HttpSession s);

	public String upl_CancellationFile(List<MapSqlParameterSource> paramList, HttpSession s);

	public String upl_InstrumentIssuedReport(List<MapSqlParameterSource> paramList, HttpSession s);

	public String upl_NotepadFile(List<MapSqlParameterSource> paramList, HttpSession s);

	public String upl_WebReversalFile(List<MapSqlParameterSource> paramList, HttpSession s);

	public String upl_NatureofRefundFile(List<MapSqlParameterSource> paramList, HttpSession s);

}
