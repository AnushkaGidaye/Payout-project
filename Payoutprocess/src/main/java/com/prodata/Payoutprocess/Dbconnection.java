package com.prodata.Payoutprocess;

import javax.sql.DataSource;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.datasource.DriverManagerDataSource;

@Configuration
@ComponentScan(basePackages = "com.prodata.Payoutprocess")
public class Dbconnection {

	//Value("${server.name}")
    //public String serverName;

	@Bean
	public DataSource getDataSource() {
		DriverManagerDataSource ds = new DriverManagerDataSource();
		ds.setDriverClassName("com.microsoft.sqlserver.jdbc.SQLServerDriver");


	
      	ds.setUrl("jdbc:sqlserver://192.168.6.211\\MSSQLSERVER;databaseName=payout;portNumber=1433");
//		ds.setUrl("jdbc:sqlserver://DESKTOP-8R9JLUI\\MSSQLSERVER;databaseName=payout;portNumber=1433");
//  	 	ds.setUrl("jdbc:sqlserver://DESKTOP-R8MDUCP\\MSSQLSERVER;databaseName=payout;portNumber=1433");
//		ds.setUrl("jdbc:sqlserver://DESKTOP-R8MDUCP\\SQLEXPRESS;databaseName=payout");
//		 ds.setUrl("jdbc:sqlserver://DESKTOP-8R9JLUI\\MSSQLSERVER;databaseName=payout;portNumber=1433");
//	 	ds.setUrl("jdbc:sqlserver://192.168.6.211\\MSSQLSERVER;databaseName=payout;portNumber=1433");
//	ds.setUrl("jdbc:sqlserver://DESKTOP-R8MDUCP\\SQLEXPRESS;databaseName=payout");
 
	 ds.setUsername("sa");
	 ds.setPassword("pd@1234A");
// 	 ds.setPassword("root");


		return ds;
	}
	

	@Bean
	public JdbcTemplate jdbcTemplate() {
		return new JdbcTemplate((javax.sql.DataSource) getDataSource());
	}
}
