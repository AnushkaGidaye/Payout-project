package com.prodata.Payoutprocess.Service;

import java.util.List;

import com.prodata.Payoutprocess.model.Employee;

public interface EmployeeService {

    List<Employee> getActiveEmployees();

    List<Employee> getAllEmployees();

    void addEmployee(String employeeName);

    void deactivateEmployee(int id);
    
    void addEmployee(
            String actualEmployeeId,
            String employeeName,
            String username,
            String password);
}