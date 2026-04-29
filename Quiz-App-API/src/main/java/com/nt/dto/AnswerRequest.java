package com.nt.dto;

import java.util.List;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class AnswerRequest {
	
	private  String username;
	private List<Answer> answers;
	
	@Data
	@AllArgsConstructor
	@NoArgsConstructor
	public static class Answer{
		private Long questionId;
		private String answer;
	}

}
