package com.example.demo.dto;

/**
 * @author HONGFR
 * @version 1.0
 */
public class CompanyResponse {
    private String name;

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
}
