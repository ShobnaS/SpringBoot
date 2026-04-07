package com.example.demo.controller;

import com.example.demo.model.Log;
import com.example.demo.service.LogService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/logs")
@CrossOrigin("*")
public class LogController {

    private final LogService service;

    public LogController(LogService service) {
        this.service = service;
    }

    @PostMapping
    public String addLog(@RequestBody Log log) {
        service.addLog(log);
        return "Log added";
    }

    @GetMapping
    public List<Log> getLogs() {
        return service.getLogs();
    }
}