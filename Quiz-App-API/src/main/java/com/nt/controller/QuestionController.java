package com.nt.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.nt.entity.Question;
import com.nt.service.QuestionService;

@RestController
@RequestMapping("/questions")
@CrossOrigin(origins = "http://localhost:5173")
public class QuestionController {
	
	@Autowired
	private QuestionService service;
	
	//Get All Questions
	@GetMapping
	public ResponseEntity<List<Question>> getAllQuestions(){
		List<Question> questions=service.getAllQuestions();
		return ResponseEntity.ok(questions);
		
	}
	
	//Add Question
	@PostMapping
	public ResponseEntity<Question> addQuestion(@RequestBody Question q){
		Question saved=service.addQuestion(q);
		return ResponseEntity.ok(saved);
	}
	
	//Get question by ID
	@GetMapping("/{id}")
	public ResponseEntity<Question> getQuestionById(@PathVariable Long id){
		Question question=service.getQuestionById(id);
		return ResponseEntity.ok(question);
	}
	
	//Delete Question
	@DeleteMapping("/{id}")
	public ResponseEntity<String> deleteQuestion(@PathVariable Long id){
		service.deleteQuestion(id);
		return ResponseEntity.ok("Question deleted successfully");
	}

}
