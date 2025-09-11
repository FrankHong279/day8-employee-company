package com.example.demo.service;

import com.example.demo.dto.EmployeeResponse;
import com.example.demo.dto.mapper.EmployeeMapper;
import com.example.demo.entity.Employee;
import com.example.demo.exception.InvalidAgeAndSalaryException;
import com.example.demo.exception.InvalidAgeEmployeeException;
import com.example.demo.exception.InvalidStatusException;
import com.example.demo.repository.IEmployeeRepository;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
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
public class EmployeeService {
    private final IEmployeeRepository employeeRepository;
    private final EmployeeMapper employeeMapper;

    public EmployeeService(IEmployeeRepository employeeRepository, EmployeeMapper employeeMapper) {
        this.employeeRepository = employeeRepository;
        this.employeeMapper = employeeMapper;
    }

    public List<EmployeeResponse> getEmployees(String gender, Integer page, Integer size) {
        List<Employee> employees = null;
        if (gender == null) {
            if (page == null || size == null) {
                employees = employeeRepository.findAll();
            } else {
                PageRequest pageable = PageRequest.of(page - 1, size);
                employees = employeeRepository.findAll(pageable).toList();
            }
        } else {
            if (page == null || size == null) {
                employees = employeeRepository.findEmployeesByGenderOrderByAgeDesc(gender);
            } else {
                Pageable pageable = PageRequest.of(page - 1, size);
                employees = employeeRepository.findEmployeesByGenderOrderByAgeDesc(gender, pageable);
            }
        }
        return employeeMapper.toResponse(employees);
    }

    public EmployeeResponse getEmployeeById(int id) {
        Optional<Employee> employee = employeeRepository.findById(id);
        if (employee.isEmpty()) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Employee not found with id: " + id);
        }
        return employeeMapper.toResponse(employee.get());
    }

    public EmployeeResponse createEmployee(Employee employee) {
        Integer age = employee.getAge();
        if (age == null) {
            throw new InvalidAgeEmployeeException("employee age is null");
        }
        if (age < 18 || age > 65) {
            throw new InvalidAgeEmployeeException("employee age less than 18 or greater than 65");
        }
        if (age > 30 && employee.getSalary() != null && employee.getSalary() < 20000) {
            throw new InvalidAgeAndSalaryException("employee age greater than 30 and salary less than 20000");
        }
        employee.setActive(true);
        return employeeMapper.toResponse(employeeRepository.save(employee));
    }

    public EmployeeResponse updateEmployee(int id, Employee updatedEmployee) {
        Optional<Employee> employee = employeeRepository.findById(id);
        if (employee.isEmpty()) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Employee not found with id: " + id);
        }
        if (!employee.get().getActive()) {
            throw new InvalidStatusException("Cannot update inactive employee with id: " + id);
        }
        //如果updatedEmployee中有id，则以path中的id为准，忽略body中的id
        updatedEmployee.setId(id);
        return employeeMapper.toResponse(employeeRepository.save(updatedEmployee));
    }

    public void deleteEmployee(int id) {
        Optional<Employee> employee = employeeRepository.findById(id);
        if(employee.isEmpty()){
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Employee not found with id: " + id);
        }
        Employee employee1 = employee.get();
//        Employee entity = employeeMapper.toEntity(employeeResponse);
        employee1.setActive(false);
        employeeRepository.save(employee1);
    }
}
