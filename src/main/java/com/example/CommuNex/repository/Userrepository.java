package com.example.CommuNex.repository;

import com.example.CommuNex.controller.Controller;
import com.example.CommuNex.model.User;
import org.springframework.data.jpa.repository.JpaRepository;

public interface Userrepository extends JpaRepository<User, Long> {
    // optional: you can add custom methods like findByEmail, etc.
	User findByusername(String username);
	
}