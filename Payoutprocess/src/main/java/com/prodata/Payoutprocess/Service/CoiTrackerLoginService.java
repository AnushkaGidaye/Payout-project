package com.prodata.Payoutprocess.Service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.prodata.Payoutprocess.model.CoiTrackerLogin;
import com.prodata.Payoutprocess.repo.CoiTrackerLoginRepo;

@Service
public class CoiTrackerLoginService {

    @Autowired
    private CoiTrackerLoginRepo coiTrackerLoginRepo;

    public CoiTrackerLogin validateLogin(String username, String password) {
        return coiTrackerLoginRepo.validateLogin(username, password);
    }
    
    public boolean usernameExists(String username) {
        return coiTrackerLoginRepo.usernameExists(username);
    }

    public void createUserLogin(
            String username,
            String employeeName,
            String password,
            int employeeId) {

        coiTrackerLoginRepo.createUserLogin(
                username,
                employeeName,
                password,
                employeeId);
    }
    

public boolean changePassword(
        String username,
        String currentPassword,
        String newPassword) {

    return coiTrackerLoginRepo.changePassword(
            username,
            currentPassword,
            newPassword);
}

    
}
