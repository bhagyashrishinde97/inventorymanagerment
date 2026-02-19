package com.example.carapplication.service;

import com.example.carapplication.entity.Employee;

import java.util.List;

public interface EmployeeService {
    Employee createEmployee(Long departmentId, Employee employee);
    Employee getEmployeeById(Long id);
    List<Employee> getAllEmployees();
    Employee updateEmployee(Long id, Employee employeeDetails);
    void deleteEmployee(Long id);
}

