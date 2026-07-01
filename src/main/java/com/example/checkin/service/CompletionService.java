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
import org.springframework.data.redis.core.StringRedisTemplate;
import java.util.concurrent.TimeUnit;
import com.example.checkin.mq.TaskCompletedProducer;

@Service
public class CompletionService {
    private final CompletionMapper completionMapper;
    private final EmployeeMapper employeeMapper;
    private final TaskMapper taskMapper;
    private final StringRedisTemplate stringRedisTemplate;
    private final TaskCompletedProducer taskCompletedProducer;

    public CompletionService(CompletionMapper completionMapper,EmployeeMapper employeeMapper, TaskMapper taskMapper, StringRedisTemplate stringRedisTemplate, TaskCompletedProducer taskCompletedProducer) {
        this.completionMapper = completionMapper;
        this.employeeMapper = employeeMapper;
        this.taskMapper = taskMapper;
        this.stringRedisTemplate = stringRedisTemplate;
        this.taskCompletedProducer = taskCompletedProducer;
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
        String lockKey = "lock:checkin:" + completion.getEmployeeId();
        Boolean locked = stringRedisTemplate.opsForValue().setIfAbsent(lockKey, "1", 10, TimeUnit.SECONDS);
        if (locked == null || !locked) {
            throw new IllegalStateException("Failed to acquire lock");
        }
        try {
        completionMapper.insert(completion);
        int currentScore = employee.getScore() == null ? 0 : employee.getScore();
        employee.setScore(currentScore + task.getScore());
        employeeMapper.updateScore(employee);
        taskCompletedProducer.send(completion.getEmployeeId(), completion.getTaskId());
        return completion;
        } finally {
            stringRedisTemplate.delete(lockKey);
        }
    }
}
