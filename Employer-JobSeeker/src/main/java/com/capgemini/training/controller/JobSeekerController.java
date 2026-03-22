package com.capgemini.training.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.capgemini.training.entity.JobSeeker;
import com.capgemini.training.service.JobSeekerService;

@RestController
@RequestMapping("/api/jobseeker")
public class JobSeekerController {
	
	@Autowired
	JobSeekerService jsservice;
	
	@PostMapping
	public ResponseEntity<JobSeeker> create(@RequestBody JobSeeker js) {
		return ResponseEntity.status(201).body(jsservice.store(js));
		
	}
	
	@GetMapping
	public ResponseEntity<List<JobSeeker>> getAll(){
		return ResponseEntity.ok(jsservice.getAll());
	}
	
	@GetMapping("/{id}")
	public ResponseEntity<JobSeeker> getById(@PathVariable int id){
		return ResponseEntity.ok(jsservice.getById(id));
	}
	
	@PutMapping("/{id}")
	public ResponseEntity<JobSeeker> update(@PathVariable int id, @RequestBody JobSeeker js){
		return ResponseEntity.ok(jsservice.update(id, js));
	}
	
	@DeleteMapping("/{id}")
	public ResponseEntity<String> delete(@PathVariable int id){
		jsservice.delete(id);
		return ResponseEntity.ok("JobSeeker data deleted");
	}
	

}