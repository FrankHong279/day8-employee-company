package com.example.demo.service;

import com.example.demo.dto.CompanyResponse;
import com.example.demo.dto.mapper.CompanyMapper;
import com.example.demo.entity.Company;
import com.example.demo.repository.ICompanyRepository;
import org.springframework.data.domain.PageRequest;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;
import java.util.Optional;

/**
 * @author HONGFR
 * @version 1.0
 */
@Service
public class CompanyService {
    private final ICompanyRepository companyRepository;

    private final CompanyMapper companyMapper;

    public CompanyService(ICompanyRepository companyRepository, CompanyMapper companyMapper) {
        this.companyRepository = companyRepository;
        this.companyMapper = companyMapper;
    }

    public List<CompanyResponse> getCompanies(Integer page, Integer size) {
        if (page == null || size == null) {
            return companyMapper.toResponse(companyRepository.findAll());
        } else {
            PageRequest pageRequest = PageRequest.of(page - 1, size);
            return companyMapper.toResponse(companyRepository.findAll(pageRequest).toList());
        }
    }

    public CompanyResponse createCompany(Company company) {
        return companyMapper.toResponse(companyRepository.save(company));
    }

    public CompanyResponse updateCompany(int id, Company updatedCompany) {
        Optional<Company> company = companyRepository.findById(id);
        if (company.isEmpty()) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Company not found with id: " + id);
        }
        updatedCompany.setId(id);
        return companyMapper.toResponse(companyRepository.save(updatedCompany));
    }

    public CompanyResponse getCompanyById(int id) {
        Optional<Company> company = companyRepository.findById(id);
        if (company.isEmpty()) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Company not found with id: " + id);
        }
        return companyMapper.toResponse(company.get());
    }

    public void deleteCompany(int id) {
        Optional<Company> company = companyRepository.findById(id);
        if (company.isEmpty()) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Company not found with id: " + id);
        }
        companyRepository.delete(company.get());
    }
}
