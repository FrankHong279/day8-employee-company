package com.example.demo.dto;

import java.util.ArrayList;
import java.util.List;

/**
 * @author HONGFR
 * @version 1.0
 */
public class CompanyResponse {
    private String name;
    private List<EmployeeResponse> employees = new ArrayList<>();

    public CompanyResponse(String name) {
        this.name = name;
    }

    public CompanyResponse() {
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public List<EmployeeResponse> getEmployees() {
        return employees;
    }

    public void setEmployees(List<EmployeeResponse> employees) {
        this.employees = employees;
    }
}

