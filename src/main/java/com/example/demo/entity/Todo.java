package com.example.demo.entity;

import jakarta.persistence.*;
import java.time.LocalDate;

@Entity
public class Todo {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;        // Task title
    private String startTime;
    private String endTime;
    private String description;
    private LocalDate date;     // ✅ Added date field

    @ManyToOne
    @JoinColumn(name = "user_id")
    private User user;

    public Todo() {}

    // ----- Getters and Setters -----
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public String getStartTime() { return startTime; }
    public void setStartTime(String startTime) { this.startTime = startTime; }

    public String getEndTime() { return endTime; }
    public void setEndTime(String endTime) { this.endTime = endTime; }

    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }

    public LocalDate getDate() { return date; }           // ✅ Getter for date
    public void setDate(LocalDate date) { this.date = date; } // ✅ Setter for date

    public User getUser() { return user; }
    public void setUser(User user) { this.user = user; }
}
