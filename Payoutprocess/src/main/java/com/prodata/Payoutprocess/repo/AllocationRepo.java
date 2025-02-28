package com.prodata.Payoutprocess.repo;

import org.springframework.stereotype.Repository;

import com.prodata.Payoutprocess.model.UserModel;

@Repository
public interface AllocationRepo {

	int assignTask(String employee, String assignee, int task);

	//String UserMap(UserModel user);

	int chequeAssignTask(String employee, String assignee, int task);

}
