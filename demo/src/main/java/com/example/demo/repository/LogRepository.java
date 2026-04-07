package com.example.demo.repository;

import com.example.demo.model.Log;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.List;

@Repository
public class LogRepository {

    private static final List<Log> logs = new ArrayList<>();

    public void save(Log log) {
        logs.add(log);
    }

    public List<Log> findAll() {
        return logs;
    }
}