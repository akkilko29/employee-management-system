package com.employee.controller;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.employee.dto.EmployeeDto;
import com.employee.service.EmployeeService;
import org.springframework.data.domain.Page;
@RestController
@RequestMapping("/api/employees")
public class EmployeeController {

    private final EmployeeService employeeService;

    public EmployeeController(EmployeeService employeeService) {
        this.employeeService = employeeService;
    }

    // Create Employee
    @PostMapping
    public ResponseEntity<EmployeeDto> saveEmployee(
            @RequestBody EmployeeDto employeeDto) {

        EmployeeDto savedEmployee =
                employeeService.saveEmployee(employeeDto);

        return new ResponseEntity<>(
                savedEmployee,
                HttpStatus.CREATED);
    }

    // Get All Employees
    @GetMapping
    public ResponseEntity<Page<EmployeeDto>> getAllEmployees(

            @RequestParam(defaultValue = "0")
            int pageNo,

            @RequestParam(defaultValue = "5")
            int pageSize,

            @RequestParam(defaultValue = "id")
            String sortBy,

            @RequestParam(defaultValue = "asc")
            String sortDir,

            @RequestParam(defaultValue = "")
            String keyword) {

        return ResponseEntity.ok(
                employeeService.getAllEmployees(
                        pageNo,
                        pageSize,
                        sortBy,
                        sortDir,
                        keyword));
    }

    // Get Employee By Id
    @GetMapping("/{id}")
    public ResponseEntity<EmployeeDto> getEmployeeById(
            @PathVariable Long id) {

        return ResponseEntity.ok(
                employeeService.getEmployeeById(id));
    }

    // Update Employee
    @PutMapping("/{id}")
    public ResponseEntity<EmployeeDto> updateEmployee(
            @PathVariable Long id,
            @RequestBody EmployeeDto employeeDto) {

        return ResponseEntity.ok(
                employeeService.updateEmployee(id, employeeDto));
    }

    // Delete Employee
    @DeleteMapping("/{id}")
    public ResponseEntity<String> deleteEmployee(
            @PathVariable Long id) {

        employeeService.deleteEmployee(id);

        return ResponseEntity.ok(
                "Employee deleted successfully");
    }
}