package com.example.cabBooking.controller;

import com.example.cabBooking.entity.User;
import com.example.cabBooking.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/user")
public class UserController {

    @Autowired
    private UserService userService;

    @PostMapping("/add")
    private ResponseEntity<?> addUser(@RequestBody User user) {
        userService.addUser(user);
        return ResponseEntity.ok("user is added");
    }
    @GetMapping("/getAll")
    private ResponseEntity<?> getUser() {
        List<User> userList = userService.getUser();
        return ResponseEntity.ok(userList);
    }
}
