package com.ems.employee_management_api.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.ems.employee_management_api.entity.Employee;
import com.ems.employee_management_api.repository.EmployeeRepository;

@Service
public class EmployeeService {

    private final EmployeeRepository employeeRepository;

    public EmployeeService(EmployeeRepository employeeRepository) {
        this.employeeRepository = employeeRepository;
    }

    // Add Employee
    public Employee addEmployee(Employee employee) {
        employee.setId(null);
        return employeeRepository.save(employee);
    }

    // Get All Employees
    public List<Employee> getAllEmployees() {
        return employeeRepository.findAll();
    }

    // Get Employee By ID
    public Employee getEmployeeById(Long id) {
        return employeeRepository.findById(id)
                .orElseThrow(() ->
                    new RuntimeException("Employee not found with ID: " + id)
                );
    }

    // Update Employee
    public Employee updateEmployee(Long id, Employee details) {

        Employee employee = getEmployeeById(id);

        employee.setFullName(details.getFullName());
        employee.setEmail(details.getEmail());
        employee.setDepartment(details.getDepartment());
        employee.setDesignation(details.getDesignation());
        employee.setSalary(details.getSalary());
        employee.setAge(details.getAge());

        return employeeRepository.save(employee);
    }

    // Delete Employee
    public void deleteEmployee(Long id) {
        Employee employee = getEmployeeById(id);
        employeeRepository.delete(employee);
    }
}