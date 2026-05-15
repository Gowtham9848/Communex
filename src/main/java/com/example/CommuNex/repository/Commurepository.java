package com.example.CommuNex.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.example.CommuNex.model.Community;

import com.example.CommuNex.controller.Controller;
public interface Commurepository extends JpaRepository<Community, Long> {

}
