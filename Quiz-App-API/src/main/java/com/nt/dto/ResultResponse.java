package com.nt.dto;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class ResultResponse {
	
	private int score;
	private int totalQuestions;
	private double percentage;

}
