package com.example.checkin.controller;

import com.example.checkin.entity.Completion;
import com.example.checkin.service.CompletionService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import java.util.List;

@RestController
@RequestMapping("/completions")
public class CompletionController {
    private final CompletionService completionService;

    public CompletionController(CompletionService completionService) {
        this.completionService = completionService;
    }

    @GetMapping
    public List<Completion> list() {
        return completionService.listAll();
    }

    @PostMapping
    public Completion add(@RequestBody Completion completion) {
        return completionService.add(completion);
    }
}
