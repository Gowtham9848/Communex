package com.example.CommuNex.model;

import jakarta.annotation.Generated;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.*;
import  com.example.CommuNex.model.User;

import org.springframework.beans.factory.annotation.Value;

@Entity
public class SOSAlert {
	
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long Id;
	private String alertname;
	private String email;
	private Long phonenumber;
	
	@ManyToOne
	@JoinTable(name="createdBy")
	private User createdBy;
	public SOSAlert() {}
	public SOSAlert(Long Id,String alertname,String email,Long phonenumber) {
		this.Id=Id;
		this.alertname=alertname;
		this.email=email;
		this.phonenumber=phonenumber;
	}
	public Long getId() {
		return Id;
	}
	public String getAlertname() {
		return alertname;
	}
	public String getEmial() {
		return email;
	}
	public Long getPhonenumber() {
		return phonenumber;
	}
	public void setId(Long Id) {
		this.Id=Id;
	}
	public void setAlertname(String alertname) {
		this.alertname=alertname;
	}
	public void setEmail(String email) {
		this.email=email;
	}
	public void setPhonenumber(Long phonenumber) {
		this.phonenumber=phonenumber;
	}
	
	
	
}
