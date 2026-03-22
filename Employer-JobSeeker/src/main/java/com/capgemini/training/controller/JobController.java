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
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.capgemini.training.entity.Job;
import com.capgemini.training.service.JobService;

@RestController
@RequestMapping("/api/job")
public class JobController {
	
	@Autowired
	JobService jservice;
	
	@PostMapping
	public ResponseEntity<Job> create(@RequestBody Job job){
		return ResponseEntity.status(201).body(jservice.store(job));
	}
	
	@GetMapping
	public ResponseEntity<List<Job>> getAll(){
		return ResponseEntity.ok(jservice.getAll());
	}
	
	@GetMapping("/{id}")
	public ResponseEntity<Job> getById(@PathVariable int id){
		return ResponseEntity.ok(jservice.getById(id));
	}
	
	@PutMapping("/{id}")
	public ResponseEntity<Job> update(@PathVariable int id, @RequestBody Job job){
		return ResponseEntity.ok(jservice.update(id,job));
	}
	
	@DeleteMapping("/{id}")
	public ResponseEntity<String> deletebyId(@PathVariable int id){
		jservice.delete(id);
		return ResponseEntity.ok("Job data deleted");
	}
	
	@GetMapping("/search")
	public ResponseEntity<List<Job>> search(@RequestParam String keyword){
		return ResponseEntity.ok(jservice.search(keyword));
	}
}