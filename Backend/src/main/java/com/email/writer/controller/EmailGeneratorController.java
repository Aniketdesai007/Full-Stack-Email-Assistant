package com.email.writer.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.email.writer.externalclass.EmailRequest;
import com.email.writer.service.EmailServiceGenerator;

@RestController
@RequestMapping("/api/email")
@CrossOrigin(origins = "*")
public class EmailGeneratorController {
	
	@Autowired
	EmailServiceGenerator emailServiceGenerator;
	
	@PostMapping("/generate")
	public ResponseEntity<String>generateEmail(@RequestBody EmailRequest emailRequest) {
		String response=emailServiceGenerator.generateEmailReply(emailRequest);
		
		return ResponseEntity.ok(response);
	}

}
