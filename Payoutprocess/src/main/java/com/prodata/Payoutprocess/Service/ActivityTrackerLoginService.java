
package com.prodata.Payoutprocess.Service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.prodata.Payoutprocess.model.ActivityTrackerLogin;
import com.prodata.Payoutprocess.repo.ActivityTrackerLoginRepo;
import java.util.List;

@Service
public class ActivityTrackerLoginService {

    @Autowired
    private ActivityTrackerLoginRepo activityTrackerLoginRepo;

    public ActivityTrackerLogin validateLogin(
            String username, String password) {

        if (username == null || password == null
                || username.trim().isEmpty()
                || password.isEmpty()) {
            return null;
        }

        return activityTrackerLoginRepo.validateLogin(
            username.trim(), password);
    }

    public boolean changePassword(
            String username,
            String currentPassword,
            String newPassword) {

        if (username == null || currentPassword == null
                || newPassword == null
                || username.trim().isEmpty()
                || currentPassword.isEmpty()
                || newPassword.isEmpty()) {
            return false;
        }

        return activityTrackerLoginRepo.changePassword(
            username.trim(), currentPassword, newPassword);
    }
    

public boolean actualEmployeeIdExists(String actualEmployeeId) {
    return activityTrackerLoginRepo.actualEmployeeIdExists(
        actualEmployeeId);
}

public boolean createEmployee(
        String actualEmployeeId,
        String employeeName,
        String password,
        String role,
        String processName) {

    if (actualEmployeeId == null || employeeName == null
            || password == null || role == null) {
        return false;
    }

    actualEmployeeId = actualEmployeeId.trim();
    employeeName = employeeName.trim();
    role = role.trim().toUpperCase();

    if (processName != null) {
        processName = processName.trim();
    }

    if (actualEmployeeId.isEmpty()
            || employeeName.isEmpty()
            || password.isEmpty()) {
        return false;
    }

    if (!role.equals("ADMIN") && !role.equals("USER")) {
        return false;
    }

    // Admin ko process assign nahi karna.
    if (role.equals("ADMIN")) {
        processName = null;
    } else {
        if (processName == null || processName.isEmpty()) {
            return false;
        }

        String[] allowedProcesses = {
            "SRU",
            "Surrender",
            "New Business",
            "Freelook",
            "Cheque Reprocessing",
            "Unclaim",
            "Repat"
        };

        boolean validProcess = false;

        for (String process : allowedProcesses) {
            if (process.equalsIgnoreCase(processName)) {
                processName = process;
                validProcess = true;
                break;
            }
        }

        if (!validProcess) {
            return false;
        }
    }

    if (actualEmployeeIdExists(actualEmployeeId)) {
        return false;
    }

    activityTrackerLoginRepo.createEmployee(
        actualEmployeeId,
        employeeName,
        password,
        role,
        processName
    );

    return true;
}

public List<String> getActiveProcessNames() {
    return activityTrackerLoginRepo.getActiveProcessNames();
}

}
