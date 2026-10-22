package com.prodata.Payoutprocess.repo;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

import com.prodata.Payoutprocess.model.Employee;
import java.sql.PreparedStatement;
import java.sql.Statement;

import org.springframework.jdbc.support.GeneratedKeyHolder;
import org.springframework.jdbc.support.KeyHolder;

@Repository
public class EmployeeRepo {

    @Autowired
    private JdbcTemplate jdbcTemplate;

    public List<Employee> getActiveEmployees() {
        String sql =
            "SELECT id, employee_name, status " +
            "FROM tbl_CoiEmployee " +
            "WHERE status = 'ACTIVE' " +
            "ORDER BY CASE employee_name " +
            "WHEN 'Prathami' THEN 1 " +
            "WHEN 'Gauri' THEN 2 " +
            "WHEN 'Vina' THEN 3 " +
            "WHEN 'Meghana' THEN 4 " +
            "WHEN 'Diksha' THEN 5 " +
            "WHEN 'Reeya' THEN 6 " +
            "WHEN 'Jagdish' THEN 7 " +
            "WHEN 'Bhoomi' THEN 8 " +
            "WHEN 'Satish' THEN 9 " +
            "WHEN 'Seema' THEN 10 " +
            "WHEN 'Riya' THEN 11 " +
            "ELSE 12 END, employee_name";

        return jdbcTemplate.query(sql, (rs, rowNum) -> {
            Employee employee = new Employee();
            employee.setId(rs.getInt("id"));
            employee.setEmployeeName(rs.getString("employee_name"));
            employee.setStatus(rs.getString("status"));
            return employee;
        });
    }

    public List<Employee> getAllEmployees() {

        String sql =
                "SELECT id, employee_name, status " +
                "FROM tbl_CoiEmployee " +
                "ORDER BY employee_name";

        return jdbcTemplate.query(sql, (rs, rowNum) -> {

            Employee employee = new Employee();

            employee.setId(rs.getInt("id"));
            employee.setEmployeeName(rs.getString("employee_name"));
            employee.setStatus(rs.getString("status"));

            return employee;
        });
    }

    public void addEmployee(String employeeName) {

        String sql =
                "INSERT INTO tbl_CoiEmployee " +
                "(employee_name, status) " +
                "VALUES (?, 'ACTIVE')";

        jdbcTemplate.update(sql, employeeName);
    }

    public void deactivateEmployee(int id) {

        String sql =
                "UPDATE tbl_CoiEmployee " +
                "SET status = 'INACTIVE' " +
                "WHERE id = ?";

        jdbcTemplate.update(sql, id);
    }
    
    public boolean actualEmployeeIdExists(String actualEmployeeId) {
        String sql =
                "SELECT COUNT(*) FROM tbl_CoiEmployee " +
                "WHERE actual_employee_id = ?";

        Integer count = jdbcTemplate.queryForObject(
                sql, Integer.class, actualEmployeeId);

        return count != null && count > 0;
    }

    public boolean employeeNameExists(String employeeName) {
        String sql =
                "SELECT COUNT(*) FROM tbl_CoiEmployee " +
                "WHERE LTRIM(RTRIM(employee_name)) = ?";

        Integer count = jdbcTemplate.queryForObject(
                sql, Integer.class, employeeName);

        return count != null && count > 0;
    }

    public int addEmployee(
            String actualEmployeeId,
            String employeeName) {

        String sql =
                "INSERT INTO tbl_CoiEmployee " +
                "(actual_employee_id, employee_name, status) " +
                "VALUES (?, ?, 'ACTIVE')";

        KeyHolder keyHolder = new GeneratedKeyHolder();

        jdbcTemplate.update(connection -> {
            PreparedStatement ps = connection.prepareStatement(
                    sql, Statement.RETURN_GENERATED_KEYS);

            ps.setString(1, actualEmployeeId);
            ps.setString(2, employeeName);

            return ps;
        }, keyHolder);

        Number key = keyHolder.getKey();

        if (key == null) {
            throw new IllegalStateException(
                    "Employee ID could not be generated");
        }

        return key.intValue();
    }
    
}