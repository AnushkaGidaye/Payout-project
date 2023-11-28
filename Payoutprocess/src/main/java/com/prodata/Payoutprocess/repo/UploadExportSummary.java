package com.prodata.Payoutprocess.repo;

import org.springframework.stereotype.Service;

@Service
public interface UploadExportSummary {

	boolean exportCNCReport(String filename);

}
