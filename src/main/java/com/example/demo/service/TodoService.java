package com.example.demo.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.time.LocalDate;
import java.util.List;
import com.example.demo.entity.*;
import com.example.demo.repository.*;

@Service
public class TodoService {

    @Autowired
    private TodoRepository todoRepo;

    public List<Todo> getUserTodos(User user) {
        return todoRepo.findByUser(user);
    }

    public void addTask(User user, String name, String startTime, String endTime, String description, String date) {
        Todo t = new Todo();
        t.setName(name);
        t.setStartTime(startTime);
        t.setEndTime(endTime);
        t.setDescription(description);
        t.setUser(user);
        t.setDate(LocalDate.parse(date)); // ✅ Use form date
        todoRepo.save(t);
    }

    public void deleteTask(Long id) {
        todoRepo.deleteById(id);
    }
}

/*package com.example.demo.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.time.LocalDate;
import java.util.List;
import com.example.demo.entity.Todo;
import com.example.demo.entity.User;
import com.example.demo.repository.TodoRepository;

@Service
public class TodoService {

    @Autowired
    private TodoRepository todoRepo;

    public List<Todo> getUserTodos(User user) {
        if (user == null || user.getId() == null) {
            return List.of();
        }
        return todoRepo.findByUserIdOrderByDateAsc(user.getId());
    }

    // ✅ Date parameter must be LocalDate
    public void addTask(User user, String name, String startTime, String endTime,
                        String description, LocalDate date) {
        Todo t = new Todo();
        t.setUser(user);
        t.setName(name);
        t.setStartTime(startTime);
        t.setEndTime(endTime);
        t.setDescription(description);
        t.setDate(date == null ? LocalDate.now() : date);
        todoRepo.save(t);
    }

    public void deleteTask(Long id) {
        todoRepo.deleteById(id);
    }
}
*/