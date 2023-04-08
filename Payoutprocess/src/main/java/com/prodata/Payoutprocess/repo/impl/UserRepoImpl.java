package com.prodata.Payoutprocess.repo.impl;

import java.sql.ResultSet;
import java.sql.SQLException;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Repository;

import com.prodata.Payoutprocess.model.UserModel;
import com.prodata.Payoutprocess.repo.UserRepo;

@Repository
public class UserRepoImpl implements UserRepo {

	@Autowired
	JdbcTemplate jdbcTemplate;

	@Override
	public String userLogin(UserModel user) {

		String status = "";

		try {
			status = jdbcTemplate.queryForObject(
					"select [Valid Status] from [payout].[dbo].[tbl_user] where [emp id]=?", String.class,
					user.getEmpid());

			if ("Online".equalsIgnoreCase(status)) {

				status = "Offline";

			}

			else {

				UserModel user2 = jdbcTemplate.queryForObject(
						"select [emp id],password,[Valid Status] from [payout].[dbo].[tbl_user] where [emp id]=? and [password]=? and [Valid Status]='Offline'",
						new UserRowMapper(), user.getEmpid(), user.getPassword());
				if (user2 != null && user.getEmpid().trim().equals(user2.getEmpid().trim())
						&& user.getPassword().trim().equals(user2.getPassword().trim())) {

					status = "login";

				}

				else {

					status = "wrong credential";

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
}
