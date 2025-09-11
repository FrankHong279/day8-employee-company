package com.example.demo.dto.mapper;

import com.example.demo.dto.CompanyResponse;
import com.example.demo.dto.EmployeeResponse;
import com.example.demo.entity.Company;
import com.example.demo.entity.Employee;
import org.springframework.beans.BeanUtils;

import java.util.List;

/**
 * @author HONGFR
 * @version 1.0
 * @date 9/11/2025 4:29 PM
 */
public class CompanyMapper {
    public CompanyResponse toResponse(Company employee){
        CompanyResponse companyResponse = new CompanyResponse();
        BeanUtils.copyProperties(employee, companyResponse);
        return companyResponse;
    }

    public List<CompanyResponse> toResponse(List<Company> companies){
        return companies.stream().map(this::toResponse).toList();
    }
}
