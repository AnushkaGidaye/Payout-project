package com.prodata.Payoutprocess.repo;

import java.util.List;

import com.prodata.Payoutprocess.model.Payment_Collection_LifeAsia;


public interface DisExportRepo {

	List<Payment_Collection_LifeAsia> paymentCollectionLa(String startdate, String enddate);

}
