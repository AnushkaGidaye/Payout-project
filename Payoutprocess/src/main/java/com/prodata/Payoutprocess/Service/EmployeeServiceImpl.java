package com.prodata.Payoutprocess.Service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.prodata.Payoutprocess.model.Employee;
import com.prodata.Payoutprocess.repo.EmployeeRepo;
import org.springframework.transaction.annotation.Transactional;

@Service
public class EmployeeServiceImpl implements EmployeeService {

    @Autowired
    private EmployeeRepo employeeRepo;
    
    @Autowired
    private CoiTrackerLoginService coiTrackerLoginService;

    @Override
    public List<Employee> getActiveEmployees() {
        return employeeRepo.getActiveEmployees();
    }

    @Override
    public List<Employee> getAllEmployees() {
        return employeeRepo.getAllEmployees();
    }

    @Override
    public void addEmployee(String employeeName) {
        employeeRepo.addEmployee(employeeName);
    }
    

@Override
@Transactional
public void addEmployee(
        String actualEmployeeId,
        String employeeName,
        String username,
        String password) {

    if (actualEmployeeId == null || actualEmployeeId.trim().isEmpty()
            || employeeName == null || employeeName.trim().isEmpty()
            || username == null || username.trim().isEmpty()
            || password == null || password.trim().isEmpty()) {
        throw new IllegalArgumentException("required");
    }

    actualEmployeeId = actualEmployeeId.trim();
    employeeName = employeeName.trim();
    username = username.trim();

    if (employeeRepo.actualEmployeeIdExists(actualEmployeeId)) {
        throw new IllegalArgumentException("actual-id-exists");
    }

    if (employeeRepo.employeeNameExists(employeeName)) {
        throw new IllegalArgumentException("name-exists");
    }

    if (coiTrackerLoginService.usernameExists(username)) {
        throw new IllegalArgumentException("username-exists");
    }

    int employeeId = employeeRepo.addEmployee(
            actualEmployeeId, employeeName);

    coiTrackerLoginService.createUserLogin(
            username, employeeName, password, employeeId);
}

   
    @Override
    public void deactivateEmployee(int id) {
        employeeRepo.deactivateEmployee(id);
    }
}