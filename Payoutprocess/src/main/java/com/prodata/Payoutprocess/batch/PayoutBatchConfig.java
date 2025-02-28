//package com.prodata.Payoutprocess.batch;
//
//import java.io.File;
//import java.util.ArrayList;
//import java.util.List;
//
//import org.springframework.batch.core.Job;
//import org.springframework.batch.core.Step;
//import org.springframework.batch.core.configuration.annotation.EnableBatchProcessing;
//import org.springframework.batch.core.job.builder.JobBuilder;
//import org.springframework.batch.core.repository.JobRepository;
//import org.springframework.batch.core.step.builder.StepBuilder;
//import org.springframework.batch.extensions.excel.mapping.BeanWrapperRowMapper;
//import org.springframework.batch.extensions.excel.poi.PoiItemReader;
//import org.springframework.batch.item.ItemProcessor;
//import org.springframework.batch.item.ItemReader;
//import org.springframework.batch.item.ItemWriter;
//import org.springframework.beans.factory.annotation.Autowired;
//import org.springframework.context.annotation.Bean;
//import org.springframework.context.annotation.Configuration;
//import org.springframework.core.io.FileSystemResource;
//import org.springframework.jdbc.core.namedparam.MapSqlParameterSource;
//import org.springframework.transaction.PlatformTransactionManager;
//
//import com.prodata.Payoutprocess.model.PrnRequireBatchModel;
//import com.prodata.Payoutprocess.repo.BoUploadRepo;
//
//@Configuration
//@EnableBatchProcessing
//public class PayoutBatchConfig {
//
//	
//	@Autowired
//	BoUploadRepo bouplrepo;
//	
//	
//	@Autowired
//	private JobRepository jobRepository;
//	
//	@Autowired
//	private PlatformTransactionManager transactionManager;
//	
//	
//	//1.Reader
//	@Bean
//	public ItemReader<PrnRequireBatchModel> prnReqReader() {
//	
//		PoiItemReader<PrnRequireBatchModel> reader  = new PoiItemReader<>();
//		reader.setResource(new FileSystemResource(new File("C://Format/PRNreq.xlsx")));
//		reader.setLinesToSkip(3);
//		reader.setRowMapper(new BeanWrapperRowMapper<PrnRequireBatchModel>() {
//			{
//				setTargetType(PrnRequireBatchModel.class);
//			}
//		});
//		
//		return reader;
//	}
//	
//	//2.Processor
//	@Bean
//	public ItemProcessor<PrnRequireBatchModel, PrnRequireBatchModel> prnReqProcessor() {
//		
//		ItemProcessor<PrnRequireBatchModel, PrnRequireBatchModel> processor = new ItemProcessor<PrnRequireBatchModel, PrnRequireBatchModel>() {
//		
//			public PrnRequireBatchModel process(PrnRequireBatchModel item) {
//				return item;
//			}
//		};
//		return processor;
//	}
//	
//	
//	//3.Writer
//	public ItemWriter<PrnRequireBatchModel> prnReqWriter() {
//		List<MapSqlParameterSource> paramList = new ArrayList<>();
//		ItemWriter<PrnRequireBatchModel> writer = new ItemWriter<PrnRequireBatchModel>() {
//			
//			
//			@Override
//			public void write(List<? extends PrnRequireBatchModel> items) throws Exception {
//				// TODO Auto-generated method stub
//				for(PrnRequireBatchModel model : items) {
//					MapSqlParameterSource param = new MapSqlParameterSource();
//					param.addValue("contractnumber", model.getContractNumber());
//					param.addValue("sacscode", model.getSacscode());
//					param.addValue("sacstype", model.getSacstype());
//					param.addValue("paytype", model.getPaytype());
//					param.addValue("prn", model.getPrn());
//					param.addValue("paymentdate", model.getPaymentDate());
//					param.addValue("origamount", model.getOrigAmount());
//					param.addValue("procind", model.getProcind());
//					param.addValue("paymentreason", model.getPaymentReason());
//					paramList.add(param);
//				}
//			}
//			
//			
//		};
//		String sql = "insert into [payout].[dbo].[prn_reqiure] ([contractnumber],[sacscode],[sacstype],[paytype],[prn],[paymentdate],[origamount],[procind],[paymentreason],[upl_date],[upl_name]) values (:contractnumber,:sacscode,:sacstype,:paytype,:prn,:paymentdate,:origamount,:procind,:paymentreason,(SELECT CAST( GETDATE() AS Date )),('"
//				+ "abcd" + "'))";
//		bouplrepo.insertprnreqiure(sql, paramList);
//		return writer;
//	}
//	
//	//4.Step
//	
//	@Bean
//	public Step step() {
//		return new StepBuilder("abc")
//				.repository(jobRepository)
//				.transactionManager(transactionManager)
//				.<PrnRequireBatchModel,PrnRequireBatchModel>chunk(10)
//				.reader(prnReqReader())
//				.processor(prnReqProcessor())
//				.writer(prnReqWriter())
//				.build();
//				
//	}
//	
//	//5.Job
//	@Bean
//	public Job job() {
//		return new JobBuilder("job")
//				.repository(jobRepository)
//				.start(step()).build();
//	}
//	
//	
//	//6.Execute Job
//}
