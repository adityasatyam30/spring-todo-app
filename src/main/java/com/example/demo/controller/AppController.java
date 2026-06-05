package com.example.demo.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.example.demo.service.UserService;
import com.example.demo.service.TodoService;
import com.example.demo.entity.User;
import com.example.demo.entity.Todo;

import jakarta.servlet.http.HttpSession;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.*;

@Controller
public class AppController {

    @Autowired private UserService userService;
    @Autowired private TodoService todoService;

    @GetMapping("/")
    public String root() {
        return "redirect:/login";
    }

    @GetMapping("/register")
    public String showRegister() {
        return "register";
    }

    @PostMapping("/register")
    public String doRegister(@RequestParam String name,
                             @RequestParam String password,
                             @RequestParam(required=false) String age,
                             @RequestParam(required=false) String gender,
                             Model model) {
        userService.register(name, password, age, gender);
        model.addAttribute("message", "Registration successful — please login.");
        return "login";
    }

    @GetMapping("/login")
    public String showLogin() {
        return "login";
    }

    @PostMapping("/login")
    public String doLogin(@RequestParam String name,
                          @RequestParam String password,
                          HttpSession session, Model model) {
        User u = userService.login(name, password);
        if (u == null) {
            model.addAttribute("message", "Invalid credentials");
            return "login";
        }
        session.setAttribute("user", u);
        return "redirect:/todo";
    }

    @GetMapping("/todo")
    public String todoPage(HttpSession session, Model model) {
        User user = (User) session.getAttribute("user");
        if (user == null) return "redirect:/login";

        List<Todo> tasks = todoService.getUserTodos(user);

        // ✅ Sort by date and time
        tasks.sort(Comparator
            .comparing(Todo::getDate, Comparator.nullsLast(Comparator.naturalOrder()))
            .thenComparing(t -> Optional.ofNullable(t.getStartTime()).orElse(""))
        );

        model.addAttribute("user", user);
        model.addAttribute("tasks", tasks);
        model.addAttribute("currentDate", LocalDate.now().toString());
        model.addAttribute("currentTime", LocalTime.now().toString());
        return "todo";
    }

    @PostMapping("/todo/add")
    public String addTask(@RequestParam String name,
                          @RequestParam String date,
                          @RequestParam String startTime,
                          @RequestParam String endTime,
                          @RequestParam String description,
                          HttpSession session) {
        User u = (User) session.getAttribute("user");
        if (u == null) return "redirect:/login";

        todoService.addTask(u, name, startTime, endTime, description, date);
        return "redirect:/todo";
    }

    @GetMapping("/todo/delete/{id}")
    public String deleteTask(@PathVariable Long id, HttpSession session) {
        User u = (User) session.getAttribute("user");
        if (u == null) return "redirect:/login";
        todoService.deleteTask(id);
        return "redirect:/todo";
    }
    @GetMapping("/todo/add-task")
    public String showAddTaskPage(HttpSession session, Model model) {
        User u = (User) session.getAttribute("user");
        if (u == null) return "redirect:/login";
        model.addAttribute("user", u);
        return "addTask"; 
    }


    @GetMapping("/logout")
    public String logout(HttpSession session) {
        session.invalidate();
        return "redirect:/login";
    }
}