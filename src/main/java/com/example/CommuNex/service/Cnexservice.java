package com.example.CommuNex.service;
import org.springframework.stereotype.Service;
import com.example.CommuNex.model.User;
import com.example.CommuNex.model.Community;
import com.example.CommuNex.model.Skill;
import com.example.CommuNex.model.Issue;
import com.example.CommuNex.repository.Userrepository;
import com.example.CommuNex.repository.Commurepository;

import java.io.IOException;
import java.util.*;
import com.example.CommuNex.repository.Skillrepository;
import com.example.CommuNex.repository.Issuerepository;
import org.springframework.amqp.core.*;
import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.amqp.rabbit.annotation.RabbitHandler;
import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.beans.factory.annotation.Autowired;
import com.example.CommuNex.model.ChatMessage;
import com.example.CommuNex.config.RabbitConfig;
import java.util.*;
import org.springframework.web.multipart.MultipartFile;

@Service
public class Cnexservice {
	
	 private final Userrepository userRepository;
	 private final Commurepository CommuRepository;
	 private final Skillrepository SkillRepository;
	 private final Issuerepository IssueRepository;
	 
	 public Cnexservice(Userrepository userRepository,Commurepository CommuRepository,Skillrepository SkillRepository,Issuerepository IssueRepository) {
		 this.userRepository=userRepository;
		 this.CommuRepository=CommuRepository;
		 this.SkillRepository=SkillRepository;
		 this.IssueRepository=IssueRepository;
	 }
	 
	 public User findByusername(String username) {
		 return userRepository.findByusername(username);
	 }
	
	 public User registeruser(User user) {
		 return userRepository.save(user);
	 }
	 
	 public Community registerCommunity(Community community) {
		 return CommuRepository.save(community);
	 }
	 public List<Skill> findallskills() {
		 return SkillRepository.findAll();
		 
	 }
	 public List<Skill> findSkillBySearch(String name){
		 return SkillRepository.searchByKeyword(name);
	 }
	 public Skill createSkill(Skill skill) {
		 return SkillRepository.save(skill);
	 }
	 public List<Issue> findAllIssues() {
	 return IssueRepository.findAll();
 }

 public List<Issue> findIssuesByStatus(String status) {
	 return IssueRepository.findByStatus(status);
 }

 public Issue findIssueById(Long id) {
	 return IssueRepository.findById(id).orElse(null);
 }

 public Issue createIssue(String name,String description,String location,MultipartFile image) throws IOException {
		 Issue issue = new Issue();
		 issue.setName(name);
		 issue.setDescription(description);
		 issue.setLocation(location);
		 issue.setStatus("Reported");
		 issue.setImage(image.getBytes());
		 return IssueRepository.save(issue);
	 }
	 
	 @Autowired
	 private AmqpTemplate rabbitTemplate;
	 public void sendMessage(ChatMessage Message) {
		 rabbitTemplate.convertAndSend("chat",Message);
	 }
	 
	 
	@Autowired
	private RabbitTemplate rabbiTTemplate;
	 public List<ChatMessage> reciveMessage() {
		 List<ChatMessage> messages= new ArrayList<>();
		 
		ChatMessage msg =(ChatMessage) rabbiTTemplate.receiveAndConvert("chat");
		
		
		while(msg !=null) {
			messages.add(msg);
			msg=(ChatMessage) rabbiTTemplate.receiveAndConvert("chat");
		}
		 return messages;
	 }
	 
	 
	 
}
