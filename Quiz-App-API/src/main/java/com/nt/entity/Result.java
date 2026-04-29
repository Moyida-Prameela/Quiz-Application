package com.nt.entity;

import java.time.LocalDateTime;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.SequenceGenerator;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.NonNull;
import lombok.RequiredArgsConstructor;

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
@RequiredArgsConstructor
public class Result {
	@Id
	@SequenceGenerator(name="res",sequenceName="SEQ",initialValue=1,allocationSize=1)
	@GeneratedValue(generator="res",strategy=GenerationType.SEQUENCE)
	private Long id;
	
	@NonNull
	private String username;
	private int score;
	private int totalQuestions;
	private double percentage;
	private LocalDateTime submittedAt;

}
