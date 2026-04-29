package com.nt.service;

import java.time.LocalDateTime;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.nt.dto.AnswerRequest;
import com.nt.dto.ResultResponse;
import com.nt.entity.Question;
import com.nt.entity.Result;
import com.nt.exception.ResourceNotFoundException;
import com.nt.repository.QuestionRepository;
import com.nt.repository.ResultRepository;

@Service
public class QuizService {
	
	@Autowired
	private QuestionRepository qRepo;
	
	@Autowired
	private ResultRepository rRepo;
	
	public ResultResponse submitQuiz(AnswerRequest request) {
		
		//1.validate input
		if(request.getAnswers()==null || request.getAnswers().isEmpty()) {
			throw new RuntimeException("No answers submitted");
		}
		int score=0;
		
		//2.Evaluate Answers
		for(AnswerRequest.Answer ans : request.getAnswers()) {
			Question question=qRepo.findById(ans.getQuestionId())
					.orElseThrow(()->
					new ResourceNotFoundException("Question not found with id: "+ ans.getQuestionId()));
			if(question.getCorrectAnswer().equalsIgnoreCase(ans.getAnswer())) {
				score++;
			}
		}
		
		//3.calculate result
		int total=request.getAnswers().size();
		double percentage=(score*100.0)/total;
		
		// 4. Save result
        Result result = new Result();
        result.setUsername(request.getUsername());
        result.setScore(score);
        result.setTotalQuestions(total);
        result.setPercentage(percentage);
        result.setSubmittedAt(LocalDateTime.now());

        rRepo.save(result);

        // 5. Return response DTO
        return new ResultResponse(score, total, percentage);
	}

}
