package com.prodata.Payoutprocess.Disbursal;

import java.math.BigInteger;
import java.util.ArrayList;
import java.util.List;

import javax.servlet.http.HttpSession;

import org.apache.poi.hssf.usermodel.HSSFRow;
import org.apache.poi.hssf.usermodel.HSSFSheet;
import org.apache.poi.hssf.usermodel.HSSFWorkbook;
import org.apache.poi.ss.usermodel.DataFormatter;
import org.apache.poi.xssf.usermodel.XSSFRow;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.namedparam.MapSqlParameterSource;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import com.prodata.Payoutprocess.Service.GroupAsiaService;
import com.prodata.Payoutprocess.Service.UploadProcessor;

@Service
public class GroupAsiaGPAYPFSpoolController implements UploadProcessor {

	@Autowired
	GroupAsiaService groupAsiaService;

	@Override
	public String processFile(MultipartFile file, HttpSession s) {

		try {
			HSSFWorkbook workbook = new HSSFWorkbook(file.getInputStream());
			HSSFSheet sheet = workbook.getSheetAt(0);

//				XSSFWorkbook workbook = new XSSFWorkbook(file.getInputStream());
//				XSSFSheet sheet = workbook.getSheetAt(0);
			List<String> excelColums = new ArrayList<String>();
//				XSSFRow headerRow = sheet.getRow(0);
			HSSFRow headerRow = sheet.getRow(0);

			DataFormatter formatter = new DataFormatter();

			for (int colIndx = 0; colIndx < headerRow.getLastCellNum(); colIndx++) {
				String header = formatter.formatCellValue(headerRow.getCell(colIndx));
				excelColums.add(header);
			}

//			System.out.println("Out");

			List<MapSqlParameterSource> paramList = new ArrayList<MapSqlParameterSource>();
			for (int rowIndx = 1; rowIndx < sheet.getPhysicalNumberOfRows(); rowIndx++) {

				HSSFRow row = sheet.getRow(rowIndx);

//					String seqno = row.getCell(0) != null ? row.getCell(0).getStringCellValue() : "";

//					DataFormatter formatter = new DataFormatter();

				String seq_no = formatter.formatCellValue(row.getCell(0));
				String paydate = formatter.formatCellValue(row.getCell(1));
				String authdate = formatter.formatCellValue(row.getCell(2));
				String clntnum = formatter.formatCellValue(row.getCell(3));
				String reqnno = formatter.formatCellValue(row.getCell(4));
				String cheqno = formatter.formatCellValue(row.getCell(5));
				String payamt = formatter.formatCellValue(row.getCell(6));
				String reqntype = formatter.formatCellValue(row.getCell(7));
				String chdrnum = formatter.formatCellValue(row.getCell(8));
				String ttmprcno = formatter.formatCellValue(row.getCell(9));
				String salutl = formatter.formatCellValue(row.getCell(10));
				String lgivname = formatter.formatCellValue(row.getCell(11));
				String lsurename = formatter.formatCellValue(row.getCell(12));
				String cltaddr01 = formatter.formatCellValue(row.getCell(13));
				String cltaddr02 = formatter.formatCellValue(row.getCell(14));
				String cltaddr03 = formatter.formatCellValue(row.getCell(15));
				String cltaddr04 = formatter.formatCellValue(row.getCell(16));
				String cltaddr05 = formatter.formatCellValue(row.getCell(17));
				String landmark = formatter.formatCellValue(row.getCell(18));
				String cltpcode = formatter.formatCellValue(row.getCell(19));
				String rmblphone = formatter.formatCellValue(row.getCell(20));
				String stdhome01 = formatter.formatCellValue(row.getCell(21));
				String stdhome02 = formatter.formatCellValue(row.getCell(22));
				String homeph01 = formatter.formatCellValue(row.getCell(23));
				String homeph02 = formatter.formatCellValue(row.getCell(24));
				String description = formatter.formatCellValue(row.getCell(25));
				String cnttype = formatter.formatCellValue(row.getCell(26));
				String ctypedesc = formatter.formatCellValue(row.getCell(27));
				String agntnum = formatter.formatCellValue(row.getCell(28));
				String aggivname = formatter.formatCellValue(row.getCell(29));
				String agsurname = formatter.formatCellValue(row.getCell(30));
				String agntad01 = formatter.formatCellValue(row.getCell(31));
				String agntad02 = formatter.formatCellValue(row.getCell(32));
				String agntad03 = formatter.formatCellValue(row.getCell(33));
				String agntad04 = formatter.formatCellValue(row.getCell(34));
				String agntad05 = formatter.formatCellValue(row.getCell(35));
				String lndmark = formatter.formatCellValue(row.getCell(36));
				String pcode = formatter.formatCellValue(row.getCell(37));
				String grossprem = formatter.formatCellValue(row.getCell(38));
				String pmiscchg = formatter.formatCellValue(row.getCell(39));
				String sduty = formatter.formatCellValue(row.getCell(40));
				String asgnind = formatter.formatCellValue(row.getCell(41));
				String cpdate = formatter.formatCellValue(row.getCell(42));
				String sinstamt = formatter.formatCellValue(row.getCell(43));
				String ptdate = formatter.formatCellValue(row.getCell(44));
				String splindic = formatter.formatCellValue(row.getCell(45));
				String mbnkref = formatter.formatCellValue(row.getCell(46));
				String rstaflag = formatter.formatCellValue(row.getCell(47));
				String rinternet = formatter.formatCellValue(row.getCell(48));
				String emailoff = formatter.formatCellValue(row.getCell(49));
				String agstdhom01 = formatter.formatCellValue(row.getCell(50));
				String agstdhom02 = formatter.formatCellValue(row.getCell(51));
				String aghomeph01 = formatter.formatCellValue(row.getCell(52));
				String aghomeph02 = formatter.formatCellValue(row.getCell(53));
				String agemailoff = formatter.formatCellValue(row.getCell(54));
				String pymtsurc = formatter.formatCellValue(row.getCell(55));
				String adsc01 = formatter.formatCellValue(row.getCell(56));
				String adsc02 = formatter.formatCellValue(row.getCell(57));
				String adsc03 = formatter.formatCellValue(row.getCell(58));
				String adsc04 = formatter.formatCellValue(row.getCell(59));
				String adsc05 = formatter.formatCellValue(row.getCell(60));
				String adsc06 = formatter.formatCellValue(row.getCell(61));
				String adsc07 = formatter.formatCellValue(row.getCell(62));
				String adsc08 = formatter.formatCellValue(row.getCell(63));
				String adsc09 = formatter.formatCellValue(row.getCell(64));
				String adsc10 = formatter.formatCellValue(row.getCell(65));
				String for_att_of = formatter.formatCellValue(row.getCell(66));
				String netamt = formatter.formatCellValue(row.getCell(67));
				String bankacckey = formatter.formatCellValue(row.getCell(68));
				String bankdesc = formatter.formatCellValue(row.getCell(69));
				String bankkey = formatter.formatCellValue(row.getCell(70));
				String ifsc = formatter.formatCellValue(row.getCell(71));
				String branchdesc = formatter.formatCellValue(row.getCell(72));
				String bankaccdsc = formatter.formatCellValue(row.getCell(73));
				String remittype = formatter.formatCellValue(row.getCell(74));
				String recdate = formatter.formatCellValue(row.getCell(75));
				String authcode = formatter.formatCellValue(row.getCell(76));
				String collamt = formatter.formatCellValue(row.getCell(77));
				String fund_amount = formatter.formatCellValue(row.getCell(78));
				String monies_date = formatter.formatCellValue(row.getCell(79));
				String ptrneff = formatter.formatCellValue(row.getCell(80));
				String descr = formatter.formatCellValue(row.getCell(81));
				String register = formatter.formatCellValue(row.getCell(82));
				String brhdesc = formatter.formatCellValue(row.getCell(83));
				String bankcode = formatter.formatCellValue(row.getCell(84));
				String areacdemv = formatter.formatCellValue(row.getCell(85));
				String statcode = formatter.formatCellValue(row.getCell(86));
				String cownnum = formatter.formatCellValue(row.getCell(87));
				String asgnnum = formatter.formatCellValue(row.getCell(88));
				String bnyclt = formatter.formatCellValue(row.getCell(89));
				String prmdetails = formatter.formatCellValue(row.getCell(90));
				String mlresind = formatter.formatCellValue(row.getCell(91));
				String chdrstcd_e = formatter.formatCellValue(row.getCell(92));
				String noteline01 = formatter.formatCellValue(row.getCell(93));
				String noteline02 = formatter.formatCellValue(row.getCell(94));
				String noteline03 = formatter.formatCellValue(row.getCell(95));
				String noteline04 = formatter.formatCellValue(row.getCell(96));
				String noteline05 = formatter.formatCellValue(row.getCell(97));
				String zisolname = formatter.formatCellValue(row.getCell(98));
				String created_by = formatter.formatCellValue(row.getCell(99));
				String created_on = formatter.formatCellValue(row.getCell(100));
				String modified_by = formatter.formatCellValue(row.getCell(101));
				String modified_on = formatter.formatCellValue(row.getCell(102));
				String autocheck_status = formatter.formatCellValue(row.getCell(103));
				String sampling_status = formatter.formatCellValue(row.getCell(104));
				String error_details = formatter.formatCellValue(row.getCell(105));
				String sampling_user_remarks = formatter.formatCellValue(row.getCell(106));
				String final_user_remarks = formatter.formatCellValue(row.getCell(107));
				String sampling_error_details = formatter.formatCellValue(row.getCell(108));
				String flag1 = formatter.formatCellValue(row.getCell(109));
				String cheque_no = formatter.formatCellValue(row.getCell(110));
				String tdstot = formatter.formatCellValue(row.getCell(111));
				String gross = formatter.formatCellValue(row.getCell(112));
				String total_fund_value = formatter.formatCellValue(row.getCell(113));
				String bonus_amount = formatter.formatCellValue(row.getCell(114));
				String surrender_charge = formatter.formatCellValue(row.getCell(115));
				String service_tax = formatter.formatCellValue(row.getCell(116));
				String surrender_value = formatter.formatCellValue(row.getCell(117));
				String tax_deducted = formatter.formatCellValue(row.getCell(118));
				String surrender_value_paid = formatter.formatCellValue(row.getCell(119));
				String tof_flag = formatter.formatCellValue(row.getCell(120));
				String tof_value = formatter.formatCellValue(row.getCell(121));
				String valid_flag = formatter.formatCellValue(row.getCell(122));
				String vip = formatter.formatCellValue(row.getCell(123));
				String cust_indicator = formatter.formatCellValue(row.getCell(124));
				String accnt_bal_ln_lo = formatter.formatCellValue(row.getCell(125));
				String accnt_bal_lp_tr = formatter.formatCellValue(row.getCell(126));
				String mw_mwp_tagging = formatter.formatCellValue(row.getCell(127));
				String em_tagging = formatter.formatCellValue(row.getCell(128));
				String k_tagging = formatter.formatCellValue(row.getCell(129));
				String max_rec_date = formatter.formatCellValue(row.getCell(130));
				String pay_type = formatter.formatCellValue(row.getCell(131));
				String accnt_bal_lp_s = formatter.formatCellValue(row.getCell(132));
				String accnt_bal_lc_ap = formatter.formatCellValue(row.getCell(133));
				String accnt_bal_lc_cw = formatter.formatCellValue(row.getCell(134));
				String accnt_bal_lc_on = formatter.formatCellValue(row.getCell(135));
				String accnt_bal_le_br = formatter.formatCellValue(row.getCell(136));
				String accnt_bal_ln_la = formatter.formatCellValue(row.getCell(137));
				String accnt_bal_lp_eo = formatter.formatCellValue(row.getCell(138));
				String accnt_bal_lp_fr = formatter.formatCellValue(row.getCell(139));
				String accnt_bal_lp_ps = formatter.formatCellValue(row.getCell(140));
				String sob = formatter.formatCellValue(row.getCell(141));
				String pan_number = formatter.formatCellValue(row.getCell(142));
				String pan_flag = formatter.formatCellValue(row.getCell(143));
				String proposer_client_type = formatter.formatCellValue(row.getCell(144));
				String proposer_client_id = formatter.formatCellValue(row.getCell(145));
				String annual_base_premium = formatter.formatCellValue(row.getCell(146));
				String sum_assured = formatter.formatCellValue(row.getCell(147));
				String topup_sum_assured = formatter.formatCellValue(row.getCell(148));
				String rcd = formatter.formatCellValue(row.getCell(149));
				String product_code = formatter.formatCellValue(row.getCell(150));
				String elc_benefit = formatter.formatCellValue(row.getCell(151));
				String elc_valid_till_date = formatter.formatCellValue(row.getCell(152));
				String elc_name_of_life_assured = formatter.formatCellValue(row.getCell(153));
				String total_payment_received = formatter.formatCellValue(row.getCell(154));
				String total_premium = formatter.formatCellValue(row.getCell(155));
				String lp_tr_flag = formatter.formatCellValue(row.getCell(156));
				String accnt_bal_le_rb = formatter.formatCellValue(row.getCell(157));
				String accnt_bal_lc_ay = formatter.formatCellValue(row.getCell(158));
				String accnt_bal_lc_az = formatter.formatCellValue(row.getCell(159));
				String accnt_bal_lp_pl = formatter.formatCellValue(row.getCell(160));
				String accnt_bal_le_ha = formatter.formatCellValue(row.getCell(161));
				String accnt_bal_lc_pc = formatter.formatCellValue(row.getCell(162));
				String accnt_bal_lp_hc = formatter.formatCellValue(row.getCell(163));
				String accnt_bal_lp_dc = formatter.formatCellValue(row.getCell(164));
				String accnt_bal_le_bd = formatter.formatCellValue(row.getCell(165));
				String accnt_bal_lp_mu = formatter.formatCellValue(row.getCell(166));
				String reqnbcde = formatter.formatCellValue(row.getCell(167));
				String dependent_no = formatter.formatCellValue(row.getCell(168));
				String member_no = formatter.formatCellValue(row.getCell(169));
				String policy_admin_system = formatter.formatCellValue(row.getCell(170));

				groupAsiaService.insertspool(seq_no, paydate, authdate, clntnum, reqnno, cheqno, payamt, reqntype,
						chdrnum, ttmprcno, salutl, lgivname, lsurename, cltaddr01, cltaddr02, cltaddr03, cltaddr04,
						cltaddr05, landmark, cltpcode, rmblphone, stdhome01, stdhome02, homeph01, homeph02, description,
						cnttype, ctypedesc, agntnum, aggivname, agsurname, agntad01, agntad02, agntad03, agntad04,
						agntad05, lndmark, pcode, grossprem, pmiscchg, sduty, asgnind, cpdate, sinstamt, ptdate,
						splindic, mbnkref, rstaflag, rinternet, emailoff, agstdhom01, agstdhom02, aghomeph01,
						aghomeph02, agemailoff, pymtsurc, adsc01, adsc02, adsc03, adsc04, adsc05, adsc06, adsc07,
						adsc08, adsc09, adsc10, for_att_of, netamt, bankacckey, bankdesc, bankkey, ifsc, branchdesc,
						bankaccdsc, remittype, recdate, authcode, collamt, fund_amount, monies_date, ptrneff, descr,
						register, brhdesc, bankcode, areacdemv, statcode, cownnum, asgnnum, bnyclt, prmdetails,
						mlresind, chdrstcd_e, noteline01, noteline02, noteline03, noteline04, noteline05, zisolname,
						created_by, created_on, modified_by, modified_on, autocheck_status, sampling_status,
						error_details, sampling_user_remarks, final_user_remarks, sampling_error_details, flag1,
						cheque_no, tdstot, gross, total_fund_value, bonus_amount, surrender_charge, service_tax,
						surrender_value, tax_deducted, surrender_value_paid, tof_flag, tof_value, valid_flag, vip,
						cust_indicator, accnt_bal_ln_lo, accnt_bal_lp_tr, mw_mwp_tagging, em_tagging, k_tagging,
						max_rec_date, pay_type, accnt_bal_lp_s, accnt_bal_lc_ap, accnt_bal_lc_cw, accnt_bal_lc_on,
						accnt_bal_le_br, accnt_bal_ln_la, accnt_bal_lp_eo, accnt_bal_lp_fr, accnt_bal_lp_ps, sob,
						pan_number, pan_flag, proposer_client_type, proposer_client_id, annual_base_premium,
						sum_assured, topup_sum_assured, rcd, product_code, elc_benefit, elc_valid_till_date,
						elc_name_of_life_assured, total_payment_received, total_premium, lp_tr_flag, accnt_bal_le_rb,
						accnt_bal_lc_ay, accnt_bal_lc_az, accnt_bal_lp_pl, accnt_bal_le_ha, accnt_bal_lc_pc,
						accnt_bal_lp_hc, accnt_bal_lp_dc, accnt_bal_le_bd, accnt_bal_lp_mu, reqnbcde, dependent_no,
						member_no, policy_admin_system, paramList);

			}

			groupAsiaService.insertspool(paramList, s);
		}

		catch (Exception e) {
			e.printStackTrace();
			return "column";
		}
		return "sucessspool";
	}

}
