package com.majestic.chatur.services;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.majestic.chatur.models.UserDetails;
import com.majestic.chatur.repos.UserDetailsRepo;

import jakarta.transaction.Transactional;

@Service
@Transactional
public class UserDetailsService {
    @Autowired
    private UserDetailsRepo userDetailsRepo;

    public UserDetails createUser(UserDetails user) {
       return userDetailsRepo.save(user);
    }
}
