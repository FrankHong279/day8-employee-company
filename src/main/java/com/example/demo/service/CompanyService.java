package com.example.demo.service;

import com.example.demo.repository.CompanyRepository;
import org.springframework.stereotype.Service;

/**
 * @author HONGFR
 * @version 1.0
 */
@Service
public class CompanyService {
    private final CompanyRepository companyRepository;

    public CompanyService(CompanyRepository companyRepository) {
        this.companyRepository = companyRepository;
    }

    public void empty() {
        companyRepository.empty();
    }
}
