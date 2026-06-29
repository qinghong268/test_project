package com.example.checkin.service;

import com.example.checkin.entity.Completion;
import com.example.checkin.mapper.CompletionMapper;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class CompletionService {
    private final CompletionMapper completionMapper;

    public CompletionService(CompletionMapper completionMapper) {
        this.completionMapper = completionMapper;
    }

    public List<Completion> listAll() {
        return completionMapper.findAll();
    }

    public Completion add(Completion completion) {
        if (completion.getEmployeeId() == null || completion.getTaskId() == null) {
            throw new IllegalArgumentException("employeeId and taskId are required");
        }
        Completion existing = completionMapper.findExisting(completion);
        if (existing != null) {
            throw new IllegalArgumentException("This task is already completed by the employee");
        }
        completionMapper.insert(completion);
        return completion;
    }
}
