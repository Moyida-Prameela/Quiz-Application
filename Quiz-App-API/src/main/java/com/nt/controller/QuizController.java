package com.nt.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.nt.dto.AnswerRequest;
import com.nt.dto.ResultResponse;
import com.nt.service.QuizService;

@RestController
@RequestMapping("/quiz")
@CrossOrigin(origins = "http://localhost:5173")
public class QuizController {
	
	@Autowired
	private QuizService service;
	
	@PostMapping("/submit")
	public ResponseEntity<ResultResponse> submitQuiz(@RequestBody AnswerRequest request){
		ResultResponse response=service.submitQuiz(request);
		return ResponseEntity.ok(response);
		
	}
	
	

}
