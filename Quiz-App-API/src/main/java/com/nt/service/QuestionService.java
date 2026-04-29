package com.nt.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.nt.entity.Question;
import com.nt.exception.ResourceNotFoundException;
import com.nt.repository.QuestionRepository;

@Service
public class QuestionService {
	
	@Autowired
	private QuestionRepository repo;
	
	public List<Question> getAllQuestions(){
		List<Question> questions=repo.findAll();
		
		if(questions.isEmpty()) {
			throw new ResourceNotFoundException("No Questions Found");
		}
		
		return questions;
	}
	
	public Question addQuestion(Question q) {
		return repo.save(q);
	}
	
	public Question getQuestionById(Long id) {
		return repo.findById(id).orElseThrow(()->new ResourceNotFoundException("Question not found with this is "+ id));
	}
	
	public void deleteQuestion(Long id) {
		Question q=getQuestionById(id);
		repo.delete(q);
	}

}
