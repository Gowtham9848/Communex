package com.example.CommuNex.repository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import com.example.CommuNex.controller.Controller;
import com.example.CommuNex.model.Skill;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.*;


public interface Skillrepository extends JpaRepository<Skill, Long> {
	List<Skill> findAll();
	@Query("SELECT s FROM Skill s WHERE LOWER(s.name) LIKE LOWER(CONCAT('%', :keyword, '%'))")
	List<Skill> searchByKeyword(@Param("keyword") String keyword);

}
