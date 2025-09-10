package com.example.demo.repository;

import com.example.demo.entity.Company;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.List;

/**
 * @author HONGFR
 * @version 1.0
 */
@Repository
public class CompanyRepository {
    private final List<Company> companies = new ArrayList<>();

    public void empty() {
        companies.clear();
    }
}
