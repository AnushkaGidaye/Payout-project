package com.prodata.Payoutprocess.UploadSP;

import java.sql.CallableStatement;
import java.sql.Connection;

import javax.sql.DataSource;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Service;

@Service
public class UpldImpl implements UploadRepo {

	@Autowired
	private DataSource datasource;

	@Autowired
	private JdbcTemplate jdbctemplate;
	
	@Override
	public boolean uplhldFile(String string) {

		try(Connection con = datasource.getConnection()) {
			CallableStatement cs = con.prepareCall("{ call [dbo].[uplHoldFile](?) }");
			cs.setString(1, string);
			cs.execute();
			cs.close();

			con.close();

		} catch (Exception e) {
			e.printStackTrace();
			return false;
		}
		return true;

	}

	@Override
	public boolean uplcncFile(String string) {
		try(Connection con = datasource.getConnection()) {
			CallableStatement cs = con.prepareCall("{ call [dbo].[uplCNCFile](?) }");
			cs.setString(1, string);
			cs.execute();
			cs.close();

			con.close();

		} catch (Exception e) {
			e.printStackTrace();
			return false;
		}
		return true;
	}
	
	@Override
	public boolean uplIBankcncfile(String string) {
		try(Connection con = datasource.getConnection()) {
			CallableStatement cs = con.prepareCall("{ call [dbo].[uplIBankCNCFile](?) }");
			cs.setString(1, string);
			cs.execute();
			cs.close();

			con.close();

		} catch (Exception e) {
			e.printStackTrace();
			return false;
		}
		return true;
	}

	

	@Override
	public boolean upltotElecFile(String string) {
		try(Connection con = datasource.getConnection()) {
			CallableStatement cs = con.prepareCall("{ call [dbo].[SP_TOTElectronic](?) }");
			cs.setString(1, string);
			cs.execute();
			cs.close();

			con.close();

		} catch (Exception e) {
			e.printStackTrace();
			return false;
		}
		return true;
	}

	@Override
	public boolean upltotchequefile(String string) {
		try(Connection con = datasource.getConnection()) {
			CallableStatement cs = con.prepareCall("{ call [dbo].[uplChequeTotFile](?) }");
			cs.setString(1, string);
			cs.execute();
			cs.close();

			con.close();

		} catch (Exception e) {
			e.printStackTrace();
			return false;
		}
		return true;
	}

//	@Override
//	public boolean uplDisSpoolfile(String string) {
//		try(Connection con = datasource.getConnection()) {
//			CallableStatement cs = con.prepareCall("{ call [dbo].[uplCentralSpoolFile](?) }");
//			cs.setString(1, string);
//			cs.execute();
//			cs.close();
//			con.close();
//
//		} catch (Exception e) {
//			
//			e.printStackTrace();
//			
//			return false;
//		}
//		return true;
//	}
//	
	
	
	@Override
	public boolean uplDisSpool9AMfile(String string) {
		try(Connection con = datasource.getConnection()) {
			CallableStatement cs = con.prepareCall("{ call [dbo].[uplCentralSpoolFile9AM](?) }");
			cs.setString(1, string);
			cs.execute();
			cs.close();
			con.close();

		} catch (Exception e) {
			
			e.printStackTrace();
			
			return false;
		}
		return true;
	}

	@Override
	public boolean uplDisSpool4PMfile(String string) {
		try(Connection con = datasource.getConnection()) {
			CallableStatement cs = con.prepareCall("{ call [dbo].[uplCentralSpool4PMFile](?) }");
			cs.setString(1, string);
			cs.execute();
			cs.close();
			con.close();

		} catch (Exception e) {
			
			e.printStackTrace();
			
			return false;
		}
		return true;
	}

	@Override
	public boolean uplDisSpool6PMile(String string) {
		try(Connection con = datasource.getConnection()) {
			CallableStatement cs = con.prepareCall("{ call [dbo].[uplCentralSpool6PMFile](?) }");
			cs.setString(1, string);
			cs.execute();
			cs.close();
			con.close();

		} catch (Exception e) {
			
			e.printStackTrace();
			
			return false;
		}
		return true;
	}

	@Override
	public boolean uplDisSpool8PMfile(String string) {
		try(Connection con = datasource.getConnection()) {
			CallableStatement cs = con.prepareCall("{ call [dbo].[uplCentralSpool8PMFile](?) }");
			cs.setString(1, string);
			cs.execute();
			cs.close();
			con.close();

		} catch (Exception e) {
			
			e.printStackTrace();
			
			return false;
		}
		return true;
	}
	

//	@Override
//	public boolean uplDisTotfile(String string) {
//		try(Connection con = datasource.getConnection()) {
//			CallableStatement cs = con.prepareCall("{ call [dbo].[uplCentralSpoolTOTFile](?) }");
//			cs.setString(1, string);
//			cs.execute();
//			cs.close();
//
//			con.close();
//
//		} catch (Exception e) {
//			e.printStackTrace();
//			return false;
//		}
//		return true;
//	}

	
	
//	//multiple sheet code
	public boolean uplDisTotfile(String fileName, String sheetName) {
	    try (Connection con = datasource.getConnection()) {
	        CallableStatement cs = con.prepareCall("{ call [dbo].[uplCentralSpoolTOTFile](?, ?) }");
	        cs.setString(1, fileName);
	        cs.setString(2, sheetName);
	        cs.execute();
	        cs.close();
	    } catch (Exception e) {
	        e.printStackTrace();
	        return false;
	    }
	    return true;
	}
	
	public boolean uplDisTotfile(String fileName, String sheetName, String directoryPath) {
	    String escapedPath = directoryPath.replace("/", "\\\\"); // Fix path formatting for SQL Server
	    try (Connection con = datasource.getConnection();
	         CallableStatement cs = con.prepareCall("{ call [dbo].[uplCentralSpoolTOTFile](?, ?, ?) }")) {
	        cs.setString(1, fileName);
	        cs.setString(2, sheetName);
	        cs.setString(3, escapedPath); // Use escaped path
	        cs.execute();
	    } catch (Exception e) {
	        System.err.println("Database error while processing: " + fileName + " | Sheet: " + sheetName);
	        e.printStackTrace();
	        return false;
	    }
	    return true;
	}

	
	@Override
	public boolean uplcncSPCFile(String string) {
		try(Connection con = datasource.getConnection()) {
			CallableStatement cs = con.prepareCall("{ call [dbo].[uplCNCSPCFile](?) }");
			cs.setString(1, string);
			cs.execute();
			cs.close();

			con.close();

		} catch (Exception e) {
			e.printStackTrace();
			return false;
		}
		return true;
	}

	
	@Override
	public boolean uplReconBasefile(String string) {
		try(Connection con = datasource.getConnection()) {
			CallableStatement cs = con.prepareCall("{ call [dbo].[uplReconBaseFile](?) }");
			cs.setString(1, string);
			cs.execute();
			cs.close();

			con.close();

		} catch (Exception e) {
			e.printStackTrace();
			return false;
		}
		return true;
	}

	

	
}
