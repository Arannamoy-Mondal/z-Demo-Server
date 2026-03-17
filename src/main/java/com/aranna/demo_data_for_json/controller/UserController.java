package com.aranna.demo_data_for_json.controller;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.aranna.demo_data_for_json.model.User;

import java.util.ArrayList;
import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;


@RestController
@RequestMapping("/user")
public class UserController {
    @GetMapping("/ns")
    public ResponseEntity<?> getMethodName(@RequestParam(required = false) String param) {
        List<User> users=new ArrayList<>();
        users.add(User.builder().name("User One").age(23).email("user1@user.com").build());
        users.add(User.builder().name("User Two").age(23).email("user2@user.com").build());
        users.add(User.builder().name("User Three").age(23).email("user3@user.com").build());
        return ResponseEntity.status(HttpStatus.OK).body(users);
    }
    
}
