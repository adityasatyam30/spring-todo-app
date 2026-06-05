package com.example.demo.service;

import org.springframework.stereotype.Service;
import org.springframework.beans.factory.annotation.Autowired;
import com.example.demo.repository.UserRepository;
import com.example.demo.entity.User;

@Service
public class UserService {
    @Autowired private UserRepository repo;

    public User register(String name, String password, String age, String gender){
        User u = new User();
        u.setName(name); u.setPassword(password); u.setAge(age); u.setGender(gender);
        return repo.save(u);
    }

    public User login(String name, String password){
        return repo.findByNameAndPassword(name, password);
    }
}
