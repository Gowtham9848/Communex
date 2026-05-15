package com.example.CommuNex.model;

import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
public class Community {
	
	  @Id
	    @GeneratedValue(strategy = GenerationType.IDENTITY)
	    private Long id;

	    private String name;

	    private String description;


	    @ManyToOne
	    @JoinColumn(name = "createdBy")
	    private User createdBy;

	    // Constructors, getters, setters.
	    
	    public Community(Long id, String name, String description, User createdBy) {
	    	this.id =id;
	    	this.name=name;
	    	this.description=description;
	    	this.createdBy=createdBy;
	    	
	    }
	    
	    public Long getId() {
	    	return id;
	    }
	    public String getName() {
	    	return name;
	    }
	    public String getDescription() {
	    	return description;
	    }
	    public void setId(Long id) {
	    	this.id=id;
	    }
	    public void setName(String name) {
	    	this.name=name;
	    }
	    public void setDescription(String description) {
	    	this.description=description;
	    }
	    public User getCreatedBy() {
	        return createdBy;
	    }

	    public void setCreatedBy(User createdBy) {
	        this.createdBy = createdBy;
	    }
}
