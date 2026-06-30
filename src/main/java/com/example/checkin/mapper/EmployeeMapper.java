package com.example.checkin.mapper;

import com.example.checkin.entity.Employee;
import org.apache.ibatis.annotations.Mapper;
import java.util.List;

@Mapper
public interface EmployeeMapper {
    List<Employee> findAll();

    Employee findById(Integer id);

    Employee findByName(String name);

    void insert(Employee employee);

    void updateScore(Employee employee);
}
