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
}