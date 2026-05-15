package com.example.CommuNex.model;

import jakarta.persistence.*;
import java.util.*;
@Entity
public class Skill {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;
	private String name;
	private String description;
	private String block;
	private String contactinfo;
	
	@ManyToOne
	@JoinColumn(name = "createdBy")
	private User createdBy;
	
	//Default constructer must be used to getmethods.
	public Skill () {}
	//No args constrcter.
	public Skill (Long id,String name,String description,String block,String contactinfo) {
		this.id=id;
		this.name=name;
		this.description=description;
		this.block=block;
		this.contactinfo=contactinfo;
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
	    public String getBlock() {
	    	return block;
	    }
	    public String getContactinfo() {
	    	return contactinfo;
	    }
	    public void setId(Long id) {
	    	this.id=id;
	    }
	    public void setBlock(String block) {
	    	this.block=block;
	    }
	    public void setContactinfo(String contactinfo) {
	    	this.contactinfo=contactinfo;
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
