package com.prodata.Payoutprocess.repo;

import org.springframework.stereotype.Repository;

import com.prodata.Payoutprocess.model.UserModel;

@Repository
public interface UserRepo {

	String userLogin(UserModel user);

}
