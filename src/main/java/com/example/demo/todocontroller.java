package com.example.demo;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
public class todocontroller {
    @Autowired
    private todoservice service;

    // Show all tasks
    @GetMapping("/todo")
    public String todo(Model model) {
        model.addAttribute("tasks", service.getAllTasks());
        return "index"; 
    }

    // Add task
    @PostMapping("/todo")
    public String addTask(
            @RequestParam String name,
            @RequestParam String startTime,
            @RequestParam String endTime,
            @RequestParam String description,
            Model model) {
        service.registration(name, startTime, endTime, description);
        return "redirect:/todo"; // reload tasks
    }

    // Delete task
    @GetMapping("/delete/{id}")
    public String deleteTask(@PathVariable Long id) {
        service.deleteTask(id);
        return "redirect:/todo";
    }
}
