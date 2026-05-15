package com.example.CommuNex.repository;

import com.example.CommuNex.controller.Controller;
import com.example.CommuNex.model.Issue;
import org.springframework.data.jpa.repository.JpaRepository;



public interface Issuerepository extends JpaRepository<Issue,Long> {

}
