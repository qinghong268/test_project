package com.example.checkin.service;

import com.example.checkin.entity.Employee;
import com.example.checkin.mapper.EmployeeMapper;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class EmployeeService {
    private final EmployeeMapper employeeMapper;

    public EmployeeService(EmployeeMapper employeeMapper) {
        this.employeeMapper = employeeMapper;
    }

    public List<Employee> listAll() {
        return employeeMapper.findAll();
    }

    public Employee getById(Integer id) {
        Employee employee = employeeMapper.findById(id);
        if (employee == null) {
            throw new IllegalArgumentException("Employee not found: " + id);
        }
        return employee;
    }

    public Employee add(Employee employee) {
        if (employee.getName() == null || employee.getName().isEmpty()) {
            throw new IllegalArgumentException("Name is required");
        }
        Employee existing = employeeMapper.findByName(employee.getName());
        if (existing != null) {
            throw new IllegalArgumentException("Employee name already exists: " + employee.getName());
        }
        if (employee.getScore() == null) {
            employee.setScore(0);
        }
        if (employee.getScore() < 0) {
            throw new IllegalArgumentException("Score must be greater than 0");
        }
        employeeMapper.insert(employee);
        return employee;
    }
}