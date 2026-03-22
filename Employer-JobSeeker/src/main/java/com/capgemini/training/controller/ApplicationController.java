package com.capgemini.training.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.capgemini.training.entity.Application;
import com.capgemini.training.service.ApplicationService;

@RestController
@RequestMapping("/api/application")
public class ApplicationController {

	@Autowired
	ApplicationService appService;
	
	@PostMapping("/apply")
	public ResponseEntity<Application> apply(@RequestParam int jobId, @RequestParam int jobSeekerId){
		return ResponseEntity.status(201).body(appService.apply(jobId, jobSeekerId));
		
	}
	
	@GetMapping("/job/{jobId}")
	public ResponseEntity<List<Application>> getByJobId(@PathVariable int jobId){
		return ResponseEntity.ok(appService.getByJob(jobId));
	}
	
	@GetMapping("/jobSeeker/{jobSeekerId}")
	public ResponseEntity<List<Application>> getByJobSeekerId(@PathVariable int jobSeekerId){
		return ResponseEntity.ok(appService.getByJobSeeker(jobSeekerId));
	}
}