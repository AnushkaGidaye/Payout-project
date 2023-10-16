package com.prodata.Payoutprocess.repo.impl;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.namedparam.MapSqlParameterSource;
import org.springframework.jdbc.core.namedparam.NamedParameterJdbcTemplate;
import org.springframework.jdbc.core.namedparam.SqlParameterSource;
import org.springframework.stereotype.Service;

import com.prodata.Payoutprocess.model.ChequeReprocessingModel;
import com.prodata.Payoutprocess.model.LoanReprocessingModel;
import com.prodata.Payoutprocess.repo.LoanRepo;

@Service
public class LoanUploadRepoImpl implements LoanRepo {

	@Autowired
	NamedParameterJdbcTemplate jdbcTemplate;

	@Autowired
	JdbcTemplate jdbctemplate;

	@Override
	public String insertLoansparrcAssignment(String query, List<MapSqlParameterSource> params) {
		int[] rowAff = jdbcTemplate.batchUpdate(query, params.toArray(new SqlParameterSource[params.size()]));
		return rowAff.toString();
	}

	@Override
	public String insertLoanContractBo(String query, List<MapSqlParameterSource> params) {
		int[] rowAff = jdbcTemplate.batchUpdate(query, params.toArray(new SqlParameterSource[params.size()]));
		return rowAff.toString();
	}

	@Override
	public List<String> LoanfetchFileName() {
		return jdbctemplate.queryForList("select [LoanFileName] from [payout].[dbo].[tbl_LoanFileName] where flag='Y'",
				String.class);
	}

	@Override
	public List<String> fetchdiscripancytag() {

		return jdbctemplate.queryForList(
				"select [disc_tag] from [payout].[dbo].[tbl_discripancytag] where remark = 'sampling'", String.class);
	}

	@Override
	public String updateOneRupee(LoanReprocessingModel loande) {

		String sql = "update [payout].[dbo].[cheque_reprocessing_revalidation] set DataEntryFlag='Y',[customer fullname]=?,AccountNo=?,IFSCCode=?,BankName=?,paymentMode=?,NMCode=?,Vaccount=?,DERemark=?,BranchName=?,NreNroIndication=?,DiscrepancyRaised=?,Remarks=?,RemarksBY=?,RemarkDate=?,ChequeCopy=?,Passbook=?,BankStatement=? ,Mode=? ,Noc=?,LanNo=?,NocDate=? where policyno=?";
		jdbctemplate.update(sql, loande.getCustFullName(), loande.getAccountNo(), loande.getIfscCode(),
				loande.getBankName(), loande.getPaymentMode(), loande.getnMCode(), loande.getVaccount(),
				loande.getRemarks(), loande.getBranchname(), loande.getNreNroIndication(),
				loande.getDiscrepancyRaised(), loande.getRemarks(), loande.getRemarksBy(),
				loande.getRemarkDate(), loande.getChequeCopy(), loande.getPassbook(), loande.getBankStatement(),
				loande.getMode(),loande.getNoc(),loande.getLanno(),loande.getNocDate(), loande.getPolicyNo());
		return sql;
	}

	@Override
	public String saveDis(LoanReprocessingModel loande) {

		String sql = "update [payout].[dbo].[cheque_reprocessing_revalidation] set DataEntryFlag='Y',[customer fullname]=?,AccountNo=?,IFSCCode=?,BankName=?,paymentMode=?,NMCode=?,Vaccount=?,DERemark=?,BranchName=?,NreNroIndication=?,DiscrepancyRaised=?,Remarks=?,RemarksBY=?,RemarkDate=?,ChequeCopy=?,Passbook=?,BankStatement=? ,Mode=? ,Noc=?,LanNo=?,NocDate=? where policyno=?";
		jdbctemplate.update(sql, loande.getCustFullName(), loande.getAccountNo(), loande.getIfscCode(),
				loande.getBankName(), loande.getPaymentMode(), loande.getnMCode(), loande.getVaccount(),
				loande.getRemarks(), loande.getBranchname(), loande.getNreNroIndication(),
				loande.getDiscrepancyRaised(), loande.getRemarks(), loande.getRemarksBy(),
				loande.getRemarkDate(), loande.getChequeCopy(), loande.getPassbook(), loande.getBankStatement(),
				loande.getMode(),loande.getNoc(),loande.getLanno(),loande.getNocDate(), loande.getPolicyNo());
		return sql;
	}

}
