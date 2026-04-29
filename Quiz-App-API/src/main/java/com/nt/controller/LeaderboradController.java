package com.nt.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.nt.entity.Result;
import com.nt.service.LeaderboardService;

@RestController
@RequestMapping("/leaderboard")
@CrossOrigin(origins = "http://localhost:5173")
public class LeaderboradController {
	
	@Autowired
    private LeaderboardService service;

    @GetMapping
    public ResponseEntity<List<Result>> getLeaderboard() {

        List<Result> leaderboard = service.getTopUsers();

        return ResponseEntity.ok(leaderboard);

	}

}
