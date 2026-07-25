package com.employee.service;

import java.util.List;

import com.employee.dto.EmployeeDto;
import org.springframework.data.domain.Page;

public interface EmployeeService {

    // Create Employee
    EmployeeDto saveEmployee(EmployeeDto employeeDto);

    // Get All Employees
    Page<EmployeeDto> getAllEmployees(
        int pageNo,
        int pageSize,
        String sortBy,
        String sortDir,
        String keyword);

    // Get Employee By Id
    EmployeeDto getEmployeeById(Long id);

    // Update Employee
    EmployeeDto updateEmployee(Long id, EmployeeDto employeeDto);

    // Delete Employee
    void deleteEmployee(Long id);

}