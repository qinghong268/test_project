package com.example.checkin.service;

import com.example.checkin.entity.Completion;
import com.example.checkin.entity.Employee;
import com.example.checkin.entity.Task;
import com.example.checkin.mapper.CompletionMapper;
import com.example.checkin.mapper.EmployeeMapper;
import com.example.checkin.mapper.TaskMapper;
import org.springframework.stereotype.Service;
import java.util.List;
import org.springframework.transaction.annotation.Transactional;

@Service
public class CompletionService {
    private final CompletionMapper completionMapper;
    private final EmployeeMapper employeeMapper;
    private final TaskMapper taskMapper;

    public CompletionService(CompletionMapper completionMapper,EmployeeMapper employeeMapper, TaskMapper taskMapper) {
        this.completionMapper = completionMapper;
        this.employeeMapper = employeeMapper;
        this.taskMapper = taskMapper;
    }

    public List<Completion> listAll() {
        return completionMapper.findAll();
    }

    @Transactional(rollbackFor = Exception.class)
    public Completion add(Completion completion) {
        if (completion.getEmployeeId() == null || completion.getTaskId() == null) {
            throw new IllegalArgumentException("employeeId and taskId are required");
        }
        Employee employee = employeeMapper.findById(completion.getEmployeeId());
        if (employee == null) {
            throw new IllegalArgumentException("Employee not found: " + completion.getEmployeeId());
        }
        Task task = taskMapper.findById(completion.getTaskId());
        if (task == null) {
            throw new IllegalArgumentException("Task not found: " + completion.getTaskId());
        }
        Completion existing = completionMapper.findExisting(completion);
        if (existing != null) {
            throw new IllegalArgumentException("This task is already completed by the employee");
        }
        completionMapper.insert(completion);
        int currentScore = employee.getScore() == null ? 0 : employee.getScore();
        employee.setScore(currentScore + task.getScore());
        employeeMapper.updateScore(employee);
        return completion;
    }
}
