package com.majestic.chatur.controllers;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.bind.annotation.RestController;

import com.majestic.chatur.models.UserDetails;
import com.majestic.chatur.services.UserDetailsService;

@RestController
@RequestMapping("/user")
public class UserController {

    @Autowired
    UserDetailsService userDetailsService;

    @GetMapping("/add")
    public ResponseEntity<UserDetails> addUser() {
        // Add logic to create a new user with userData
        UserDetails user = new UserDetails();
        user.setEmail("temp@gamil.com");
        user.setName("user_ user");
        user.setPhoneNo("101010101010");
        
        userDetailsService.createUser(user);
        
        return ResponseEntity.ok(user);
    }
    
}
