package com.example.demo;

import com.example.demo.dto.EmployeeResponse;
import com.example.demo.dto.mapper.EmployeeMapper;
import com.example.demo.entity.Employee;
import com.example.demo.exception.InvalidAgeAndSalaryException;
import com.example.demo.exception.InvalidAgeEmployeeException;
import com.example.demo.exception.InvalidStatusException;
import com.example.demo.repository.IEmployeeRepository;
import com.example.demo.service.EmployeeService;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.springframework.test.context.junit.jupiter.SpringExtension;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.*;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

/**
 * @author HONGFR
 * @version 1.0
 */
@ExtendWith(SpringExtension.class)
public class EmployeeServiceTest {
    @InjectMocks
    private EmployeeService employeeService;

    @Mock
    private IEmployeeRepository employeeRepository;

    @Mock
    private EmployeeMapper employeeMapper;

    @Test
    void should_return_employee_when_create_a_employee() {
        Employee employee = new Employee(null, "Tom", 20, "MALE", 20000.0);
        EmployeeResponse employeeResponse = new EmployeeResponse(null, "Tom", 20, "MALE", true);
        when(employeeMapper.toResponse(employeeRepository.save(any(Employee.class)))).thenReturn(employeeResponse);
        EmployeeResponse employeeResult = employeeService.createEmployee(employee);
        assertEquals(employeeResult.getAge(),employee.getAge());
    }

    @Test
    void should_throw_exception_when_create_a_employee_of_greater_than_65_years_old_or_less_than_18(){
        Employee employee = new Employee(null, "Tom", 16, "MALE", 20000.0);
        when(employeeRepository.save(any(Employee.class))).thenReturn(employee);
        assertThrows(InvalidAgeEmployeeException.class, () -> employeeService.createEmployee(employee));
    }

    @Test
    void should_throw_exception_when_create_a_employee_of_greater_than_30_years_old_and_salary_less_than_20000() {
        Employee employee = new Employee(null, "Tom", 31, "MALE", 10000.0);
        when(employeeRepository.save(any(Employee.class))).thenReturn(employee);
        assertThrows(InvalidAgeAndSalaryException.class, () -> employeeService.createEmployee(employee));
    }

    @Test
    void should_return_active_status_when_create_a_employee_with_null_age() {
        Employee employee = new Employee(null, "Tom", 28, "MALE", 10000.0);
        EmployeeResponse employeeResponse = new EmployeeResponse(null, "Tom", 20, "MALE", true);
        when(employeeMapper.toResponse(employeeRepository.save(any(Employee.class)))).thenReturn(employeeResponse);
        EmployeeResponse employee1 = employeeService.createEmployee(employee);
        assertTrue(employee1.getActive());
    }

    @Test
    void should_return_active_false_when_delete_a_employee() {
        Employee employee = new Employee(null, "Tom", 28, "MALE", 10000.0);
        assertTrue(employee.getActive());
        when(employeeRepository.findById(1)).thenReturn(Optional.of(employee));

        employeeService.deleteEmployee(1);
        verify(employeeRepository)
                .save(argThat(e -> !e.getActive()));
    }

    @Test
    void should_can_not_modify_employee_when_employee_is_inactive() {
        Employee employee = new Employee(null, "Tom", 20, "MALE", 10000.0);
        employee.setActive(false);
        when(employeeRepository.findById(1)).thenReturn(Optional.of(employee));
        assertThrows(InvalidStatusException.class, () -> employeeService.updateEmployee(1, employee));
    }



}
