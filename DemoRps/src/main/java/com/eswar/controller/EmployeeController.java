package com.eswar.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class EmployeeController {

    @GetMapping("/employee")
    public String getEmployee() {
        return "Employee API";
    }

    @GetMapping("/employee/name")
    public String getName() {
        return "Name: Ramesh";
    }

    @GetMapping("/employee/id")
    public String getId() {
        return "ID: 201";
    }

    @GetMapping("/employee/department")
    public String getDept() {
        return "Department: IT";
    }

    @GetMapping("/employee/salary")
    public String getSalary() {
        return "Salary: 50000";
    }
}