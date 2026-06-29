package com.example.checkin.service;

import com.example.checkin.entity.Task;
import com.example.checkin.mapper.TaskMapper;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class TaskService {
    private final TaskMapper taskMapper;

    public TaskService(TaskMapper taskMapper) {
        this.taskMapper = taskMapper;
    }

    public List<Task> listAll() {
        return taskMapper.findAll();
    }
}
