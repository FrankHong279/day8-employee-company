package com.example.demo.repository;

import com.example.demo.entity.Employee;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

/**
 * @author HONGFR
 * @version 1.0
 */
public interface IEmployeeRepository extends JpaRepository<Employee, Integer> {
    List<Employee> findEmployeesByGender(String gender);

    List<Employee> findEmployeesByGender(String gender, Pageable pageable);

    List<Employee> findEmployeesByGenderOrderByAgeDesc(String gender);

    List<Employee> findEmployeesByGenderOrderByAgeDesc(String gender,Pageable pageable);
}
