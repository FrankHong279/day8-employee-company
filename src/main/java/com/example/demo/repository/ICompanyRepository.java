package com.example.demo.repository;

import com.example.demo.entity.Company;
import org.springframework.data.jpa.repository.JpaRepository;

/**
 * @author HONGFR
 * @version 1.0
 * @date 9/11/2025 1:55 PM
 */
public interface ICompanyRepository extends JpaRepository<Company, Integer> {
}
