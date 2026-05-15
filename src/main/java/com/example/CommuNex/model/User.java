package com.example.CommuNex.model;


import jakarta.persistence.*;

import java.time.LocalDateTime;
import java.util.List;

@Entity
public class User {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String username;

    @Column(unique = true)
    private String email;

    private String password;

    private String role; //"USER", "ADMIN"

    @OneToMany(mappedBy = "createdBy", cascade = CascadeType.ALL)
    private List<Community> communities;
    
    public User() {}
    
    // Constructors, getters, setters
    
    public User(Long id, String username, String email, String password,String role) {
    	this.id =id;
    	this.password=password;
    	this.username=username;
    	this.email=email;
    	this.role=role;
    }
    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public String getRole() {
        return role;
    }

    public void setRole(String role) {
        this.role = role;
    }

    
}