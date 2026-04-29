package com.nt.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.nt.entity.Result;
import com.nt.exception.ResourceNotFoundException;
import com.nt.repository.ResultRepository;

@Service
public class LeaderboardService {
	
	 @Autowired
	    private ResultRepository repo;

	    public List<Result> getTopUsers() {

	        List<Result> results = repo.findTop10ByOrderByScoreDesc();

	        if (results.isEmpty()) {
	            throw new ResourceNotFoundException("No leaderboard data available");
	        }

	        return results;
	    }
}
	    
