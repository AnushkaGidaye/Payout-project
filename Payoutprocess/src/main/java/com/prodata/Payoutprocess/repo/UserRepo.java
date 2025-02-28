package com.prodata.Payoutprocess.repo;

import java.util.List;

import org.springframework.stereotype.Repository;

import com.prodata.Payoutprocess.model.UserModel;

@Repository
public interface UserRepo {

	String userLogin(UserModel user, String password);

 
	int CheckAttempts(String empid);


	void updateAttempts(String empid, int updatedAttempts);


	String passdate(String empid);
 
	List<String> getPreviousPasswords(String empid);


	String updatepassword(String password, String empid);


 

 
}
