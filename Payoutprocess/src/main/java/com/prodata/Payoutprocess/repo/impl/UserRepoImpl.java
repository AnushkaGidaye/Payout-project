package com.prodata.Payoutprocess.repo.impl;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

import org.apache.poi.util.StringUtil;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.EmptyResultDataAccessException;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Repository;

import com.prodata.Payoutprocess.model.PasswordEncryption;
import com.prodata.Payoutprocess.model.UserModel;
import com.prodata.Payoutprocess.repo.UserRepo;

@Repository
public class UserRepoImpl implements UserRepo {

	@Autowired
	JdbcTemplate jdbcTemplate;

	@Override
	public String userLogin(UserModel user , String password) {

		String status = "";
 
		try {
			status = jdbcTemplate.queryForObject(
					"select status from [UserManagement].[dbo].[ManageUser] where employeeId=? ", String.class,
					user.getEmpid());

			if ("lock".equalsIgnoreCase(status)) {

				status = "Unblock";

			}
			
			 

			else {
  
				
				String pass = jdbcTemplate.queryForObject(
						"select password from [UserManagement].[dbo].[ManageUser] where employeeId=? ", String.class,
						user.getEmpid());

				boolean passString = pass.substring(5).equals(password.substring(5));

				if (passString == true) {

					UserModel user2 = jdbcTemplate.queryForObject(
							"select employeeId,password,status from [UserManagement].[dbo].[ManageUser] where employeeId=? and status='Unblock'",
							new UserRowMapper(), user.getEmpid());

					if (user2 != null && user.getEmpid().trim().equals(user2.getEmpid().trim())) {
						status = "login";
					}
				} else {
					 
					status = "Attempts";
				}
				
  
			}
		}

		catch (Exception e) {

			status = "wrong credential";
		}

		return status;

	}

	private static class UserRowMapper implements RowMapper<UserModel> {
		@Override
		public UserModel mapRow(ResultSet rs, int rowNum) throws SQLException {
			UserModel user = new UserModel();
			user.setEmpid(rs.getString(1));
			user.setPassword(rs.getString(2));
			return user;
		}
	}

	 

	@Override
	public int CheckAttempts(String empid) {
		String sql = "SELECT loginAttempts FROM [UserManagement].[dbo].[ManageUser] WHERE employeeId = ?";
		try {
			return jdbcTemplate.queryForObject(sql, Integer.class, empid);
		} catch (EmptyResultDataAccessException e) {
			return 0;
		}
	}



	@Override
	public void updateAttempts(String empid, int updatedAttempts) {
		String sql = "UPDATE [UserManagement].[dbo].[ManageUser] SET loginAttempts = ? WHERE employeeId = ?";
		  jdbcTemplate.update(sql, updatedAttempts, empid);
		return;
	}


 

	@Override
	public String passdate(String empid) {
		String passDate = null;
		try {
			passDate = jdbcTemplate.queryForObject(
				"select passwordDate from [UserManagement].[dbo].[ManageUser] where employeeId=? ", String.class,
				empid);
		} catch (EmptyResultDataAccessException e) {
			return null;
		}
		
		return passDate;
	}



	@Override
	public List<String> getPreviousPasswords(String empid) {
		String sql = "SELECT pass1, pass2, pass3 FROM [UserManagement].[dbo].[ManageUser] WHERE employeeId = ?";
	try {
			
			List<Map<String, Object>> rows = jdbcTemplate.queryForList(sql, empid);
			
			List<String> previousPasswords = new ArrayList<>();

			for (Map<String, Object> row : rows) {
				
				String encryptedPassword1 = String.valueOf(row.get("pass1"));
				if (encryptedPassword1 != null && !encryptedPassword1.equals("")) {
					String decryptedPassword1 = PasswordEncryption.decryptPassword(encryptedPassword1);
					previousPasswords.add(decryptedPassword1);
				}

				String encryptedPassword2 = String.valueOf(row.get("pass2"));
				if (encryptedPassword2 != null && !encryptedPassword2.equals("")) {
					String decryptedPassword2 = PasswordEncryption.decryptPassword(encryptedPassword2);
					previousPasswords.add(decryptedPassword2);

				}
				String encryptedPassword3 = String.valueOf(row.get("pass3"));
				if (encryptedPassword3 != null && !encryptedPassword3.equals("")) {
					String decryptedPassword3 = PasswordEncryption.decryptPassword(encryptedPassword3);
					previousPasswords.add(decryptedPassword3);
				}

			}

			return previousPasswords;
		} catch (EmptyResultDataAccessException e) {
			return new ArrayList<>();
		}
	}



	@Override
	public String updatepassword(String password, String empid) {
		java.sql.Date current = new java.sql.Date(System.currentTimeMillis());
 		String sqlq = "UPDATE [UserManagement].[dbo].[ManageUser] SET pass3 = pass2, pass2 = pass1, pass1 = password, password = ?, passwordDate = ?, loginAttempts = ? WHERE employeeId = ? ";
 		jdbcTemplate.update(sqlq ,password, current, 0 ,empid );
		 return sqlq; 
	}
 
}
