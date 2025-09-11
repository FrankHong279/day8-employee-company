package com.example.demo.dto;

import com.example.demo.entity.Employee;

import java.util.List;

/**
 * @author HONGFR
 * @version 1.0
 * @date 9/11/2025 10:03 PM
 */
public class CompanyRequest {
    private String name;
    private List<Employee> employees;
    public CompanyRequest(String name, List<Employee> employees) {
        this.name = name;
        this.employees = employees;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public List<Employee> getEmployees() {
        return employees;
    }

    public void setEmployees(List<Employee> employees) {
        this.employees = employees;
    }
}
