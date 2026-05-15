package com.example.CommuNex.model;
import jakarta.persistence.*;
import com.example.CommuNex.model.User;
import java.util.*;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.web.multipart.MultipartFile;


@Entity
public class Issue {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private  Long Id;
	private String name;
	private String location;
	private String description;
	
	@Column(name="image", columnDefinition="BLOB NOT NULL")
	private byte[] image;
	
	
	private String status="Reported";
	@ManyToOne
	@JoinTable(name= "createdBy")
	private User createdBy;
	
	
	public Issue() {
		
	}
	public Long getId() {
    	return Id;
    }
    public String getName() {
    	return name;
    }
    public String getDescription() {
    	return description;
    }	
    public String getLocation() {
    	return location;
    }
    public void setId(Long Id) {
    	this.Id=Id;
    }
    public void setName(String name) {
    	this.name=name;
    }
    public void setDescription(String description) {
    	this.description=description;
    }
    public void setLocation(String location) {
    	this.location=location;
    }
    public User getCreatedBy() {
        return createdBy;
    }

    public void setCreatedBy(User createdBy) {
        this.createdBy = createdBy;
    }
    public void setStatus(String status) {
    	this.status=status;
    }
    public String getStatus() {
    	return status;
    }
    public byte[] getImage() {
    	return image;
    }
    public void setImage(byte[] image) {
    	this.image=image;
    }
}
