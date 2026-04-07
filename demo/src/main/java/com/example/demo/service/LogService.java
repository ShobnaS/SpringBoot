package com.example.demo.service;

import com.example.demo.model.Log;
import com.example.demo.repository.LogRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.UUID;

@Service
public class LogService {

    private final LogRepository repository;

    public LogService(LogRepository repository) {
        this.repository = repository;
    }

    public void addLog(Log log) {
        log.setId(UUID.randomUUID().toString());
        repository.save(log);
    }

    public List<Log> getLogs() {
        return repository.findAll();
    }
}