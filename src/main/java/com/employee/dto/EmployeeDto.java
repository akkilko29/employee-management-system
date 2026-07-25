package com.employee.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Positive;

public class EmployeeDto {

    private Long id;

    @NotBlank(message = "Employee name is required")
    private String name;

    @Email(message = "Enter a valid email")
    @NotBlank(message = "Email is required")
    private String email;

    @NotBlank(message = "Department is required")
    private String department;

    @Positive(message = "Salary must be greater than zero")
    private Double salary;

    // Default Constructor
    public EmployeeDto() {
    }

    // Parameterized Constructor
    public EmployeeDto(Long id, String name, String email,
                       String department, Double salary) {
        this.id = id;
        this.name = name;
        this.email = email;
        this.department = department;
        this.salary = salary;
    }

    // Getter for Id
    public Long getId() {
        return id;
    }

    // Setter for Id
    public void setId(Long id) {
        this.id = id;
    }

    // Getter for Name
    public String getName() {
        return name;
    }

    // Setter for Name
    public void setName(String name) {
        this.name = name;
    }

    // Getter for Email
    public String getEmail() {
        return email;
    }

    // Setter for Email
    public void setEmail(String email) {
        this.email = email;
    }

    // Getter for Department
    public String getDepartment() {
        return department;
    }

    // Setter for Department
    public void setDepartment(String department) {
        this.department = department;
    }

    // Getter for Salary
    public Double getSalary() {
        return salary;
    }

    // Setter for Salary
    public void setSalary(Double salary) {
        this.salary = salary;
    }

    @Override
    public String toString() {
        return "EmployeeDto{" +
                "id=" + id +
                ", name='" + name + '\'' +
                ", email='" + email + '\'' +
                ", department='" + department + '\'' +
                ", salary=" + salary +
                '}';
    }
}