package com.majestic.chatur.repos;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import com.majestic.chatur.models.UserDetails;

public interface UserDetailsRepo extends JpaRepository<UserDetails, Long> {

}
