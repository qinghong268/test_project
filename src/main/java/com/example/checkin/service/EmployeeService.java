package com.example.checkin.service;

import com.example.checkin.entity.Employee;
import com.example.checkin.mapper.EmployeeMapper;
import org.springframework.stereotype.Service;
import java.util.List;
import org.springframework.data.redis.core.StringRedisTemplate;
import java.util.concurrent.TimeUnit;

@Service
public class EmployeeService {
    private final EmployeeMapper employeeMapper;
    private final StringRedisTemplate stringRedisTemplate;

    public EmployeeService(EmployeeMapper employeeMapper, StringRedisTemplate stringRedisTemplate) {
        this.employeeMapper = employeeMapper;
        this.stringRedisTemplate = stringRedisTemplate;
    }

    public List<Employee> listAll() {
        return employeeMapper.findAll();
    }

    public Employee getById(Integer id) {
        String key = "employee:" + id;
        String cached = stringRedisTemplate.opsForValue().get(key);
        if (cached != null) {
            String[] parts = cached.split(",");
            Employee employee = new Employee();
            employee.setId(Integer.parseInt(parts[0]));
            employee.setName(parts[1]);
            employee.setScore(Integer.parseInt(parts[2]));
            return employee;
        }
        else {
            Employee employee = employeeMapper.findById(id);
            if (employee == null) {
                throw new IllegalArgumentException("Employee not found: " + id);
            }
            String value = employee.getId() + "," + employee.getName() + "," + employee.getScore();
            stringRedisTemplate.opsForValue().set(key, value, 1, TimeUnit.HOURS);
            return employee;
        }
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