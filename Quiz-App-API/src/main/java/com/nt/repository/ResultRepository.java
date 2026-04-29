package com.nt.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.nt.entity.Result;

public interface ResultRepository extends JpaRepository<Result, Long> {
	
	// Get top 10 users by score (descending)
    List<Result> findTop10ByOrderByScoreDesc();

}
