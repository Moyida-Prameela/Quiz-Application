package com.nt.entity;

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
@AllArgsConstructor
@NoArgsConstructor
@RequiredArgsConstructor
public class Question {
	
	@Id
	@SequenceGenerator(name="gen",sequenceName="TID_SEQ",initialValue=1,allocationSize=1)
	@GeneratedValue(generator="gen",strategy=GenerationType.SEQUENCE)
	private Long id;
	
	@NonNull
	private String question;
	@NonNull
	private String optionA;
	@NonNull
	private String optionB;
	@NonNull
	private String optionC;
	@NonNull
	private String optionD;
	@NonNull
	private String correctAnswer;

}
