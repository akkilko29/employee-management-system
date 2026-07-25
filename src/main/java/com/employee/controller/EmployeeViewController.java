package com.employee.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

import com.employee.dto.EmployeeDto;
import com.employee.service.EmployeeService;

import jakarta.validation.Valid;

@Controller
public class EmployeeViewController {

    private final EmployeeService employeeService;

    public EmployeeViewController(EmployeeService employeeService) {
        this.employeeService = employeeService;
    }

    // Home Page
    @GetMapping("/")
    public String home(Model model) {

        model.addAttribute(
        "employees",
        employeeService.getAllEmployees(
                0,
                Integer.MAX_VALUE,
                "id",
                "asc",
                ""
        ).getContent());

        return "index";
    }

    // Open Add Employee Form
    @GetMapping("/addEmployee")
    public String addEmployeeForm(Model model) {

        model.addAttribute("employee", new EmployeeDto());

        return "add-employee";
    }

    // Save Employee
    @PostMapping("/saveEmployee")
    public String saveEmployee(
            @Valid
            @ModelAttribute("employee") EmployeeDto employeeDto,
            BindingResult result) {

        if (result.hasErrors()) {
            return "add-employee";
        }

        employeeService.saveEmployee(employeeDto);

        return "redirect:/";
    }

    // Open Edit Page
    @GetMapping("/editEmployee/{id}")
    public String editEmployee(
            @PathVariable Long id,
            Model model) {

        model.addAttribute(
                "employee",
                employeeService.getEmployeeById(id));

        return "edit-employee";
    }

    // Update Employee
    @PostMapping("/updateEmployee/{id}")
    public String updateEmployee(
            @PathVariable Long id,
            @Valid
            @ModelAttribute("employee") EmployeeDto employeeDto,
            BindingResult result) {

        if (result.hasErrors()) {
            return "edit-employee";
        }

        employeeService.updateEmployee(id, employeeDto);

        return "redirect:/";
    }

    // Delete Employee
    @GetMapping("/deleteEmployee/{id}")
    public String deleteEmployee(@PathVariable Long id) {

        employeeService.deleteEmployee(id);

        return "redirect:/";
    }

}