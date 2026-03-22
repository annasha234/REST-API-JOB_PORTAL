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

import com.capgemini.training.entity.Employer;
import com.capgemini.training.service.EmployerService;

@RestController
@RequestMapping("/api/employer")
public class EmployeeController {
	@Autowired
	EmployerService empservice;
	
	@PostMapping()
	public ResponseEntity<Employer> create(@RequestBody Employer emp){
		return ResponseEntity.status(201).body(empservice.store(emp));
	}
	@GetMapping()
	public ResponseEntity<List<Employer>> getAll(){
		return ResponseEntity.ok(empservice.getAllEmployers());
	}
	
	@GetMapping("/{id}")
	public ResponseEntity<Employer> getById(@PathVariable int id){
		return ResponseEntity.ok(empservice.getEmployerById(id));
		
	}
	
	@PutMapping("/{id}")
	public ResponseEntity<Employer> update(@PathVariable int id, @RequestBody Employer emp){
		return ResponseEntity.ok(empservice.updateEmployer(emp, id));
		
	}
	
	@DeleteMapping("{id}")
	public ResponseEntity<String> delete(@PathVariable int id){
		empservice.deleteEmployerById(id);
		return ResponseEntity.ok("Employer deleted");
	}

}