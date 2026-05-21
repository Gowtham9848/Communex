package com.example.CommuNex.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.messaging.handler.annotation.MessageMapping;
import org.springframework.messaging.handler.annotation.SendTo;

import java.io.IOException;
import java.util.*;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import com.example.CommuNex.model.User;
import com.example.CommuNex.service.Cnexservice;
import com.example.CommuNex.model.ChatMessage;
import com.example.CommuNex.model.Community;
import com.example.CommuNex.model.Skill;
import com.example.CommuNex.model.Issue;
import org.springframework.beans.factory.annotation.Autowired;
@RestController
@RequestMapping("/api/users")
@CrossOrigin(origins = "http://localhost:3000")

public class Controller {
	
	private Cnexservice CnexService;
	

	    public Controller(Cnexservice cnexService) {
	        this.CnexService = cnexService;
	    }
	    
	    
	@GetMapping("/user/{username}")
	public User findByUserName(@PathVariable String username) {
		return CnexService.findByusername(username);
	}
	
	@GetMapping("/user")
	public List<Skill> findallskills() {
		return CnexService.findallskills();
	}
	//Getting my name
	@GetMapping("/skill/search/{name}")
	public List<Skill> findSkillBySearch(@PathVariable String name){
		return CnexService.findSkillBySearch(name);
	
	}
	    
	    
	@PostMapping("/register")
	public User registeruser(@RequestBody User user) {
		return CnexService.registeruser(user);
	}
	
	@PostMapping("/registerCoomunity")
	public Community registerCommunity(@RequestBody Community community) {
		return CnexService.registerCommunity(community);
	}
	@PostMapping("/createskill")
	public Skill createSkill(@RequestBody Skill skill) {
		return CnexService.createSkill(skill);
	}
	
	@GetMapping("/complaints")
	public List<Issue> getAllComplaints() {
		return CnexService.findAllIssues();
	}

	@GetMapping("/complaints/status/{status}")
	public List<Issue> getComplaintsByStatus(@PathVariable String status) {
		return CnexService.findIssuesByStatus(status);
	}

	@GetMapping("/complaints/{id}")
	public ResponseEntity<Issue> getComplaintById(@PathVariable Long id) {
		Issue issue = CnexService.findIssueById(id);
		if (issue == null) return ResponseEntity.notFound().build();
		return ResponseEntity.ok(issue);
	}

	@PostMapping("/createissue")
	public ResponseEntity<String> createIssue(
			@RequestParam("issue") String name,
			@RequestParam("description") String description,
			@RequestParam("Location") String location,
			@RequestParam("selectedfile") MultipartFile image
			) throws IOException {
	Issue createdIssue= CnexService.createIssue(name,description,location,image);
		return ResponseEntity.ok("Issue reported to management succesfully");
		
	}
	//Message
	@MessageMapping("/chat") // receives from /app/chat
    @SendTo("/topic/messages") // broadcasts to /topic/messages
    public ChatMessage send(ChatMessage message) {
        return message;
    }
	
	
	@PostMapping("/send")
	public ResponseEntity<String> sendMessage(@RequestBody ChatMessage chatmessage){
		//String reciveddata=chatmessage.toString();
		CnexService.sendMessage(chatmessage);
		return ResponseEntity.ok("Message sent");
	}
	
	@GetMapping("/receive")
	public List<ChatMessage> reciveMessage(){
		 return CnexService.reciveMessage();
	}
	
}
