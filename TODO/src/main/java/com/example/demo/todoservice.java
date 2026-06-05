package com.example.demo;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class todoservice {
    @Autowired
    private ModelRepository repo;

    public String registration(String name, String startTime, String endTime, String description) {
        todomodel m = new todomodel();
        m.setName(name);
        m.setStartTime(startTime);
        m.setEndTime(endTime);
        m.setDescription(description);
        repo.save(m);
        return "Saved Task: " + name;
    }

    public List<todomodel> getAllTasks() {
        return repo.findAll();
    }

    public void deleteTask(Long id) {
        repo.deleteById(id);
    }
}
